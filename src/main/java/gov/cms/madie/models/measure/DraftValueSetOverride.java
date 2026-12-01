package gov.cms.madie.models.measure;

import java.io.Serializable;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Data
@SuperBuilder(toBuilder = true)
@NoArgsConstructor
public class DraftValueSetOverride implements Serializable {
  private String oid;
  private String url;
  private String name;
}
