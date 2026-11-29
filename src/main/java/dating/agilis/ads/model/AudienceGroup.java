package dating.agilis.ads.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/** One age group and gender: an entry of {@code groups}. */
public class AudienceGroup extends ApiObject {

  @JsonProperty("age_group")
  private String ageGroup;

  @JsonProperty("gender")
  private String gender;

  @JsonProperty("count")
  private Long count;

  @JsonProperty("hidden")
  private Boolean hidden;

  /** Creates an empty object; the client fills it from JSON. */
  public AudienceGroup() {}

  /**
   * The {@code age_group} field: {@code 18-24}, {@code 25-34}, {@code 35-44}, {@code 45-54}, {@code
   * 55-64} or {@code 65+}.
   *
   * @return the value, or {@code null} when absent
   */
  public String getAgeGroup() {
    return ageGroup;
  }

  /**
   * The {@code gender} field: {@code Female}, {@code Male} or {@code Non-binary}.
   *
   * @return the value, or {@code null} when absent
   */
  public String getGender() {
    return gender;
  }

  /**
   * The {@code count} field: views (or clicks) from members in this group.
   *
   * @return the value, or {@code null} when the group is hidden: the number is never sent
   */
  public Long getCount() {
    return count;
  }

  /**
   * The {@code hidden} field: {@code true} when the group is too small to show.
   *
   * @return the value, or {@code null} when absent
   */
  public Boolean getHidden() {
    return hidden;
  }
}
