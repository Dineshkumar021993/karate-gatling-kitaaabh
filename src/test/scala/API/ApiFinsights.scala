package API

import io.gatling.core.Predef._
import io.gatling.http.Predef._


class   ApiFinsights extends Simulation {
  val httpProtocol = http.baseUrl("https://devapi.finsights.biz")

  // Scenario
  val GetLedgerReports = scenario(" all ledgers with closing balances by organization id")
    .exec(
      http("getLedgerReports")
        .get("/kitaabreportsapi/v1/reports/getAllLedgersWithClosingBalances")
        .header("X-Organization-ID", "270010")
        .queryParam("fromDate", "2021-04-01")
        .queryParam("toDate", "2023-07-01")
        .queryParam("natureType", "All")
        .check(status.is(200))

    )
    .pause(10)
  val GetLedgerReportsByOrganisationID = scenario("get all ledgers by organization id")
    .exec(
      http("getLedgers")
        .get("/finsightsorgandmastersmanagementapi/v1/ledgers") // Add "/" before the path
        .header("X-Organization-ID", "270010")
        .check(
          status.is(200)
        )
    )
    .pause(10)


  // Simulation setup
  setUp(
    GetLedgerReports.inject(atOnceUsers(100)).protocols(httpProtocol) ,
    GetLedgerReportsByOrganisationID.inject(atOnceUsers(50))
      .protocols(httpProtocol)
  )
}
