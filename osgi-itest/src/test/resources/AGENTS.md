# AGENTS.md — `osgi-itest/src/test/resources`

Karaf feature repository descriptors provisioning dependencies for OSGi integration testing.

| File | Purpose |
| --- | --- |
| `test-features.xml` | Apache Karaf feature repository definition declaring Maven repositories and provisioning dependencies (EMF, tinybundles, antlr) for the `test` feature. No CXF features: tests do not use them. See change: karaf45-jakarta-runtime |
