package API

import io.gatling.core.Predef._
import io.gatling.http.Predef._

class MainReports extends Simulation {

  // Global configuration
  val baseUrl = "https://devapi.finsights.biz/kitaabreportsapi/v1"
  val concurrentUsers = 1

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

  // dashboards/ledger-config-masters
  val getdashboardgetdashboardcategories = scenario("GetDashboardGetDashboardsCategories")
    .exec(
      http("GetDashboardGetDashboardsCategories")
        .get("/dashboard/GetDashboardCategories")
        .header("X-Organization-ID", "7336")
        .queryParam("userId", "120013")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

  // dashboards/getalldashboardworksheetsbyorgidanduserid
  val getdashboardgetalldashboardsworksheetsbyorgidanduserid = scenario("GetDashboardGetAlldashboardsByorgIDAndUserID")
    .exec(
      http("GetDashboardGetAlldashboardsByorgIDAndUserID")
        .get("/dashboard/getAllDashboardWorkSheetsByOrgIdAndUserId")
        .header("X-Organization-ID", "7336")
        .queryParam("userId", "120013")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

  // dashboards/getdashboardconfigurationbyid
  val getdashboardsbydashboardconfigurationbyid = scenario("GetDashboardByDashboardConfigurationByDashboards")
    .exec(
      http("GetDashboardByDashboardConfigurationByDashboards")
        .get("/dashboard/getDashboardConfigurationById")
        .header("X-Organization-ID", "7393")
        .queryParam("questionId", "1")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)
    
    // dashboards/getdashboardbycategoryid
  val getdashboardsbycategoryid = scenario("GetDashboardByCategoryID")
    .exec(
      http("GetDashboardByCategoryID")
        .get("/dashboard/getDashboardQuestionsByCategoryId")
        .header("X-Organization-ID", "7393")
        .queryParam("questionId", "1")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)
  
    // dashboards/getdashboardworksheetbysheetid
  val getdashboardsbygetdashboardworksheetbysheetid = scenario("GetDashboardByWorksheetByWorksheetById")
    .exec(
      http("GetDashboardByWorksheetByWorksheetById")
        .get("/dashboard/getDashboardWorkSheetsBySheetId")
        .header("X-Organization-ID", "6402")
        .queryParam("X-User-ID", "30002")
        .queryParam("sheetId", "8655")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

    // -------------------------------- reconcilaiation reports-----------------------------------------------

    // reconcilation/bankstatementdetailsbyledgerid
  val getreconcialtionbankstatementbyledgerid = scenario("GetReconciliationBankStatementDetailsByLedgerID")
    .exec(
      http("GetReconciliationBankStatementByLedgerID")
        .get("/reconciliation/BankStatementDetailsByLedgerId")
        .header("X-Organization-ID", "6959")
        .queryParam("fromDate", "2024-04-01")
        .queryParam("toDate", "2024-04-03")
        .queryParam("ledgerId","3644535")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)
   
   // reconcilation/ledgerstatementdetailsbyledgerid
  val getreconcialtionledgerstatementbyledgerid = scenario("GetReconciliationLedgerStatementDetailsByLedgerID")
    .exec(
      http("GetReconciliationLedgerStatementDetailsByLedgerID")
        .get("/reconciliation/LedgerStatementDetailsByLedgerId")
        .header("X-Organization-ID", "6959")
        .queryParam("fromDate", "2024-04-01")
        .queryParam("toDate", "2024-04-03")
        .queryParam("ledgerId","3644535")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

    // / reconcilation/ledgerlistforbrs
  val getreconcialtionledgerlistforbrs = scenario("GetReconciliationLedgerListForBRS")
    .exec(
      http("GetReconciliationLedgerListForBRS")
        .get("/reconciliation/LedgersListForBRS")
        .header("X-Organization-ID", "6959")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

   // reconcilation/MissingInBankStatementListByLedgerID
  val getreconcialtionmissingunbankstatementlistbyledgerid = scenario("GetReconciliationMissingInBankStatementListByLedgerID")
    .exec(
      http("GetReconciliationMissingInBankStatementListByLedgerID")
        .get("/reconciliation/MissingInBankStatementsListByLedgerId")
        .header("X-Organization-ID", "6959")
        .queryParam("fromDate", "2024-04-01")
        .queryParam("toDate", "2024-04-03")
        .queryParam("ledgerId","3644535")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)
   
   // reconcilation/reconcilationstatementsummarybyledgerid
  val getreconcialtionbyreconcialtionstatementsummarybyledgerid = scenario("GetReconciliationByReconciliationByReconciliationByReconciliationStatementByLedgerId")
    .exec(
      http("GetReconciliationByReconciliationByReconciliationByReconciliationStatementByLedgerId")
        .get("/reconciliation/ReconciliationStatementSummaryByLedgerId")
        .header("X-Organization-ID", "6959")
        .queryParam("fromDate", "2024-04-01")
        .queryParam("toDate", "2024-04-03")
        .queryParam("ledgerId","3644535")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

    //-------------------------Ledger Reports--------------------------------------------------

    // reports/billrefvoucherdetails/byledgeridandrefno
  val getreportsbillrefvoucherdetailsbyledgeridandrefno = scenario("GetReportsBillDetailsByLedgerIdAndRefNo")
    .exec(
      http("GetReportsBillDetailsByLedgerIdAndRefNo")
        .get("/reports/BillRefVoucherDetailsByLedgerIdAndRefNo")
        .header("X-Organization-ID", "3525")
        .queryParam("fromDate", "2023-04-01")
        .queryParam("toDate", "2025-04-01")
        .queryParam("refNo","ADVANCE")
        .queryParam("ledgerId","3881879")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)
    
    // reports/billspayableandreceivablelist
  val getreportsbillpayableandreceivablelist = scenario("GetReportsBillPayableAndReceivableList")
    .exec(
      http("GetReportsBillPayableAndReceivableList")
        .get("/reports/BillsPayableAndReceivableList")
        .header("X-Organization-ID", "3525")
        .queryParam("fromDate", "2025-03-01")
        .queryParam("toDate", "2025-03-02")
        .queryParam("ledgerId","3881879")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

    // reports/cashflowvoucherslistbyledgerid
  val getreportscashflowvoucherlistbyledgerid = scenario("GetReportsCashFlowVoucherListByLedgerId")
    .exec(
      http("GetReportsCashFlowVoucherListByLedgerId")
        .get("/reports/CashFlowVouchersListByLedgerId")
        .header("X-Organization-ID", "3525")
        .queryParam("fromDate", "2025-03-01")
        .queryParam("toDate", "2025-04-02")
        .queryParam("ledgerId","3881879")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)
  
  // reports/ledgeraggregatesbreakupbyledgeridandvoucherid
  val getreportsledgeraggregatesbreakupbyledgeridandvoucherid = scenario("GetReportsLedgerAggregatesBreakupByLedgerIdAndVoucherId")
    .exec(
      http("GetReportsLedgerAggregatesBreakupByLedgerIdAndVoucherId")
        .get("/reports/LedgerAggregatesBreakUpByLedgerIdAndVoucherIds")
        .header("X-Organization-ID", "2835")
        .queryParam("voucherIds", "12353282")
        .queryParam("ledgerName", "Bill")
        .queryParam("ledgerId","2621909")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

   // reports/ledgeraggregatesbreakupbyledgeridanddates
  val getreportsledgeraggregatesbreakupbyledgeridanddates = scenario("GetReportsLedgerAggregatesBreakupByLedgerIdAndDates")
    .exec(
      http("GetReportsLedgerAggregatesBreakupByLedgerIdAndDates")
        .get("/reports/LedgerAggregatesByLedgerIdAndDates")
        .header("X-Organization-ID", "2835")
        .queryParam("fromDate", "2024-04-01")
        .queryParam("toDate", "2024-11-04")
        .queryParam("ledgerId","2621909")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)
   
  // reports/ledgerbillallocationlist
  val getreportsledgerbillallocationlist = scenario("GetReportsLedgerBillAllocationList")
    .exec(
      http("GetReportsLedgerBillAllocationList")
        .get("/reports/LedgerBillAllocationList")
        .header("X-Organization-ID", "3525")
        .queryParam("refType", "New Ref")       
        .queryParam("ledgerId","3882611")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

   // reports/leggerbillspayableandreceivablelistbyledgerid
  val getreportsledgerbillspayableandreceivablelistbyledgerid = scenario("GetReportsLedgerBillsPayableAndReceivableListByLedgerId")
    .exec(
      http("GetReportsLedgerBillsPayableAndReceivableListByLedgerId")
        .get("/reports/LedgerBillsPayableAndReceivableListByLedgerId")
        .header("X-Organization-ID", "3525")
        .queryParam("fromDate", "2023-03-01")       
        .queryParam("toDate","2025-03-02")
        .queryParam("ledgerId","3881879")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

  // reports/leggerbillspayableandreceivablelistbyledgeridwithoutdates
  val getreportsledgerbillspayableandreceivablelistbyledgeridwithoutdates = scenario("GetReportsLedgerBillsPayableAndReceivableListByLedgerIdWithoutDates")
    .exec(
      http("GetReportsLedgerBillsPayableAndReceivableListByLedgerIdWithoutDates")
        .get("/reports/LedgerBillsPayableAndReceivableListByLedgerIdWithOutDates")
        .header("X-Organization-ID", "3525")
        .queryParam("ledgerId","3881879")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)
  
  // reports/ledgerclosingbalancesummarybyfrequencytype
  val getreportsledgerclosingbalancesummarybyfrequencytype = scenario("GetReportsLedgerClosingBalanceByFrequencyType")
    .exec(
      http("GetReportsLedgerClosingBalanceByFrequencyType")
        .get("/reports/LedgerClosingBalSummaryByFrequencyType")
        .header("X-Organization-ID", "3525")
        .queryParam("fromDate","2023-04-01")
        .queryParam("toDate","2024-09-11")
        .queryParam("natureOfLedger ","Liabilities")
        .queryParam("frequencyType","Monthly")
        .queryParam("ledgerId","3883980")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)
  
  // reports/ledgerclosingbalancebyledgeridanddates
  val getreportsledgerclosingbalancebyledgeridanddates = scenario("GetReportsLedgerClosingBalanceByLedgerIDAndDates")
    .exec(
      http("GetReportsLedgerClosingBalanceByLedgerIDAndDates")
        .get("/reports/LedgerClosingBalancesByLedgerIdAndDates")
        .header("X-Organization-ID", "3525")
        .queryParam("fromDate","2023-04-01")
        .queryParam("toDate","2024-09-11")
        .queryParam("natureOfLedger ","Liabilities")
        .queryParam("ledgerId","3883980")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)
  
  // reports/ledgerenteriesbyvoucherid
  val getreportsledgerenteriesbyvoucherid = scenario("GetReportsLedgerEnteriesByVoucherId")
    .exec(
      http("GetReportsLedgerEnteriesByVoucherId")
        .get("/reports/LedgerEntriesByVoucherId")
        .header("X-Organization-ID", "3794")
        .queryParam("voucherId","13772821")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

  // reports/ledgerwisebillspayableandreceivablelist
  val getreportsledgerwisebillspayableandreceivablelist = scenario("GetReportsLedgerWiseBillsPayableAndReceivableList")
    .exec(
      http("GetReportsLedgerWiseBillsPayableAndReceivableList")
        .get("/reports/LedgerWiseBillsPayableAndReceivableList")
        .header("X-Organization-ID", "3794")
        .queryParam("fromDate","2023-04-01")
        .queryParam("toDate","2024-09-11")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

  // reports/trialbalanceforledgers
  val getreportstrialbalanceforledgers = scenario("GetReportsTrialBalanceForLedgers")
    .exec(
      http("GetReportsTrialBalanceForLedgers")
        .get("/reports/TrailBalanceForLedgers")
        .header("X-Organization-ID", "3525")
        .queryParam("fromDate","2023-04-01")
        .queryParam("toDate","2023-04-02")
        .queryParam("natureOfLedger ","Liabilities")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

  // reports/getallledgerswithclosingbalance
  val getreportsgetallledgerswithclosingbalance = scenario("GetReportsGetAllLedgersWithClosingBalance")
    .exec(
      http("GetReportsGetAllLedgersWithClosingBalance")
        .get("/reports/getAllLedgersWithClosingBalances")
        .header("X-Organization-ID", "3525")
        .queryParam("fromDate","2023-04-01")
        .queryParam("toDate","2023-04-02")
        .queryParam("natureOfLedger ","Assets")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

  // reports/getclosingbalancesummarybyledgerid
  val getreportsgetClosingBalanceSummaryByLedgerId = scenario("GetReportsGetClosingBalanceSummaryByLedgerId")
    .exec(
      http("GetReportsGetClosingBalanceSummaryByLedgerId")
        .get("/reports/getAllLedgersWithClosingBalances")
        .header("X-Organization-ID", "3525")
        .queryParam("fromDate","2023-04-01")
        .queryParam("toDate","2023-04-02")
        .queryParam("ledgerId","3883980")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

  // reports/getledgertranscationsaggregatevalues
  val getreportsgetledgertranscartionsaggregatevalues = scenario("GetReportsGetLedgerTrqanscationsAggregateValues")
    .exec(
      http("GetReportsGetLedgerTrqanscationsAggregateValues")
        .get("/reports/getLedgerTransactionsAggregateValues")
        .header("X-Organization-ID", "3794")
        .queryParam("fromDate","2021-04-01")
        .queryParam("toDate","2024-12-31")
        .queryParam("ledgerId","2984337")
        .queryParam("voucherType","Purchase")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

  // reports/getledgertranscationsbyledgerid
  val getreportsgetledgertranscartionsbyledgerid = scenario("GetReportsGetLedgerTrqanscationsByLedgerId")
    .exec(
      http("GetReportsGetLedgerTrqanscationsByLedgerId")
        .get("/reports/getLedgerTransactionsByLedgerId")
        .header("X-Organization-ID", "3525")
        .queryParam("fromDate","2023-04-01")
        .queryParam("toDate","2023-04-05")
        .queryParam("ledgerId","3883980")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

  //  ------------------------- Reports -----------------------------------------
  // reports/cashflowinsights
  val getreportscashflowinsights = scenario("GetReportsCashFlowInsights")
    .exec(
      http("GetReportsCashFlowInsights")
        .get("/reports/CashFlowInsights")
        .header("X-Organization-ID", "3525")
        .queryParam("fromDate","2023-04-01")
        .queryParam("toDate","2023-04-05")
        .queryParam("frequencyType","Weekly")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

   // reports/ledgertranscationsbyvoucherids
  val getreportsledgertranscationsbyvoucherids = scenario("GetReportsLedgerTranscationsByVoucherIDs")
    .exec(
      http("GetReportsLedgerTranscationsByVoucherIDs")
        .get("/reports/LedgerTransactionByVoucherIds")
        .header("X-Organization-ID", "3525")
        .queryParam("fromDate","2023-04-01")
        .queryParam("toDate","2024-03-31")
        .queryParam("voucherIDs","16060454")
        .queryParam("voucherTypeId","376275")
        .queryParam("ledgerId","3882069")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

  // reports/ledgertranscationsummary
  val getreportsledgertranscationssummary = scenario("GetReportsLedgerTranscationsSummary")
    .exec(
      http("GetReportsLedgerTranscationsSummary")
        .get("/reports/LedgerTransactionSummary")
        .header("X-Organization-ID", "3794")
        .queryParam("fromDate","2021-04-01")
        .queryParam("toDate","2024-12-31")
        .queryParam("amountType","Dr")
        .queryParam("voucherTypeId","233185")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

  // reports/ledgertranscationsummarybyvouchertype
  val getreportsledgertranscationsummarybyvouchertype = scenario("GetReportsLedgerTranscationsSummaryByVoucherType")
    .exec(
      http("GetReportsLedgerTranscationsSummaryByVoucherType")
        .get("/reports/LedgerTransactionSummaryByVoucherType")
        .header("X-Organization-ID", "3794")
        .queryParam("fromDate","2021-04-01")
        .queryParam("toDate","2024-12-31")
        .queryParam("amountType","Dr")
        .queryParam("voucherType","Sales")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

  // reports/pfesicompliancetrackerreport
  val getreportspfesicompliancetrackerreport = scenario("GetReportsPfEsiPtComplianceTrackerReport")
    .exec(
      http("GetReportsPfEsiPtComplianceTrackerReport")
        .get("/reports/PfEsiPtComplianceTrackerReport")
        .header("X-Organization-ID", "3794")
        .queryParam("fromDate","2021-04-01")
        .queryParam("toDate","2024-12-31")
        .queryParam("dutyTaxType","PF")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)
  

  // reports/recurringtranscationsvouchertypelistreport
  val getreportsrecurringtranscationsvouchertypelist = scenario("GetReportsRecurringTransactionVoucherTypeListReport")
    .exec(
      http("GetReportsRecurringTransactionVoucherTypeListReport")
        .get("/reports/RecurringTransactionVoucherTypeListReport")
        .header("X-Organization-ID", "3794")
        .queryParam("fromDate","2021-04-01")
        .queryParam("toDate","2024-12-31")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)
  
  // reports/stockiteminsightssummaryreportonvouchertype
  val getreportsstockiteminsightssummaryreportsonvouchertype = scenario("GetReportsStockItemInsightsSummaryReportByOnVoucherType")
    .exec(
      http("GetReportsStockItemInsightsSummaryReportByOnVoucherType")
        .get("/reports/StockItemInsightsSummaryReportByOnVoucherType")
        .header("X-Organization-ID", "3794")
        .queryParam("fromDate","2021-04-01")
        .queryParam("toDate","2024-12-31")
        .queryParam("voucherType","Sales")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)
  
  // reports/tdsandtcschallandetails
  val getreportstdsandtcschallandetails = scenario("GetReportsTDSandTCSChallansDetails")
    .exec(
      http("GetReportsTDSandTCSChallansDetails")
        .get("/reports/TDSandTCSChallansDetails")
        .header("X-Organization-ID", "3794")
        .queryParam("finYear","22023-04-01")
        .queryParam("dutyTaxType","TCS")
        .queryParam("residentialStatus","Resident")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

  // reports/tdsandtccompliancetrackerreport
  val getreportstdsandtccompliancetrackerreport = scenario("GetReportsTdsAndTcdComplianceTrackerReport")
    .exec(
      http("GetReportsTdsAndTcdComplianceTrackerReport")
        .get("/reports/TdsAndTcdComplianceTrackerReport")
        .header("X-Organization-ID", "3794")
        .queryParam("fromDate","2021-04-01")
        .queryParam("toDate","2024-12-31")
        .queryParam("dutyTaxType","TCS")
        .queryParam("residentialStatus","Non Resident")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

  // reports/transinsightssummarydatabyvouchertype
  val getreportstransinsightssummarydatabyvouchertype = scenario("GetReportsTransInsightsSummaryDataByVoucherType")
    .exec(
      http("GetReportsTransInsightsSummaryDataByVoucherType")
        .get("/reports/TransInsightsSummaryDataByVoucherType")
        .header("X-Organization-ID", "3794")
        .queryParam("fromDate","2021-04-01")
        .queryParam("toDate","2024-12-31")
        .queryParam("voucherType","Sales")
        .queryParam("frequencyType","Monthly")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

  // reports/transcationimpactonbalancesheet
  val getreportstranscationimpactonbalancesheet = scenario("GetReportsTransactionImpactOnBalanceSheet")
    .exec(
      http("GetReportsTransactionImpactOnBalanceSheet")
        .get("/reports/TransactionImpactOnBalanceSheet")
        .header("X-Organization-ID", "3525")
        .queryParam("voucherId","16060454")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

  // reports/transcationimpactonprofitandloss
  val getreportstranscationimpactonprofitandloss = scenario("GetReportsTransactionImpactOnProfitAndLoss")
    .exec(
      http("GetReportsTransactionImpactOnProfitAndLoss")
        .get("/reports/TransactionImpactOnProfitAndLoss")
        .header("X-Organization-ID", "3525")
        .queryParam("voucherId","16060454")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)
  
  // reports/transcationinsightssummarydata
  val getreportstranscationsinsightssummarydata = scenario("GetReportsTransactionInsightsSummaryData")
    .exec(
      http("GetReportsTransactionInsightsSummaryData")
        .get("/reports/TransactionInsightsSummaryData")
        .header("X-Organization-ID", "3525")
        .queryParam("fromDate","2021-04-01")
        .queryParam("toDate","2024-12-31")
        .queryParam("voucherType","Sales")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

  // reports/transcationsledgersimpactlistforbalancesheet
  val getreportstranscationsledgersimpactlistforbalancesheet = scenario("GetReportsTransactionLedgersImpactListForBalanceSheet")
    .exec(
      http("GetReportsTransactionLedgersImpactListForBalanceSheet")
        .get("/reports/TransactionLedgersImpactListForBalanceSheet")
        .header("X-Organization-ID", "3525")
        .queryParam("voucherId","16060454")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

  // reports/voucheraggregatesbyvouchertypeandfrequency
  val getreportsvoucheraggregatesbyvouchertypeandfrequencytype = scenario("GetReportsVoucherAggregatesByVoucherTypeAndFrequencyType")
    .exec(
      http("GetReportsVoucherAggregatesByVoucherTypeAndFrequencyType")
        .get("/reports/VoucherAggregatesByVoucherTypeAndFrequency")
        .header("X-Organization-ID", "3525")
        .queryParam("fromDate","2021-04-01")
        .queryParam("toDate","2024-12-31")
        .queryParam("voucherType","Sales")
        .queryParam("frequencyType","Monthly")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

  // reports/balancesheet
  val getreportsbalancesheet = scenario("GetReportsBalancesheet")
    .exec(
      http("GetReportsBalancesheet")
        .get("/reports/balanceSheet")
        .header("X-Organization-ID", "3252")  // Set the correct organization ID
        // .queryParam("orgId ", "3252")
        .queryParam("fromDate", "2023-04-01")
        .queryParam("toDate", "2024-09-11")        
        .queryParam("showCNCSeperately", "true")
        .queryParam("exchangeRate", "1")
        .queryParam("reportingUnit", "At%20Actuals")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

   // reports/chartofaccounts
  val getreportschartofaccounnts = scenario("GetReportsChartOfAccounts")
    .exec(
      http("GetReportsChartOfAccounts")
        .get("/reports/chartOfAccounts")
        .header("X-Organization-ID", "3252")  // Set the correct organization ID
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)





   
 setUp(
    // getdashboardgetdashboardcategories.inject(injectionProfile),
    // getdashboardgetalldashboardsworksheetsbyorgidanduserid.inject(injectionProfile),
    // getdashboardsbydashboardconfigurationbyid.inject(injectionProfile),
    // getdashboardsbycategoryid.inject(injectionProfile),
    // getdashboardsbygetdashboardworksheetbysheetid.inject(injectionProfile),
    // ----------------------reconcilation-------------------------------
    // getreconcialtionbankstatementbyledgerid.inject(injectionProfile),
    // getreconcialtionledgerstatementbyledgerid.inject(injectionProfile),
    // getreconcialtionledgerlistforbrs.inject(injectionProfile),
    // getreconcialtionmissingunbankstatementlistbyledgerid.inject(injectionProfile),
    // getreconcialtionbyreconcialtionstatementsummarybyledgerid.inject(injectionProfile),
    // -------------------------Ledger Reports-----------------------
    // getreportsbillrefvoucherdetailsbyledgeridandrefno.inject(injectionProfile),
    // getreportsbillpayableandreceivablelist.inject(injectionProfile),
    // getreportscashflowvoucherlistbyledgerid.inject(injectionProfile),
    // getreportsledgeraggregatesbreakupbyledgeridandvoucherid.inject(injectionProfile),
    // getreportsledgeraggregatesbreakupbyledgeridanddates.inject(injectionProfile),
    // getreportsledgerbillallocationlist.inject(injectionProfile),
    // getreportsledgerbillspayableandreceivablelistbyledgerid.inject(injectionProfile),
    // getreportsledgerbillspayableandreceivablelistbyledgeridwithoutdates.inject(injectionProfile),
    // getreportsledgerbillspayableandreceivablelistbyledgeridwithoutdates.inject(injectionProfile),
    // getreportsledgerclosingbalancebyledgeridanddates.inject(injectionProfile),
    // getreportsledgerenteriesbyvoucherid.inject(injectionProfile),
    // getreportsledgerwisebillspayableandreceivablelist.inject(injectionProfile),
    // getreportstrialbalanceforledgers.inject(injectionProfile),
    // getreportsgetallledgerswithclosingbalance.inject(injectionProfile),
    // getreportsgetClosingBalanceSummaryByLedgerId.inject(injectionProfile),
    // getreportsgetledgertranscartionsaggregatevalues.inject(injectionProfile),
    // getreportsgetledgertranscartionsbyledgerid.inject(injectionProfile),
    // ----------------------------reports-----------------------------
    // getreportscashflowinsights.inject(injectionProfile),
    // getreportsledgertranscationsbyvoucherids.inject(injectionProfile),
    // getreportsledgertranscationssummary.inject(injectionProfile),
    // getreportsledgertranscationsummarybyvouchertype.inject(injectionProfile),
    // getreportspfesicompliancetrackerreport.inject(injectionProfile),
    // getreportsrecurringtranscationsvouchertypelist.inject(injectionProfile),
    // getreportsstockiteminsightssummaryreportsonvouchertype.inject(injectionProfile),
    // getreportstdsandtcschallandetails.inject(injectionProfile),
    // getreportstdsandtccompliancetrackerreport.inject(injectionProfile),
    // getreportstransinsightssummarydatabyvouchertype.inject(injectionProfile),
    // getreportstranscationimpactonbalancesheet.inject(injectionProfile),
    // getreportstranscationimpactonprofitandloss.inject(injectionProfile),
    // getreportstranscationsinsightssummarydata.inject(injectionProfile),
    // getreportstranscationsledgersimpactlistforbalancesheet.inject(injectionProfile),
    // getreportsvoucheraggregatesbyvouchertypeandfrequencytype.inject(injectionProfile),
    getreportsbalancesheet.inject(injectionProfile),
    getreportschartofaccounnts.inject(injectionProfile)
  ).protocols(httpProtocol)

}