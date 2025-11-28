package API

import io.gatling.core.Predef._
import io.gatling.http.Predef._

class GetSalesVouchersSimulation extends Simulation {

  // Global configuration
  val concurrentUsers = 50

  val httpProtocol = http.baseUrl("https://devapi.finsights.biz")

  val scn = scenario("Throttle and Concurrent Test")
    .exec(
      http("GetSalesVouchers")
        .get("/finsightsorgandmastersmanagementapi/v1/vouchers/GetVouchersList/2021-04-01/2022-03-31/Sales")
        .queryParam("fromDate", "2021-04-01")
        .queryParam("toDate", "2022-03-31")
        .queryParam("natureType", "Sales")
        .check(status.is(200))
    )
    .pause(10)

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
