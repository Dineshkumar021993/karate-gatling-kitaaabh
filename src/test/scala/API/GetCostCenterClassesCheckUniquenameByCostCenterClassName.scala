package API

import io.gatling.core.Predef._
import io.gatling.http.Predef._

class GetCostCenterClassesCheckUniquenameByCostCenterClassName extends Simulation {

  val httpProtocol = http.baseUrl("https://devapi.finsights.biz")

  val scn = scenario("GetCostCenterClassesCheckUniquenameByCostCenterClassName")
    .exec(
      http("GetCostCenterClassesCheckUniquenameByCostCenterClassName")
        .get("/finsightsorgandmastersmanagementapi/v1/cost-center-classes/check-unique/name/Home%20Appliances-721")
        .header("X-Organization-ID", "1")
        .header("CostCenterClassName", "Home Appliances-721")
        .check(status.is(200))
    )
    .pause(10) // Adjust the pause duration as needed

  setUp(
    scn.inject(atOnceUsers(1)) // Adjust the number of users as needed
  ).protocols(httpProtocol)
}
