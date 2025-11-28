package API

import io.gatling.core.Predef._
import io.gatling.http.Predef._

class GetBalanceSheetReportsByOrgId extends Simulation {

  // Global configuration
  val concurrentUsers = 100

  val httpProtocol = http.baseUrl("https://devapi.finsights.biz")

  val scn = scenario("Get Balance Sheet Reports By OrgId")
    .exec(
      http("GetBalanceSheetReports")
        .get("/kitaabreportsapi/v1/reports/balanceSheet")
        .queryParam("toDate", "2022-03-31")
        .header("X-Organization-ID", "23")
        .check(status.is(200))
    )
    .pause(3)

  setUp(
    scn.inject(
      constantConcurrentUsers(concurrentUsers) during (10)
    )
  ).protocols(httpProtocol)

}
