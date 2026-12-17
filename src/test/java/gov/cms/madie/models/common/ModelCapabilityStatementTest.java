package gov.cms.madie.models.common;

import jakarta.validation.Validation;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ModelCapabilityStatementTest {

  @Test
  void testQdmModelDoesNotRequireFhirFields() {
    try (var factory = Validation.buildDefaultValidatorFactory()) {
      ModelCapabilityStatement statement =
          ModelCapabilityStatement.builder()
              .model("QDM v5.6")
              .modelShortName("qdm")
              .family("QDM")
              .version("5.6")
              .validationMode("none")
              .build();

      assertTrue(factory.getValidator().validate(statement).isEmpty());
    }
  }

  @Test
  void testFhirModelFailsWhenFhirConfigurationIsIncomplete() {
    try (var factory = Validation.buildDefaultValidatorFactory()) {
      ModelCapabilityStatement statement =
          ModelCapabilityStatement.builder()
              .model("FHIR v4.0.1")
              .modelShortName("fhir4")
              .family("FHIR")
              .version("4.0.1")
              .baseFhirVersion("4.0.1")
              .primaryPatientProfile(
                  "http://hl7.org/fhir/us/qicore/StructureDefinition/qicore-patient")
              .validationMode("synchronous")
              .build();

      var violations = factory.getValidator().validate(statement);
      assertEquals(1, violations.size());
      assertEquals(
          "FHIR models require baseFhirVersion, primaryPatientProfile, and profileDocumentationBaseUrl",
          violations.iterator().next().getMessage());
    }
  }

  @Test
  void testFhirModelPassesWhenFhirConfigurationIsComplete() {
    try (var factory = Validation.buildDefaultValidatorFactory()) {
      ModelCapabilityStatement statement =
          ModelCapabilityStatement.builder()
              .model("FHIR v4.0.1")
              .modelShortName("fhir4")
              .family("FHIR")
              .version("4.0.1")
              .baseFhirVersion("4.0.1")
              .primaryPatientProfile(
                  "http://hl7.org/fhir/us/qicore/StructureDefinition/qicore-patient")
              .profileDocumentationBaseUrl("http://hl7.org/fhir/us/qicore")
              .validationMode("asynchronous")
              .build();

      assertTrue(factory.getValidator().validate(statement).isEmpty());
    }
  }
}
