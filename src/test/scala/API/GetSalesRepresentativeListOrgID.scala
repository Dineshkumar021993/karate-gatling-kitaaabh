package API

import io.gatling.core.Predef._
import io.gatling.http.Predef._

class GetSalesRepresentativeListOrgID extends Simulation {
  // Global configuration
  val concurrentUsers = 50
  val httpProtocol = http.baseUrl("https://devapi.finsights.biz")
  val scn = scenario("GetSalesRepresentativeListSimulation")
    .exec(
      http("GetSalesRepresentatives")
        .get("/finsightsorgandmastersmanagementapi/v1/vouchers/getSalesRepresentativesList")
        .header("X-Organization-ID", "270010")
        .check(status.is(200))
    )
    .pause(10)
  
  setUp(
    scn.inject(
      constantConcurrentUsers(concurrentUsers) during (70)
    )
  ).protocols(httpProtocol)
   .throttle(
      reachRps(50) in (10),
      holdFor(15),
      jumpToRps(20),
      holdFor(10)
   )
}
