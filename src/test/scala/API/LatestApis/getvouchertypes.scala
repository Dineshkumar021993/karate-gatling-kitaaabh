package API

import io.gatling.core.Predef._
import io.gatling.http.Predef._

class VoucherTypes extends Simulation {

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

  // masters/vouchertypes
  val getmastersvouchertypes = scenario("GetMasterVoucherTypes")
    .exec(
      http("GetMasterVoucherTypes")
        .get("/finsightsorgandmastersmanagementapi/v1/masters/voucher-types")
        .header("X-Organization-ID","7252")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

  // vouchertypes   
  val getvouchertypes = scenario("GetVoucherTypes")
    .exec(
      http("GetVoucherTypes")
        .get("/finsightsorgandmastersmanagementapi/v1/voucher-types")
        .header("X-Organization-ID","7252")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

  // vouchertypes/chart-of-accounts
  val getvouchertypeschartofaccounts = scenario("GetVoucherTypesChartOfAccounts")
    .exec(
      http("GetVoucherTypesChartOfAccounts")
        .get("/finsightsorgandmastersmanagementapi/v1/voucher-types/chart-of-accounts")
        .header("X-Organization-ID","7252")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

    // /vouchertypes/check-unique/name/{name}
    val getvouchertypescheckuniquenamebyname = scenario("GetVoucherTypesCheckUniquenameByName")
    .exec(
      http("GetVoucherTypesCheckUniquenameByName")
        .get("/finsightsorgandmastersmanagementapi/v1/voucher-types/check-unique/name/Test%20Voucher%20Type")
        .header("X-Organization-ID","7252")
        .queryParam("name","Test Voucher Type")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

     // /vouchertypes/{voucher-id}
    val getvouchertypesbyvoucherid = scenario("GetVoucherTypesByVoucherId")
    .exec(
      http("GetVoucherTypesByVoucherId")
        .get("/finsightsorgandmastersmanagementapi/v1/voucher-types/16245986")
        .queryParam("voucherTypeID", "16245986") // 🔹 Fixed extra space in queryParam key
        .header("X-Organization-ID", "7336") //
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)
    
    // /vouchertypes/{voucher-id}/series
    val getvouchertypesbyvoucheridseries = scenario("GetVoucherTypesByVoucherIdSeries")
    .exec(
      http("GetVoucherTypesByVoucherIdSeries")
        .get("/finsightsorgandmastersmanagementapi/v1/voucher-types/350140/series")
        .queryParam("voucherTypeID", "350140") // 🔹 Fixed extra space in queryParam key
        .header("X-Organization-ID", "6680") //
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)
   
 setUp(
    getmastersvouchertypes.inject(injectionProfile),
    getvouchertypes.inject(injectionProfile),
    getvouchertypeschartofaccounts.inject(injectionProfile),
    getvouchertypescheckuniquenamebyname.inject(injectionProfile),
    getvouchertypesbyvoucherid.inject(injectionProfile),
    getvouchertypesbyvoucheridseries.inject(injectionProfile)

  ).protocols(httpProtocol)

}