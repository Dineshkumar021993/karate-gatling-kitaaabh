package API

import io.gatling.core.Predef._
import io.gatling.http.Predef._

class Transcations1 extends Simulation {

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

  // autofill/vouchers/costtrackingids
  val getautofillvoucherscosttrackingids = scenario("GetAutofillVouchersAccountingCostTrackingIDs")
    .exec(
      http("GetAutofillVouchersAccountingCostTrackingIDs")
        .get("/finsightsorgandmastersmanagementapi/v1/autofill/vouchers/cost-tracking-ids?stockItemID=12345678")
        .queryParam("stockItemID", "12345678") // 🔹 Fixed extra space in queryParam key
        .header("X-Organization-ID", "3514") // 🔹 Fixed extra space in queryParam key       
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)
  
  
  // autofill/vouchers/inventory/delivery-notes
  val getautofillvouchersInventorydeliverynotes = scenario("GetAutofillVouchersInventoryDeliveryNotes")
    .exec(
      http("GetAutofillVouchersInventoryDeliveryNotes")
        .get("/finsightsorgandmastersmanagementapi/v1/autofill/vouchers/inventory/delivery-notes?voucherTypeID=16245986")
        .queryParam("voucherTypeID", "16245986") // 🔹 Fixed extra space in queryParam key
        .header("X-Organization-ID", "7336") // 🔹 Fixed extra space in queryParam key       
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)
  
  // vouchers/inventory/deliverynotes/voucherid
  val getvouchersinventorydeliverynotesvoucherid = scenario("GetVouchersInventoryDeliveryNotesVoucherID")
    .exec(
      http("GetVouchersInventoryDeliveryNotesVoucherID")
        .get("/finsightsorgandmastersmanagementapi/v1/vouchers/inventory/delivery-notes/16245986")
        .queryParam("voucherTypeID", "16245986") // 🔹 Fixed extra space in queryParam key
        .header("X-Organization-ID", "7336") // 🔹 Fixed extra space in queryParam key       
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

  // autofill/vouchers/inventory/intergodowntransfer
  val getautofillvouchersInventoryintergodowntransfer = scenario("GetAutofillVouchersInventoryIntergodownTransfer")
    .exec(
      http("GetAutofillVouchersInventoryIntergodownTransfer")
        .get("/finsightsorgandmastersmanagementapi/v1/autofill/vouchers/inventory/inter-godown-transfer?voucherTypeID=376489")
        .queryParam("voucherTypeID", "376489") // 🔹 Fixed extra space in queryParam key
        .header("X-Organization-ID", "7336") // 🔹 Fixed extra space in queryParam key       
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)
  
  // vouchers/inventory/intergodowntranfer/voucherid
  val getvouchersinventoryintergodowntranfervoucherid = scenario("GetVouchersInventoryInterGodownTranferVoucherID")
    .exec(
      http("GetVouchersInventoryInterGodownTranferVoucherID")
        .get("/finsightsorgandmastersmanagementapi/v1/vouchers/inventory/inter-godown-transfer/16245986")
        .queryParam("voucherID", "16245986") // 🔹 Fixed extra space in queryParam key
        .header("X-Organization-ID", "7336") // 🔹 Fixed extra space in queryParam key       
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)
  
  
   // autofill/vouchers/inventory/manufacturing journal
  val getautofillvouchersInventorymanufacturingjournal = scenario("GetAutofillVouchersInventoryManufacturingJournal")
    .exec(
      http("GetAutofillVouchersInventoryManufacturingJournal")
        .get("/finsightsorgandmastersmanagementapi/v1/autofill/vouchers/inventory/manufacturing-journal?voucherTypeID=376510")
        .queryParam("voucherTypeID", "376510") // 🔹 Fixed extra space in queryParam key
        .header("X-Organization-ID", "7336") // 🔹 Fixed extra space in queryParam key       
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)
  
  // vouchers/inventory/manufacturingjournal/voucherid
  val getvouchersinventorymanufacturingjournalvoucherid = scenario("GetVouchersInventoryManufacturingJournalVoucherID")
    .exec(
      http("GetVouchersInventoryManufacturingJournalVoucherID")
        .get("/finsightsorgandmastersmanagementapi/v1/vouchers/inventory/manufacturing-journal/16245987")
        .queryParam("voucherID", "16245987") // 🔹 Fixed extra space in queryParam key
        .header("X-Organization-ID", "7336") // 🔹 Fixed extra space in queryParam key       
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)
  
  // autofill/vouchers/inventory/physicalstocks
  val getautofillvouchersInventoryphysicalstocks = scenario("GetAutofillVouchersInventoryPhysicalStocks")
    .exec(
      http("GetAutofillVouchersInventoryPhysicalStocks")
        .get("/finsightsorgandmastersmanagementapi/v1/autofill/vouchers/inventory/physical-stocks?voucherTypeID=376498")
        .queryParam("voucherTypeID", "376498") // 🔹 Fixed extra space in queryParam key
        .header("X-Organization-ID", "7336") // 🔹 Fixed extra space in queryParam key       
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)
  
  // vouchers/inventory/physicalstocks/voucherid
  val getvouchersinventoryphysicalstocksvoucherid = scenario("GetVouchersInventoryPhysicalStocksVoucherID")
    .exec(
      http("GetVouchersInventoryPhysicalStocksVoucherID")
        .get("/finsightsorgandmastersmanagementapi/v1/vouchers/inventory/physical-stocks/16245988")
        .queryParam("voucherID", "16245988") // 🔹 Fixed extra space in queryParam key
        .header("X-Organization-ID", "7336") // 🔹 Fixed extra space in queryParam key       
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)
  
  // autofill/vouchers/inventory/purchaseorders
  val getautofillvouchersInventorypurchaseorders = scenario("GetAutofillVouchersInventoryPurchaseOrders")
    .exec(
      http("GetAutofillVouchersInventoryPurchaseOrders")
        .get("/finsightsorgandmastersmanagementapi/v1/autofill/vouchers/inventory/purchase-orders?voucherTypeID=376500")
        .queryParam("voucherTypeID", "376500") // 🔹 Fixed extra space in queryParam key
        .header("X-Organization-ID", "7336") // 🔹 Fixed extra space in queryParam key       
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )    
    .exec(session => logTestResult(session))
    .pause(5)
  
  // vouchers/inventory/purchaseorders/voucherid
  val getvouchersinventorypurchaseordersvoucherid = scenario("GetVouchersInventoryPurchaseOrdersVoucherID")
    .exec(
      http("GetVouchersInventoryPurchaseOrdersVoucherID")
        .get("/finsightsorgandmastersmanagementapi/v1/vouchers/inventory/purchase-orders/16245989")
        .queryParam("voucherID", "16245989") // 🔹 Fixed extra space in queryParam key
        .header("X-Organization-ID", "7336") // 🔹 Fixed extra space in queryParam key       
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

    // autofill/vouchers/inventory/receiptnotes
  val getautofillvouchersInventoryreceiptnotes = scenario("GetAutofillVouchersInventoryReceiptNotes")
    .exec(
      http("GetAutofillVouchersInventoryReceiptNotes")
        .get("/finsightsorgandmastersmanagementapi/v1/autofill/vouchers/inventory/receipt-notes?voucherTypeID=376503")
        .queryParam("voucherTypeID", "376503") // 🔹 Fixed extra space in queryParam key
        .header("X-Organization-ID", "7336") // 🔹 Fixed extra space in queryParam key       
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)
  
  // vouchers/inventory/receiptnotes/voucherid
  val getvouchersinventoryreceiptnotessvoucherid = scenario("GetVouchersInventoryReceiptNotesVoucherID")
    .exec(
      http("GetVouchersInventoryReceiptNotesVoucherID")
        .get("/finsightsorgandmastersmanagementapi/v1/vouchers/inventory/receipt-notes/16245990")
        .queryParam("voucherID", "16245990") // 🔹 Fixed extra space in queryParam key
        .header("X-Organization-ID", "7336") // 🔹 Fixed extra space in queryParam key       
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)
  
   // autofill/vouchers/inventory/rejectionsin
  val getautofillvouchersInventoryrejectionsin = scenario("GetAutofillVouchersInventoryRejectionsIn")
    .exec(
      http("GetAutofillVouchersInventoryRejectionsIn")
        .get("/finsightsorgandmastersmanagementapi/v1/autofill/vouchers/inventory/rejections-in?voucherTypeID=376504")
        .queryParam("voucherTypeID", "376504") // 🔹 Fixed extra space in queryParam key
        .header("X-Organization-ID", "7336") // 🔹 Fixed extra space in queryParam key       
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)
  
  // vouchers/inventory/receiptnotes/voucherid
  val getvouchersinventoryrejectioninvoucherid = scenario("GetVouchersInventoryRejectionInVoucherID")
    .exec(
      http("GetVouchersInventoryRejectionInVoucherID")
        .get("/finsightsorgandmastersmanagementapi/v1/vouchers/inventory/rejections-in/16245991")
        .queryParam("voucherID", "16245991") // 🔹 Fixed extra space in queryParam key
        .header("X-Organization-ID", "7336") // 🔹 Fixed extra space in queryParam key       
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

    // autofill/vouchers/inventory/salesorder
  val getautofillvouchersInventorysalesorder = scenario("GetAutofillVouchersInventorySalesOrder")
    .exec(
      http("GetAutofillVouchersInventorySalesOrder")
        .get("/finsightsorgandmastersmanagementapi/v1/autofill/vouchers/inventory/sales-orders?voucherTypeID=376508")
        .queryParam("voucherTypeID", "376508") // 🔹 Fixed extra space in queryParam key
        .header("X-Organization-ID", "7336") // 🔹 Fixed extra space in queryParam key       
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)
  
  // vouchers/inventory/salesorder/voucherid
  val getvouchersinventorysalesordervoucherid = scenario("GetVouchersInventorySalesOrderVoucherID")
    .exec(
      http("GetVouchersInventorySalesOrderVoucherID")
        .get("/finsightsorgandmastersmanagementapi/v1/vouchers/inventory/sales-orders/16245992")
        .queryParam("voucherID", "16245992") // 🔹 Fixed extra space in queryParam key
        .header("X-Organization-ID", "7336") // 🔹 Fixed extra space in queryParam key       
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

    // autofill/vouchers/inventory/stockconversionjournal
  val getautofillvouchersInventorystockconversionjournal = scenario("GetAutofillVouchersInventoryStockConversionJournal")
    .exec(
      http("GetAutofillVouchersInventoryStockConversionJournal")
        .get("/finsightsorgandmastersmanagementapi/v1/autofill/vouchers/inventory/stock-conversion-journal?voucherTypeID=376509")
        .queryParam("voucherTypeID", "376509") // 🔹 Fixed extra space in queryParam key
        .header("X-Organization-ID", "7336") // 🔹 Fixed extra space in queryParam key       
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)
  
  // vouchers/inventory/stockconversionjournal/voucherid
  val getvouchersinventorystockconversionjournalvoucherid = scenario("GetVouchersInventoryStockConversionJournalVoucherID")
    .exec(
      http("GetVouchersInventoryStockConversionJournalVoucherID")
        .get("/finsightsorgandmastersmanagementapi/v1/vouchers/inventory/stock-conversion-journal/16245993")
        .queryParam("voucherID", "16245993") // 🔹 Fixed extra space in queryParam key
        .header("X-Organization-ID", "7336") // 🔹 Fixed extra space in queryParam key       
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)
  
    // -------------------------vouchers-pending------------------------
     // autofill/vouchers/inventory/pending-delivery-notes
  val getautofillvouchersInventorypendingdeliverynotes = scenario("GetAutofillVouchersInventoryPendingDeliveryNotes")
    .exec(
      http("GetAutofillVouchersInventoryPendingDeliveryNotes")
        .get("/finsightsorgandmastersmanagementapi/v1/autofill/vouchers/pending-delivery-notes")
        .header("X-Organization-ID", "7336") // 🔹 Fixed extra space in queryParam key       
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)
  
   // autofill/vouchers/inventory/pending-purchase-orders
  val getautofillvouchersInventorypendingprchaseorders = scenario("GetAutofillVouchersInventoryPendingPurchaseOrders")
    .exec(
      http("GetAutofillVouchersInventoryPendingPurchaseOrders")
        .get("/finsightsorgandmastersmanagementapi/v1/autofill/vouchers/pending-purchase-orders")
        .header("X-Organization-ID", "7336") // 🔹 Fixed extra space in queryParam key       
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

    // autofill/vouchers/inventory/pending-purchases
  val getautofillvouchersInventorypendingprchases = scenario("GetAutofillVouchersInventoryPendingPurchases")
    .exec(
      http("GetAutofillVouchersInventoryPendingPurchases")
        .get("/finsightsorgandmastersmanagementapi/v1/autofill/vouchers/pending-purchases")
        .header("X-Organization-ID", "7336") // 🔹 Fixed extra space in queryParam key       
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

    // autofill/vouchers/inventory/pending-receipt-notes
  val getautofillvouchersInventorypendingreceiptnotes = scenario("GetAutofillVouchersInventoryPendingReceiptNotes")
    .exec(
      http("GetAutofillVouchersInventoryPendingReceiptNotes")
        .get("/finsightsorgandmastersmanagementapi/v1/autofill/vouchers/pending-receipt-notes")
        .header("X-Organization-ID", "7336") // 🔹 Fixed extra space in queryParam key       
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

    // autofill/vouchers/inventory/pending-sales
  val getautofillvouchersInventorypendingsales = scenario("GetAutofillVouchersInventoryPendingSales")
    .exec(
      http("GetAutofillVouchersInventoryPendingSales")
        .get("/finsightsorgandmastersmanagementapi/v1/autofill/vouchers/pending-sales")
        .header("X-Organization-ID", "7336") // 🔹 Fixed extra space in queryParam key       
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

  // autofill/vouchers/inventory/pending-sales-orders
  val getautofillvouchersInventorypendingsalesorders = scenario("GetAutofillVouchersInventoryPendingSalesOrders")
    .exec(
      http("GetAutofillVouchersInventoryPendingSalesOrders")
        .get("//finsightsorgandmastersmanagementapi/v1/autofill/vouchers/pending-sales-orders")
        .header("X-Organization-ID", "7336") // 🔹 Fixed extra space in queryParam key       
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)



  // bunexample/id
  val getbunexamplebyid = scenario("GetBunExampleByID")
    .exec(
      http("GetBunExampleByID")
        .get("/finsightsorgandmastersmanagementapi/v1/bunexample/3908760")
        .header("X-Organization-ID", "7336") // 🔹 Fixed extra space in queryParam key      
        .queryParam("id", "3908760") 
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

  // /test
  val gettest = scenario("GetTest")
    .exec(
      http("GetTest")
        .get("/finsightsorgandmastersmanagementapi/v1/test")
        .header("X-Organization-ID", "7336") // 🔹 Fixed extra space in queryParam key      
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)


  // -----------------------Cost Centres - Cost Categories-----------------------

   // /cost-categories
  val getcostcategories = scenario("GetCostCategories")
    .exec(
      http("GetCostCategories")
        .get("/finsightsorgandmastersmanagementapi/v1/cost-categories")
        .header("X-Organization-ID", "7336") // 🔹 Fixed extra space in queryParam key      
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

    // /cost-categories/chart-of-accounts
  val getcostcategorieschartofaccounts = scenario("GetCostCategoriesChartOfAccounts")
    .exec(
      http("GetCostCategoriesChartOfAccounts")
        .get("/finsightsorgandmastersmanagementapi/v1/cost-categories/chart-of-accounts")
        .header("X-Organization-ID", "7336") // 🔹 Fixed extra space in queryParam key      
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)
  
  // /cost-categories/check-unique/alias/{alias}
  val getcostcategoriescheckuniquealiasbyalias = scenario("GetCostCategoriesCheckUniqueAliasByAlias")
    .exec(
      http("GetCostCategoriesCheckUniqueAliasByAlias")
        .get("/finsightsorgandmastersmanagementapi/v1/cost-categories/check-unique/alias/alias")
        .header("X-Organization-ID", "7336") // 🔹 Fixed extra space in queryParam key      
        .queryParam("alias", "cost")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

    // cost-categories/tree
    val getcostcategoriestree = scenario("GetCostCategoriesTree")
    .exec(
      http("GetCostCategoriesTree")
        .get("/finsightsorgandmastersmanagementapi/v1/cost-categories/tree")
        .header("X-Organization-ID", "7336") // 🔹 Fixed extra space in queryParam key      
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

    // /cost-categories/check-unique/name/{name}
    val getcostcategoriescheckuniquenamebyname = scenario("GetCostCategoriesCheckUniqueNameByName")
    .exec(
      http("GetCostCategoriesCheckUniqueNameByName")
        .get("/finsightsorgandmastersmanagementapi/v1/cost-centers/check-unique/name/indian%20costcentre1")
        .header("X-Organization-ID", "7336") // 🔹 Fixed extra space in queryParam key     
        .queryParam("name", "indian costcentre1") 
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

    // /cost-categories/{center ID}/summaries
    val getcostcategoriescenteridsummaries = scenario("GetCostCategoriesCenterIDSummaries")
    .exec(
      http("GetCostCategoriesCenterIDSummaries")
        .get("/finsightsorgandmastersmanagementapi/v1/cost-centers/369515/summaries")
        .header("X-Organization-ID", "7336") // 🔹 Fixed extra space in queryParam key     
        .queryParam("centerID", "369515") 
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

    // /cost-categories/{center ID}/transcations
    val getcostcategoriescenteridtranscations = scenario("GetCostCategoriesCenterIDTranscations")
    .exec(
      http("GetCostCategoriesCenterIDTranscations")
        .get("/finsightsorgandmastersmanagementapi/v1/cost-centers/369515/transactions")
        .header("X-Organization-ID", "7336") // 🔹 Fixed extra space in queryParam key     
        .queryParam("centerID", "369515") 
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

   //cost center classes
   val getcostcenterclasses = scenario("GetCostCenterClasses")
    .exec(
      http("GetCostCenterClasses")
        .get("/finsightsorgandmastersmanagementapi/v1/cost-center-classes")
        .header("X-Organization-ID", "7336") // 🔹 Fixed extra space in queryParam key     
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

    //cost center classes/bare -bones
   val getcostcenterclassesbarebones = scenario("GetCostCenterClassesBareBones")
    .exec(
      http("GetCostCenterClassesBareBones")
        .get("/finsightsorgandmastersmanagementapi/v1/cost-center-classes/bare-bones")
        .header("X-Organization-ID", "7336") // 🔹 Fixed extra space in queryParam key     
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

    //Cost Center classes/cheque-unique/name/{name}
   val getcostcenterclasseschequeuniquenamebyname = scenario("GetCostCenterClassesCheckUniqueNameByName")
    .exec(
      http("GetCostCenterClassesCheckUniqueNameByName")
        .get("/finsightsorgandmastersmanagementapi/v1/cost-center-classes/check-unique/name/classses")
        .header("X-Organization-ID", "7336") // 🔹 Fixed extra space in queryParam key     
        .queryParam("name", "classses") 
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

    //cost center classes/grid-tree
    val getcostcenterclassesgridtree = scenario("GetCostCenterClassesGridTree")
    .exec(
      http("GetCostCenterClassesGridTree")
        .get("/finsightsorgandmastersmanagementapi/v1/cost-center-classes/grid-tree")
        .header("X-Organization-ID", "7336") // 🔹 Fixed extra space in queryParam key     
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

    //cost center classes/{cost center class ID}
    val getcostcenterclassesbycostcenterclassid = scenario("GetCostCenterClassesByCostCenterClassID")
    .exec(
      http("GetCostCenterClassesByCostCenterClassID")
        .get("/finsightsorgandmastersmanagementapi/v1/cost-center-classes/27925")
        .header("X-Organization-ID", "7336") // 🔹 Fixed extra space in queryParam key     
        .queryParam("costCenterClassID", "27925") 
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)


    setUp(
    // getautofillvoucherscosttrackingids.inject(injectionProfile),
    // getautofillvouchersInventorydeliverynotes.inject(injectionProfile),
    // getvouchersinventorydeliverynotesvoucherid.inject(injectionProfile),
    // getautofillvouchersInventoryintergodowntransfer.inject(injectionProfile),
    // getvouchersinventoryintergodowntranfervoucherid.inject(injectionProfile),
    // getautofillvouchersInventorymanufacturingjournal.inject(injectionProfile),
    // getvouchersinventorymanufacturingjournalvoucherid.inject(injectionProfile),
    // getautofillvouchersInventoryphysicalstocks.inject(injectionProfile),
    // getvouchersinventoryphysicalstocksvoucherid.inject(injectionProfile),
    // getautofillvouchersInventorypurchaseorders.inject(injectionProfile),
    // getvouchersinventorypurchaseordersvoucherid.inject(injectionProfile),
    // getautofillvouchersInventoryreceiptnotes.inject(injectionProfile),
    // getvouchersinventoryreceiptnotessvoucherid.inject(injectionProfile),
    // getautofillvouchersInventoryrejectionsin.inject(injectionProfile),
    // getvouchersinventoryrejectioninvoucherid.inject(injectionProfile),
    // getautofillvouchersInventorysalesorder.inject(injectionProfile),
    // getvouchersinventorysalesordervoucherid.inject(injectionProfile),
    // getautofillvouchersInventorystockconversionjournal.inject(injectionProfile),
    // getvouchersinventorystockconversionjournalvoucherid.inject(injectionProfile),
    // getautofillvouchersInventorypendingdeliverynotes.inject(injectionProfile),
    // getautofillvouchersInventorypendingprchaseorders.inject(injectionProfile),
    // getautofillvouchersInventorypendingprchases.inject(injectionProfile),
    // getautofillvouchersInventorypendingreceiptnotes.inject(injectionProfile),
    // getautofillvouchersInventorypendingsales.inject(injectionProfile),
    // getautofillvouchersInventorypendingsalesorders.inject(injectionProfile),
    getbunexamplebyid.inject(injectionProfile),
    gettest.inject(injectionProfile),
    getcostcategories.inject(injectionProfile),
    getcostcategorieschartofaccounts.inject(injectionProfile),
    getcostcategoriescheckuniquealiasbyalias.inject(injectionProfile),
    getcostcategoriestree.inject(injectionProfile),
    getcostcategoriescheckuniquenamebyname.inject(injectionProfile),
    getcostcategoriescenteridsummaries.inject(injectionProfile),
    getcostcategoriescenteridtranscations.inject(injectionProfile),
    getcostcenterclasses.inject(injectionProfile),
    getcostcenterclassesbarebones.inject(injectionProfile),
    getcostcenterclasseschequeuniquenamebyname.inject(injectionProfile),
    getcostcenterclassesgridtree.inject(injectionProfile),
    getcostcenterclassesbycostcenterclassid.inject(injectionProfile)
    ).protocols(httpProtocol)
}