package API

import io.gatling.core.Predef._
import io.gatling.http.Predef._

class Statutory extends Simulation {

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

  // statutory/gst-groups
  val getstatutorygstgroups = scenario("GetStatutoryGstGroups")
    .exec(
      http("GetStatutoryGstGroups")
        .get("/finsightsorgandmastersmanagementapi/v1/statutory/gst-groups")
        .header("X-Organization-ID", "7393")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

  // statutory/gst-groups/check-unique/name/{name}
  val getstatutorygstgroupscheckuniquenamebyname = scenario("GetStatutoryGstGroupsCheckUniquenameByName")
    .exec(
      http("GetStatutoryGstGroupsCheckUniquenameByName")
        .get("/finsightsorgandmastersmanagementapi/v1/statutory/gst-groups/check-unique/name/Test%20GST%20Group%20Name")
        .header("X-Organization-ID", "7393")
        .queryParam("name","Test GST Group Name")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)
   
  // statutory/master-data
  val getstatutorymasterdata = scenario("GetStatutoryMasterData")
    .exec(
      http("GetStatutoryMasterData")
        .get("/finsightsorgandmastersmanagementapi/v1/statutory/gst-groups/master-data")        
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)
    
  // statutory/gst-groups/{gst-groupsid}
  val getstatutorygstgroupsbygstgroupid = scenario("GetStatutoryGstGroupsByGstGroupId")
    .exec(
      http("GetStatutoryGstGroupsByGstGroupId")
        .get("/finsightsorgandmastersmanagementapi/v1/statutory/gst-groups/182627")    
        .queryParam("gstGroupID","182627")    
        .header("X-Organization-ID","7393")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

   // --------------------------statutory-gstmaprates with ledgers ------------------------
  // statutory/gstmaprates
  val getstatutorygstmaprates = scenario("GetStatutoryGstmapRates")
    .exec(
      http("GetStatutoryGstmapRates")
        .get("/finsightsorgandmastersmanagementapi/v1/statutory/gst-map-rates")        
        .header("X-Organization-ID","3342")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

   // statutory/gstmaprates/ledger-list
  val getstatutorygstmapratesledgerlist = scenario("GetStatutoryGstmapRatesLedgerList")
    .exec(
      http("GetStatutoryGstmapRatesLedgerList")
        .get("/finsightsorgandmastersmanagementapi/v1/statutory/gst-map-rates/ledgers-list")        
        .header("X-Organization-ID","3342")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)
   
   // statutory/gstmaprates/{gstmapratesid}
  val getstatutorygstmapratesbygstmapratesid = scenario("GetStatutoryGstmapRatesByGstMapratesByGstMapratesById")
    .exec(
      http("GetStatutoryGstmapRatesByGstMapratesByGstMapratesById")
        .get("/finsightsorgandmastersmanagementapi/v1/statutory/gst-map-rates/5945")        
        .header("X-Organization-ID","3342")
        .queryParam("gstMapRateID","5945")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

    // ---------------------------TCS MAPRATES------------------------------------
    // statutory/tcs-maprates
    val getstatutorytcsmaprates = scenario("GetStatutoryTcsMapRates")
    .exec(
      http("GetStatutoryGstmapRatesByGstMapratesByGstMapratesById")
        .get("/finsightsorgandmastersmanagementapi/v1/statutory/tcs-map-rates")        
        .header("X-Organization-ID","3342")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

    // statutory/tcs-maprates/ledger-list
    val getstatutorytcsmapratesledgerlist = scenario("GetStatutoryTcsMapRatesLedgerList")
    .exec(
      http("GetStatutoryTcsMapRatesLedgerList")
        .get("/finsightsorgandmastersmanagementapi/v1/statutory/tcs-map-rates/ledgers-list")        
        .header("X-Organization-ID","3342")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

    // ---------------------------------tcs nature of goods-------------------------------
    // statutory/tcs-nature of goods
    val getstatutorytcsnatureofgoods = scenario("GetStatutoryTcsNatureOfGoods")
    .exec(
      http("GetStatutoryTcsNatureOfGoods")
        .get("/finsightsorgandmastersmanagementapi/v1/statutory/tcs-nature-of-goods")        
        .header("X-Organization-ID","3342")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

    // statutory/tcs-nature of goods/check-unique/{tcsname}
    val getstatutorytcsnatureofgoodscheckuniquetcsname = scenario("GetStatutoryTcsNatureOfGoodsCheckUniqueTcsName")
    .exec(
      http("GetStatutoryTcsNatureOfGoodsCheckUniqueTcsName")
        .get("/finsightsorgandmastersmanagementapi/v1/statutory/tcs-nature-of-goods/check-unique/Test%20Tcs%20Name")        
        .header("X-Organization-ID","3342")
        .queryParam("tcsName","Test Tcs Name")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

    // statutory/tcs-nature of goods/master-data
    val getstatutorytcsnatureofgoodsmaterdata = scenario("GetStatutoryTcsNatureOfGoodsMasterData")
    .exec(
      http("GetStatutoryTcsNatureOfGoodsMasterData")
        .get("/finsightsorgandmastersmanagementapi/v1/statutory/tcs-nature-of-goods/master-data")        
        .header("X-Organization-ID","3342")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

    // statutory/tcs-nature of goods/{tcsnatureofgoodsid}
    val getstatutorytcsnatureofgoodstcsnatureofgoodsid = scenario("GetStatutoryTcsNatureOfGoodsTcsNatureOfGoods")
    .exec(
      http("GetStatutoryTcsNatureOfGoodsTcsNatureOfGoods")
        .get("/finsightsorgandmastersmanagementapi/v1/statutory/tcs-nature-of-goods/16758")        
        .header("X-Organization-ID","3342")
        .queryParam("tcsNatureOfGoodsID","16758")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

    // --------------------------TDS Maprates-------------------------------------------------
    // statutory/tds-map-rates
    val getstatutorytdsmaprates = scenario("GetStatutoryTDSMaprates")
    .exec(
      http("GetStatutoryTDSMaprates")
        .get("/finsightsorgandmastersmanagementapi/v1/statutory/tds-map-rates")        
        .header("X-Organization-ID","3342")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

    // statutory/tds-map-rates/ledgerlist
    val getstatutorytdsmapratesledgerlist = scenario("GetStatutoryTDSMapratesLedgerList")
    .exec(
      http("GetStatutoryTDSMapratesLedgerList")
        .get("/finsightsorgandmastersmanagementapi/v1/statutory/tds-map-rates/ledgers-list")        
        .header("X-Organization-ID","3342")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

    // ----------------------tds nature of payment-------------------------------
     // statutory/tdsnatureofpaymnet
    val getstatutorytdsnatureofpayment = scenario("GetStatutoryTDSNatureOfPayment")
    .exec(
      http("GetStatutoryTDSNatureOfPayment")
        .get("/finsightsorgandmastersmanagementapi/v1/statutory/tds-nature-of-payment")        
        .header("X-Organization-ID","3342")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

     // statutory/tdsnatureofpaymnet/check-unique/{tdsname}
    val getstatutorytdsnatureofpaymentcheckuniquetdsname = scenario("GetStatutoryTDSNatureOfPaymentCheckUniqueTDSName")
    .exec(
      http("GetStatutoryTDSNatureOfPaymentCheckUniqueTDSName")
        .get("/finsightsorgandmastersmanagementapi/v1/statutory/tds-nature-of-payment/check-unique/Test%20Tds%20nature%20of%20payment")        
        .header("X-Organization-ID","3342")
        .queryParam("tdsName","Test Tds nature of payment")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

    // statutory/tds-nature of payment/master-data
    val getstatutorytdsnatureofpaymentmaterdata = scenario("GetStatutoryTdsNatureOfPaymentMasterData")
    .exec(
      http("GetStatutoryTdsNatureOfPaymentMasterData")
        .get("/finsightsorgandmastersmanagementapi/v1/statutory/tds-nature-of-payment/master-data")        
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

    // statutory/tds-nature of payment/{tdsnatureofpaymentid}
    val getstatutorytdsnatureofpaymentbytdsnatureofpaymentid = scenario("GetStatutoryTdsNatureOfPaymentByTDSNatureOfPaymentByTDSNatureOfPayment")
    .exec(
      http("GetStatutoryTdsNatureOfPaymentByTDSNatureOfPaymentByTDSNatureOfPayment")
        .get("/finsightsorgandmastersmanagementapi/v1/statutory/tds-nature-of-payment/33315")        
        .queryParam("tdsNatureOfPaymentID","33315")
        .header("X-Organization-ID","7393")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

    // -----------------------------------------vouchersync------------------------------------------------

    // vouchers/gst-analysis/sync
    val getvouchersgstanalysissync = scenario("GetVouchersGSTAnalysis")
    .exec(
      http("GetVouchersGSTAnalysis")
        .get("/finsightsorgandmastersmanagementapi/v1/vouchers/gst-analysis/sync")        
        .header("X-Organization-ID","7393")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

    //----------------------------------Inventory Vouchers------------------------------------------------------ 

     // vouchers/inventory/master-data
    val getvouchersinventorymasterdata = scenario("GetVouchersInventoryMasterData")
    .exec(
      http("GetVouchersInventoryMasterData")
        .get("/finsightsorgandmastersmanagementapi/v1/vouchers/inventory/master-data")        
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

   setUp(
    // getstatutorygstgroups.inject(injectionProfile),
    // getstatutorygstgroupscheckuniquenamebyname.inject(injectionProfile),
    // getstatutorymasterdata.inject(injectionProfile),
    // getstatutorygstgroupsbygstgroupid.inject(injectionProfile),
    // -----------------------statutory-gstmaprates----------------------
    // getstatutorygstmaprates.inject(injectionProfile),
    // getstatutorygstmapratesledgerlist.inject(injectionProfile),
    // getstatutorygstmapratesbygstmapratesid.inject(injectionProfile),
    // ---------------------------TCS MAPRATES------------------------------------
    // getstatutorytcsmaprates.inject(injectionProfile),
    // getstatutorytcsmapratesledgerlist.inject(injectionProfile),
    // -------------------TCS Nature Of Goods--------------------------------------------
    // getstatutorytcsnatureofgoods.inject(injectionProfile),
    // getstatutorytcsnatureofgoodscheckuniquetcsname.inject(injectionProfile),
    // getstatutorytcsnatureofgoodsmaterdata.inject(injectionProfile),
    // getstatutorytcsnatureofgoodstcsnatureofgoodsid.inject(injectionProfile),
    // -----------------------TDS Map Rates---------------------------
    // getstatutorytdsmaprates.inject(injectionProfile),
    // getstatutorytdsmapratesledgerlist.inject(injectionProfile),
    // ------------------------Tds Nature of Payment--------------------------------
    // getstatutorytdsnatureofpayment.inject(injectionProfile),
    // getstatutorytdsnatureofpaymentcheckuniquetdsname.inject(injectionProfile),
    // getstatutorytdsnatureofpaymentmaterdata.inject(injectionProfile),
    // getstatutorytdsnatureofpaymentbytdsnatureofpaymentid.inject(injectionProfile),
    // -----------------------Vouchersync----------------------------------
    // getvouchersgstanalysissync.inject(injectionProfile),
    // -----------------------Voucherinventorymasterdata--------------------------------
    getvouchersinventorymasterdata.inject(injectionProfile)
    
  ).protocols(httpProtocol)

}