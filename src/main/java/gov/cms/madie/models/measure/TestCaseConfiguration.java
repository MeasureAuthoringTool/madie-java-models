package gov.cms.madie.models.measure;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import org.springframework.data.annotation.Id;

import java.io.Serializable;
import java.util.List;

@Data
@SuperBuilder(toBuilder = true)
@NoArgsConstructor
public class TestCaseConfiguration implements Serializable {
  @Id private String id;
  private boolean sdeIncluded;
  private boolean ravIncluded;
  private ManifestExpansion manifestExpansion;
  private boolean executeInvalidTestCases;
  private List<DraftValueSetOverride> draftValueSetOverrides;
}
