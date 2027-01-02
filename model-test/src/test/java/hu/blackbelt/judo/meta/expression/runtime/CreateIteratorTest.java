package hu.blackbelt.judo.meta.expression.runtime;

/*-
 * #%L
 * Judo :: Expression :: Model
 * %%
 * Copyright (C) 2018 - 2027 BlackBelt Technology
 * %%
 * This program and the accompanying materials are made available under the
 * terms of the Eclipse Public License 2.0 which is available at
 * http://www.eclipse.org/legal/epl-2.0.
 *
 * This Source Code may also be made available under the following Secondary
 * Licenses when the conditions for such availability set forth in the Eclipse
 * Public License, v. 2.0 are satisfied: GNU General Public License, version 2
 * with the GNU Classpath Exception which is
 * available at https://www.gnu.org/software/classpath/license.html.
 *
 * SPDX-License-Identifier: EPL-2.0 OR GPL-2.0 WITH Classpath-exception-2.0
 * #L%
 */

import hu.blackbelt.judo.meta.expression.TypeName;
import hu.blackbelt.judo.meta.expression.adapters.ModelAdapter;
import hu.blackbelt.judo.meta.expression.collection.ImmutableCollection;
import hu.blackbelt.judo.meta.expression.variable.ObjectVariable;
import org.eclipse.emf.common.util.TreeIterator;
import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.resource.impl.ResourceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

import java.util.Optional;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.ForkJoinTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

import static hu.blackbelt.judo.meta.expression.collection.util.builder.CollectionBuilders.newImmutableCollectionBuilder;
import static hu.blackbelt.judo.meta.expression.util.builder.ExpressionBuilders.newTypeNameBuilder;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.mock;

/**
 * JNG-6586: {@code createIterator} scans the expression resource, and its caller asm2query holds a lock on that resource.
 * The scan must not hand subtasks to a {@link ForkJoinPool}: the workers of the pool may all wait for that lock, then
 * nobody runs the subtasks and the build stops without an error.
 */
class CreateIteratorTest {

    /** More elements than the first batch (1024) a parallel stream splits off an iterator. */
    private static final int TYPE_NAMES = 5000;

    @Test
    @Timeout(60)
    void scanDoesNotForkSubtasks() throws Exception {
        AtomicInteger forked = new AtomicInteger();
        ResourceImpl resource = new ResourceImpl(URI.createURI("expression:iterator-test")) {
            @Override
            public TreeIterator<EObject> getAllContents() {
                TreeIterator<EObject> contents = super.getAllContents();
                return new TreeIterator<>() {
                    @Override
                    public boolean hasNext() {
                        return contents.hasNext();
                    }

                    @Override
                    public EObject next() {
                        // subtasks this worker forked and nobody took yet; the pool has no other worker
                        forked.accumulateAndGet(ForkJoinTask.getQueuedTaskCount(), Math::max);
                        return contents.next();
                    }

                    @Override
                    public void prune() {
                        contents.prune();
                    }
                };
            }
        };
        for (int i = 0; i < TYPE_NAMES; i++) {
            resource.getContents().add(newTypeNameBuilder().withNamespace("M").withName("T" + i).build());
        }
        TypeName wanted = (TypeName) resource.getContents().get(TYPE_NAMES - 1);
        ImmutableCollection collection = newImmutableCollectionBuilder().withElementName(wanted).build();
        ModelAdapter<?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?> modelAdapter = mock(ModelAdapter.class);
        doReturn(Optional.of(wanted)).when(modelAdapter).get(any(TypeName.class));
        doReturn(Optional.of(newTypeNameBuilder().withNamespace("M").withName(wanted.getName()).build()))
                .when(modelAdapter).buildTypeName(any());

        ForkJoinPool pool = new ForkJoinPool(1);
        try {
            ObjectVariable iterator = pool.submit(() -> (ObjectVariable) collection.createIterator("it", modelAdapter, resource))
                    .get(30, TimeUnit.SECONDS);
            assertEquals("it", iterator.getName());
            assertSame(iterator, collection.getIteratorVariable());
        } finally {
            pool.shutdownNow();
        }
        assertEquals(0, forked.get(), "subtasks forked while the caller may hold the lock of the resource");
    }
}
