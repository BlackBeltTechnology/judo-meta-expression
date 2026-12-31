## MODIFIED Requirements

### Requirement: OSGi integration SHALL be verifiable via PAX Exam

The `osgi-itest` module SHALL verify bundle activation, package export resolution, and service registration using PAX Exam on Apache Karaf 4.5.1.

#### Scenario: Bundle activation test
- **GIVEN** a Karaf 4.5.1 instance provisioned with the expression OSGi bundle
- **WHEN** `ExpressionBundleITest` runs
- **THEN** the bundle SHALL be in ACTIVE state and the expression model service SHALL be registered
