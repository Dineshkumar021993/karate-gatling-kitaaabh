package API

import io.gatling.core.Predef._
import io.gatling.http.Predef._

class GetBalanceSheetReportsByOrgIdwithparalleltesting extends Simulation {

  // Global configuration
  val concurrentUsers = 100
  val baseUrl = "https://devapi.finsights.biz"

  val httpProtocol = http.baseUrl(baseUrl)

  val scn = scenario("Get Balance Sheet Reports By OrgId")
    .exec(
      http("Get Balance Sheet Reports By OrgId")
        .get("/kitaabreportsapi/v1/reports/balanceSheet")
        .queryParam("toDate", "2022-03-31")
        .header("X-Organization-ID", "23")
        .check(status.is(200))
    )
    .pause(10)

  val scn2 = scenario("Get Balance Sheet Reports By OrgId(id=30021)")
    .exec(
      http("Get Balance Sheet Reports By OrgId(id=30021)")
        .get("/kitaabreportsapi/v1/reports/balanceSheet")
        .queryParam("toDate", "2022-03-31")
        .header("X-Organization-ID", "30021")
        .check(status.is(200))
    )
    .pause(10)

  val scn3 = scenario("Get Balance Sheet Reports By OrgId(id=30011)")
    .exec(
      http("Get Balance Sheet Reports By OrgId(id=30011)")
        .get("/kitaabreportsapi/v1/reports/balanceSheet")
        .queryParam("toDate", "2022-03-31")
        .header("X-Organization-ID", "30011")
        .check(status.is(200))
    )
    .pause(10)

  setUp(
    scn.inject(
      constantConcurrentUsers(concurrentUsers) during (1800)
    ),
    scn2.inject(
      constantConcurrentUsers(concurrentUsers) during (1800)
    ),
    scn3.inject(
      constantConcurrentUsers(concurrentUsers) during (1800)
    )
  ).protocols(httpProtocol)
  .throttle(
      reachRps(50) in (10),
      holdFor(15),
      jumpToRps(20),
      holdFor(10)
   )
}