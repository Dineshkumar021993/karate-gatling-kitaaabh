package API

import io.gatling.core.Predef._
import io.gatling.http.Predef._

class Reports extends Simulation {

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

  // reports/cost-centers/cost-category-wise
  val getreportscostcentrescostcategorywise = scenario("GetReportsCostCentersCostCategoryWise")
    .exec(
      http("GetReportScostCentresCostCategory")
        .get("/finsightsorgandmastersmanagementapi/v1/reports/cost-centers/cost-category-wise")
        .header("X-Organization-ID", "7252")
        .queryParam("from", "2024-04-01")
        .queryParam("to", "2025-03-30")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)
  
   // reports/cost-centers/group-wise/groupid
  val getreportscostcentresgroupwisegroupid = scenario("GetReportsCostCentersGroupWiseGroupID")
    .exec(
      http("GetReportsCostCentersGroupWiseGroupID")
        .get("/finsightsorgandmastersmanagementapi/v1/reports/cost-centers/group-wise/429973?from=2024-04-01&to=2025-03-30")
        .header("X-Organization-ID", "3525")
        .queryParam("from", "2024-04-01")
        .queryParam("to", "2025-03-30")
        .queryParam("groupID", "429973")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

  // /reports/cost-centres/ledger-wise/{ledgerid}    
   val getreportscostcentresledgerwisebyledgerid = scenario("GetReportsCostCentersLedgerByLedgerId")
    .exec(
      http("GetReportsCostCentersLedgerByLedgerId")
        .get("/finsightsorgandmastersmanagementapi/v1/reports/cost-centers/ledger-wise/3907867?from=2023-01-01&to=2024-10-01")
        .header("X-Organization-ID", "7393")
        .queryParam("from", "2023-01-01")
        .queryParam("to", "2024-10-01")
        .queryParam("ledgerID", "3907867")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

   
    // /reports/cost-centres/ledger-wise/{ledgerid}/vouchers   
   val getreportscostcentresledgerwisebyledgeridvouchers = scenario("GetReportsCostCentersLedgerByLedgerIdVouchers") 
    .exec(
      http("GetReportsCostCentersLedgerByLedgerIdVouchers")
        .get("/finsightsorgandmastersmanagementapi/v1/reports/cost-centers/ledger-wise/3907867/vouchers?costCenterIDs=369518")
        .header("X-Organization-ID", "7404")
        .queryParam("costCenterIDs", "369518")
        .queryParam("ledgerID", "3907867")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)
    
     
    // /reports/cost-centres/primarygroups
   val getreportscostcentresprimarygroups = scenario("GetReportsCostCentersPrimaryGroups") 
    .exec(
      http("GetReportsCostCentersPrimaryGroups")
        .get("/finsightsorgandmastersmanagementapi/v1/reports/cost-centers/primary-groups")
        .header("X-Organization-ID", "7252")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

    // /reports/cost-centres/{costcenterid}/children
   val getreportscostcentrescostcenteridchidren = scenario("GetReportsCostCentesCostcentreIDChildren") 
    .exec(
      http("GetReportsCostCentesCostcentreIDChildren")
        .get("/finsightsorgandmastersmanagementapi/v1/reports/cost-centers/369518/children")
        .header("X-Organization-ID", "7404")
        .queryParam("costCenterIDs", "369518")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)   

// --------------------------------------------msme------------------------------------------------------------
  // /reports/msme-disallowance
 val getreportsmsmedisallowance = scenario("GetReportsMsmedisAllowance") 
    .exec(
      http("GetReportsMsmedisAllowance")
        .get("/finsightsorgandmastersmanagementapi/v1/reports/msme-disallowance?to=to")
        .header("X-Organization-ID", "7252")
        .queryParam("to", "to")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)   

   // /reports/msme-form1   
   val getreportsmsmeform1 = scenario("GetReportsMSMEForm1")
    .exec(
      http("GetReportsMSMEForm1")
        .get("/finsightsorgandmastersmanagementapi/v1/reports/msme-form1?from=2023-01-01&to=2024-10-01")
        .header("X-Organization-ID", "7393")
        .queryParam("from", "2023-01-01")
        .queryParam("to", "2024-10-01")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

    // /reports/msme-summary   
   val getreportsmsmesummary = scenario("GetReportsMSMESummary")
    .exec(
      http("GetReportsMSMESummary")
        .get("/finsightsorgandmastersmanagementapi/v1/reports/msme-summary?to=2022-10-01")
        .header("X-Organization-ID", "7393")
        .queryParam("to", "2024-10-01")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

 setUp(
    // getreportscostcentrescostcategorywise.inject(injectionProfile),
    // getreportscostcentresgroupwisegroupid.inject(injectionProfile),
    // getreportscostcentresledgerwisebyledgerid.inject(injectionProfile),
    // getreportscostcentresledgerwisebyledgeridvouchers.inject(injectionProfile),
    // getreportscostcentresprimarygroups.inject(injectionProfile),
    // getreportscostcentrescostcenteridchidren.inject(injectionProfile),
    // --------------------msme-disallowance------------------------------
    getreportsmsmedisallowance.inject(injectionProfile),
    getreportsmsmeform1.inject(injectionProfile),
    getreportsmsmesummary.inject(injectionProfile)
    

  ).protocols(httpProtocol)

}