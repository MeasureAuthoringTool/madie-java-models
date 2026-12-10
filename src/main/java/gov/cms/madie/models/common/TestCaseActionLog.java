package gov.cms.madie.models.common;

import lombok.*;
import lombok.SuperBuilder;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Data
@SuperBuilder
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Document("testCaseActionLog")
public class TestCaseActionLog extends ActionLog {

  private String measureId;

  public TestCaseActionLog(String id, String targetId, List<Action> actions, String measureId) {
    super(id, targetId, actions);
    this.measureId = measureId;
  }
}
