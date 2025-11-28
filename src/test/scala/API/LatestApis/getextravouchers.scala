package API

import io.gatling.core.Predef._
import io.gatling.http.Predef._

class RemainingVouchers extends Simulation {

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

  // autofill/vouchers/gst-analysis/place-of-supply
  val getautofillvouchersgstanalysisplaceofsupply = scenario("GetAutoFillVouchersGSTAnalysisPlaceOfSupply")
    .exec(
      http("GetAutoFillVouchersGSTAnalysisPlaceOfSupply")
        .get("/finsightsorgandmastersmanagementapi/v1/autofill/vouchers/gst-analysis/place-of-supply")
        .queryParam("determinationOfInterstateOrIntrastate", "Intra State Only")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)
  
  // autofill/vouchers/gst-analysis/return-periods
  val getautofillvouchersgstanalysisreturnperiods = scenario("GetAutoFillVouchersGSTAnalysisReturnPeriods")
    .exec(
      http("GetAutoFillVouchersGSTAnalysisReturnPeriods")
        .get("/finsightsorgandmastersmanagementapi/v1/autofill/vouchers/gst-analysis/return-periods")
        .header("X-Organization-ID", "7336")
        .queryParam("date", "2024-03-31")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

    // autofill/vouchers/items
  val getautofillvouchersitems = scenario("GetAutoFillVouchersItems")
    .exec(
      http("GetAutoFillVouchersItems")
        .get("/finsightsorgandmastersmanagementapi/v1/autofill/vouchers/items")
        .header("X-Organization-ID", "7336")
        .queryParam("fieldName", "lOTCostRevenueID")
        .queryParam("stockItemID", "636207")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

    // autofill/vouchers/transporters
  val getautofillvoucherstransporters = scenario("GetAutoFillVouchersTransporters")
    .exec(
      http("GetAutoFillVouchersTransporters")
        .get("/finsightsorgandmastersmanagementapi/v1/autofill/vouchers/transporters")
        .header("X-Organization-ID", "7336")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

    // autofill/vouchers/unit-price
  val getautofillvouchersunitprice = scenario("GetAutoFillVouchersUnitPrice")
    .exec(
      http("GetAutoFillVouchersUnitPrice")
        .get("/finsightsorgandmastersmanagementapi/v1/autofill/vouchers/unit-price")
        .header("X-Organization-ID", "6680")
        .queryParam("preferenceOrder", "MRP,Standard Rates,Price List")
        .queryParam("voucherType", "Purchase")
        .queryParam("date", "2024-01-01")
        .queryParam("stockItemID", "565353")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

   
    // autofill/vouchers/voucher-types/{voucherid}/series/{seriesid}/voucher-number
  val getautofillvouchervouchertypesvoucheridseriesseriesidvouchernumber = scenario("GetAutoFillVouchersVoucherTypesVoucherIDSeriesIDVoucherNumber")
    .exec(
      http("GetAutoFillVouchersVoucherTypesVoucherIDSeriesIDVoucherNumber")
        .get("/finsightsorgandmastersmanagementapi/v1/autofill/vouchers/voucher-types/0/series/0/voucher-number")
        .header("X-Organization-ID", "6680")
        .queryParam("voucherTypeID", "350140")
        .queryParam("seriesID", "376164")
        .queryParam("voucherID", "0")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

    // autofill/{stockitemid}/batches
    val getautofillstockitenidbatches = scenario("GetAutoFillStockItemIDBatches")
    .exec(
      http("GetAutoFillStockItemIDBatches")
        .get("/finsightsorgandmastersmanagementapi/v1/autofill/stockitemid/batches")
        .header("X-Organization-ID", "6680")
        .queryParam("stockItemID", "565353")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

    // autofill/{stockitemid}/godowns
    val getautofillstockitemidgodowns = scenario("GetAutoFillStockItemIDGodowns")
    .exec(
      http("GetAutoFillStockItemIDGodowns")
        .get("/finsightsorgandmastersmanagementapi/v1/autofill/stockitemid/godowns")
        .header("X-Organization-ID", "6680")
        .queryParam("stockItemID", "565353")
        .queryParam("applicableDate","2024-01-01")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

    // pincodes/distance
    val getpincodesdistance = scenario("GetPincodesDistance")
    .exec(
      http("GetPincodesDistance")
        .get("/finsightsorgandmastersmanagementapi/v1/pincodes/distance")        
        .queryParam("from", "531002")
        .queryParam("to","533101")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

    // /vouchers
     val getvouchers = scenario("GetVouchers")
    .exec(
      http("GetVouchers")
        .get("/finsightsorgandmastersmanagementapi/v1/vouchers")   
        .header("X-Organization-ID", "6680")     
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

    // vouchers/ledgersselectionlist/{vouchertype}/{selectiontype}
    val getvouchersselectionlistvouchertypeselectiontype = scenario("GetVouchersSelectionListVoucherTypeSelectionType")
    .exec(
      http("GetVouchersSelectionListVoucherTypeSelectionType")
        .get("/finsightsorgandmastersmanagementapi/v1/vouchers/ledgerSelectionList/Purchase/undefined")
        .header("X-Organization-ID", "7336")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

     // vouchers/statistics
    val getvouchersstatstics = scenario("GetVouchersStatistics")
    .exec(
      http("GetVouchersStatistics")
        .get("/finsightsorgandmastersmanagementapi/v1/vouchers/statistics")
        .header("X-Organization-ID", "7336")
        .queryParam("orgID", "7336")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

     // vouchers/voucher-types/{voucherTpeID}/series/{seriesID}/cheque-unique/voucher-num/{voucher-num}
    val getvouchersvouchertypesvouchertypeidseriesseriesidchequeuniquevouchernumvouchernum = scenario("GetVouchersVoucherTypesVoucherTypeIDSeriesIDChequeUniqueVoucherNumVoucherNum")
    .exec(
      http("GetVouchersVoucherTypesVoucherTypeIDSeriesIDChequeUniqueVoucherNumVoucherNum")
        .get("/finsightsorgandmastersmanagementapi/v1/vouchers/voucher-types/376507/series/376164/check-unique/voucher-num/003")
        .header("X-Organization-ID", "7336")
        .queryParam("seriesID ", "376164")
        .queryParam("voucherTypeID", "376507")
        .queryParam("voucherDate", "2024-01-01")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)


 setUp(
    getautofillvouchersgstanalysisplaceofsupply.inject(injectionProfile),
    getautofillvouchersgstanalysisreturnperiods.inject(injectionProfile),
    getautofillvouchersitems.inject(injectionProfile),
    getautofillvoucherstransporters.inject(injectionProfile),
    getautofillvouchersunitprice.inject(injectionProfile),
    getautofillvouchervouchertypesvoucheridseriesseriesidvouchernumber.inject(injectionProfile),
    getautofillstockitenidbatches.inject(injectionProfile),
    getautofillstockitemidgodowns.inject(injectionProfile),
    getpincodesdistance.inject(injectionProfile),
    getvouchers.inject(injectionProfile),
    getvouchersselectionlistvouchertypeselectiontype.inject(injectionProfile),
    getvouchersstatstics.inject(injectionProfile),
    getvouchersvouchertypesvouchertypeidseriesseriesidchequeuniquevouchernumvouchernum.inject(injectionProfile)
   

  ).protocols(httpProtocol)

}