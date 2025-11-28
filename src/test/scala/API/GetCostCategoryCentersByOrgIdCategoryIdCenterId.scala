package API

import io.gatling.core.Predef._
import io.gatling.http.Predef._

class GetCostCategoryCentersByOrgIdCategoryIdCenterId extends Simulation {

  // Global configuration
  val baseUrl = "https://devapi.finsights.biz"
  val concurrentUsers = 50

  val httpProtocol = http.baseUrl(baseUrl)

  val scn = scenario("GetCostCategoryCentersByOrgIdCategoryIdCenterId")
    .exec(
      http("GetCostCategoryCenters")
        .get("/finsightsorgandmastersmanagementapi/v1/cost-categories/0/centers/1500001")
        .header("X-Organization-ID", "270010")
        .header("CategoryID", "0")
        .header("CenterID", "1500001")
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

