package API

import io.gatling.core.Predef._
import io.gatling.http.Predef._

class GetVouchersLedgerMailingDetailsbyId extends Simulation {

  // Global configuration
  val baseUrl = "https://devapi.finsights.biz"
  val concurrentUsers = 50

  val httpProtocol = http.baseUrl(baseUrl)

  val scn = scenario("GetVouchersLedgerMailingDetailsbyId")
    .exec(
      http("GetVouchersLedgerMailingDetailsbyId")
        .get("/finsightsorgandmastersmanagementapi/v1/vouchers/ledgerMailingDetails/30933")
        .header("X-Organization-ID", "30502")
        .header("id", "30933")
        .check(status.is(200))
    )
    
  setUp(
    scn.inject(
      constantConcurrentUsers(concurrentUsers) during (70)
    )
  ).protocols(httpProtocol).throttle(
    reachRps(50) in (10),
    holdFor(15),
    jumpToRps(20),
    holdFor(10)
  )
}
