package API

import io.gatling.core.Predef._
import io.gatling.http.Predef._

class Inventory extends Simulation {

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

  // ---------------------Bill of materials------------------------------
  // inventory/boms
  val getinventoryboms = scenario("GetInventoryBoms")
    .exec(
      http("GetInventoryBoms")
        .get("/finsightsorgandmastersmanagementapi/v1/inventory/boms")
        .header("X-Organization-ID", "3514")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)
  
  // inventory/boms/masterdata
  val getinventorybomsmasterdata = scenario("GetInventoryBomsMasterData")
    .exec(
      http("GetInventoryBomsMasterData")
        .get("/finsightsorgandmastersmanagementapi/v1/inventory/boms/master-data")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

  // ---------------------------Godowns-----------------------------------------
  // inventory/godowns
  val getinventorygodowns = scenario("GetInventoryGodowns")
    .exec(
      http("GetInventoryGodowns")
        .get("/finsightsorgandmastersmanagementapi/v1/inventory/godowns")
        .header("X-Organization-ID", "3514")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

   // inventory/godowns/chart-of-accounts
  val getinventorygodownschartofaccounts = scenario("GetInventoryGodownsChartOfAccounts")
    .exec(
      http("GetInventoryGodownsChartOfAccounts")
        .get("/finsightsorgandmastersmanagementapi/v1/inventory/godowns/chart-of-accounts")
        .header("X-Organization-ID", "3514")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

   // inventory/godowns/check-unique/name/{name}
  val getinventorygodownscheckuniquenamebyname = scenario("GetInventoryGodownsCheckUniqueNameByName")
    .exec(
      http("GetInventoryGodownsCheckUniqueNameByName")
        .get("/finsightsorgandmastersmanagementapi/v1/inventory/godowns/check-unique/name/Test godown name")
        .header("X-Organization-ID", "3514")
        .queryParam("name","Test godown name")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)
   
  // inventory/godowns/masterdata
  val getinventorygodownsmasterdata = scenario("GetInventoryGodownsMasterData")
    .exec(
      http("GetInventoryGodownsMasterData")
        .get("/finsightsorgandmastersmanagementapi/v1/inventory/godowns/master-data")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

    // inventory/godowns/{godownid}
  val getinventorygodownsgodownid = scenario("GetInventoryGodownsByGodownID")
    .exec(
      http("GetInventoryGodownsByGodownID")
        .get("/finsightsorgandmastersmanagementapi/v1/inventory/godowns")
        .queryParam("godownID", "32724")
        .header("X-Organization-ID", "7336")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

  // ------------------------------Price Lists-------------------------------
  // inventory/pricelists
  val getinventorypricelists = scenario("GetInventoryPricelists")
    .exec(
      http("GetInventoryPricelists")
        .get("/finsightsorgandmastersmanagementapi/v1/inventory/price-lists")
        .header("X-Organization-ID", "7252")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

  // inventory/pricelists/check-unique/name/{name}
  val getinventorypricelistscheckuniquenamebyname = scenario("GetInventorypricelistsCheckUniqueNameByName")
    .exec(
      http("GetInventoryGodownsCheckUniqueNameByName")
        .get("/finsightsorgandmastersmanagementapi/v1/inventory/price-lists/check-unique/name/pratice%20pricelist")
        .header("X-Organization-ID", "3514")
        .queryParam("name","pratice pricelist")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

  // inventory/pricelists/masterdata
  val getinventorypricelistsmasterdata = scenario("GetInventorypricelistsMasterData")
    .exec(
      http("GetInventorypricelistsMasterData")
        .get("/finsightsorgandmastersmanagementapi/v1/inventory//price-lists/master-data")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

   // inventory/pricelists/{pricelistID}
  val getinventorypricelistsbypricelistsid = scenario("GetInventoryPricelistsByProvider")
    .exec(
      http("GetInventoryPricelistsByProvider")
        .get("/finsightsorgandmastersmanagementapi/v1/inventory/price-lists")
        .queryParam("priceListID ", "6621")
        .header("X-Organization-ID", "7336")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

  // -----------------------------------------stock category--------------------------------------------------
  // inventory/stock-categories
  val getinventorystockcategories = scenario("GetInventoryStockCategories")
    .exec(
      http("GetInventoryStockCategories")
        .get("/finsightsorgandmastersmanagementapi/v1/inventory/stock-category")
        .header("X-Organization-ID", "7252")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

  // inventory/stock-category/chart-of-accounts
  val getinventorystockcategorychartofaccounts = scenario("GetInventoryStockCategoryChartOfAccounts")
    .exec(
      http("GetInventoryStockCategoryChartOfAccounts")
        .get("/finsightsorgandmastersmanagementapi/v1/inventory/stock-category/chart-of-accounts")
        .header("X-Organization-ID", "7252")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

  // inventory/stockcategory/check-unique/name/{name}
  val getinventorystockcategorycheckuniquenamebyname = scenario("GetInventoryStockCategoryCheckUniqueNameByName")
    .exec(
      http("GetInventoryStockCategoryCheckUniqueNameByName")
        .get("/finsightsorgandmastersmanagementapi/v1/inventory/stock-category/check-unique/name/Test%20Stock%20Category")
        .header("X-Organization-ID", "7252")
        .queryParam("name","Test Stock Category")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

  // inventory/stockcategory/{stockcategoryID}
  val getinventorystockcategorybystockcategoryid = scenario("GetInventoryStockCategoryByStockCategoryID") 
    .exec(
      http("GetInventoryStockCategoryByStockCategoryID")
        .get("/finsightsorgandmastersmanagementapi/v1/inventory/stock-category")
        .queryParam("stockCategoryID ", "20096")
        .header("X-Organization-ID", "7336")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)


  // -----------------------------------------Stock Group----------------------------------
  // inventory/stockgroups
  val getinventorystockgroups = scenario("GetInventoryStockGroups") 
    .exec(
      http("GetInventoryStockGroups")
        .get("/finsightsorgandmastersmanagementapi/v1/inventory/stock-groups")
        .header("X-Organization-ID", "7252")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)
  
  // inventory/stock-group/chart-of-accounts
  val getinventorystockgroupchartofaccounts = scenario("GetInventoryStockGroupChartOfAccounts")
    .exec(
      http("GetInventoryStockGroupChartOfAccounts")
        .get("/finsightsorgandmastersmanagementapi/v1/inventory/stock-groups/chart-of-accounts")
        .header("X-Organization-ID", "7252")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

  // inventory/stockgroups/check-unique/name/{name}
  val getinventorystockgroupscheckuniquenamebyname = scenario("GetInventoryStockGroupsCheckUniqueNameByName")
    .exec(
      http("GetInventoryStockGroupsCheckUniqueNameByName")
        .get("/finsightsorgandmastersmanagementapi/v1/inventory/stock-groups/check-unique/name/Test%20Stock%20Group%20Name")
        .header("X-Organization-ID", "7252")
        .queryParam("name","Test Stock Group Name")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

  // inventory/stockgroup/{stockgroupID}
  val getinventorystockgroupbystockgroupid = scenario("GetInventoryStockGroupByStockGroupID") 
    .exec(
      http("GetInventoryStockGroupByStockGroupID")
        .get("/finsightsorgandmastersmanagementapi/v1/inventory/stock-groups")
        .queryParam("stockGroupID ", "45743")
        .header("X-Organization-ID", "7336")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

  // ----------------------------Stock Items---------------------------------------------

  // inventory/stock-items
  val getinventorystockitems = scenario("GetInventoryStockItems") 
    .exec(
      http("GetInventoryStockItems")
        .get("/finsightsorgandmastersmanagementapi/v1/inventory/stock-items")
        .header("X-Organization-ID", "7252")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)
  
  // inventory/stock-items/chart-of-accounts
  val getinventorystockitemschartofaccounts = scenario("GetInventoryStockItemsChartOfAccounts")
    .exec(
      http("GetInventoryStockItemsChartOfAccounts")
        .get("/finsightsorgandmastersmanagementapi/v1/inventory/stock-items/chart-of-accounts")
        .header("X-Organization-ID", "7252")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

  // inventory/stock-items/check-batches
  val getinventorystockitemscheckbatches = scenario("GetInventoryStockItemsCheckBatches")
    .exec(
      http("GetInventoryStockItemsCheckBatches")
        .get("/finsightsorgandmastersmanagementapi/v1/inventory/stock-items/check-batches")
        .header("X-Organization-ID", "7252")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

  // inventory/stockitems/check-unique/name/{name}
  val getinventorystockitemscheckuniquenamebyname = scenario("GetInventoryStockItemsCheckUniqueNameByName")
    .exec(
      http("GetInventoryStockItemsCheckUniqueNameByName")
        .get("/finsightsorgandmastersmanagementapi/v1/inventory/stock-items/check-unique/name/Test%20Stock%20Items")
        .header("X-Organization-ID", "7252")
        .queryParam("name","Test Stock Items")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

  // inventory/stockitems/check-unique/part-num/{partnum}
  val getinventorystockitemscheckuniquepartnumbypartnum = scenario("GetInventoryStockItemsCheckUniquePartNumByPartNum")
    .exec(
      http("GetInventoryStockItemsCheckUniquePartNumByPartNum")
        .get("/finsightsorgandmastersmanagementapi/v1/inventory/stock-items/check-unique/name/Test%20Stock%20Items")
        .header("X-Organization-ID", "7252")
        .queryParam("partNum","12345678")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)
  
  // inventory/stockitems/previous
  val getinventorystockitemsprevious = scenario("GetInventoryStockItemsPrevious")
    .exec(
      http("GetInventoryStockItemsPrevious")
        .get("/finsightsorgandmastersmanagementapi/v1/inventory/stock-items/previous")
        .header("X-Organization-ID", "7252")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

  // inventory/stockitems/stockitemid
  val getinventorystockitemsbystockitemid = scenario("GetInventoryStockItemsByStockItemId")
    .exec(
      http("GetInventoryStockItemsByStockItemId")
        .get("/finsightsorgandmastersmanagementapi/v1/inventory/stock-items")
        .header("X-Organization-ID", "7336")
        .queryParam("stockItemID", "636217")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

  // -------------------------- stock units -------------------------------
  // inventory/stockunits
  val getinventorystockunits = scenario("GetInventoryStockUnits")
    .exec(
      http("GetInventoryStockUnits")
        .get("/finsightsorgandmastersmanagementapi/v1/inventory/stock-units")
        .header("X-Organization-ID", "7252")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

  // inventory/stockunits/chart-of-accounts
  val getinventorystockunitschartofaccounts = scenario("GetInventoryStockUnitsChartOfAccounts")
    .exec(
      http("GetInventoryStockUnitsChartOfAccounts")
        .get("/finsightsorgandmastersmanagementapi/v1/inventory/stock-units/chart-of-accounts")
        .header("X-Organization-ID", "7252")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

  // inventory/stockunits/checkunique/formalname/{formalname}
  val getinventorystockunitscheckuniqueformalnamebyformalname = scenario("GetInventoryStockUnitsCheckUniqueFormalNameByFormalName")
    .exec(
      http("GetInventoryStockUnitsCheckUniqueFormalNameByFormalName")
        .get("finsightsorgandmastersmanagementapi/v1/inventory/stock-units/check-unique/formal-name/pratice%20stock%20units")
        .header("X-Organization-ID", "7252")
        .queryParam("formalName","pratice stock units")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)
  
  // inventory/stockunits/checkunique/symbol/{symbol}
  val getinventorystockunitscheckuniquesymbol = scenario("GetInventoryStockUnitsCheckUniqueSymbol")
    .exec(
      http("GetInventoryStockUnitsCheckUniqueSymbol")
        .get("/finsightsorgandmastersmanagementapi/v1/inventory/stock-units/check-unique/symbol/dollarssss")
        .header("X-Organization-ID", "7252")
        .queryParam("symbol ","dollarssss")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

  // inventory/stockunits/master-data
  val getinventorystockunitsmaterdata = scenario("GetInventoryStockUnitsMaterData")
    .exec(
      http("GetInventoryStockUnitsMaterData")
        .get("/finsightsorgandmastersmanagementapi/v1/inventory/stock-units/master-data")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)
  
    // inventory/stockunits/stockunitid
  val getinventorystockunitsbystockunitid = scenario("GetInventoryStockUnitByStockUnitId")
    .exec(
      http("GetInventoryStockUnitByStockUnitId")
        .get("/finsightsorgandmastersmanagementapi/v1/inventory/stock-units")
        .header("X-Organization-ID", "7336")
        .queryParam("stockUnitID", "186631")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)


  // ---------------------------ledgers/provision-----------------------------
   val getledgerprovision = scenario("GetLedgerProvision")
    .exec(
      http("GetLedgerProvision")
        .get("/finsightsorgandmastersmanagementapi/v1/ledgers/provisions")      
        .queryParam("type", "TDS")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

  // ---------------------------ledgers/stock-in-hand/{ledgerid}-----------------------------
   val getledgerstockinhandbyledgerid = scenario("GetLedgerStockInHandByLedgerId")
    .exec(
      http("GetLedgerStockInHandByLedgerId")
        .get("/finsightsorgandmastersmanagementapi/v1/ledgers/stocks-in-hand")      
        .queryParam("ledgerID", "3907900")
        .header("X-Organization-ID","7393")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)




  setUp(
    // getinventoryboms.inject(injectionProfile),
    // getinventorybomsmasterdata.inject(injectionProfile),
    // // ------------------godowns--------------------------
    // getinventorygodowns.inject(injectionProfile),
    // getinventorygodownschartofaccounts.inject(injectionProfile),
    // getinventorygodownscheckuniquenamebyname.inject(injectionProfile),
    // getinventorygodownsmasterdata.inject(injectionProfile),
    // getinventorygodownsgodownid.inject(injectionProfile),
    // // ------------------price lists--------------------------
    // getinventorypricelists.inject(injectionProfile),
    // getinventorypricelistscheckuniquenamebyname.inject(injectionProfile),
    // getinventorypricelistsmasterdata.inject(injectionProfile),
    // getinventorypricelistsbypricelistsid.inject(injectionProfile),
    // ------------------stock categories--------------------------
    // getinventorystockcategories.inject(injectionProfile),
    // getinventorystockcategorychartofaccounts.inject(injectionProfile),
    // getinventorystockcategorycheckuniquenamebyname.inject(injectionProfile),
    // getinventorystockcategorybystockcategoryid.inject(injectionProfile),
    // // --------------------Stock Group-----------------------------
    // getinventorystockgroups.inject(injectionProfile),
    // getinventorystockgroupchartofaccounts.inject(injectionProfile),
    // getinventorystockgroupscheckuniquenamebyname.inject(injectionProfile),
    // getinventorystockgroupbystockgroupid.inject(injectionProfile),
    // ------------------Stock Items--------------------------
    // getinventorystockitems.inject(injectionProfile),
    // getinventorystockitemschartofaccounts.inject(injectionProfile),
    // getinventorystockitemscheckbatches.inject(injectionProfile),
    // getinventorystockitemscheckuniquenamebyname.inject(injectionProfile),
    // getinventorystockitemscheckuniquepartnumbypartnum.inject(injectionProfile),
    // getinventorystockitemsprevious.inject(injectionProfile),
    // getinventorystockitemsbystockitemid.inject(injectionProfile),
    // ------------------stock units -------------------------------
    // getinventorystockunits.inject(injectionProfile),
    // getinventorystockunitschartofaccounts.inject(injectionProfile),
    // getinventorystockunitscheckuniqueformalnamebyformalname.inject(injectionProfile),
    // getinventorystockunitscheckuniquesymbol.inject(injectionProfile),
    // getinventorystockunitsmaterdata.inject(injectionProfile),
    // getinventorystockunitsbystockunitid.inject(injectionProfile),
    //  ------------------------ledger/provision------------------------
    // getledgerprovision.inject(injectionProfile),
    // ------------------------ledger/stock-in-hand/{ledgerid}---------------------
    getledgerstockinhandbyledgerid.inject(injectionProfile)

  ).protocols(httpProtocol)

}