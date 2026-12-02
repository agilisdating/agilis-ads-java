package dating.agilis.ads.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.math.BigDecimal;

/** The response of {@code POST /balance/test-funds}. */
public class TestFundsResult extends ApiResponse {

  @JsonProperty("amount_added")
  private BigDecimal amountAdded;

  @JsonProperty("currency")
  private String currency;

  @JsonProperty("balance")
  private BigDecimal balance;

  @JsonProperty("organisation_balance")
  private BigDecimal organisationBalance;

  /** Creates an empty object; the client fills it from JSON. */
  public TestFundsResult() {}

  /**
   * The {@code amount_added} field: the free test funds added, in the billing currency.
   *
   * @return the value, or {@code null} when absent
   */
  public BigDecimal getAmountAdded() {
    return amountAdded;
  }

  /**
   * The {@code currency} field: the organisation's billing currency.
   *
   * @return the value, or {@code null} when absent
   */
  public String getCurrency() {
    return currency;
  }

  /**
   * The {@code balance} field: your Test balance after the funds were added.
   *
   * @return the value, or {@code null} when absent
   */
  public BigDecimal getBalance() {
    return balance;
  }

  /**
   * The {@code organisation_balance} field: the organisation's Test balance after the funds were
   * added, the total of everyone's Test balances.
   *
   * @return the value, or {@code null} when absent
   */
  public BigDecimal getOrganisationBalance() {
    return organisationBalance;
  }
}
