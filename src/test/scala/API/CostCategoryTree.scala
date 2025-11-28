package API

import io.gatling.core.Predef._
import io.gatling.http.Predef._

class CostCategoryTree extends Simulation {

  // Global configuration
  val baseUrl = "https://devapi.finsights.biz"
  val concurrentUsers = 50

  val httpProtocol = http.baseUrl(baseUrl)

  val scn = scenario("CostCategoryTree")
    .exec(
      http("GetCostCategoryTree")
        .get("/finsightsorgandmastersmanagementapi/v1/cost-categories/tree")
        .header("X-Organization-ID", "270010")
        .check(status.is(200))
    )

  setUp(
    scn.inject(
      constantConcurrentUsers(concurrentUsers) during (20)
    )
  ).protocols(httpProtocol).throttle(
    reachRps(50) in (10),
    holdFor(15),
    jumpToRps(20),
    holdFor(10)
  )
}
