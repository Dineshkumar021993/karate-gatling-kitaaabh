package API

import io.gatling.core.Predef._
import io.gatling.http.Predef._

class RunBalanceSheetWith200Users extends Simulation {

  // Global configuration
  val baseUrl = "https://devapi.finsights.biz"
  val concurrentUsers = 200

  val httpProtocol = http.baseUrl(baseUrl)

  val balanceSheetwith200usersorg4513 = scenario("GetBalancesheetWith200UsersOrg-4513")
    .exec(
      http("GetBalancesheetWith200UsersOrg-4513")
        .get("/kitaabreportsapi/v1/reports/balanceSheet")
        .queryParam("fromDate", "2024-04-01")
        .queryParam("toDate", "2024-12-03")
        .header("X-Organization-ID", "4513")  // Set the correct organization ID
        .queryParam("showCNCSeperately", "true")
        .queryParam("exchangeRate", "1")
        .queryParam("reportingUnit", "At%20Actuals")
        .check(status.is(200))
    )
    .pause(5)

  val balanceSheetwith200usersorg5984 = scenario("GetBalancesheetWith200UsersOrg-5984")
    .exec(
      http("GetBalancesheetWith200UsersOrg-5984")
        .get("/kitaabreportsapi/v1/reports/balanceSheet")
        .queryParam("fromDate", "2023-04-01")
        .queryParam("toDate", "2023-03-01")
        .header("X-Organization-ID", "4513")  // Set the correct organization ID
        .queryParam("showCNCSeperately", "true")
        .queryParam("exchangeRate", "1")
        .queryParam("reportingUnit", "At%20Actuals")
        .check(status.is(200))
    )
    .pause(5)

  setUp(
    balanceSheetwith200usersorg4513.inject(
      constantConcurrentUsers(concurrentUsers) during (300)
    ),
    balanceSheetwith200usersorg5984.inject(
      constantConcurrentUsers(concurrentUsers) during (300)
    )
  ).protocols(httpProtocol)
}
