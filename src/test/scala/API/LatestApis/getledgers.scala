package API

import io.gatling.core.Predef._
import io.gatling.http.Predef._

class Ledgers extends Simulation {

  // Global configuration
  val baseUrl = "https://devapi.finsights.biz"
  val concurrentUsers = 1

  val httpProtocol = http.baseUrl(baseUrl)

   // Global injection profile
  val injectionProfile = constantConcurrentUsers(concurrentUsers) during (10)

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

   // autofill histories by ledger id
  val getautofillhistories = scenario("GetAutoFillHistories")
    .exec(
      http("GetAutoFillHistories")
        .get("/finsightsorgandmastersmanagementapi/v1/autofill/histories?ledgerIDs=1569316")
        .header("X-Organization-ID", "3514")  // Set the correct organization ID
        .queryParam("ledgerIDs", "1569316")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
        
    )
    .exec(session => logTestResult(session))
    .pause(5)

  // /dashboard/ledgers-list
  val getdashboardledgerslist = scenario("GetDashboardLedgersList")
    .exec(
      http("GetDashboardLedgersList")
        .get("/finsightsorgandmastersmanagementapi/v1/dashboard/ledgers-list")
        .header("X-Organization-ID", "3514")  
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)


  // ledgers
  val getledgers = scenario("GetLedgers")
    .exec(
      http("GetLedgers")
        .get("/finsightsorgandmastersmanagementapi/v1/ledgers")
        .header("X-Organization-ID", "3514")  
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )    
    .exec(session => logTestResult(session))
    .pause(5)

  // ledgers/banking-details/ledger-id
  val getledgersbankingdetailsbyledgerid = scenario("GetLedgersBankingDetailsByLedgerId")
    .exec(
      http("GetLedgersBankingDetailsByLedgerId")
        .get("/finsightsorgandmastersmanagementapi/v1/ledgers/banking-details/ledger-id?ledgerID=1569316")
        .header("X-Organization-ID", "3514")  
        .queryParam("ledgerID", "1569316")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

  // ledgers/basis-of-calculation
  val getledgersbasisofcalculation = scenario("GetLedgersBasisOfCalculation")
    .exec(
      http("GetLedgersBasisOfCalculation")
        .get("/finsightsorgandmastersmanagementapi/v1/ledgers/basis-of-calculation?ledgerID=1569316")
        .header("X-Organization-ID", "3514")  
        .queryParam("ledgerID", "1569316")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )     
    .exec(session => logTestResult(session))
    .pause(5)

  // ledgers/brs-opening-bal-linked/details/{uploadedBankStatementID}
  val getledgersbrsopeningballinkeddetailswithuploadedbankstatementid = scenario("GetLedgersBRSOpeningBalLinkedDetailsWithUploadedBankStatementId")
    .exec(
      http("GetLedgersBRSOpeningBalLinkedDetailsWithUploadedBankStatementId")
        .get("/finsightsorgandmastersmanagementapi/v1/ledgers/brs-opening-bal-linked/details/1234567890?ledgerID=1569316")
        .header("X-Organization-ID", "3514")  
        .queryParam("uploadedBankStatementID", "1234567890")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

  
  //ledgers/brs-opening-bal-transcations
  val getledgersbrsopeningbaltranscations = scenario("GetLedgersBRSOpeningBalTranscations")
    .exec(
      http("GetLedgersBRSOpeningBalTranscations")
        .get("/finsightsorgandmastersmanagementapi/v1/ledgers/brs-opening-bal-transactions?ledgerID=1569316")
        .header("X-Organization-ID", "3514")  
        .queryParam("ledgerID", "1569316")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )        
    .exec(session => logTestResult(session))
    .pause(5)
  
  //ledgers/brs-opening-bal-transcations/{brsopeningBalancetranscationid}
  val getledgersbrsopeningbaltranscationsbybrsopeningbalancetranscationid = scenario("GetLedgersBRSOpeningBalTranscationsByBrsOpeningBalancesBybalanceTranscationsID")
    .exec(
      http("GetLedgersBRSOpeningBalTranscationsByBrsOpeningBalancesBybalanceTranscationsID")
        .get("/finsightsorgandmastersmanagementapi/v1/ledgers/brs-opening-bal-transactions/57?ledgerID=3514")
        .header("X-Organization-ID", "3514")  
        .queryParam("ledgerID", "1569316")
        .queryParam("brsOpeningBalTransactionID", "57")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )    
    .exec(session => logTestResult(session))
    .pause(5)

  // ledgers/chart-of-accounts
  val getledgerschartofaccounts = scenario("GetLedgersChartOfAccounts")
    .exec(
      http("GetLedgersChartOfAccounts")
        .get("/finsightsorgandmastersmanagementapi/v1/ledgers/chart-of-accounts")
        .header("X-Organization-ID", "3514")  
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)
  
  // ledgers/check-unique/name/{name}
   val getledgerscheckuniquenamebygivingname = scenario("GetLedgersCheckUniqueNameByGivingName")
    .exec(
      http("GetLedgersCheckUniqueNameByGivingName")
        .get("/finsightsorgandmastersmanagementapi/v1/ledgers/check-unique/name/P.Dinesh%20kumar")
        .header("X-Organization-ID", "3514")  
        .queryParam("name", "P.Dinesh kumar")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)
  
  // ledgers/groupid
  val getledgersgroupid = scenario("GetLedgersGroupId")
    .exec(
      http("GetLedgersGroupId")
        .get("/finsightsorgandmastersmanagementapi/v1/ledgers/groupID?ledgerID=2985161")
        .header("X-Organization-ID", "3794")  
        .queryParam("ledgerID", "2985161")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )    
    .exec(session => logTestResult(session))
    .pause(5)

  // ledgers/has-transcations/{LedgerID}
  val getledgershastranscationsbyledgerid = scenario("GetLedgersHasTranscationsByLedgerId")
    .exec(
      http("GetLedgersHasTranscationsByLedgerId")
        .get("/finsightsorgandmastersmanagementapi/v1/ledgers/has-transactions/2985161")
        .header("X-Organization-ID", "3794")  
        .queryParam("ledgerID", "2985161")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

  // ledgersmailing/details/{id}
  val getledgersmailingdetailsbyid = scenario("GetLedgersmailingDetailsById")
    .exec(
      http("GetLedgersmailingDetailsById")
        .get("/finsightsorgandmastersmanagementapi/v1/ledgers/mailing/details/1569316")
        .header("X-Organization-ID", "3514")  
        .queryParam("ledgerID", "1569316")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )    
    .exec(session => logTestResult(session))
    .pause(5)
    
  // ledgers/map-liabilities
   val getledgersmapliabilities = scenario("GetLedgersMaiabilitiesTest")
    .exec(
      http("GetLedgersMaiabilitiesTest")
        .get("/finsightsorgandmastersmanagementapi/v1/ledgers/map-liabilities?typeOfDutyTax=CGST")
        .header("X-Organization-ID", "3514")  
        .queryParam("typeOfDutyTax", "CGST")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))    
    .pause(5)

  // ledgers/master data
  val getledgersmaterdata = scenario("GetLedgersMasterData")
    .exec(
      http("GetLedgersMasterData")
        .get("/finsightsorgandmastersmanagementapi/v1/ledgers/master-data")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))   
    .pause(5)

  //ledgers/previous
  val getledgersprevious = scenario("GetLedgersPrevious")
    .exec(
      http("GetLedgersPrevious")
        .get("/finsightsorgandmastersmanagementapi/v1/ledgers/previous?ledgerID=1569316")
        .header("X-Organization-ID", "3514")  
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )    
    .exec(session => logTestResult(session)) 
    .pause(5)
    
    // ledgers/tax-registration/{ledgerID}
  val getledgertaxregistrationbyledgerid = scenario("GetLedgersTaxRegistrationByLedgerId")
    .exec(
      http("GetLedgersTaxRegistrationByLedgerId")
        .get("/finsightsorgandmastersmanagementapi/v1/ledgers/tax-registration/1569316")
        .header("X-Organization-ID", "3514")  
        .queryParam("ledgerID", "1569316")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )    
    .exec(session => logTestResult(session)) 
    .pause(5)
  
  // ledgers/tcs-party-ledgers
  val getledgerstcspartyledgers = scenario("GetLedgersTCSPartyLedgers")
    .exec(
      http("GetLedgersTCSPartyLedgers")
        .get("/finsightsorgandmastersmanagementapi/v1/ledgers/tcs-party-ledgers")
        .header("X-Organization-ID", "3514")  
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )    
    .exec(session => logTestResult(session)) 
    .pause(5)

  // ledgers/tds-party-ledgers
  val getledgerstdspartyledgers = scenario("GetLedgersTDSPartyLedgers")
    .exec(
      http("GetLedgersTDSPartyLedgers")
        .get("/finsightsorgandmastersmanagementapi/v1/ledgers/tds-party-ledgers")
        .header("X-Organization-ID", "3514")  
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )    
    .exec(session => logTestResult(session)) 
    .pause(5)
  
  // ledger/{id}
  val getledgerbyid = scenario("GetLedgerById")
    .exec(
      http("GetLedgerById")
        .get("/finsightsorgandmastersmanagementapi/v1/ledgers/1569316")
        .header("X-Organization-ID", "3514")  
        .queryParam("id", "1569316")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session)) 
    .pause(5)

  // masters count
  val getmasterscount = scenario("GetMasterCount")
    .exec(
      http("GetMasterCount")
        .get("/finsightsorgandmastersmanagementapi/v1/masters/count?OrgID=3514")
        .header("X-Organization-ID", "3514")  
        .queryParam("OrgID", "3514")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session)) 
    .pause(5)

  setUp(
    getautofillhistories.inject(injectionProfile),    
    getdashboardledgerslist.inject(injectionProfile),      
    getledgers.inject(injectionProfile),
    getledgersbankingdetailsbyledgerid.inject(injectionProfile),
    getledgersbasisofcalculation.inject(injectionProfile),
    getledgersbrsopeningballinkeddetailswithuploadedbankstatementid.inject(injectionProfile),
    getledgersbrsopeningbaltranscations.inject(injectionProfile),
    getledgersbrsopeningbaltranscationsbybrsopeningbalancetranscationid.inject(injectionProfile ),
    getledgerschartofaccounts.inject(injectionProfile ),
    getledgerscheckuniquenamebygivingname.inject(injectionProfile),
    getledgersgroupid.inject(injectionProfile),
    getledgershastranscationsbyledgerid.inject(injectionProfile),
    getledgersmailingdetailsbyid.inject(injectionProfile),
    getledgersmapliabilities.inject(injectionProfile),
    getledgersmaterdata.inject( injectionProfile),
    getledgersprevious.inject(injectionProfile),
    getledgertaxregistrationbyledgerid.inject(injectionProfile),
    getledgerstcspartyledgers.inject(injectionProfile),
    getledgerstdspartyledgers.inject(injectionProfile),
    getledgerbyid.inject(injectionProfile),
    getmasterscount.inject(injectionProfile)
    
  ).protocols(httpProtocol)
  // .throttle(
  //     reachRps(50) in (10),
  //     holdFor(15),
  //     jumpToRps(20),
  //     holdFor(10)
  //   )
}
