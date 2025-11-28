package API

import io.gatling.core.Predef._
import io.gatling.http.Predef._
import scala.concurrent.duration._
import scala.language.postfixOps

class GetVouchersSelectionListByOrgIdVoucherTypeSelectionType extends Simulation {

  // Global configuration
  val baseUrl = "https://devapi.finsights.biz"
  val concurrentUsers = 50

  val httpProtocol = http.baseUrl(baseUrl)

  val scn = scenario("GetVouchersSelectionListByOrgIdVoucherTypeSelectionType")
    .exec(
      http("GetVouchersSelectionList")
        .get("/finsightsorgandmastersmanagementapi/v1/vouchers/ledgerSelectionList/Journal/Ledger")
        .header("X-Organization-ID", "30502")
        .header("VoucherType", "Journal")
        .header("SelectioType", "Ledger")
        .check(status.is(200))
    )

  setUp(
    scn.inject(
      constantConcurrentUsers(concurrentUsers) during (20 seconds)
    )
  ).protocols(httpProtocol)
   .throttle(
      reachRps(50) in (10 seconds),
      holdFor(15 seconds),
      jumpToRps(20),
      holdFor(10 seconds)
   )
}

