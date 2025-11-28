package API

import io.gatling.core.Predef._
import io.gatling.http.Predef._

class CostCategoriesCheckUniqueAlias extends Simulation {

  // Global configuration
  val baseUrl = "https://devapi.finsights.biz"
  val concurrentUsers = 50

  val httpProtocol = http.baseUrl(baseUrl)

  val scn = scenario("CostCategoriesCheckUniqueAlias")
    .exec(
      http("CostCategoriesCheckUniqueAlias")
        .get("/finsightsorgandmastersmanagementapi/v1/cost-categories/check-unique/alias/Primary%20Cost%20Category")
        .header("X-Organization-ID", "1")
        .header("CostCategoryAlias", "E6")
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
  