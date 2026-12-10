package gov.cms.madie.models.common;

import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.List;

@Data
@SuperBuilder
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class TestCaseActionLog extends ActionLog {

  private String measureId;

  public TestCaseActionLog(String id, String targetId, List<Action> actions, String measureId) {
    super(id, targetId, actions);
    this.measureId = measureId;
  }
}
