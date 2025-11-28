package API

import io.gatling.core.Predef._
import io.gatling.http.Predef._

class GetCostCentresCheckUniqueByCostCenterAlias extends Simulation {

  // Global configuration
  val baseUrl = "https://devapi.finsights.biz"
  val concurrentUsers = 50

  val httpProtocol = http.baseUrl(baseUrl)

  val scn = scenario("GetCostCentresCheckUniqueByCostCenterAlias")
    .exec(
      http("GetCostCentresCheckUniqueByCostCenterAlias")
        .get("/finsightsorgandmastersmanagementapi/v1/cost-centers/check-unique/alias/Admin")
        .header("X-Organization-ID", "1")
        .header("CostCenterAlias", "Admin")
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
