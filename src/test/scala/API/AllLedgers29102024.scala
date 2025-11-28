package API

import io.gatling.core.Predef._
import io.gatling.http.Predef._

class AllLedgers extends Simulation {

  // Global configuration
  val baseUrl = "https://devapi.finsights.biz"  
  val concurrentUsers = 1

  val httpProtocol = http.baseUrl(baseUrl)

  val allledgerswithorgid3619 = scenario("GetAllLedgersByOrgID3619")
    .exec(
      http("GetAllledgersByOrgID3619")
        .get("/finsightsorgandmastersmanagementapi/v1/ledgers")
        .queryParam("fromDate", "2020-04-01")
        .queryParam("toDate", "2023-01-01")
        .header("X-Organization-ID", "3619")  // Set the correct organization ID
        .check(status.is(200))
    )
    .pause(5)

  val allledgerswithorgid3525 = scenario("GetAllLedgersByOrgID3525")
    .exec(
      http("GetAllLedgersByOrgID3525")
        .get("/finsightsorgandmastersmanagementapi/v1/ledgers")
        .queryParam("fromDate", "2023-04-01")
        .queryParam("toDate", "2024-09-11")
        .header("X-Organization-ID", "3525")  // Set the correct organization ID
        .check(status.is(200))
    )
    .pause(5)

  val allledgerswithorgid2299 = scenario("GetAllLedgersByOrgID2299")
    .exec(
      http("GetAllLedgersByOrgID2299")
        .get("/finsightsorgandmastersmanagementapi/v1/ledgers")
        .queryParam("fromDate", "2021-04-01")
        .queryParam("toDate", "2023-08-31")
        .header("X-Organization-ID", "2299")  // Set the correct organization ID
        .check(status.is(200))
    )
    .pause(5)

  val allledgerswithorgid704 = scenario("GetAllLedgersByOrgID704")
    .exec(
      http("GetAllLedgersByOrgID704")
        .get("/finsightsorgandmastersmanagementapi/v1/ledgers")
        .queryParam("fromDate", "2022-04-01")
        .queryParam("toDate", "2023-08-02")
        .header("X-Organization-ID", "704")  // Set the correct organization ID
        .check(status.is(200))
    )
    .pause(5)

  val allledgerswithorgid1571 = scenario("GetAllLedgersByOrgID1571")
    .exec(
      http("GetAllLedgersByOrgID1571")
        .get("/finsightsorgandmastersmanagementapi/v1/ledgers")
        .queryParam("fromDate", "2021-04-01")
        .queryParam("toDate", "2022-03-31")
        .header("X-Organization-ID", "1571")  // Set the correct organization ID
        .check(status.is(200))
    )

  setUp(
    allledgerswithorgid3619.inject(
      constantConcurrentUsers(concurrentUsers) during (30)
    ),
    allledgerswithorgid3525.inject(
      constantConcurrentUsers(concurrentUsers) during (30)
    ),
    allledgerswithorgid2299.inject(
      constantConcurrentUsers(concurrentUsers) during (30)
    ),
    allledgerswithorgid704.inject(
      constantConcurrentUsers(concurrentUsers) during (30)
    ),
    allledgerswithorgid1571.inject(
      constantConcurrentUsers(concurrentUsers) during (30)
    )
  ).protocols(httpProtocol)
  // .throttle(
  //     reachRps(50) in (10),
  //     holdFor(15),
  //     jumpToRps(20),
  //     holdFor(10)
  //   )
}
