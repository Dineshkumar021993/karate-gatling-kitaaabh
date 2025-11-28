package API

import io.gatling.core.Predef._
import io.gatling.http.Predef._

class Auditreports extends Simulation {

  // Global configuration
  val baseUrl = "https://devapi.finsights.biz/kitaabauditreportsapi/v1/"
  val concurrentUsers = 10

  val httpProtocol = http.baseUrl(baseUrl)

  // Global injection profile
  val injectionProfile = constantConcurrentUsers(concurrentUsers) during (10)

  // 🔹 Global function for logging test results
  def logTestResult(session: Session ,flag: Boolean = true): Session = {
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

  // /audit/audidashboardorgdetailslist
  val getauditdashboardorgdetailslist = scenario("GetAuditDashboardOrgDetailsList")
    .exec(
      http("GetAuditDashboardOrgDetailsList")
        .get("audit/AuditDashboardOrgDetailsList")
        .header("X-Organization-ID", "3525")
        .queryParam("fromDate", "2023-04-01")
        .queryParam("toDate", "2024-03-31")
        .queryParam("userId", "420002")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

    // /audit/expensesinsightreport
  val getauditexpensesinsightreport = scenario("GetAuditExpensesInsightReport")
    .exec(
      http("GetAuditExpensesInsightReport")
        .get("audit/ExpensesInsightsReport")
        .header("X-Organization-ID", "3525")
        .queryParam("fromDate", "2023-04-01")
        .queryParam("toDate", "2024-03-31")
        .queryParam("transactionType", "Payment")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

   // /audit/ledgeranalysisreport
  val getauditledgeranalysisreport = scenario("GetAuditLedgerAnalysisReport")
    .exec(
      http("GetAuditLedgerAnalysisReport")
        .get("audit/LedgerAnalysisReport")
        .header("X-Organization-ID", "3525")
        .queryParam("intervals", "30 days")
        .queryParam("toDate", "2024-03-31")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

  // /audit/transcationtypeanalysisreport
  val getaudittranscationtypeanalysisreport = scenario("GetAuditTranscationTypeAnalysisReport")
    .exec(
      http("GetAuditTranscationTypeAnalysisReport")
        .get("audit/TransactionTypeAnaylsysReport")
        .header("X-Organization-ID", "3525")
        .queryParam("intervals", "0-30")
        .queryParam("toDate", "2024-03-31")
        .queryParam("transactionType", "Sales")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

    // /audit/voucherdailysummaryreport
  val getauditvoucherdailysummaryreport = scenario("GetAuditVoucherDailySummaryReport")
    .exec(
      http("GetAuditVoucherDailySummaryReport")
        .get("audit/VouchersDailySummaryReport")
        .header("X-Organization-ID", "3525")
        .queryParam("fromDate", "2023-04-01")
        .queryParam("toDate", "2024-03-31")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)
   
  // /audit/getaccountsquaredoff
  val getauditgetaccountsquaredoff = scenario("GetAuditGetAccountSquaredOff")
    .exec(
      http("GetAuditGetAccountSquaredOff")
        .get("audit/getAccountsSquaredOff")
        .header("X-Organization-ID", "2961")
        .queryParam("fromDate", "2023-04-01")
        .queryParam("toDate", "2025-04-04")
        .queryParam("groupIds", "240616")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)
   
//    /audit/getAssetsandliabiltiesvariances
 val getauditgetassestsandliabilitiesvariances = scenario("GetAuditGetAssetsAndLiabilitiesVariances")
     .exec(
       http("GetAuditGetAssetsAndLiabilitiesVariances")
        .get("audit/getAssetsAndLiabilitiesVariances")
        .header("X-Organization-ID", "3794")
        .queryParam("fromDate", "2021-04-01")
        .queryParam("toDate", "2024-12-31")
        .queryParam("baseType", "cashBalance")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

    //    /audit/getauditreportbalancesbasedontype
 val getauditgetauditreportbalancesbasedontype = scenario("GetAuditGetAuditReportBalancesBasedOnType")
     .exec(
       http("GetAuditGetAuditReportBalancesBasedOnType")
        .get("audit/getAuditReportBalancesBasedOnType")
        .header("X-Organization-ID", "3525")
        .queryParam("fromDate", "2023-04-01")
        .queryParam("toDate", "2024-03-31")
        .queryParam("baseType", "cashBalance")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

  // /audit/getauditreportsbasedontype
 val getauditgetauditreportbasedontype = scenario("GetAuditGetAuditReportBasedOnType")
     .exec(
       http("GetAuditGetAuditReportBasedOnType")
        .get("audit/getAuditReportBasedOnType")
        .header("X-Organization-ID", "3525")
        .queryParam("fromDate", "2023-04-01")
        .queryParam("toDate", "2024-03-31")
        .queryParam("baseType", "creditorsReport")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
     )
    .exec(session => logTestResult(session))
    .pause(5)

    // /audit/getledgersummationlist
 val getauditgetledgersummationlist = scenario("GetAuditGetLedgerSummationList")
     .exec(
       http("GetAuditGetLedgerSummationList")
        .get("audit/getLedgerSummationList")
        .header("X-Organization-ID", "3525")
        .queryParam("fromDate", "2023-04-01")
        .queryParam("toDate", "2024-03-31")
        .queryParam("baseType", "cashBalance")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
     )
    .exec(session => logTestResult(session))
    .pause(5)

 // /audit/getnegativecashbreakupbyledgerid
 val getauditgetnegativecashbreakupbyledgerid = scenario("GetAuditGetNegativeCashBreakupByLedgerId")
     .exec(
       http("GetAuditGetNegativeCashBreakupByLedgerId")
        .get("audit/getNegativeCashBreakUpByLedgerId")
        .header("X-Organization-ID", "3525")
        .queryParam("fromDate", "2023-04-01")
        .queryParam("toDate", "2024-03-31")
        .queryParam("ledgerId", "3882069")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
     )
    .exec(session => logTestResult(session))
    .pause(5)

 // /audit/getnegativecashledgers
 val getauditgetnegativecashledgers = scenario("GetAuditGetNegativeCashLedgers")
     .exec(
       http("GetAuditGetNegativeCashLedgers")
        .get("audit/getNegativeCashLedgers")
        .header("X-Organization-ID", "3525")
        .queryParam("fromDate", "2023-04-01")
        .queryParam("toDate", "2024-03-31")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
     )
    .exec(session => logTestResult(session))
    .pause(5)

  // /audit/getreconiliationledgerlist
 val getauditgetreconiliationledgerlist = scenario("GetAuditGetReconiliationLedgerList")
     .exec(
       http("GetAuditGetReconiliationLedgerList")
        .get("audit/getReconciliationLedgersList")
        .header("X-Organization-ID", "3525")
        .queryParam("fromDate", "2023-04-01")
        .queryParam("toDate", "2024-03-31")
        .queryParam("operator", "and")
        .queryParam("voucherType1Count", "5")
        .queryParam("voucherType2Count", "5")
        .queryParam("voucherType1", "Payment")
        .queryParam("voucherType2", "Journal")
        .queryParam("groupIds", "429948,429949")
        .queryParam("sectionType", "Assets")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
     )
    .exec(session => logTestResult(session))
    .pause(5)

 // /audit/gettranscationaggregatelist
 val getauditgettranscationaggregatelist = scenario("GetAuditGetTranscationAggregateList")
     .exec(
       http("GetAuditGetTranscationAggregateList")
        .get("getTransactionAggregatesList")
        .header("X-Organization-ID", "3525")
        .queryParam("fromDate", "2023-04-01")
        .queryParam("toDate", "2024-03-31")
        .queryParam("voucherType", "376275")
        .queryParam("amountType", "Dr")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
     )
    .exec(session => logTestResult(session))
    .pause(5)

 // /audit/getvouchertypessummary
 val getauditgetvouchertypessummary = scenario("GetAuditGetVoucherTypesSummary")
     .exec(
       http("GetAuditGetVoucherTypesSummary")
        .get("audit/getVoucherTypesSummary")
        .header("X-Organization-ID", "3525")
        .queryParam("fromDate", "2023-04-01")
        .queryParam("toDate", "2024-03-31")
        .queryParam("voucherType", "Payment")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
     )
    .exec(session => logTestResult(session))
    .pause(5)
// ------------------------cash reports------------------------------------------
    // /audit/getcashreportsvoucherbasedontype
 val getcashreportsvoucherbasedontype = scenario("Getcashreportsvoucheronbasedontype")
     .exec(
       http("Getcashreportsvoucheronbasedontype")
        .get("cash/getCashReportsVouchersBasedOnType")
        .header("X-Organization-ID", "3525")
        .queryParam("fromDate", "2023-04-01")
        .queryParam("toDate", "2024-03-31")
        .queryParam("cashReportType", "Sec40A3")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
     )
    .exec(session => logTestResult(session))
    .pause(5)

    // /audit/getcashtranscationsaggregatereportsbasedontype
 val getcashtranscationsaggregatereportsbasedontype = scenario("GetCashTranscationsAggregateReportsBasedOnType")
     .exec(
       http("GetCashTranscationsAggregateReportsBasedOnType")
        .get("cash/getCashTranscationsAggregateReportsBasedOnType")
        .header("X-Organization-ID", "3525")
        .queryParam("fromDate", "2023-04-01")
        .queryParam("toDate", "2024-03-31")
        .queryParam("cashReportType", "Sec40A3")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
     )
    .exec(session => logTestResult(session))
    .pause(5)

  // ------------------------creditors reports--------------------------------------------
  // /creditors/getCreditorsLedgersWithDebitClosingBalances
   val getCreditorsLedgersWithDebitClosingBalances = scenario("GetCreditorsLedgersWithDebitClosingBalances")
     .exec(
       http("GetCreditorsLedgersWithDebitClosingBalances")
        .get("creditors/getCreditorsLedgersWithDebitClosingBalances")
        .header("X-Organization-ID", "3525")
        .queryParam("fromDate", "2023-04-01")
        .queryParam("toDate", "2024-03-31")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
     )
    .exec(session => logTestResult(session))
    .pause(5)

  // /creditors/getCreditorswithnopurchaseentrieslist
   val getCreditorsgetcreditorswithnopurchaseentrieslist = scenario("GetCreditorsWithNoPurchaseEntriesList")
     .exec(
       http("GetCreditorsWithNoPurchaseEntriesList")
        .get("creditors/getCreditorsWithNoPurchaseEntriesList")
        .header("X-Organization-ID", "3525")
        .queryParam("fromDate", "2023-04-01")
        .queryParam("toDate", "2024-03-31")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
     )
    .exec(session => logTestResult(session))
    .pause(5)

  // /creditors/getCreditorswithreceiptlist
   val getCreditorswithreceiptlist = scenario("GetCreditorsWithReceiptList")
     .exec(
       http("GetCreditorsWithReceiptList")
        .get("creditors/getCreditorsWithReceiptList")
        .header("X-Organization-ID", "3525")
        .queryParam("fromDate", "2023-04-01")
        .queryParam("toDate", "2024-03-31")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
     )
    .exec(session => logTestResult(session))
    .pause(5)

  // /creditors/getinactivecreditors
   val getCreditorsgetinactivecreditors = scenario("GetCreditorsGetInactiveCreditors")
     .exec(
       http("GetCreditorsGetInactiveCreditors")
        .get("creditors/getInActiveCreditors")
        .header("X-Organization-ID", "3525")
        .queryParam("fromDate", "2023-04-01")
        .queryParam("toDate", "2024-03-31")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
     )
    .exec(session => logTestResult(session))
    .pause(5)

    // /creditors/getpurchasesfromnoncreditors
   val getCreditorsgetpurchasesfromnoncreditors = scenario("GetPurchasesFromNonCreditors")
     .exec(
       http("GetPurchasesFromNonCreditors")
        .get("creditors/getPurchasesFromNonCreditors")
        .header("X-Organization-ID", "3525")
        .queryParam("fromDate", "2023-04-01")
        .queryParam("toDate", "2024-03-31")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
     )
    .exec(session => logTestResult(session))
    .pause(5)

    // ---------------------------debtors reports---------------------------------------

    // /debtors/getdebtorsledgerswithcreditclosingbalances
   val getDebtorsgetdebtorsledgerswithcreditclosingbalances = scenario("GetDebtorsLedgersWithCreditClosingBalances")
     .exec(
       http("GetDebtorsLedgersWithCreditClosingBalances")
        .get("debtors/getDebtorsLedgersWithCreditClosingBalances")
        .header("X-Organization-ID", "3525")
        .queryParam("fromDate", "2023-04-01")
        .queryParam("toDate", "2024-03-31")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
     )
    .exec(session => logTestResult(session))
    .pause(5)

    // /debtors/getdebtorswithnosaleentrieslist
   val getDebtorsgetdebtorswithnosaleentrieslist = scenario("GetDebtorsWithNoSaleEntriesList")
     .exec(
       http("GetDebtorsWithNoSaleEntriesList")
        .get("debtors/getDebtorsWithNoSaleEntriesList")
        .header("X-Organization-ID", "3525")
        .queryParam("fromDate", "2023-04-01")
        .queryParam("toDate", "2024-03-31")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
     )
    .exec(session => logTestResult(session))
    .pause(5)

    // /debtors/getinactivedebtorslist
   val getDebtorsgetinactivedebtorslist = scenario("GetDebtorsGetInActiveDebtorsList")
     .exec(
       http("GetDebtorsGetInActiveDebtorsList")
        .get("debtors/getInActiveDebtorsList")
        .header("X-Organization-ID", "3525")
        .queryParam("fromDate", "2023-04-01")
        .queryParam("toDate", "2024-03-31")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
     )
    .exec(session => logTestResult(session))
    .pause(5)

  // /debtors/getpaymentwithdebtorlist
   val getDebtorsgetpaymentwithdebtorlist = scenario("GetDebtorsGetPaymentWithDebtorList")
     .exec(
       http("GetDebtorsGetPaymentWithDebtorList")
        .get("debtors/getPaymentsWithDebtorsList")
        .header("X-Organization-ID", "3525")
        .queryParam("fromDate", "2023-04-01")
        .queryParam("toDate", "2024-03-31")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
     )
    .exec(session => logTestResult(session))
    .pause(5)

    // /debtors/getsalestonondebtorslist
   val getDebtorsgetsalestonondebtorslist = scenario("GetDebtorsGetSalesOnNonDebtorsList")
     .exec(
       http("GetDebtorsGetSalesOnNonDebtorsList")
        .get("debtors/getSalesToNonDebtorsList")
        .header("X-Organization-ID", "3525")
        .queryParam("fromDate", "2023-04-01")
        .queryParam("toDate", "2024-03-31")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
     )
    .exec(session => logTestResult(session))
    .pause(5)

    // --------------------------non-current assests reports-------------------------
    // /non-current assests/assetgroupanalysisdecline
   val getnoncurrentassetsbyassetgroupanalysisdecline = scenario("GetNonCurrentAssetsByAssetGroupAnalysisDecline")
     .exec(
       http("GetNonCurrentAssetsByAssetGroupAnalysisDecline")
        .get("non-current-assets/assetGroupAnalysisDecline")
        .header("X-Organization-ID", "3525")
        .queryParam("fromDate", "2023-04-01")
        .queryParam("toDate", "2024-03-31")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
     )
    .exec(session => logTestResult(session))
    .pause(5)
  
    // /non-current assests/topdecliningassests
   val getnoncurrentassetsbytopdecliningassests = scenario("GetNonCurrentAssetsByTopDecliningAssests")
     .exec(
       http("GetNonCurrentAssetsByTopDecliningAssests")
        .get("nonCurrentAssets/TopDecliningAssets")
        .header("X-Organization-ID", "3525")
        .queryParam("fromDate", "2023-04-01")
        .queryParam("toDate", "2024-03-31")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
     )
    .exec(session => logTestResult(session))
    .pause(5)

     // /non-current assests/top growth assests
   val getnoncurrentaeststopgrowthassests = scenario("GetNonCurrentAssetsByTopGrowthAssests")
     .exec(
       http("GetNonCurrentAssetsByTopGrowthAssests")
        .get("nonCurrentAssets/TopGrowthAssets")
        .header("X-Organization-ID", "3525")
        .queryParam("fromDate", "2023-04-01")
        .queryParam("toDate", "2024-03-31")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
     )
    .exec(session => logTestResult(session))
    .pause(5)


 setUp(
    getauditdashboardorgdetailslist.inject(injectionProfile),
    getauditexpensesinsightreport.inject(injectionProfile),
    getauditledgeranalysisreport.inject(injectionProfile),
    getaudittranscationtypeanalysisreport.inject(injectionProfile),
    getauditvoucherdailysummaryreport.inject(injectionProfile),
    getauditgetaccountsquaredoff.inject(injectionProfile),
    getauditgetassestsandliabilitiesvariances.inject(injectionProfile),
    getauditgetauditreportbalancesbasedontype.inject(injectionProfile),
    getauditgetledgersummationlist.inject(injectionProfile),
    getauditgetnegativecashledgers.inject(injectionProfile),
    getauditgetreconiliationledgerlist.inject(injectionProfile),
    getauditgettranscationaggregatelist.inject(injectionProfile),
    getauditgetvouchertypessummary.inject(injectionProfile),
    getcashreportsvoucherbasedontype.inject(injectionProfile),
    getcashtranscationsaggregatereportsbasedontype.inject(injectionProfile),
    // -----------------------------creditors reports------------------------------
    getCreditorsLedgersWithDebitClosingBalances.inject(injectionProfile),
    getCreditorsgetcreditorswithnopurchaseentrieslist.inject(injectionProfile),  
    getCreditorswithreceiptlist.inject(injectionProfile),
    getCreditorsgetinactivecreditors.inject(injectionProfile),
    getCreditorsgetpurchasesfromnoncreditors.inject(injectionProfile),
    // -----------------------------debtors reports------------------------------
    getDebtorsgetdebtorsledgerswithcreditclosingbalances.inject(injectionProfile),
    getDebtorsgetdebtorswithnosaleentrieslist.inject(injectionProfile),
    getDebtorsgetinactivedebtorslist.inject(injectionProfile),
    getDebtorsgetpaymentwithdebtorlist.inject(injectionProfile),
    getDebtorsgetsalestonondebtorslist.inject(injectionProfile),
    getnoncurrentassetsbytopdecliningassests.inject(injectionProfile),
    getnoncurrentaeststopgrowthassests.inject(injectionProfile)

  ).protocols(httpProtocol)

}