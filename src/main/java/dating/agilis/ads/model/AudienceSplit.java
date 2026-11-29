package dating.agilis.ads.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/** Views (or clicks) by age group and gender, with small groups hidden. */
public class AudienceSplit extends ApiObject {

  @JsonProperty("total")
  private Long total;

  @JsonProperty("has_hidden_groups")
  private Boolean hasHiddenGroups;

  @JsonProperty("by_gender")
  private List<AudienceGenderTotal> byGender;

  @JsonProperty("groups")
  private List<AudienceGroup> groups;

  /** Creates an empty object; the client fills it from JSON. */
  public AudienceSplit() {}

  /**
   * The {@code total} field: the total over the groups shown. It is usually lower than the Offer's
   * metrics, because members whose age or gender isn't known, and hidden groups, are in no group.
   *
   * @return the value, or {@code null} when absent
   */
  public Long getTotal() {
    return total;
  }

  /**
   * The {@code has_hidden_groups} field: {@code true} when at least one group is hidden.
   *
   * @return the value, or {@code null} when absent
   */
  public Boolean getHasHiddenGroups() {
    return hasHiddenGroups;
  }

  /**
   * The {@code by_gender} field: each gender's total over the groups shown. Hidden groups are left
   * out.
   *
   * @return the value, or {@code null} when absent
   */
  public List<AudienceGenderTotal> getByGender() {
    return byGender;
  }

  /**
   * The {@code groups} field: every age group and gender, always in the same order.
   *
   * @return the value, or {@code null} when absent
   */
  public List<AudienceGroup> getGroups() {
    return groups;
  }
}
