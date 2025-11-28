package API

import io.gatling.core.Predef._
import io.gatling.http.Predef._

class GetGroupClosingBalSummaryByGroupId extends Simulation {

  // Global configuration
  val baseUrl = "https://devapi.finsights.biz"
  val concurrentUsers = 100

  val httpProtocol = http.baseUrl(baseUrl)

  val scn = scenario("GetGroupClosingBalSummaryByGroupId")
    .exec(
      http("GetGroupClosingBalSummaryByGroupId")
        .get("/kitaabreportsapi/v1/reports/getGroupClosingBalSummaryByGroupId")
        .queryParam("fromDate", "2022-04-01")
        .queryParam("toDate", "2023-03-31")
        .queryParam("groupId", "1050999")
        .queryParam("natureOfGroup", "Assets")
        .header("X-Organization-ID", "870023")
        .check(status.is(200))
    )
    .pause(10)

  setUp(
    scn.inject(
      constantConcurrentUsers(concurrentUsers) during (120)
    )
  ).protocols(httpProtocol)
}

