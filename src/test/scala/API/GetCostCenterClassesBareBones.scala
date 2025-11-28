package API

import io.gatling.core.Predef._
import io.gatling.http.Predef._

class GetCostCenterClassesBareBones extends Simulation {

  // Global configuration
  val baseUrl = "https://devapi.finsights.biz"
  val concurrentUsers = 50

  val httpProtocol = http.baseUrl(baseUrl)

  val scn = scenario("GetCostCenterClassesBareBones")
    .exec(
      http("GetCostCenterClassesBareBones")
        .get("/finsightsorgandmastersmanagementapi/v1/cost-center-classes/bare-bones")
        .header("X-Organization-ID", "150028")
        .check(status.is(200))
    )

  setUp(
    scn.inject(
      constantConcurrentUsers(concurrentUsers) during (30)
    )
  ).protocols(httpProtocol).throttle(
    reachRps(50) in (10),
    holdFor(15),
    jumpToRps(20),
    holdFor(10)
  )
}
