package API

import io.gatling.core.Predef._
import io.gatling.http.Predef._

class GetCostCentersTreeByCategoryId extends Simulation {

  // Global configuration
  val baseUrl = "https://devapi.finsights.biz"
  val concurrentUsers = 50

  val httpProtocol = http.baseUrl(baseUrl)

  val scn = scenario("GetCostCentersTreeByCategoryId")
    .exec(
      http("GetCostCentersTree")
        .get("/finsightsorgandmastersmanagementapi/v1/cost-categories/0/cost-centers/tree")
        .header("X-Organization-ID", "270010")
        .header("CategoryID", "0")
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
