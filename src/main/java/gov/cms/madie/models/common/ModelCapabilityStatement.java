package gov.cms.madie.models.common;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.SuperBuilder;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "modelCapabilityStatement")
public class ModelCapabilityStatement {
  @Id @JsonIgnore private String id;

  @Indexed(unique = true)
  @NotBlank
  private String model;

  @NotBlank private String modelShortName;

  @NotBlank
  @Pattern(regexp = "FHIR|QDM", message = "must be either FHIR or QDM")
  private String family;

  @NotBlank private String version;

  private String baseFhirVersion;

  private String primaryPatientProfile;

  private String profileDocumentationBaseUrl;

  private boolean supportsBuilder;

  private boolean supportsDraftCreation;

  @NotBlank
  @Pattern(
      regexp = "none|synchronous|asynchronous",
      message = "must be none, synchronous, or asynchronous")
  private String validationMode;

  private String npmPackageId;

  private String modelInfoPackageId;

  private boolean active = true;

  @JsonIgnore
  @AssertTrue(
      message =
          "FHIR models require baseFhirVersion, primaryPatientProfile, and "
              + "profileDocumentationBaseUrl")
  public boolean isFhirConfigurationComplete() {
    return !"FHIR".equals(family)
        || (isNotBlank(baseFhirVersion)
            && isNotBlank(primaryPatientProfile)
            && isNotBlank(profileDocumentationBaseUrl));
  }

  private boolean isNotBlank(String value) {
    return value != null && !value.isBlank();
  }
}
