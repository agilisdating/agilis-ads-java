package dating.agilis.ads.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/** The response of {@code GET /offers/{offer_id}/analytics}. */
public class OfferAnalytics extends ApiResponse {

  @JsonProperty("offer_id")
  private Long offerId;

  @JsonProperty("interval")
  private String interval;

  @JsonProperty("start_datetime")
  private String startDatetime;

  @JsonProperty("end_datetime")
  private String endDatetime;

  @JsonProperty("status")
  private String status;

  @JsonProperty("metrics")
  private OfferMetrics metrics;

  @JsonProperty("time_zone")
  private String timeZone;

  @JsonProperty("by_day")
  private List<OfferAnalyticsDay> byDay;

  @JsonProperty("demographics")
  private OfferDemographics demographics;

  /** Creates an empty object; the client fills it from JSON. */
  public OfferAnalytics() {}

  /**
   * The {@code offer_id} field: the Offer id.
   *
   * @return the value, or {@code null} when absent
   */
  public Long getOfferId() {
    return offerId;
  }

  /**
   * The {@code interval} field: the interval.
   *
   * @return the value, or {@code null} when absent
   */
  public String getInterval() {
    return interval;
  }

  /**
   * The {@code start_datetime} field: the start of the interval.
   *
   * @return the value, or {@code null} when absent
   */
  public String getStartDatetime() {
    return startDatetime;
  }

  /**
   * The {@code end_datetime} field: the end of the interval.
   *
   * @return the value, or {@code null} when absent
   */
  public String getEndDatetime() {
    return endDatetime;
  }

  /**
   * The {@code status} field: the Offer's status.
   *
   * @return the value, or {@code null} when absent
   */
  public String getStatus() {
    return status;
  }

  /**
   * The {@code metrics} field: the metrics.
   *
   * @return the value, or {@code null} when absent
   */
  public OfferMetrics getMetrics() {
    return metrics;
  }

  /**
   * The {@code time_zone} field: the time zone the days in {@code by_day} are in, for example
   * {@code Europe/London}.
   *
   * @return the value, or {@code null} when absent
   */
  public String getTimeZone() {
    return timeZone;
  }

  /**
   * The {@code by_day} field: one entry per calendar day the period touches, oldest first. The
   * entries add up to {@link #getMetrics()}.
   *
   * @return the value, or {@code null} when absent
   */
  public List<OfferAnalyticsDay> getByDay() {
    return byDay;
  }

  /**
   * The {@code demographics} field: views and clicks by age group and gender, with small groups
   * hidden to protect members.
   *
   * @return the value, or {@code null} when absent
   */
  public OfferDemographics getDemographics() {
    return demographics;
  }
}
