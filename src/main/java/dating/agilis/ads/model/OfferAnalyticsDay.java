package dating.agilis.ads.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/** One day of an Offer's results: an entry of {@code by_day}. */
public class OfferAnalyticsDay extends ApiObject {

  @JsonProperty("date")
  private String date;

  @JsonProperty("views")
  private Long views;

  @JsonProperty("clicks")
  private Long clicks;

  /** Creates an empty object; the client fills it from JSON. */
  public OfferAnalyticsDay() {}

  /**
   * The {@code date} field: the day, {@code YYYY-MM-DD}, in the analytics' {@code time_zone}.
   *
   * @return the value, or {@code null} when absent
   */
  public String getDate() {
    return date;
  }

  /**
   * The {@code views} field: views on that day.
   *
   * @return the value, or {@code null} when absent
   */
  public Long getViews() {
    return views;
  }

  /**
   * The {@code clicks} field: clicks on that day.
   *
   * @return the value, or {@code null} when absent
   */
  public Long getClicks() {
    return clicks;
  }
}
