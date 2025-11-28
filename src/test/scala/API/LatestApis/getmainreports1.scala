package API

import io.gatling.core.Predef._
import io.gatling.http.Predef._
import org.slf4j.{LoggerFactory, MDC}

class MainReports1 extends Simulation {

  // Define Logger
  val logger = LoggerFactory.getLogger("TestLogger")

  // Global configuration
  val baseUrl = "https://devapi.finsights.biz/kitaabreportsapi/v1/reports/"
  val concurrentUsers = 1
  val httpProtocol = http.baseUrl(baseUrl)
  val injectionProfile = constantConcurrentUsers(concurrentUsers) during (10)

  // Function to log test results
  def logTestResult(session: Session, flag: Boolean = true): Session = {
    val testName = session.scenario
    val statusCode = session("responseStatus").asOption[Int].getOrElse(0)
    val responseBody = session("responseBody").asOption[String].getOrElse("No Response Body")

    println(s"\u001B[33m$testName\u001B[0m - Response Status: \u001B[36m$statusCode\u001B[0m")
    logger.info(s"$testName - Response Status: $statusCode")

    if (statusCode == 200) {
      println(s"\u001B[32mThank you! - PASSED\u001B[0m")
      logger.info("Thank you! - PASSED")

      if (flag) {
        println(s"\u001B[36mResponse Body:\u001B[0m $responseBody")
        logger.debug(s"Response Body: $responseBody")
      }
    } else {
      val errorResponse = session("responseBody").asOption[String].getOrElse("No Error Message")
      println(s"\u001B[31mFAILED - Status Code: $statusCode\u001B[0m")
      println(s"\u001B[31mError: $errorResponse - FAILED\u001B[0m")
      logger.error(s"FAILED - Status Code: $statusCode")
      logger.error(s"Error: $errorResponse - FAILED")
    }

    session
  }

  // reports/generate trial balance
  val getreportsgeneratetrialbalance = scenario("GetReportsGenerateTrialBalance")
    .exec(
      http("GetReportsGenerateTrialBalance")
        .get("generateTrialBalance")
        .header("X-Organization-ID", "3252")
        .queryParam("toDate", "2024-03-31")
        .check(status.saveAs("responseStatus"))
        .check(bodyString.saveAs("responseBody"))
    )
    .exec(session => logTestResult(session))
    .pause(5)

  // reports/getbooksbegginingfromandtodates
  val getreportsgetbooksbegginingfromandtodates = scenario("GetReportsGetBooksBeginningFromAndToDates")
    .exec(
      http("GetReportsGetBooksBeginningFromAndToDates")
        .get("getBooksBeginningFromAndToDates")
        .header("X-Organization-ID", "3252")
        .check(status.saveAs("responseStatus"))
        .check(bodyString.saveAs("responseBody"))
    )
    .exec(session => logTestResult(session))
    .pause(5)
  
  // reports/getfinancialformationyearsofbooksfromandtodates
  val getreportsgetfinancialformationyearsofbooksfromandtodates = scenario("GetReportsGetFinancialFormationYearsOfBooksFromAndToDates")
    .exec(
      http("GetReportsGetFinancialFormationYearsOfBooksFromAndToDates")
        .get("getFinancialFormationYearsOfBooksFromAndToDates")
        .header("X-Organization-ID", "3252")
        .check(status.saveAs("responseStatus"))
        .check(bodyString.saveAs("responseBody"))
    )
    .exec(session => logTestResult(session))
    .pause(5)
  
  
  
  // reports/possiblevouchertemplates
  val getreportpossiblevouchertemplates = scenario("GetReportsPossibleVoucherTemplates")
    .exec(
      http("GetReportsPossibleVoucherTemplates")
        .get("possibleVoucherTemplates")
        .header("X-Organization-ID", "3794")
        .check(status.saveAs("responseStatus"))
        .check(bodyString.saveAs("responseBody"))
    )
    .exec(session => logTestResult(session))
    .pause(5)
  
  // reports/profitandloss
  val getreportsprofitandloss = scenario("GetReportsProfitAndLoss")
    .exec(
      http("GetReportsProfitAndLoss")
        .get("prfoitAndLoss")
        .header("X-Organization-ID", "3252")
        .queryParam("fromDate","2023-04-01")
        .queryParam("toDate", "2024-03-31")
        .queryParam("showGrossProfit","true")
        .queryParam("exchangeRate","1")
        .queryParam("reportingUnit", "At%20Actuals")
        .queryParam("primaryGroupIds","1")
        .check(status.saveAs("responseStatus"))
        .check(bodyString.saveAs("responseBody"))
    )
    .exec(session => logTestResult(session))
    .pause(5)
  
  // reports/stockbalances
  val getreportsstockbalances = scenario("GetReportsStockBalances")
    .exec(
      http("GetReportsStockBalances")
        .get("stockBalances")
        .header("X-Organization-ID", "3794")
        .queryParam("fromDate","2021-04-01")
        .queryParam("toDate", "2024-12-31")
        .check(status.saveAs("responseStatus"))
        .check(bodyString.saveAs("responseBody"))
    )
    .exec(session => logTestResult(session))
    .pause(5)
  
  // reports/similarpurchasetranscations
  val getreportssimilarpurchasetranscations = scenario("GetReportsSimilarPurchaseTransations")
    .exec(
      http("GetReportsSimilarPurchaseTransations")
        .get("similiarPurchaseTransactions")
        .header("X-Organization-ID", "3794")
        .queryParam("voucherId","16246226")
        .check(status.saveAs("responseStatus"))
        .check(bodyString.saveAs("responseBody"))
    )
    .exec(session => logTestResult(session))
    .pause(5)
    
  // reports/stockitembalances
  val getreportsstockitembalances = scenario("GetReportsStockItemBalances")
    .exec(
      http("GetReportsStockItemBalances")
        .get("stockItemBalances")
        .header("X-Organization-ID", "3794")
        .queryParam("stockItemId","487209")
        .queryParam("valMethod","Avg. Cost")
        .queryParam("fromDate", "2021-04-01")
        .queryParam("toDate", "2024-12-31")
        .check(status.saveAs("responseStatus"))
        .check(bodyString.saveAs("responseBody"))
    )
    .exec(session => logTestResult(session))
    .pause(5)

  // reports/stockitems
  val getreportsstockitems = scenario("GetReportsStockItems")
    .exec(
      http("GetReportsStockItems")
        .get("stockItems")
        .header("X-Organization-ID", "3794")
        .check(status.saveAs("responseStatus"))
        .check(bodyString.saveAs("responseBody"))
    )
    .exec(session => logTestResult(session))
    .pause(5)

  // --------------------------Group Reports--------------------------------------

  // reports/getgroupiscurrentornoncurrentlist
  val getreportsgetgroupiscurrentornoncurrentlist = scenario("GetReportsGetGroupIsCurrentOrNonCurrentList")
    .exec(
      http("GetReportsGetGroupIsCurrentOrNonCurrentList")
        .get("GetGroupIsCurrentOrNonCurrentList")
        .header("X-Organization-ID", "3252")
        .check(status.saveAs("responseStatus"))
        .check(bodyString.saveAs("responseBody"))
    )
    .exec(session => logTestResult(session))
    .pause(5)
  
  // reports/groupclosingbalancebygroupid
  val getreportsgroupclosingbalancebygroupid = scenario("GetReportsGroupClosingBalanceByGroupId")
    .exec(
      http("GetReportsGroupClosingBalanceByGroupId")
        .get("GroupClosingBalanceByGroupId")
        .header("X-Organization-ID", "3794")
        .queryParam("groupId","279459")
        .queryParam("fromDate", "2023-04-01")
        .queryParam("toDate", "2024-03-31")
        .check(status.saveAs("responseStatus"))
        .check(bodyString.saveAs("responseBody"))
    )
    .exec(session => logTestResult(session))
    .pause(5)

  // reports/groupfinancetrackerinsights
  val getreportsgroupfinancetrackerinsights = scenario("GetReportsGroupFinanceTrackerInInsights")
    .exec(
      http("GetReportsGroupFinanceTrackerInInsights")
        .get("GroupFinanceTrackerInInsights")
        .header("X-Organization-ID", "3794")
        .queryParam("fromDate", "2023-04-01")
        .queryParam("toDate", "2024-03-31")
        .check(status.saveAs("responseStatus"))
        .check(bodyString.saveAs("responseBody"))
    )
    .exec(session => logTestResult(session))
    .pause(5)
  
  // reports/grouptranscationsbygroupid
  val getreportsgrouptranscationsbygroupid = scenario("GetReportsGroupTransactionsByGroupId")
    .exec(
      http("GetReportsGroupTransactionsByGroupId")
        .get("GroupTransactionsByGroupId")
        .header("X-Organization-ID", "3794")
        .queryParam("fromDate", "2021-04-01")
        .queryParam("toDate", "2024-12-31")
        .queryParam("groupId", "279459")
        .check(status.saveAs("responseStatus"))
        .check(bodyString.saveAs("responseBody"))
    )
    .exec(session => logTestResult(session))
    .pause(5)
  
  // reports/grouptreedatatobuildcashflowbygroupid
  val getreportsgrouptreedatatobuildcashflowbygroupid = scenario("GetReportsGroupTreeDataToBuildCashFlowByGroupId")
    .exec(
      http("GetReportsGroupTreeDataToBuildCashFlowByGroupId")
        .get("GroupTreeDataToBuildCashFlowByGroupId")
        .header("X-Organization-ID", "3794")
        .queryParam("fromDate", "2021-04-01")
        .queryParam("toDate", "2024-12-31")
        .queryParam("groupId", "279459")
        .check(status.saveAs("responseStatus"))
        .check(bodyString.saveAs("responseBody"))
    )
    .exec(session => logTestResult(session))
    .pause(5)
    
  // /reports/groups closing balance
  val getreportsgroupsclosingbalance = scenario("GetReportsGroupsClosingBalance")
    .exec(
      http("GetReportsGroupsClosingBalance")
        .get("GroupsClosingBalance")
        .header("X-Organization-ID", "3794")
        .queryParam("fromDate", "2021-04-01")
        .queryParam("toDate", "2024-12-31")
        .check(status.saveAs("responseStatus"))
        .check(bodyString.saveAs("responseBody"))
    )
    .exec(session => logTestResult(session))
    .pause(5)

  // /reports/trial balance
  val getreportstrialbalance = scenario("GetReportsTrialBalance")
    .exec(
      http("GetReportsTrialBalance")
        .get("TrailBalance")
        .header("X-Organization-ID", "3794")
        .queryParam("fromDate", "2021-04-01")
        .queryParam("toDate", "2024-12-31")
        .check(status.saveAs("responseStatus"))
        .check(bodyString.saveAs("responseBody"))
    )
    .exec(session => logTestResult(session))
    .pause(5)
  
  // /reports/getgroupclosingsummarybygroupid
  val getreportsgetgroupclosingsummarybygroupid = scenario("GetReportsGetGroupClosingBalSummaryByGroupId")
    .exec(
      http("GetReportsGetGroupClosingBalSummaryByGroupId")
        .get("getGroupClosingBalSummaryByGroupId")
        .header("X-Organization-ID", "3794")
        .queryParam("fromDate", "2021-04-01")
        .queryParam("toDate", "2024-12-31")
        .queryParam("groupId", "279459")
        .queryParam("natureOfGroup", "Assets")
        .check(status.saveAs("responseStatus"))
        .check(bodyString.saveAs("responseBody"))
    )
    .exec(session => logTestResult(session))
    .pause(5)

  // /reports/getgrouptreebygroupid
  val getreportsgetgrouptreebygroupid = scenario("GetReportsGetGroupTreeByGroupId")
    .exec(
      http("GetReportsGetGroupTreeByGroupId")
        .get("getGroupTreeByGroupId")
        .header("X-Organization-ID", "3794")
        .queryParam("fromDate", "2021-04-01")
        .queryParam("toDate", "2024-12-31")
        .queryParam("groupId", "279459")
        .check(status.saveAs("responseStatus"))
        .check(bodyString.saveAs("responseBody"))
    )
    .exec(session => logTestResult(session))
    .pause(5)

  // /reports/groupwithorderpreference
  val getreportsgroupwithorderpreference = scenario("GetReportsGroupsWithOrderPreference")
    .exec(
      http("GetReportsGroupsWithOrderPreference")
        .get("groupsWithOrderPreference")
        .header("X-Organization-ID", "3794")
        .queryParam("nature", "Assets")
        .check(status.saveAs("responseStatus"))
        .check(bodyString.saveAs("responseBody"))
    )
    .exec(session => logTestResult(session))
    .pause(5)

    // /reports/primarygroupsbynature
  val getreportsprimarygroupsbynature = scenario("GetReportsPrimaryGroupsByNature")
    .exec(
      http("GetReportsPrimaryGroupsByNature")
        .get("primaryGroupsByNature")
        .header("X-Organization-ID", "3794")
        .queryParam("nature", "Liabilities")
        .check(status.saveAs("responseStatus"))
        .check(bodyString.saveAs("responseBody"))
    )
    .exec(session => logTestResult(session))
    .pause(5)
  
  // -------------------------cash banks------------------------------
  // /reports/cashbanks
  val getreportscashbanks = scenario("GetReportsCashBanks")
    .exec(
      http("GetReportsCashBanks")
        .get("cashBanks")
        .header("X-Organization-ID", "3794")
        .queryParam("fromDate", "2021-04-01")
        .queryParam("toDate", "2024-12-31")
        .check(status.saveAs("responseStatus"))
        .check(bodyString.saveAs("responseBody"))
    )
    .exec(session => logTestResult(session))
    .pause(5)

  // -------------------------cost centres-------------------------
  // /reports/cost-centres/{costcentreid}/balances
  val getreportscostcentresbycostcentreidbalances = scenario("GetReportsCostCentresByCostCentreIdBalances")
    .exec(
      http("GetReportsCostCentresByCostCentreIdBalances")
        .get("cost-centers/289874/balances")
        .header("X-Organization-ID", "3794")
        .queryParam("costCenterID", "289874")
        .check(status.saveAs("responseStatus"))
        .check(bodyString.saveAs("responseBody"))
    )
    .exec(session => logTestResult(session))
    .pause(5)

  // /reports/cost-centres/{costcentreid}/groups
  val getreportscostcentresbycostcentreidgroups = scenario("GetReportsCostCentresByCostCentreIdGroups")
    .exec(
      http("GetReportsCostCentresByCostCentreIdGroups")
        .get("cost-centers/289874/balances")
        .header("X-Organization-ID", "3797")
        .queryParam("costCenterID", "219687")
        .check(status.saveAs("responseStatus"))
        .check(bodyString.saveAs("responseBody"))
    )
    .exec(session => logTestResult(session))
    .pause(5)

  // /reports/cost-centres/{costcentreid}/ledgers
  val getreportscostcentresbycostcentreidledgers = scenario("GetReportsCostCentresByCostCentreIdledgers")
    .exec(
      http("GetReportsCostCentresByCostCentreIdLedgers")
        .get("cost-centers/219687/ledgers")
        .header("X-Organization-ID", "3797")
        .queryParam("costCenterID", "219687")
        .check(status.saveAs("responseStatus"))
        .check(bodyString.saveAs("responseBody"))
    )
    .exec(session => logTestResult(session))
    .pause(5)

  // /reports/cost-centres/{costcentreid}/ledgers/{ledgerid}/vouchers
  val getreportscostcentresbycostcenteridledgersbyledgerid = scenario("GetReportsCostCentresByCostCentreIdledgersByLedgerId")
    .exec(
      http("GetReportsCostCentresByCostCentreIdledgersByLedgerId")
        .get("cost-centers/369411/ledgers/3883538/vouchers")
        .header("X-Organization-ID", "3525")
        .queryParam("costCenterID", "369411")
        .queryParam("ledgerID", "3883538")
        .check(status.saveAs("responseStatus"))
        .check(bodyString.saveAs("responseBody"))
    )
    .exec(session => logTestResult(session))
    .pause(5)

  // /reports/cost-centres/{costcentreid}/summaries
  val getreportscostcentresbycostcenteridsummaries = scenario("GetReportsCostCentresByCostCentreIdSummaries")
    .exec(
      http("GetReportsCostCentresByCostCentreIdSummaries")
        .get("cost-centers/219687/summaries")
        .header("X-Organization-ID", "3797")
        .queryParam("costCenterID", "369411")
        .check(status.saveAs("responseStatus"))
        .check(bodyString.saveAs("responseBody"))
    )
    .exec(session => logTestResult(session))
    .pause(5)

  // /reports/cost-centres/{costcentreid}/vouchers
  val getreportscostcentresbycostcenteridvouchers = scenario("GetReportsCostCentresByCostCentreIdVouchers")
    .exec(
      http("GetReportsCostCentresByCostCentreIdVouchers")
        .get("cost-centers/219687/vouchers")
        .header("X-Organization-ID", "3797")
        .queryParam("costCenterID", "219687")
        .check(status.saveAs("responseStatus"))
        .check(bodyString.saveAs("responseBody"))
    )
    .exec(session => logTestResult(session))
    .pause(5)
  
  // -------------------------------Ledgers------------------------------------------
  // /reports/unadjusted-balances/groups
  val getreportsunadjustedbalancesgroups = scenario("GetReportsUnadjustedBalancesGroups")
    .exec(
      http("GetReportsUnadjustedBalancesGroups")
        .get("unadjusted-balances/groups")
        .header("X-Organization-ID", "3797")
        .queryParam("from", "2021-04-01")
        .queryParam("to", "2024-12-31")
        .check(status.saveAs("responseStatus"))
        .check(bodyString.saveAs("responseBody"))
    )
    .exec(session => logTestResult(session))
    .pause(5)
  
  // /reports/unadjusted-balances/ledgers
  val getreportsunadjustedbalancesledgers = scenario("GetReportsUnadjustedBalancesLedgers")
    .exec(
      http("GetReportsUnadjustedBalancesLedgers")
        .get("unadjusted-balances/ledgers")
        .header("X-Organization-ID", "3525")
        .queryParam("from", "2023-04-01")
        .queryParam("to", "2024-03-31")
        .check(status.saveAs("responseStatus"))
        .check(bodyString.saveAs("responseBody"))
    )
    .exec(session => logTestResult(session))
    .pause(5)
  
  // /reports/unadjusted-balances/ledgers/{ledgerid}
  val getreportsunadjustedbalancesledgersbyledgerid = scenario("GetReportsUnadjustedBalancesLedgersByLedgerId")
    .exec(
      http("GetReportsUnadjustedBalancesLedgersByLedgerId")
        .get("unadjusted-balances/ledgers/3882069")
        .header("X-Organization-ID", "3525")
        .queryParam("from", "2023-04-01")
        .queryParam("to", "2024-03-31")
        .queryParam("ledgerID ", "3882069")
        .check(status.saveAs("responseStatus"))
        .check(bodyString.saveAs("responseBody"))
    )
    .exec(session => logTestResult(session))
    .pause(5)
  // ------------------------------StockitemList---------------------------
  // /reports/stockitemlist
  val getreportstockitemlist = scenario("GetReportsStockItemList")
    .exec(
      http("GetReportsStockItemList")
        .get("stockItemsList")
        .header("X-Organization-ID", "3794")
        .check(status.saveAs("responseStatus"))
        .check(bodyString.saveAs("responseBody"))
    )
    .exec(session => logTestResult(session))
    .pause(5)

  setUp(
    // getreportsgeneratetrialbalance.inject(injectionProfile),
    // getreportsgetbooksbegginingfromandtodates.inject(injectionProfile),
    // getreportsgetfinancialformationyearsofbooksfromandtodates.inject(injectionProfile),
    // getreportpossiblevouchertemplates.inject(injectionProfile),
    // getreportsprofitandloss.inject(injectionProfile),
    // getreportsstockbalances.inject(injectionProfile),
    // getreportssimilarpurchasetranscations.inject(injectionProfile),
    // getreportsstockitembalances.inject(injectionProfile),
    // getreportsstockitems.inject(injectionProfile)
    // ----------------------Group teports-------------------------------------
    // getreportsgetgroupiscurrentornoncurrentlist.inject(injectionProfile),
    // getreportsgroupclosingbalancebygroupid.inject(injectionProfile),
    // getreportsgroupfinancetrackerinsights.inject(injectionProfile),
    // getreportsgrouptranscationsbygroupid.inject(injectionProfile),
    // getreportsgrouptreedatatobuildcashflowbygroupid.inject(injectionProfile),
    // getreportsgroupsclosingbalance.inject(injectionProfile),
    // getreportstrialbalance.inject(injectionProfile),
    // getreportsgetgroupclosingsummarybygroupid.inject(injectionProfile),
    // getreportsgetgrouptreebygroupid.inject(injectionProfile),
    // getreportsgroupwithorderpreference.inject(injectionProfile),
    // getreportsprimarygroupsbynature.inject(injectionProfile),
    // getreportscashbanks.inject(injectionProfile),
    // -------------------------costcentres--------------------------
    // getreportscostcentresbycostcentreidbalances.inject(injectionProfile),
    // getreportscostcentresbycostcentreidgroups.inject(injectionProfile),
    // getreportscostcentresbycostcentreidledgers.inject(injectionProfile),
    // getreportscostcentresbycostcenteridledgersbyledgerid.inject(injectionProfile),
    // getreportscostcentresbycostcenteridsummaries.inject(injectionProfile),
    // getreportscostcentresbycostcenteridvouchers.inject(injectionProfile),
    // -------------------------------Ledgers---------------------------------
    // getreportsunadjustedbalancesgroups.inject(injectionProfile),
    // getreportsunadjustedbalancesledgers.inject(injectionProfile),
    // getreportsunadjustedbalancesledgersbyledgerid.inject(injectionProfile),
    // ---------------------------------stockitemlist-------------------------------
    getreportstockitemlist.inject(injectionProfile)
  ).protocols(httpProtocol)

}
