package API

import io.gatling.core.Predef._
import io.gatling.http.Predef._

class RunBalanceSheetWith2000RampUsersForDifferentIds extends Simulation {

  // Global configuration
  val baseUrl = "https://api.kitaabh.com"
  val RampUsersForOrg = 5000

  val httpProtocol = http.baseUrl(baseUrl)

  val RampUsersWith2000ForOrgId88 = scenario("GetBalanceSheetRampUsersWith2000ForOrgId88")
    .exec(
      http("GetBalanceSheetRampUsersWith2000ForOrgId88")
        .get("/kitaabreportsapi/v1/reports/balanceSheet")
        .queryParam("fromDate", "2021-04-01")
        .queryParam("toDate", "2022-01-03")
        .header("X-Organization-ID", "88")  // Set the correct organization ID
        .queryParam("showCNCSeperately", "true")
        .queryParam("exchangeRate", "1")
        .queryParam("reportingUnit", "At%20Actuals")
        .check(status.is(200))
    )
    .pause(5)
  val RampUsersWith2000ForOrgId91 = scenario("GetBalanceSheetRampUsersWith2000ForOrgId91")
    .exec(
      http("GetBalanceSheetRampUsersWith2000ForOrgId91")
        .get("/kitaabreportsapi/v1/reports/balanceSheet")
        .queryParam("fromDate", "2021-04-01")
        .queryParam("toDate", "2023-03-31")
        .header("X-Organization-ID", "91")  // Set the correct organization ID
        .queryParam("showCNCSeperately", "true")
        .queryParam("exchangeRate", "1")
        .queryParam("reportingUnit", "At%20Actuals")
        .check(status.is(200))
    )
    .pause(5)
  val RampUsersWith2000ForOrgId92 = scenario("GetBalanceSheetRampUsersWith2000ForOrgId92")
    .exec(
      http("GetBalanceSheetRampUsersWith2000ForOrgId92")
        .get("/kitaabreportsapi/v1/reports/balanceSheet")
        .queryParam("fromDate", "2017-04-01")
        .queryParam("toDate", "2023-07-24")
        .header("X-Organization-ID", "92")  // Set the correct organization ID
        .queryParam("showCNCSeperately", "true")
        .queryParam("exchangeRate", "1")
        .queryParam("reportingUnit", "At%20Actuals")
        .check(status.is(200))
    )
    .pause(5)
  val RampUsersWith2000ForOrgId94 = scenario("GetBalanceSheetRampUsersWith2000ForOrgId94")
    .exec(
      http("GetBalanceSheetRampUsersWith2000ForOrgId94")
        .get("/kitaabreportsapi/v1/reports/balanceSheet")
        .queryParam("fromDate", "2022-04-01")
        .queryParam("toDate", "2023-04-07")
        .header("X-Organization-ID", "94")  // Set the correct organization ID
        .queryParam("showCNCSeperately", "true")
        .queryParam("exchangeRate", "1")
        .queryParam("reportingUnit", "At%20Actuals")
        .check(status.is(200))
    )
    .pause(5)
  setUp(
    RampUsersWith2000ForOrgId88.inject(
      rampUsers(RampUsersForOrg) during (120)
    ),
    RampUsersWith2000ForOrgId91.inject(
      rampUsers(RampUsersForOrg) during (120)
    ),
    RampUsersWith2000ForOrgId92.inject(
      rampUsers(RampUsersForOrg) during (120)
    ),
    RampUsersWith2000ForOrgId94.inject(
      rampUsers(RampUsersForOrg) during (120)
    )
  ).protocols(httpProtocol)
}
