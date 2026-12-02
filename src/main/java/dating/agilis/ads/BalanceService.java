package dating.agilis.ads;

import dating.agilis.ads.model.TestFundsResult;

/** Your balance: {@code client.balance()}. */
public final class BalanceService {

  private final AgilisClient client;

  BalanceService(AgilisClient client) {
    this.client = client;
  }

  /**
   * Adds free test funds to your Test balance ({@code POST /balance/test-funds}). Test keys only:
   * nothing is charged and a Live balance never changes. A Live key raises {@link
   * dating.agilis.ads.exception.PermissionException} (HTTP 403, {@code E1}).
   *
   * @return the amount added and your new Test balance
   */
  public TestFundsResult addTestFunds() {
    return client
        .requester()
        .execute(ApiRequest.of("POST", "/balance/test-funds"), TestFundsResult.class);
  }
}
