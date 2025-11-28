package API

import io.gatling.core.scenario._
import io.gatling.core.Predef._
import io.gatling.http.Predef._


class newparallelloadtestingfile extends Simulation{


  val baseUrl = "https://devapi.finsights.biz"
  val concurrentUsers = 50

  val httpProtocol = http.baseUrl(baseUrl)  

  val scnCheckUniqueName = scenario("CostCategoriesCheckUniqueName")
    .exec(
      http("CostCategoriesCheckUniqueName")
        .get("/finsightsorgandmastersmanagementapi/v1/cost-categories/check-unique/name/Primary%20Cost%20Category")
        .header("X-Organization-ID", "270010")
        .header("CostCategoryName", "Primary Cost Category")
        .check(status.is(200))
    )

  val scnCheckUniqueAlias = scenario("CostCategoriesCheckUniqueAlias")
    .exec(
      http("CostCategoriesCheckUniqueAlias")
        .get("/finsightsorgandmastersmanagementapi/v1/cost-categories/check-unique/alias/Primary%20Cost%20Category")
        .header("X-Organization-ID", "1")
        .header("CostCategoryAlias", "E6")
        .check(status.is(200))
    )

  setUp(
    scnCheckUniqueName.inject(
      constantConcurrentUsers(concurrentUsers) during (30)
    ),
    scnCheckUniqueAlias.inject(
      constantConcurrentUsers(concurrentUsers) during (30)
    )
  ).protocols(httpProtocol).throttle(
    reachRps(50) in (10),
    holdFor(15),
    jumpToRps(20),
    holdFor(10)
  )


  
}
