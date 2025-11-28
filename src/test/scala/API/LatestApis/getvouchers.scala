package API

import io.gatling.core.Predef._
import io.gatling.http.Predef._

class Transcations extends Simulation {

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

  // autofill/vouchers/accounting/contras
  val getautofillvouchersaccountingcontras = scenario("GetAutofillVouchersAccountingContras")
    .exec(
      http("GetAutofillVouchersAccountingContras")
        .get("/finsightsorgandmastersmanagementapi/v1/autofill/vouchers/accounting/contras?voucherTypeID=12345677")
        .queryParam("voucherTypeID", "12345677") // 🔹 Fixed extra space in queryParam key
        .header("X-Organization-ID", "3514") // 🔹 Fixed extra space in queryParam key       
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

  // autofill/vouchers/accounting/contras/voucherid
  val getautofillvouchersaccountingcontrasvoucherid = scenario("GetAutofillVouchersAccountingContrasVoucherId") 
    .exec(
      http("GetAutofillVouchersAccountingContrasVoucherId")
        .get("/finsightsorgandmastersmanagementapi/v1/vouchers/accounting/contras/12345677")
        .header("X-Organization-ID", "3514") // 🔹 Fixed extra space in queryParam key
        .queryParam("voucherTypeID", "12345677") // 🔹 Fixed extra space in queryParam key
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

    // vouchers/accounting/creditnotes
     val getvouchersaccountingcreditnotes = scenario("GetVouchersAccountingCreditNotes")
    .exec(
      http("GetVouchersAccountingCreditNotes")
        .get("/finsightsorgandmastersmanagementapi/v1/autofill/vouchers/accounting/credit-notes?voucherTypeID=332402")
        .queryParam("voucherTypeID", "332402") // 🔹 Fixed extra space in queryParam key
        .header("X-Organization-ID", "6164") // 🔹 Fixed extra space in queryParam key       
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response 
    )
    .exec(session => logTestResult(session))
    .pause(5)

    // vouchers/accounting/creditnotes/{voucher-id}
     val getvouchersaccountingcreditnotesbyvoucherid = scenario("GetVouchersAccountingCreditNotesByVoucherId") 
     .exec(
      http("GetVouchersAccountingCreditNotesByVoucherId")
        .get("/finsightsorgandmastersmanagementapi/v1/vouchers/accounting/credit-notes/16245980")
        .header("X-Organization-ID", "6164") // 🔹 Fixed extra space in queryParam key
        .queryParam("voucherID", "16245980") // 🔹 Fixed extra space in queryParam key
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

    // vouchers/accounting/debitnotes
     val getvouchersaccountingdebitnotes = scenario("GetVouchersAccountingDebitNotes")
    .exec(
      http("GetVouchersAccountingDebitNotes")
        .get("/finsightsorgandmastersmanagementapi/v1/autofill/vouchers/accounting/debit-notes?voucherTypeID=332403")
        .queryParam("voucherTypeID", "332403") // 🔹 Fixed extra space in queryParam key
        .header("X-Organization-ID", "6164") // 🔹 Fixed extra space in queryParam key       
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

    // vouchers/accounting/debitnotes/{voucherid}
     val getvouchersaccountingdebitnotesvoucherid = scenario("GetVouchersAccountingDebitNotesVoucherId") 
    .exec(
      http("GetVouchersAccountingDebitNotesVoucherId")
        .get("/finsightsorgandmastersmanagementapi/v1/vouchers/accounting/debit-notes/15103841")
        .queryParam("voucherID", "15103841") // 🔹 Fixed extra space in queryParam key
        .header("X-Organization-ID", "6164") // 🔹 Fixed extra space in queryParam key       
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)
    
    // autofill/vouchers/accounting/journals
     val getautofillvouchersaccountingjournals = scenario("GetAutofillVouchersAccountingJournals")
    .exec(
      http("GetAutofillVouchersAccountingJournals")
        .get("/finsightsorgandmastersmanagementapi/v1/autofill/vouchers/accounting/journals?voucherTypeID=376492")
        .queryParam("voucherTypeID", "376492") // 🔹 Fixed extra space in queryParam key
        .header("X-Organization-ID", "7336") // 🔹 Fixed extra space in queryParam key       
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response 
    
    )
    .exec(session => logTestResult(session))
    .pause(5)


    // vouchers/accounting/journals/{voucherid}
     val getvouchersaccountingjournalsvoucherid = scenario("GetVouchersAccountingJournalsVoucherId")
    .exec(
      http("GetVouchersAccountingJournalsVoucherId")
        .get("/finsightsorgandmastersmanagementapi/v1/vouchers/accounting/journals/16245981")
        .queryParam("voucherID", "16245981") // 🔹 Fixed extra space in queryParam key
        .header("X-Organization-ID", "7336") // 🔹 Fixed extra space in queryParam key       
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    
    )
    .exec(session => logTestResult(session))
    .pause(5)

    // /autofill/vouchers/accounting/payments
    val getautofillvouchersaccountingpayments = scenario("GetAutofillVouchersAccountingPayments")
    .exec(
      http("GetAutofillVouchersAccountingPayments")
        .get("/finsightsorgandmastersmanagementapi/v1/autofill/vouchers/accounting/payments?voucherTypeID=376496")
        .queryParam("voucherTypeID", "376496") // 🔹 Fixed extra space in queryParam key
        .header("X-Organization-ID", "7336") // 🔹 Fixed extra space in queryParam key       
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response 
    
    )
    .exec(session => logTestResult(session))
    .pause(5)

    // vouchers/accounting/payments/export/{voucherid}
    val getvouchersaccountingpaymentsexportvoucherid = scenario("GetVouchersAccountingPaymentsExportVoucherId")
    .exec(
      http("GetVouchersAccountingPaymentsExportVoucherId")
        .get("/finsightsorgandmastersmanagementapi/v1/vouchers/accounting/payments/export/16245982")
        .queryParam("voucherID", "16245941") // 🔹 Fixed extra space in queryParam key
        .header("X-Organization-ID", "7336") // 🔹 Fixed extra space in queryParam key       
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response 
    
    )
    .exec(session => logTestResult(session))
    .pause(5)

    // vouchers/accounting/payments/{voucherid}
    val getvouchersaccountingpaymentsvoucherid = scenario("GetVouchersAccountingExportVoucherId")
    .exec(
      http("GetVouchersAccountingExportVoucherId")
        .get("/finsightsorgandmastersmanagementapi/v1/vouchers/accounting/payments/16245941")
        .queryParam("voucherID", "16245941") // 🔹 Fixed extra space in queryParam key
        .header("X-Organization-ID", "7336") // 🔹 Fixed extra space in queryParam key       
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response 
    
    )
    .exec(session => logTestResult(session))
    .pause(5)

    // vouchers/payments-expenses-report
    val getvoucherspaymentexpensesreport = scenario("GetVouchersPaymentsReports")
    .exec(
      http("GetVouchersPaymentsReports")
        .get("/finsightsorgandmastersmanagementapi/v1/vouchers/payments-expenses-report")
        .header("X-Organization-ID", "7336") // 🔹 Fixed extra space in queryParam key       
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response 
    
    )
    .exec(session => logTestResult(session))
    .pause(5)

    // autofill/vouchers/accounting/purchases
    val getautofillvouchersaccountingpurchases = scenario("GetAutofillVouchersAccountingPurchases")
    .exec(
      http("GetAutofillVouchersAccountingPurchases")
        .get("/finsightsorgandmastersmanagementapi/v1/autofill/vouchers/accounting/purchases?voucherTypeID=376499")
        .queryParam("voucherTypeID", "376499") // 🔹 Fixed extra space in queryParam key
        .header("X-Organization-ID", "7336") // 🔹 Fixed extra space in queryParam key       
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response 
    
    )
    .exec(session => logTestResult(session))
    .pause(5)

    // vouchers/accounting/purchases/master-data
    val getvouchersaccountingpurchasesmasterdata = scenario("GetVouchersAccountingPurchasesMasterData")
    .exec(
      http("GetVouchersAccountingPurchasesMasterData")
        .get("/finsightsorgandmastersmanagementapi/v1/vouchers/accounting/purchases/master-data")      
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response 
    
    )    
    .exec(session => logTestResult(session))
    .pause(5)

    // vouchers/accounting/purchases/{voucherid}
    val getvouchersaccountingpurchasesvoucherid = scenario("GetVouchersAccountingPurchasesVoucherId")
     .exec(
      http("GetVouchersAccountingPurchasesVoucherId")
        .get("/finsightsorgandmastersmanagementapi/v1/vouchers/accounting/purchases/16245982")      
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response 
    
    )    
    .exec(session => logTestResult(session))
    .pause(5)
    
    // autofill/vouchers/accounnting/receipts
     val getautofillvouchersaccountingreceipts = scenario("GetAutofillVouchersAccountingReceipts")
    .exec(
      http("GetAutofillVouchersAccountingReceipts")
        .get("/finsightsorgandmastersmanagementapi/v1/autofill/vouchers/accounting/receipts?voucherTypeID=16245983")
        .queryParam("voucherTypeID", "16245983") // 🔹 Fixed extra space in queryParam key
        .header("X-Organization-ID", "7336") // 🔹 Fixed extra space in queryParam key       
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response 
    
    )
    .exec(session => logTestResult(session))
    .pause(5)


    // vouchers/accounting/receipts/{voucherid}
    val getvouchersaccountingreceiptsvoucherid = scenario("GetVouchersAccountingReceiptsVoucherId")
    .exec(
      http("GetVouchersAccountingReceiptsVoucherId")
        .get("/finsightsorgandmastersmanagementapi/v1/vouchers/accounting/receipts/16245983")
        .queryParam("voucherID", "16245983") // 🔹 Fixed extra space in queryParam key
        .header("X-Organization-ID", "7336") // 🔹 Fixed extra space in queryParam key       
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response 
    
    )
    .exec(session => logTestResult(session))
    .pause(5)

    // autofill/vouchers/accounnting/sales
     val getautofillvouchersaccountingsales = scenario("GetAutofillVouchersAccountingSales")
    .exec(
      http("GetAutofillVouchersAccountingSales")
        .get("/finsightsorgandmastersmanagementapi/v1/autofill/vouchers/accounting/sales?voucherTypeID=376507")
        .queryParam("voucherTypeID", "376507") // 🔹 Fixed extra space in queryParam key
        .header("X-Organization-ID", "7336") // 🔹 Fixed extra space in queryParam key       
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

    // vouchers/accounting/sales/master-data
    val getvouchersaccountingsalesmasterdata = scenario("GetVouchersAccountingSalesMasterData")
    .exec(
      http("GetVouchersAccountingSalesMasterData")
        .get("/finsightsorgandmastersmanagementapi/v1/vouchers/accounting/sales/master-data")      
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response 
    
    )    
    .exec(session => logTestResult(session))
    .pause(5)

    // vouchers/accounting/sales/{voucherid}
    val getvouchersaccountingsalesvoucherid = scenario("GetVouchersAccountingSalesVoucherId")
    .exec(
      http("GetVouchersAccountingSalesVoucherId")
        .get("/finsightsorgandmastersmanagementapi/v1/vouchers/accounting/sales/16245984")
        .queryParam("voucherID", "16245984") // 🔹 Fixed extra space in queryParam key
        .header("X-Organization-ID", "7336") // 🔹 Fixed extra space in queryParam key       
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response 
    
    )
    .exec(session => logTestResult(session))
    .pause(5)

    // vouchers/accounting/salesorder-sales/{voucherid}
    val getvouchersaccountingsalesordersalesvoucherid = scenario("GetVouchersAccountingSalesOrdersalesVoucherId")
    .exec(
      http("GetVouchersAccountingSalesOrdersalesVoucherId")
        .get("/finsightsorgandmastersmanagementapi/v1/vouchers/accounting/salesorder-saless/16245984")
        .queryParam("voucherID", "16245984") // 🔹 Fixed extra space in queryParam key
        .header("X-Organization-ID", "7336") // 🔹 Fixed extra space in queryParam key       
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response 
    
    )
    .exec(session => logTestResult(session))
    .pause(5)




    setUp(
    getautofillvouchersaccountingcontras.inject(injectionProfile),
    getautofillvouchersaccountingcontrasvoucherid.inject(injectionProfile),
    getvouchersaccountingcreditnotes.inject(injectionProfile),
    getvouchersaccountingcreditnotesbyvoucherid.inject(injectionProfile),
    getvouchersaccountingdebitnotes.inject(injectionProfile),
    getvouchersaccountingdebitnotesvoucherid.inject(injectionProfile),
    getautofillvouchersaccountingjournals.inject(injectionProfile),
    getvouchersaccountingjournalsvoucherid.inject(injectionProfile),
    getautofillvouchersaccountingpayments.inject(injectionProfile),
    getvouchersaccountingpaymentsexportvoucherid.inject(injectionProfile),
    getvouchersaccountingpaymentsvoucherid.inject(injectionProfile),
    getvoucherspaymentexpensesreport.inject(injectionProfile),
    getautofillvouchersaccountingpurchases.inject(injectionProfile),
    getvouchersaccountingpurchasesmasterdata.inject(injectionProfile),
    getvouchersaccountingpurchasesvoucherid.inject(injectionProfile),
    getautofillvouchersaccountingreceipts.inject(injectionProfile),
    getvouchersaccountingreceiptsvoucherid.inject(injectionProfile),
    getautofillvouchersaccountingsales.inject(injectionProfile),
    getvouchersaccountingsalesmasterdata.inject(injectionProfile),
    getvouchersaccountingsalesvoucherid.inject(injectionProfile),
    getvouchersaccountingsalesordersalesvoucherid.inject(injectionProfile)
    ).protocols(httpProtocol)
}