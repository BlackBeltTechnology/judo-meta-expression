## Context

Part of feature: **karaf45-jakarta-runtime**

## Upstream Changes

## Upstream Module Changes

### cxf-jaxrs-application-manager

**API Surface:**

- `src/main/java/hu/blackbelt/jaxrs/CxfServerManager.java: public void startApplication(final Long applicationId, final Application application, final Bundle registeringBundle, final List<Object> providers)`

- `src/main/java/hu/blackbelt/jaxrs/osgi/BundleDelegatingClassLoader.java: public class BundleDelegatingClassLoader extends ClassLoader`

- `src/main/java/hu/blackbelt/jaxrs/osgi/BundleDelegatingClassLoader.java: @Override`

- `src/main/java/hu/blackbelt/jaxrs/osgi/BundleDelegatingClassLoader.java: @Override`

- `src/main/java/hu/blackbelt/jaxrs/osgi/BundleDelegatingClassLoader.java: @Override`

- `src/main/java/hu/blackbelt/jaxrs/osgi/BundleDelegatingClassLoader.java: @Override`

- `src/main/java/hu/blackbelt/jaxrs/osgi/BundleDelegatingClassLoader.java: public Bundle getBundle()`

- `src/main/java/hu/blackbelt/jaxrs/osgi/CXFExtensionBundleListener.java: @Override`

- `src/main/java/hu/blackbelt/jaxrs/osgi/CXFExtensionBundleListener.java: public void bundleChanged(BundleEvent event)`

- `src/main/java/hu/blackbelt/jaxrs/osgi/CXFExtensionBundleListener.java: @Override`

- `src/main/java/hu/blackbelt/jaxrs/osgi/CXFExtensionBundleListener.java: public Object load(ClassLoader cl, Bus b)`

- `src/main/java/hu/blackbelt/jaxrs/osgi/CXFExtensionBundleListener.java: @Override`

- `src/main/java/hu/blackbelt/jaxrs/osgi/CXFExtensionBundleListener.java: @Override`

- `src/main/java/hu/blackbelt/jaxrs/osgi/CXFExtensionBundleListener.java: public Extension cloneNoObject()`

- `src/main/java/hu/blackbelt/jaxrs/osgi/CxfOsgiActivator.java: public class CxfOsgiActivator implements BundleActivator`

- `src/main/java/hu/blackbelt/jaxrs/osgi/CxfOsgiActivator.java: @Override`

- `src/main/java/hu/blackbelt/jaxrs/osgi/CxfOsgiActivator.java: public void start(BundleContext context)`

- `src/main/java/hu/blackbelt/jaxrs/osgi/CxfOsgiActivator.java: @Override`

- `src/main/java/hu/blackbelt/jaxrs/osgi/CxfOsgiActivator.java: public void stop(BundleContext context)`

- `src/main/java/hu/blackbelt/jaxrs/osgi/HttpServiceTrackerCust.java: @Override`

- `src/main/java/hu/blackbelt/jaxrs/osgi/HttpServiceTrackerCust.java: public void removedService(ServiceReference<HttpService> reference, HttpService service)`

- `src/main/java/hu/blackbelt/jaxrs/osgi/HttpServiceTrackerCust.java: @Override`

- `src/main/java/hu/blackbelt/jaxrs/osgi/HttpServiceTrackerCust.java: public void modifiedService(ServiceReference<HttpService> reference, HttpService service)`

- `src/main/java/hu/blackbelt/jaxrs/osgi/HttpServiceTrackerCust.java: @Override`

- `src/main/java/hu/blackbelt/jaxrs/osgi/HttpServiceTrackerCust.java: public HttpService addingService(ServiceReference<HttpService> reference)`

- `src/main/java/hu/blackbelt/jaxrs/osgi/ServletExporter.java: @Override`

- `src/main/java/hu/blackbelt/jaxrs/osgi/ServletExporter.java: public void updated(Dictionary properties) throws ConfigurationException`

- `src/test/java/hu/blackbelt/jaxrs/CxfServerManagerTest.java: public class CxfServerManagerTest`

- `src/test/java/hu/blackbelt/jaxrs/CxfServerManagerTest.java: public void setUp() throws Exception`

- `src/test/java/hu/blackbelt/jaxrs/CxfServerManagerTest.java: @Override`

- `src/test/java/hu/blackbelt/jaxrs/CxfServerManagerTest.java: public Bus getBus()`

- `src/test/java/hu/blackbelt/jaxrs/CxfServerManagerTest.java: public void tearDown()`

- `src/test/java/hu/blackbelt/jaxrs/CxfServerManagerTest.java: public void usesBundleThatRegisteredTheApplication()`

- `src/test/java/hu/blackbelt/jaxrs/CxfServerManagerTest.java: public void usesBundleOfApplicationClassWhenServiceIsAlreadyUnregistered()`

- `src/test/java/hu/blackbelt/jaxrs/CxfServerManagerTest.java: public void keepsBundleOnRestart()`

- `src/test/java/hu/blackbelt/jaxrs/CxfServerManagerTest.java: @Override`

- `src/test/java/hu/blackbelt/jaxrs/CxfServerManagerTest.java: @Override`

- `src/test/java/hu/blackbelt/jaxrs/CxfServerManagerTest.java: public Map<String, Object> getProperties()`

- `src/test/java/hu/blackbelt/jaxrs/CxfServerManagerTest.java: public String get()`

- `src/test/java/hu/blackbelt/jaxrs/CxfServerManagerTest.java: @Override`

- `src/test/java/hu/blackbelt/jaxrs/CxfServerManagerTest.java: public Bundle getBundle()`

- `src/test/java/hu/blackbelt/jaxrs/CxfServerManagerTest.java: @Override`


**Files changed:** 27

- `AGENTS.md`

- `CHANGELOG.md`

- `README.md`

- `examples/echo/Echo.java`

- `llms.txt`

- `.../changes/karaf45-jakarta-runtime/.openspec.yaml`

- `openspec/changes/karaf45-jakarta-runtime/design.md`

- `.../changes/karaf45-jakarta-runtime/proposal.md`

- `.../specs/application-management/spec.md`

- `.../specs/cxf-server/spec.md`

- `.../specs/providers/spec.md`

- `openspec/changes/karaf45-jakarta-runtime/tasks.md`

- `pom.xml`

- `.../hu/blackbelt/jaxrs/ApplicationManager.java`

- `.../java/hu/blackbelt/jaxrs/ApplicationStore.java`

- `.../java/hu/blackbelt/jaxrs/CxfServerManager.java`

- `.../java/hu/blackbelt/jaxrs/ServerManager.java`

- `.../hu/blackbelt/jaxrs/SharedProviderStore.java`

- `.../jaxrs/application/BasicApplication.java`

- `.../jaxrs/osgi/BundleDelegatingClassLoader.java`


### karaf-features


**Files changed:** 20

- `AGENTS.md`

- `karaf-features-apache-arrow/pom.xml`

- `.../src/main/feature/feature.xml`

- `karaf-features-common/pom.xml`

- `karaf-features-common/src/main/feature/feature.xml`

- `karaf-features-eclipse-emf/pom.xml`

- `karaf-features-google/pom.xml`

- `karaf-features-google/src/main/feature/feature.xml`

- `karaf-features-jackson/pom.xml`

- `.../src/main/feature/feature.xml`

- `karaf-features-jasperreports/pom.xml`

- `karaf-features-jxls/pom.xml`

- `.../src/main/feature/feature.xml`

- `karaf-features-xdocreport/pom.xml`

- `.../src/main/feature/feature.xml`

- `.../changes/karaf45-jakarta-runtime/.openspec.yaml`

- `openspec/changes/karaf45-jakarta-runtime/design.md`

- `.../changes/karaf45-jakarta-runtime/proposal.md`

- `openspec/changes/karaf45-jakarta-runtime/tasks.md`

- `pom.xml`


### mapper


**Files changed:** 10

- `AGENTS.md`

- `README.md`

- `.../blackbelt/mapper/itest/CoercerServiceTest.java`

- `.../changes/karaf45-jakarta-runtime/.openspec.yaml`

- `openspec/changes/karaf45-jakarta-runtime/design.md`

- `.../changes/karaf45-jakarta-runtime/proposal.md`

- `.../karaf45-jakarta-runtime/specs/features/spec.md`

- `.../specs/mapper-itest/spec.md`

- `openspec/changes/karaf45-jakarta-runtime/tasks.md`

- `pom.xml`


### openapi-generator-cxf-jaxrs-client-osgi-ds

**API Surface:**

- `src/test/java/hu/blackbelt/openapi/JakartaOutputTest.java: public class JakartaOutputTest`

- `src/test/java/hu/blackbelt/openapi/JakartaOutputTest.java: public static final TemporaryFolder OUTPUT = new TemporaryFolder()`

- `src/test/java/hu/blackbelt/openapi/JakartaOutputTest.java: public static void generate()`

- `src/test/java/hu/blackbelt/openapi/JakartaOutputTest.java: public void generatedFilesDoNotUseOldApis()`

- `src/test/java/hu/blackbelt/openapi/JakartaOutputTest.java: public void generatedCodeUsesJakarta()`

- `src/test/java/hu/blackbelt/openapi/JakartaOutputTest.java: public void generatedPomTargetsCxf4()`


**Files changed:** 17

- `AGENTS.md`

- `README.md`

- `llms.txt`

- `.../changes/karaf45-jakarta-runtime/.openspec.yaml`

- `openspec/changes/karaf45-jakarta-runtime/design.md`

- `.../changes/karaf45-jakarta-runtime/proposal.md`

- `.../karaf45-jakarta-runtime/specs/codegen/spec.md`

- `openspec/changes/karaf45-jakarta-runtime/tasks.md`

- `pom.xml`

- `.../codegen/JavaCXFClientOsgiDsCodegen.java`

- `.../resources/JavaJaxRS/cxf/osgi/ds/api.mustache`

- `.../JavaJaxRS/cxf/osgi/ds/api_test.mustache`

- `.../resources/JavaJaxRS/cxf/osgi/ds/model.mustache`

- `.../cxf/osgi/ds/modelServiceActivator.mustache`

- `.../resources/JavaJaxRS/cxf/osgi/ds/pojo.mustache`

- `.../resources/JavaJaxRS/cxf/osgi/ds/pom.mustache`

- `.../hu/blackbelt/openapi/JakartaOutputTest.java`


### osgi-asciidoc-converter


**Files changed:** 8

- `AGENTS.md`

- `llms.txt`

- `.../changes/karaf45-jakarta-runtime/.openspec.yaml`

- `openspec/changes/karaf45-jakarta-runtime/design.md`

- `.../changes/karaf45-jakarta-runtime/proposal.md`

- `.../karaf45-jakarta-runtime/specs/itest/spec.md`

- `openspec/changes/karaf45-jakarta-runtime/tasks.md`

- `pom.xml`


### osgi-configuration-mapper

**API Surface:**

- `src/test/java/hu/blackbelt/configuration/mapper/DefaultTemplatedConfigSetTest.java: public void init() throws IOException, InvalidSyntaxException, InterruptedException`


**Files changed:** 12

- `AGENTS.md`

- `CONTRIBUTING.md`

- `README.md`

- `.../changes/karaf45-jakarta-runtime/.openspec.yaml`

- `openspec/changes/karaf45-jakarta-runtime/design.md`

- `.../changes/karaf45-jakarta-runtime/proposal.md`

- `.../specs/configuration-mapper/spec.md`

- `openspec/changes/karaf45-jakarta-runtime/tasks.md`

- `pom.xml`

- `src/main/bindings/SkipElementProperties.xjc`

- `.../OsgiTemplatedConfigurationSetHandler.java`

- `.../mapper/DefaultTemplatedConfigSetTest.java`


### java-embedded-compiler


**Files changed:** 22

- `AGENTS.md`

- `CONTRIBUTING.md`

- `README.md`

- `java-embedded-compiler-ecj/pom.xml`

- `.../compiler/ecj/EclipseCompilerUtilTest.java`

- `.../rest/northwind/services/CategoryInfo.java`

- `.../rest/northwind/services/CategoryInfo.java`

- `.../src/test/resources/jakarta.ws.rs-api-4.0.0.jar`

- `.../src/test/resources/javax.ws.rs-api-2.1.1.jar`

- `java-embedded-compiler-jdt/pom.xml`

- `.../api/filemanager/JdtCompilerUtilTest.java`

- `.../rest/northwind/services/CategoryInfo.java`

- `.../rest/northwind/services/CategoryInfo.java`

- `.../src/test/resources/jakarta.ws.rs-api-4.0.0.jar`

- `.../src/test/resources/javax.ws.rs-api-2.1.1.jar`

- `llms.txt`

- `.../changes/karaf45-jakarta-runtime/.openspec.yaml`

- `openspec/changes/karaf45-jakarta-runtime/design.md`

- `.../changes/karaf45-jakarta-runtime/proposal.md`

- `.../specs/integration-tests/spec.md`


### osgi-email


**Files changed:** 14

- `AGENTS.md`

- `README.md`

- `llms.txt`

- `.../changes/karaf45-jakarta-runtime/.openspec.yaml`

- `openspec/changes/karaf45-jakarta-runtime/design.md`

- `.../changes/karaf45-jakarta-runtime/proposal.md`

- `.../specs/integration-tests/spec.md`

- `.../specs/karaf-features/spec.md`

- `openspec/changes/karaf45-jakarta-runtime/tasks.md`

- `osgi-email-itest/pom.xml`

- `.../src/test/resources/test-features.xml`

- `osgi-email-karaf-features/pom.xml`

- `.../src/main/feature/feature.xml`

- `pom.xml`


### judo-meta-jql


**Files changed:** 8

- `AGENTS.md`

- `.../changes/karaf45-jakarta-runtime/.openspec.yaml`

- `openspec/changes/karaf45-jakarta-runtime/design.md`

- `.../changes/karaf45-jakarta-runtime/proposal.md`

- `.../specs/osgi-itest/spec.md`

- `openspec/changes/karaf45-jakarta-runtime/tasks.md`

- `osgi-itest/src/test/resources/test-features.xml`

- `pom.xml`


### judo-meta-jsl


**Files changed:** 7

- `AGENTS.md`

- `.../changes/karaf45-jakarta-runtime/.openspec.yaml`

- `openspec/changes/karaf45-jakarta-runtime/design.md`

- `.../changes/karaf45-jakarta-runtime/proposal.md`

- `openspec/changes/karaf45-jakarta-runtime/tasks.md`

- `osgi-itest/src/test/resources/test-features.xml`

- `pom.xml`


### judo-zeta


**Files changed:** 12

- `AGENTS.md`

- `README.md`

- `docs/validation/architecture/overview.md`

- `docs/validation/reference/troubleshooting.md`

- `.../changes/karaf45-jakarta-runtime/.openspec.yaml`

- `openspec/changes/karaf45-jakarta-runtime/design.md`

- `.../changes/karaf45-jakarta-runtime/proposal.md`

- `openspec/changes/karaf45-jakarta-runtime/tasks.md`

- `.../java/hu/blackbelt/judo/zeta/itest/AGENTS.md`

- `osgi-itest/src/test/resources/AGENTS.md`

- `osgi-itest/src/test/resources/test-features.xml`

- `pom.xml`


### osgi-filestore

**API Surface:**

- `filestore-servlet/src/main/java/hu/blackbelt/osgi/filestore/servlet/JakartaUploadContext.java: @Override`

- `filestore-servlet/src/main/java/hu/blackbelt/osgi/filestore/servlet/JakartaUploadContext.java: public String getCharacterEncoding()`

- `filestore-servlet/src/main/java/hu/blackbelt/osgi/filestore/servlet/JakartaUploadContext.java: @Override`

- `filestore-servlet/src/main/java/hu/blackbelt/osgi/filestore/servlet/JakartaUploadContext.java: public String getContentType()`

- `filestore-servlet/src/main/java/hu/blackbelt/osgi/filestore/servlet/JakartaUploadContext.java: @Override`

- `filestore-servlet/src/main/java/hu/blackbelt/osgi/filestore/servlet/JakartaUploadContext.java: public int getContentLength()`

- `filestore-servlet/src/main/java/hu/blackbelt/osgi/filestore/servlet/JakartaUploadContext.java: @Override`

- `filestore-servlet/src/main/java/hu/blackbelt/osgi/filestore/servlet/JakartaUploadContext.java: public long contentLength()`

- `filestore-servlet/src/main/java/hu/blackbelt/osgi/filestore/servlet/JakartaUploadContext.java: @Override`

- `filestore-servlet/src/main/java/hu/blackbelt/osgi/filestore/servlet/JakartaUploadContext.java: public InputStream getInputStream() throws IOException`

- `filestore-servlet/src/test/java/hu/blackbelt/osgi/filestore/servlet/MultipartLimitsTest.java: @Override`

- `filestore-servlet/src/test/java/hu/blackbelt/osgi/filestore/servlet/MultipartLimitsTest.java: public boolean isFinished()`

- `filestore-servlet/src/test/java/hu/blackbelt/osgi/filestore/servlet/MultipartLimitsTest.java: @Override`

- `filestore-servlet/src/test/java/hu/blackbelt/osgi/filestore/servlet/MultipartLimitsTest.java: public boolean isReady()`

- `filestore-servlet/src/test/java/hu/blackbelt/osgi/filestore/servlet/MultipartLimitsTest.java: @Override`

- `filestore-servlet/src/test/java/hu/blackbelt/osgi/filestore/servlet/MultipartLimitsTest.java: public void setReadListener(final ReadListener listener)`


**Files changed:** 25

- `AGENTS.md`

- `filestore-itest/pom.xml`

- `.../osgi/filestore/itest/FilestoreTest.java`

- `filestore-servlet/pom.xml`

- `.../hu/blackbelt/osgi/filestore/servlet/AGENTS.md`

- `.../filestore/servlet/AbstractUploadListener.java`

- `.../osgi/filestore/servlet/DownloadServlet.java`

- `.../filestore/servlet/JakartaUploadContext.java`

- `.../osgi/filestore/servlet/UploadAction.java`

- `.../osgi/filestore/servlet/UploadListener.java`

- `.../osgi/filestore/servlet/UploadServlet.java`

- `.../osgi/filestore/servlet/UploadUtils.java`

- `.../filestore/servlet/utils/CorsProcessor.java`

- `.../osgi/filestore/servlet/BlankTokenTest.java`

- `.../filestore/servlet/MultipartLimitsTest.java`

- `.../servlet/ServletConfigurationWarningTest.java`

- `.../osgi/filestore/servlet/WithoutOsgiTest.java`

- `.../filestore/servlet/utils/CorsProcessorTest.java`

- `llms.txt`

- `.../changes/karaf45-jakarta-runtime/.openspec.yaml`


### judo-meta-jcl


**Files changed:** 8

- `AGENTS.md`

- `.../changes/karaf45-jakarta-runtime/.openspec.yaml`

- `openspec/changes/karaf45-jakarta-runtime/design.md`

- `.../changes/karaf45-jakarta-runtime/proposal.md`

- `.../specs/osgi-itest/spec.md`

- `openspec/changes/karaf45-jakarta-runtime/tasks.md`

- `osgi-itest/src/test/resources/test-features.xml`

- `pom.xml`


### judo-meta-asm


**Files changed:** 10

- `.github/CIFLOW.md`

- `AGENTS.md`

- `.../changes/karaf45-jakarta-runtime/.openspec.yaml`

- `openspec/changes/karaf45-jakarta-runtime/design.md`

- `.../changes/karaf45-jakarta-runtime/proposal.md`

- `openspec/changes/karaf45-jakarta-runtime/tasks.md`

- `openspec/project.md`

- `osgi-itest/src/test/resources/AGENTS.md`

- `osgi-itest/src/test/resources/test-features.xml`

- `pom.xml`


### judo-meta-esm


**Files changed:** 10

- `AGENTS.md`

- `.../changes/karaf45-jakarta-runtime/.openspec.yaml`

- `openspec/changes/karaf45-jakarta-runtime/design.md`

- `.../changes/karaf45-jakarta-runtime/proposal.md`

- `.../specs/esm-osgi-runtime/spec.md`

- `openspec/changes/karaf45-jakarta-runtime/tasks.md`

- `openspec/project.md`

- `osgi-itest/src/test/resources/AGENTS.md`

- `osgi-itest/src/test/resources/test-features.xml`

- `pom.xml`


### judo-meta-keycloak


**Files changed:** 11

- `AGENTS.md`

- `README.md`

- `llms.txt`

- `.../changes/karaf45-jakarta-runtime/.openspec.yaml`

- `openspec/changes/karaf45-jakarta-runtime/design.md`

- `.../changes/karaf45-jakarta-runtime/proposal.md`

- `openspec/changes/karaf45-jakarta-runtime/tasks.md`

- `openspec/project.md`

- `osgi-itest/src/test/resources/AGENTS.md`

- `osgi-itest/src/test/resources/test-features.xml`

- `pom.xml`


### judo-meta-liquibase


**Files changed:** 9

- `AGENTS.md`

- `.../changes/karaf45-jakarta-runtime/.openspec.yaml`

- `openspec/changes/karaf45-jakarta-runtime/design.md`

- `.../changes/karaf45-jakarta-runtime/proposal.md`

- `openspec/changes/karaf45-jakarta-runtime/tasks.md`

- `openspec/project.md`

- `osgi-itest/pom.xml`

- `osgi-itest/src/test/resources/test-features.xml`

- `pom.xml`


### judo-meta-measure


**Files changed:** 12

- `AGENTS.md`

- `model-test/src/test/resources/AGENTS.md`

- `model-test/src/test/resources/test-features.xml`

- `.../changes/karaf45-jakarta-runtime/.openspec.yaml`

- `openspec/changes/karaf45-jakarta-runtime/design.md`

- `.../changes/karaf45-jakarta-runtime/proposal.md`

- `.../specs/measure-osgi/spec.md`

- `openspec/changes/karaf45-jakarta-runtime/tasks.md`

- `openspec/project.md`

- `osgi-itest/pom.xml`

- `osgi-itest/src/test/resources/test-features.xml`

- `pom.xml`


### judo-meta-psm


**Files changed:** 8

- `.../changes/karaf45-jakarta-runtime/.openspec.yaml`

- `openspec/changes/karaf45-jakarta-runtime/design.md`

- `.../changes/karaf45-jakarta-runtime/proposal.md`

- `openspec/changes/karaf45-jakarta-runtime/tasks.md`

- `osgi-itest/pom.xml`

- `osgi-itest/src/test/resources/AGENTS.md`

- `osgi-itest/src/test/resources/test-features.xml`

- `pom.xml`


### judo-meta-query


**Files changed:** 11

- `AGENTS.md`

- `CONTRIBUTING.md`

- `.../changes/karaf45-jakarta-runtime/.openspec.yaml`

- `openspec/changes/karaf45-jakarta-runtime/design.md`

- `.../changes/karaf45-jakarta-runtime/proposal.md`

- `.../specs/osgi-bundle/spec.md`

- `openspec/changes/karaf45-jakarta-runtime/tasks.md`

- `openspec/project.md`

- `osgi-itest/src/test/resources/AGENTS.md`

- `osgi-itest/src/test/resources/test-features.xml`

- `pom.xml`


### judo-meta-rdbms


**Files changed:** 8

- `AGENTS.md`

- `.../changes/karaf45-jakarta-runtime/.openspec.yaml`

- `openspec/changes/karaf45-jakarta-runtime/design.md`

- `.../changes/karaf45-jakarta-runtime/proposal.md`

- `openspec/changes/karaf45-jakarta-runtime/tasks.md`

- `openspec/project.md`

- `osgi-itest/src/test/resources/test-features.xml`

- `pom.xml`


### judo-meta-ui


**Files changed:** 11

- `AGENTS.md`

- `README.md`

- `llms.txt`

- `.../changes/karaf45-jakarta-runtime/.openspec.yaml`

- `openspec/changes/karaf45-jakarta-runtime/design.md`

- `.../changes/karaf45-jakarta-runtime/proposal.md`

- `.../specs/osgi-itest/spec.md`

- `.../specs/runtime/osgi-and-cli/spec.md`

- `openspec/changes/karaf45-jakarta-runtime/tasks.md`

- `osgi-itest/src/test/resources/test-features.xml`

- `pom.xml`



## Module: judo-meta-expression

### Module Architecture (from AGENTS.md)

# judo-meta-expression — module agent doctrine

## Module purpose

`judo-meta-expression` owns the estate's *expression* metamodel — the typed,
metamodel-independent tree that a validated JQL statement is compiled into
before any runtime (RDBMS query, mapper, validator) ever sees it. The Ecore
model (`nsURI http://blackbelt.hu/judo/meta/expression`) roots everything at the
abstract `Expression` interface and splits it into twelve subpackages —
`constant`, `variable`, `operator`, `numeric`, `logical`, `string`,
`enumeration`, `object`, `collection`, `custom`, `temporal`, `binding` — each
with its own nsURI. What the trees express is a *statically typed* value
computation: the type is carried by the node class, not by a runtime tag, so
`IntegerArithmeticExpression`, `DecimalRoundExpression`, `StringConstant`,
`Literal`, `CountExpression`, `IterableExpression`/`FilteringExpression`/
`WindowingExpression`, `ExtractDateExpression`, `SwitchExpression` +
`SwitchCase`, and the `Sequence`/`StaticSequence`/`ObjectSequence` family each
implement exactly the marker interfaces (`IntegerExpression`,
`DecimalExpression`, `LogicalExpression`, `StringExpression`, `DateExpression`,
`TimestampExpression`, `TimeExpression`, `ObjectExpression`,
`CollectionExpression`, `CustomExpression`) that describe the value they yield.
Operators are closed enumerations (`IntegerOperator`, `DecimalOperator`,
`LogicalOperator`, `NumericComparator`, `StringComparator`, `ObjectComparator`,
`EnumerationComparator`, `TemporalOperator`, `SequenceOperator`, and the
`*Aggregator` enums), so an illegal operator is unrepresentable rather than
merely invalid. Named references into the *underlying* data model are indirected
through `ElementName` and its concrete `TypeName` / `MeasureName` /
`TypeNameExpression`, never through direct EMF references — that indirection is
what makes the metamodel reusable across ASM, PSM and ESM.

The `binding` subpackage is the join back to a concrete model: `Binding` and its
`AttributeBinding` / `ReferenceBinding` / `FilterBinding` subclasses, tagged by
`AttributeBindingRole` and `ReferenceBindingRole`, declare which expression
computes which attribute, reference, or filter of which named type — i.e. the
expression model is not a free-floating AST, it is an assignment of expressions
to model features.

Metamodel independence is enforced by one type:
`hu.blackbelt.judo.meta.expression.adapters.ModelAdapter<NE, P extends NE, E
extends P, C extends NE, PTE, RTE, TO extends NE, TA, TR, S, M, U>` — twelve
type parameters (namespace element, primitive/enumeration/complex type,
primitive and reference typed elements, transfer object + its attributes and
relations, sequence, measure, unit). `ModelAdapter` is declared in the `.ecore`
itself as an `EClass` with `instanceClassName` pointing at that interface, so
the model can hold an adapter without depending on any concrete metamodel;
`judo-meta-expression-asm`, `-psm` and `-esm` each supply an implementation.

What it ships beyond the metamodel: the EMF-generated Java API in `src-gen/`
(regenerated from `expression.genmodel` by an MWE2 workflow); the hand-written
runtime `ExpressionUtils` (Guava `LoadingCache`-backed model queries),
`ExpressionEvaluator`, `ExpressionModel` loading, and the two validation
engines — Epsilon EVL (16 `.evl` scripts, one per subpackage concern, driven by
`ExpressionEpsilonValidatorExecutor` / `ReflectiveExpressionValidatorFactory`)
and the Java/Zeta rules under `validation/rules/` fronted by
`ExpressionZetaValidator`; the `MeasureAdapter` layer that makes numeric and
temporal expressions unit-aware; the `ExpressionTransformer` JQL front end; and
three delivery shapes — Eclipse plugins, Eclipse features + P2 site, and a
standalone OSGi bundle.

**Repository:** BlackBeltTechnology/judo-meta-expression ·
**Artifact:** `hu.blackbelt.judo.meta:hu.blackbelt.judo.meta.expression`
(packaging `pom`, version `${revision}` = `1.0.5-SNAPSHOT`) ·
**License:** EPL-2.0 · **Java:** 21 · **Build:** Maven 3.9.9+ / Eclipse Tycho 4.0.13.

## Reactor map

The root `pom.xml` declares its `<modules>` inside the `modules` profile, which
is active unless `-DskipModules=true` is passed. Build order is the declared
order — `model` produces the artifact every other module consumes.

<modules>
  <module>model</module>
  <module>adapter-measure</module>
  <module>builder-jql</module>
  <module>model-test</module>
  <module>osgi</module>
  <module>osgi-itest</module>
  <module>feature-model</module>
  <module>feature-builder-jql</module>
  <module>feature-adapter-measure</module>
  <module>site</module>
</modules>

| Module | Artifact / packaging | What it contributes |
|---|---|---|
| `model` | `…expression.model`, `eclipse-plugin` | The metamodel and everything derived from it: `model/expression.ecore` + `.genmodel`, the MWE2 workflow that regenerates `src-gen/`, the `ModelAdapter` contract, the 16 EVL constraint scripts, and the hand-written runtime (`ExpressionUtils`, `ExpressionEvaluator`, `ExpressionValidator`, `ExpressionEpsilonValidatorExecutor`, `ExpressionZetaValidator` and the `validation/rules/` Zeta rule set). Every other reactor module consumes or repackages this one. |
| `adapter-measure` | `…expression.model.adapter.measure`, `eclipse-plugin` | Makes numeric and temporal expressions unit-aware. `MeasureAdapter` resolves a `MeasureName` and unit against a pluggable `MeasureProvider` (satisfied by `judo-meta-measure`), computes the dimension of an arithmetic tree as base measures with exponents, decides unit convertibility, and handles duration measures for temporal arithmetic; `MeasureChangedHandler` invalidates its caches when the measure model changes underneath it. |
| `builder-jql` | `…expression.builder.jql`, `eclipse-plugin` | The JQL front end. `ExpressionTransformer` walks a `judo-meta-jql` AST and emits Expression metamodel instances, dispatching through per-category function transformers (41 `*Transformer` classes under `function/collection`, `function/temporal`, `function/string`, `function/numeric`, `function/object`, `function/variable`, plus `operation/`, `constant/`, `expression/`). `ExpressionBuildingVariableResolver` supplies lambda/variable scoping during the walk and `ExpressionMeasureProvider` supplies measure resolution. |
| `model-test` | `…expression.model.test`, `jar` | JUnit 5 proof that the runtime behaves, run against the published API rather than internals: `ExpressionValidatorTest`, the per-subpackage `validation/mock/*ValidationTest` suites built on `MockModelAdapter`, `MeasureAdapterTest` / `MeasureChangeAdapterTest` over `DummyMeasureProvider`, and `ExpressionValidationPerformanceTest`. `MinimalExpressionFactory` and `ExpressionModelForTest` construct fixtures. |
| `osgi` | `…expression.osgi`, `bundle` (Felix) | Repackages `model` for non-Eclipse OSGi containers. The bundle plugin embeds `../model/model` as `meta/expression` and `../model/src/main/epsilon/validations` as `validations`, and ships `ExpressionModelBundleTracker`, which discovers bundles carrying an `Expression-Models` manifest header and registers their models as OSGi services. |
| `osgi-itest` | `…expression.osgi.itest`, `jar` | Pax Exam integration tests that boot an Apache Karaf 4.4.7 container and assert the bundle actually resolves there — `ExpressionBundleITest` checks bundle activation and service registration, the check unit tests structurally cannot make. |
| `feature-model` | `…expression.feature`, `eclipse-feature` | Installable Eclipse feature wrapping the core `model` plugin. Pure descriptor module — no sources. |
| `feature-builder-jql` | `…expression.builder.jql.feature`, `eclipse-feature` | Installable Eclipse feature wrapping the `builder-jql` plugin. Pure descriptor module — no sources. |
| `feature-adapter-measure` | `…expression.adapter.measure.feature`, `eclipse-feature` | Installable Eclipse feature wrapping the `adapter-measure` plugin. Pure descriptor module — no sources. |
| `site` | `…expression.site`, `eclipse-repository` | Builds the P2 update site aggregating all three features, published for "Install New Software" and consumed as a P2 repository by downstream Tycho builds. Its category P2 URLs carry hardcoded versions (see `update-category-versions`). |

## Build commands

A Maven wrapper is present (`./mvnw`); prefer it over a repo-root `mvn`.

```bash
# Full build (requires JDK 21, Maven 3.9.9+)
mvn clean install

# Run unit tests only
mvn test

# Run a single test class
mvn test -pl model-test -Dtest=ExpressionValidatorTest

# Full verification including OSGi integration tests
mvn verify

# Update site category versions
mvn clean install -P update-category-versions -f site/pom.xml
```

> **Note:** Maven Wrapper is available: `./mvnw clean install`

### Maven profiles

| Profile | Purpose |
|---------|---------|
| `modules` | Activates all submodules (default when `skipModules` is not set). Disable with `-DskipModules=true`. |
| `sign-artifacts` | GPG signs artifacts for release |
| `release-dummy` | Deploys to a dummy local repository |
| `release-judong` | Deploys to internal Nexus (nexus.judo.technology) |
| `release-central` | Deploys to Maven Central with Javadoc and source JARs |
| `update-category-versions` | Update site category P2 repository URLs (not active by default) |
| `generate-github-asciidoc-diagrams` | Generates diagram images for GitHub rendering |
| `update-source-code-license` | Updates license headers across source files |
| `list-ius` | Lists resolved Eclipse installable units; activated by `-DlistEclipseUnits=true` |

## Technology stack

### Core technologies
- **Eclipse EMF** (2.21+) — metamodel definition and code generation from Ecore
- **Eclipse Tycho** (4.0.13) — Maven integration for Eclipse plugin builds
- **Epsilon Runtime** (2.8.0) — EVL (Epsilon Validation Language) for model constraint validation
- **Xtext** (2.39.0) — DSL processing support
- **MWE2** (2.13.0) — Modeling Workflow Engine for code generation
- **OSGi** (Apache Felix) — modular runtime framework
- **Guava** (30.0-jre) — caching (`LoadingCache` in `ExpressionUtils`) and collections

### Build & quality
- **Maven** 3.9.9+ with Maven Wrapper (`mvnw`)
- **JUnit 5** (Jupiter) — unit testing
- **Mockito** — mocking in tests
- **PAX Exam** (4.13.5) + **Apache Karaf** (4.4.7) — OSGi integration testing
- **JaCoCo** — code coverage
- **SonarQube** — code quality analysis (sonar.judo.technology)
- **Logback** (1.5.12) + **SLF4J** (2.0.16) — logging
- **Lombok** (1.18.48) — used only in non-Tycho modules
- **Judo Zeta** validation framework (`annotations`, `common`, `validation-core`)

### External metamodel dependencies
- **judo-meta-measure** — measure/unit metamodel (consumed by `adapter-measure`)
- **judo-meta-jql** — JQL query language metamodel (consumed by `builder-jql`)

## Architecture pointers

- `model/model/expression.ecore` — the metamodel: `Expression` root plus the twelve subpackages, 31+ top-level EClasses, the `ModelAdapter` `EClass` with `instanceClassName`, and the `LocalDate` / `LocalDateTime` / `LocalTime` EDataTypes.
- `model/model/expression.genmodel` — controls EMF Java code generation parameters.
- `model/src/workflow/generateModel.mwe2` — MWE2 workflow driving EMF code generation into `src-gen/`.
- `model/src/main/epsilon/validations/expression/*.evl` — the 16 EVL constraint scripts (`expression`, `attribute`, `attributeBinding`, `referenceBinding`, `filterBinding`, `collection`, `constant`, `custom`, `enumeration`, `logical`, `measured`, `numeric`, `object`, `string`, `temporal`, `_importExpression`).
- `model/src/main/java/.../adapters/ModelAdapter.java` — the twelve-parameter metamodel-independence contract; read this before touching any downstream adapter.
- `model/META-INF/MANIFEST.MF` — Eclipse/OSGi bundle manifest for the core model plugin: exported packages and `Require-Bundle` dependencies.
- `osgi/pom.xml` (`maven-bundle-plugin` `<instructions>`) — OSGi bundle manifest generation and the `Include-Resource` embedding of model + validations.
- The root `pom.xml` is the aggregator and parent POM: `${revision}` version property, dependency management, plugin management, and every profile listed above.
- `logback-test.xml` at the repo root is the shared test logging configuration.
- [README.md](README.md) — project overview and quick start.
- [CONTRIBUTING.md](CONTRIBUTING.md) — contribution guidelines, code style, build verification, and the Tycho dependency rules.
- [.github/CIFLOW.md](.github/CIFLOW.md) — CI/CD pipeline and branching strategy.
- `docs/validation/` — Java (Zeta) and Epsilon validation framework guides.

## Development environment

**Required:**
- Java 21 JDK (recommended: Zulu distribution via SdkMan)
- Maven 3.9.9+

**Recommended:**
- SdkMan for Java version management: `sdk use java 21.x.y-zulu`
- Eclipse IDE with: m2e, Epsilon, Modeling Tools, XTend, XText, MWE/MWE2

## Git workflow

- **Main Branch:** `develop`
- **Production Branch:** `master`
- **Versioning:** `1.0.5-SNAPSHOT` (current), semantic versioning with GitFlow
- **Branch Naming:** `feature/JNG-XXX_summary`, `bugfix/JNG-XXX_summary`, `release/X.Y-betaN`, `hotfix/JNG-XXX_summary`
- **Commit Format:** Conventional Commits (`feat:`, `fix:`, `docs:`, `refactor:`, `test:`)
- **Requirement:** Every commit must reference a JIRA ticket (`JNG-XXX`)

## Scope guard — invariants an edit must not break

1. **Never edit `src-gen/` directories** — these contain EMF-generated code that is regenerated on every build. Hand-written code belongs in `src/main/java/`.
2. **Do not modify build configuration** (`pom.xml`, `feature.xml`, `site.xml`, `MANIFEST.MF`) without explicit human approval.
3. **Tycho vs Maven dependencies** — Tycho plugin-to-plugin dependencies go in `MANIFEST.MF` (`Require-Bundle`), not in `pom.xml`. See the dependency rules in [CONTRIBUTING.md](CONTRIBUTING.md).
4. **Version duality** — Maven uses `-SNAPSHOT`, Eclipse uses `.qualifier`. Tycho reconciles these automatically during the build; never hand-sync them.
5. **Lombok is not used in Eclipse plugins** — Tycho does not support Lombok generation. All Eclipse plugin source is generated or hand-written.
6. **Expression metamodel packages** are fixed: `binding`, `collection`, `constant`, `custom`, `enumeration`, `logical`, `numeric`, `object`, `operator`, `string`, `temporal`, `variable` — each in its own EMF subpackage with its own nsURI under `hu.blackbelt.judo.meta.expression`.
7. **`ModelAdapter` is the metamodel-independence seam** — twelve type parameters, implemented by downstream adapters (`-asm`, `-psm`, `-esm`) to connect expressions to specific model types. Changing its signature breaks every adapter in the estate.
8. **`Expression-Models` manifest header** — bundles carrying it are discovered by `ExpressionModelBundleTracker` and registered as OSGi services. The header name is a contract with downstream bundles.

## Code instructions

1. First think through the problem, read the codebase for relevant files.
2. Before you make any major changes, check in with me and I will verify the plan.
3. Please every step of the way just give me a high level explanation of what changes you made.
4. Make every task and code change you do as simple as possible. We want to avoid making any massive or complex changes. Every change should impact as little code as possible. Everything is about simplicity.
5. Maintain a documentation file that describes how the architecture of the app works inside and out.
6. Never speculate about code you have not opened. If the user references a specific file, you MUST read the file before answering. Make sure to investigate and read relevant files BEFORE answering questions about the codebase. Never make any claims about code before investigating unless you are certain of the correct answer - give grounded and hallucination-free answers.
7. For implementation use TDD (Test-Driven Development): write or update tests first to define the expected behaviour, verify they fail, then write the minimal implementation to make them pass.
8. Use DRY (Don't Repeat Yourself): extract reusable logic into separate classes, utilities, or components. If the same pattern appears in multiple places, refactor it into a shared helper.

<!-- dox-doctrine -->
## Documentation Update Protocol (WRITE discipline)

Per-directory `AGENTS.md` files form a tree. Each directory `AGENTS.md` is the
per-file record for the files in that directory. This module-root `AGENTS.md`
holds doctrine + architecture pointers only — never a per-file index.

**Keep the root lean.** This file loads into every agent turn — every byte costs
tokens on every turn. A verbose root file buries the rules the model must follow
(signal dilution) and measurably degrades adherence; a lean file keeps doctrine
salient. Default assumption: your update does NOT belong in the root — route it
by the table below.

**Route every doc update by kind:**

| Kind of update | Goes in |
|---|---|
| New file in a directory, or its per-file detail / change history | Nearest directory `AGENTS.md`. Add a `` | `<basename>` | <purpose> | `` row, path-alphabetical. |
| Data flow, protocol, architecture rationale | `docs/architecture.md` or a `docs/<topic>.md` |
| End-user / developer setup | `README.md` |
| Cross-cutting rule every agent needs every turn (rare) | this module-root `AGENTS.md` |

**Read before editing (chain walk).** Before editing a file, read the nearest
`AGENTS.md` chain root→leaf so you know the file's recorded purpose, contracts,
and change history. Do not edit blind.

**Update after editing (closeout pass).** After changing a file, update its row
in the nearest directory `AGENTS.md`: find the file's row, update its purpose in
place; if absent, add it in path-alphabetical order. New directory → scaffold
its `AGENTS.md`. One row per file. The purpose carries a one-line summary, key
exported symbols, contracts/invariants, and `See change: <id>` history.

**Row style (caveman).** Short declarative fragments. Drop articles. Subject →
verb → object, present tense. One fact per row. Prefer concrete tokens (paths,
symbols, env vars) over prose. Keep identifiers verbatim.

**Size rule — split an over-large directory `AGENTS.md` file-based.** pi
auto-injects a directory `AGENTS.md` on every turn when cwd sits at/below it, so
an over-large directory `AGENTS.md` is not supported. Split it file-based: a row
exceeding the length threshold promotes to a per-file `<File>.AGENTS.md`
sidecar carrying that file's full detail (including every `See change:`). The
sidecar is pull-only — its name is not `AGENTS.md`, so pi never auto-injects it
— yet it stays search-indexed (`agents` doc_type). The directory `AGENTS.md`
keeps a one-line summary plus a `→ see `<File>.AGENTS.md`` pointer. Rows within
the threshold stay verbatim (lossless).

## Finding docs (READ discipline)

`kb_*` tools are faster and cheaper than raw search — they return a one-line
purpose + key exports per file, not raw bytes. **This fires on the ACTION, not
the intent** — before you `grep`/`rg` for a symbol, `cat`/read a file to learn
what it does, or chase an import, the kb call goes first. It fires **even
mid-task when you already know the file**; knowing the file does not exempt you.
When your reflex is the left column, run the right column instead:

| You're about to… | Do this FIRST instead |
|---|---|
| `grep -rn "SymbolName" src/` — find where a fn / type / const lives | `kb_search --doc-type agents "SymbolName"` — tree indexes key exports per file |
| `grep -rn "feature\|topic" src/` — how does X work / where's X handled | `kb_search "feature topic"` |
| `cat` / read a file just to learn its purpose before editing | `kb agents <path>` — one-line purpose + exports + change history |
| chase imports / callers across files | `kb_neighbors <path\|heading>` |
| read one doc section in full | `kb_get <path> <section>` |

**Fall-through (explicit):** if the kb call returns nothing relevant, `rg` /
source read is allowed — then add the missing directory `AGENTS.md` row per the
WRITE discipline. kb does NOT replace grep; it goes first.


## Design

## Context

The largest and riskiest step of the Java 25 work. It is done on Java 21, so that it can be released and used on its own.

## Goals / Non-Goals

**Goals:** the same application behaviour on Karaf 4.5, proven by the same tests.
**Non-Goals:** supporting `javax` and `jakarta` applications in one container.

## Decisions

**D1 One coordinated branch.** All modules move on one feature branch in rank order. Merging half of it would leave `develop` without a working platform. Pull requests merge upstream first, in one session.

**D2 Mechanical conversion first.** One commit per module contains only the scripted package change. Manual fixes follow in separate commits, so that reviewers can skip the first one. The script is `convert-jakarta.py`. Run on all 39 modules on 2026-12-30 it left two places for a manual change, and a second run changed nothing. It also removes the CXF features from `test-features.xml`: the tests of the model modules install them without need, and do not start on Karaf 4.5 with them.

**D3 Convert three APIs only.** `javax.ws.rs`, `javax.servlet` and `javax.xml.bind` become `jakarta`. The trial ran with everything else on `javax`: `annotation`, `inject`, `mail`, `json`, `validation`, `transaction`. OSGi `Import-Package` ranges, SCR descriptors, `feature.xml` files, templates (`*.hbs`) and string literals are converted too.

**D4 Old JAXB for libraries.** A library that needs `javax.xml.bind` gets it from the ServiceMix bundles, as in the trial. docx4j is the known open case (finding F13).

**D5 No maintenance of the old line.** Decided by Robert Csakany on 2026-12-30: no support for the old Karaf, so there are no maintenance branches. Published `javax` releases stay available, but get no fixes. Because of that, `develop` must stay releasable until all pull requests are ready: they are merged together, and the last release before the merge is named in the migration guide. The 18 modules whose published result changes get the next major version. The 20 script-only modules and `judo-meta-jsl` change only their tests and keep their version, because a new major version of a model would force everything that uses it to be rebuilt.

**D6 JNG-6488 step 3 comes first.** Guice 6 and Guava 33 change the same Karaf features. JNG-6488 is done.

**D7 One variant.** Only the Jakarta variant is published, no `javax` twin per release. `guice-cxf` and `guice-jetty` move to CXF 4 and Jetty 12 together with the rest, coordinated with `standalone-guice-runtime`, which is developed at the same time.

**D9 What the script alone is enough for.** Tried on JDK 21 with the published versions of the other modules: 20 modules build and pass their tests after the script. In 17 of them the log confirms Karaf 4.5.1. `judo-meta-query` and `mapper` pass, but keep no Karaf log. `judo-rdbms-schema` has no test in Karaf. `osgi-email`, `judo-tatami` and `judo-meta-jsl` need more, see their module tasks.

**D10 CXF features belong to `karaf-features`.** All other feature files for third-party libraries are there. The repository is `mvn:hu.blackbelt.karaf.features/apache-cxf-features/${karaf-features-version}/xml/features`; it replaces `mvn:org.apache.cxf.karaf/apache-cxf/...` and needs `jackson-features` next to it. The feature names stay the same, but only the ones JUDO uses exist.

**D11 Branch versions.** The local build uses the snapshots of the other modules, but CI uses the versions in `pom.xml`. After each group of ranks, the `<name>-version` properties of the next modules are set to the versions published from this branch (`..._feature_JNG_6548_Karaf45Jakarta`). Otherwise their CI runs with the old `develop` versions and fails. The release after the merge replaces them.

**D8 Known start problem.** Starts of Northwind sometimes stall, also on Karaf 4.4 (JNG-6526). A stalled start is repeated and counted, not treated as a failure of this change.

## Risks / Trade-offs

- Spring stays on 5.3, which gets no free updates any more. Spring 6 needs Jakarta transactions, but Pax TransX is still `javax`.
- PostgreSQL, the reference projects, frontends and performance were not part of the trial.
- Missing `Import-Package` changes only show at runtime. Integration tests must start every feature, not only compile.
- 39 modules on one branch drift from `develop`. The branch should be short-lived.

## Batch run

JDK 21. Expect stops: this change is not mechanical everywhere.

