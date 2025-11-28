package API

import io.gatling.core.Predef._
import io.gatling.http.Predef._

class Currencies extends Simulation {

  // Global configuration
  val baseUrl = "https://devapi.finsights.biz"
  val concurrentUsers = 1

  val httpProtocol = http.baseUrl(baseUrl)

  // Global injection profile
  val injectionProfile = constantConcurrentUsers(concurrentUsers) during (10)

  // 🔹 Global function for logging test results
  def logTestResult(session: Session): Session = {
    val testName = session.scenario
    val statusCode = session("responseStatus").asOption[Int].getOrElse(0) // Use default 0 if missing
    val responseBody = session("responseBody").asOption[String].getOrElse("No Response Body") // Default message]

    if (statusCode == 200) {
      println(s"\u001B[33m$testName\u001B[0m - \u001B[32mThank you! - PASSED\u001B[0m")
      println(s"\u001B[36mResponse Body:\u001B[0m $responseBody")
    } else {
      println(s"\u001B[33m$testName\u001B[0m - \u001B[31mError: ${session("responseBody").as[String]} - FAILED\u001B[0m")
    }

    session
  }

  // currencies
  val getcurrencies = scenario("GetCurrencies")
    .exec(
      http("GetCurrencies")
        .get("/finsightsorgandmastersmanagementapi/v1/currencies")
        .header("X-Organization-ID", "7336")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

   // currencies/available-iso-currency-codes
  val getcurrenciesavailablecurrencycodes = scenario("GetCurrenciesAvailableCuurencyCodes")
    .exec(
      http("GetCurrenciesAvailableCuurencyCodes")
        .get("/finsightsorgandmastersmanagementapi/v1/currencies/available-iso-currency-codes")
        .header("X-Organization-ID", "7336")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

  // currencies/chart-of-accounts
  val getcurrencieschartofaccounts = scenario("GetCurrenciesChartOfAccounts")
    .exec(
      http("GetCurrenciesChartOfAccounts")
        .get("/finsightsorgandmastersmanagementapi/v1/currencies/chart-of-accounts")
        .header("X-Organization-ID", "7336")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

  // currencies/check-unique-iso
  val getcurrenciescheckuniqueiso = scenario("GetCurrenciesCheckUniqueISO")
    .exec(
      http("GetCurrenciesCheckUniqueISO")
        .get("/finsightsorgandmastersmanagementapi/v1/currencies/check-unique-iso/AUD?currencyID=82854")
        .header("X-Organization-ID", "7336")
        .queryParam("isoCurrencyCode", "AUD")
        .queryParam("currencyID", "82854")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)
   
  // currencies/check-unique-name/{name}
  val getcurrenciescheckuniquenamebyname = scenario("GetCurrenciesCheckUniqueNameByName")
    .exec(
      http("GetCurrenciesCheckUniqueNameByName")
        .get("/finsightsorgandmastersmanagementapi/v1/currencies/check-unique-name/Australian%20Dollar?currencyID=82854")
        .header("X-Organization-ID", "7336")
        .queryParam("name", "Australian Dollar")
        .queryParam("currencyID", "82854")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)
   
    // currencies/{currencyID}
  val getcurrenciescurrencyid = scenario("GetCurrenciesCurrencyID")
    .exec(
      http("GetCurrenciesCurrencyID")
        .get("/finsightsorgandmastersmanagementapi/v1/currencies/82854")
        .header("X-Organization-ID", "7336")
        .queryParam("currencyID", "82854")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

  setUp(
    getcurrencies.inject(injectionProfile),
    getcurrenciesavailablecurrencycodes.inject(injectionProfile),
    getcurrencieschartofaccounts.inject(injectionProfile),
    getcurrenciescheckuniqueiso.inject(injectionProfile),
    getcurrenciescheckuniquenamebyname.inject(injectionProfile),
    getcurrenciescurrencyid.inject(injectionProfile)
  ).protocols(httpProtocol)

}