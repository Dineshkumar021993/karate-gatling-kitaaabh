package API



import io.gatling.core.Predef._
import io.gatling.http.Predef._

class GetVoucherInfoByOrgIdVoucherTypeVoucherId extends Simulation {
  // Global configuration
  val concurrentUsers = 1000
  val httpProtocol = http.baseUrl("https://devapi.finsights.biz")
  val scn = scenario("GetVoucherInfoByOrgIdVoucherTypeVoucherIdSimulation")
    .exec(
      http("GetVoucherInfo")
        .get("/finsightsorgandmastersmanagementapi/v1/vouchers/Payment/12048565")
        .header("X-Organization-ID", "1560004")
        .header("VoucherType", "Payment")
        .header("VoucherID", "12048565")
        .check(status.is(200))
    )
    .pause(10)
  
  setUp(
    scn.inject(
      constantConcurrentUsers(concurrentUsers) during (50)
    )
  ).protocols(httpProtocol)
   .throttle(
      reachRps(1000) in (30),
      holdFor(15),
      jumpToRps(500),
      holdFor(10)
   )
}

