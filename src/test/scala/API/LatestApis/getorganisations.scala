package API

import io.gatling.core.Predef._
import io.gatling.http.Predef._

class Organisations extends Simulation {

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

  // autofill/organisations/{orgid}/gst-details/applicable-from
  val getautofillorganisationsbyorgidgstdetailsapplicablefrom = scenario("GetAutofillOrganisationsByOrgIdGstDetailsApplicableFrom")
    .exec(
      http("GetAutofillOrganisationsByOrgIdGstDetailsApplicableFrom")
        .get("/finsightsorgandmastersmanagementapi/v1/autofill/organizations/3514/gst-details/1569316/applicable-from")
        .queryParam("gstDetailID", "1569316")
        .header("orgID", "3514")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

  // organisations
  val getorganisations = scenario("GetOrganisations")
    .exec(
      http("GetOrganisations")
        .get("/finsightsorgandmastersmanagementapi/v1/organizations?userID=30002")
        .queryParam("userID", "30002") // 🔹 Fixed extra space in queryParam key
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session)) 
    .pause(5)

  // organisations/auditgroupselection
  val getorganisationauditgroupselection = scenario("GetOrganisationAuditGroupSelection")
    .exec(
      http("GetOrganisationAuditGroupSelection")
        .get("/finsightsorgandmastersmanagementapi/v1/organizations/audit-group-selection")
        .header("X-Organization-ID", "3514")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

  // organisations/check-unique/{alias}
  val getorganisationcheckuniquealias = scenario("GetOrganisationCheckUniqueAlias")
    .exec(
      http("GetOrganisationCheckUniqueAlias")
        .get("/finsightsorgandmastersmanagementapi/v1/organizations/check-unique/alias/test1234")
        .queryParam("alias", "test1234")
        .header("X-Organization-ID", "3514")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

  // organisations/default-rates
  val getorganisationdefaultrates = scenario("GetOrganisationDefaultRates")
    .exec(
      http("GetOrganisationDefaultRates")
        .get("/finsightsorgandmastersmanagementapi/v1/organizations/default-rates")
        .header("X-Organization-ID", "3514")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )    
    .exec(session => logTestResult(session))
    .pause(5)

   // organisations/default-rates/{userid}
   val getorganisationdefaultratesbyuserid = scenario("GetOrganisationDefaultRatesByUserid") 
    .exec(
      http("GetOrganisationDefaultRatesByUserid")
        .get("/finsightsorgandmastersmanagementapi/v1/organizations/default-dates/30002")
        .header("X-Organization-ID", "3514")
        .queryParam("userID", "30002")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )    
    .exec(session => logTestResult(session))
    .pause(5)

    // organisations/master-data
   val getorganisationsmasterdata = scenario("GetOrganisationsMasterData") 
    .exec(
      http("GetOrganisationsMasterData")
        .get("/finsightsorgandmastersmanagementapi/v1/organizations/master-data")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )    
    .exec(session => logTestResult(session))
    .pause(5)

    // organisations/org-id
   val getorganisationsbyorgid = scenario("GetOrganisationsByOrgId")
    .exec(
      http("GetOrganisationsByOrgId")
        .get("/finsightsorgandmastersmanagementapi/v1/organizations/3514?userID=123456")
        .header("orgID", "3514")
        .queryParam("userID", "123456")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    ) 
    .exec(session => logTestResult(session))
    .pause(5)

    // organisations/org-id/addresses
   val getorganisationsbyorgidbyaddresses = scenario("GetOrganisationsByOrgIdByAddresses")
    .exec(
      http("GetOrganisationsByOrgIdByAddresses")
        .get("/finsightsorgandmastersmanagementapi/v1/organizations/3514/addresses")
        .header("orgID", "3514")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )    
    .exec(session => logTestResult(session))
    .pause(5)

    // organisations/org-id/branding
   val getorganisationsbyorgidbranding = scenario("GetOrganisationsByOrgIdBranding")
    .exec(
      http("GetOrganisationsByOrgIdBranding")
        .get("/finsightsorgandmastersmanagementapi/v1/organizations/3514/branding")
        .header("orgID", "3514")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )    
    .exec(session => logTestResult(session))
    .pause(5)
    
    // organisations/org-id/full
   val getorganisationsbyorgidfull = scenario("GetOrganisationsByOrgIdFull")
    .exec(
      http("GetOrganisationsByOrgIdFull")
        .get("/finsightsorgandmastersmanagementapi/v1/organizations/3514/full?userID=123456")
        .header("orgID", "3514")
        .queryParam("userID", "123456")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

    // organisations/org-id/gst-details
   val getorganisationsbyorgidgstdetails = scenario("GetOrganisationsByOrgGSTDetails")
    .exec(
      http("GetOrganisationsByOrgGSTDetails")
        .get("/finsightsorgandmastersmanagementapi/v1/organizations/3514/gst-details")
        .header("orgID", "3514")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

    // organisations/org-id/gstins
   val getorganisationsbyorgidgstins = scenario("GetOrganisationsByOrgGSTIns")
    .exec(
      http("GetOrganisationsByOrgGSTIns")
        .get("/finsightsorgandmastersmanagementapi/v1/organizations/3514/gstins")
        .header("orgID", "3514")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

    // organisations/org-id/has-transcations
   val getorganisationsbyorgidhastranscations = scenario("GetOrganisationsByOrgHasTranscations")
    .exec(
      http("GetOrganisationsByOrgHasTranscations")
        .get("finsightsorgandmastersmanagementapi/v1/organizations/3514/has-transactions")
        .header("orgID", "3514")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

    // organisations/org-id/inventory-settings
   val getorganisationsbyorginventorysettings = scenario("GetOrganisationsByOrgInventorySettings")
    .exec(
      http("GetOrganisationsByOrgInventorySettings")
        .get("/finsightsorgandmastersmanagementapi/v1/organizations/3514/inventory-settings")
        .header("orgID", "3514")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

    // organisations/org-id/other-statutory
   val getorganisationsbyorgotherstatutory = scenario("GetOrganisationsByOrgOtherStatutory") 
    .exec(
      http("GetOrganisationsByOrgOtherStatutory")
        .get("/finsightsorgandmastersmanagementapi/v1/organizations/3514/other-statutory")
        .header("orgID", "3514")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

    // organisations/org-id/preferences
   val getorganisationsbyorgpreferences = scenario("GetOrganisationsByOrgPreferences")
    .exec(
      http("GetOrganisationsByOrgPreferences")
        .get("/finsightsorgandmastersmanagementapi/v1/organizations/3514/preferences")
        .header("orgID", "3514")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

    // organisations/org-id/statutory-documents
   val getorganisationsbyorgstatutorydocuments = scenario("GetOrganisationsByOrgStatutoryDocuments")
    .exec(
      http("GetOrganisationsByOrgStatutoryDocuments")
        .get("/finsightsorgandmastersmanagementapi/v1/organizations/3514/statutory-documents")
        .header("orgID", "3514")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

    // organisations/org-id/tds-tcs
   val getorganisationsbyorgtdstcs = scenario("GetOrganisationsByOrgTdsTcs")
    .exec(
      http("GetOrganisationsByOrgTdsTcs")
        .get("/finsightsorgandmastersmanagementapi/v1/organizations/3514/tds-tcs")
        .header("orgID", "3514")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)



  setUp(
    getautofillorganisationsbyorgidgstdetailsapplicablefrom.inject(injectionProfile),
    getorganisations.inject(injectionProfile),
    getorganisationauditgroupselection.inject(injectionProfile),
    getorganisationcheckuniquealias.inject(injectionProfile),
    getorganisationdefaultrates.inject(injectionProfile),
    getorganisationdefaultratesbyuserid.inject(injectionProfile),
    getorganisationsmasterdata.inject(injectionProfile),
    getorganisationsbyorgid.inject(injectionProfile),
    getorganisationsbyorgidbyaddresses.inject(injectionProfile),
    getorganisationsbyorgidbranding.inject(injectionProfile),
    getorganisationsbyorgidfull.inject(injectionProfile),
    getorganisationsbyorgidgstdetails.inject(injectionProfile),
    getorganisationsbyorgidgstins.inject(injectionProfile),
    getorganisationsbyorgidhastranscations.inject(injectionProfile),
    getorganisationsbyorginventorysettings.inject(injectionProfile),
    getorganisationsbyorgotherstatutory.inject(injectionProfile),
    getorganisationsbyorgpreferences.inject(injectionProfile),
    getorganisationsbyorgstatutorydocuments.inject(injectionProfile),
    getorganisationsbyorgtdstcs.inject(injectionProfile)
    ).protocols(httpProtocol)
}
