package API
import io.gatling.core.Predef._
import io.gatling.http.Predef._

class CostCategoriesCheckUniqueName extends Simulation {

  // Global configuration
  val baseUrl = "https://devapi.finsights.biz"
  val concurrentUsers = 50

  val httpProtocol = http.baseUrl(baseUrl)

  val scn = scenario("CostCategoriesCheckUniqueName")
    .exec(
      http("CostCategoriesCheckUniqueName")
        .get("/finsightsorgandmastersmanagementapi/v1/cost-categories/check-unique/name/Primary%20Cost%20Category")
        .header("X-Organization-ID", "270010")
        .header("CostCategoryName", "Primary Cost Category")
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
