package API

import io.gatling.core.Predef._
import io.gatling.http.Predef._

class Dashboards extends Simulation {

  // Global configuration
  val baseUrl = "https://devapi.finsights.biz"
  val concurrentUsers = 100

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

  // dashboards/ledger-config-masters
  val getdashboardsledgerconfigmasters = scenario("GetDashboardLedgerConfigMasters")
    .exec(
      http("GetDashboardLedgerConfigMasters")
        .get("/finsightsorgandmastersmanagementapi/v1/dashboards/ledger-config-masters")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

  // dashboards/ledger-configs  
  val getdashboardsledgerconfigs = scenario("GetDashboardLedgerConfigs")
    .exec(
      http("GetDashboardLedgerConfigs")
        .get("/finsightsorgandmastersmanagementapi/v1/dashboards/ledger-configs?userID=120013")
        .header("X-Organization-ID", "7336")
        .queryParam("userId", "120013")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)
   
 setUp(
    getdashboardsledgerconfigmasters.inject(injectionProfile),
    getdashboardsledgerconfigs.inject(injectionProfile)

  ).protocols(httpProtocol)

}