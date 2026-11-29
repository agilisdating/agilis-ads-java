package dating.agilis.ads.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * An Offer's views and clicks by age group and gender: the {@code demographics} field. To protect
 * members, a group with fewer than {@code min_group_size} views (or clicks) is hidden.
 */
public class OfferDemographics extends ApiObject {

  @JsonProperty("min_group_size")
  private Integer minGroupSize;

  @JsonProperty("views")
  private AudienceSplit views;

  @JsonProperty("clicks")
  private AudienceSplit clicks;

  /** Creates an empty object; the client fills it from JSON. */
  public OfferDemographics() {}

  /**
   * The {@code min_group_size} field: the smallest group that is shown. A smaller group, other than
   * 0, is hidden.
   *
   * @return the value, or {@code null} when absent
   */
  public Integer getMinGroupSize() {
    return minGroupSize;
  }

  /**
   * The {@code views} field: the split of views.
   *
   * @return the value, or {@code null} when absent
   */
  public AudienceSplit getViews() {
    return views;
  }

  /**
   * The {@code clicks} field: the split of clicks.
   *
   * @return the value, or {@code null} when absent
   */
  public AudienceSplit getClicks() {
    return clicks;
  }
}
