package dating.agilis.ads.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/** One gender's total over the groups shown: an entry of {@code by_gender}. */
public class AudienceGenderTotal extends ApiObject {

  @JsonProperty("gender")
  private String gender;

  @JsonProperty("count")
  private Long count;

  /** Creates an empty object; the client fills it from JSON. */
  public AudienceGenderTotal() {}

  /**
   * The {@code gender} field: {@code Female}, {@code Male} or {@code Non-binary}.
   *
   * @return the value, or {@code null} when absent
   */
  public String getGender() {
    return gender;
  }

  /**
   * The {@code count} field: the total over the groups shown for this gender.
   *
   * @return the value, or {@code null} when absent
   */
  public Long getCount() {
    return count;
  }
}
