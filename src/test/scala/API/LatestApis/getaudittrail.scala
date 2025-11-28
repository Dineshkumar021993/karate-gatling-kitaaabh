package API

import io.gatling.core.Predef._
import io.gatling.http.Predef._

class AuditTrail extends Simulation {

  // Global configuration
  val baseUrl = "https://devapi.finsights.biz/finsightsorgandmastersmanagementapi/v1/"
  val concurrentUsers = 1

  val httpProtocol = http.baseUrl(baseUrl)

   // audit trail
  val getaudittrail = scenario("GetAuditTrail")
    .exec(
      http("GetAuditTrail")
        .get("audit-trail?from=2024-04-01&to=2024-12-03")
        .queryParam("from", "2024-04-01")
        .queryParam("to", "2024-12-03")
        .check(status.is(200))
    )
    .pause(5) 

    // audit trail auto fill dates
  val getaudittrailautofilldates = scenario("GetAuditTrailAutofillDates")
    .exec(
      http("GetAuditTrailAutofillDates")
        .get("audit-trail/autofill/dates")
        .header("X-Organization-ID", "4513")  // Set the correct organization ID
        .check(status.is(200))
    )
    .pause(5)

    // audit trail/primary-group-summaries
  val getaudittrailprimarygroupsummaries = scenario("GetAuditTrailPrimaryGroupSummaries")
    .exec(
      http("GetAuditTrailPrimaryGroupSummaries")
        .get("audit/primary-group-summaries")
        .header("X-Organization-ID", "4513")  // Set the correct organization ID
        .check(status.is(200))
    )
    .pause(5)


  setUp(
    getaudittrail.inject(
      constantConcurrentUsers(concurrentUsers) during (10)
    ),
    getaudittrailautofilldates.inject(
      constantConcurrentUsers(concurrentUsers) during (10)
    ),
    getaudittrailprimarygroupsummaries.inject(
      constantConcurrentUsers(concurrentUsers) during (10)
    )
    
  ).protocols(httpProtocol)
  // .throttle(
  //     reachRps(50) in (10),
  //     holdFor(15),
  //     jumpToRps(20),
  //     holdFor(10)
  //   )
}
