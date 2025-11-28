package API

import io.gatling.core.Predef._
import io.gatling.http.Predef._

class AllVouchers extends Simulation {

  // Global configuration
  val baseUrl = "https://devapi.finsights.biz"
  val concurrentUsers = 1

  val httpProtocol = http.baseUrl(baseUrl)

  val allvoucherswithorgid3619 = scenario("GetAllVouchersByOrgID3619")
    .exec(
      http("GetAllVouchersByOrgID3619")
        .get("/finsightsorgandmastersmanagementapi/v1/vouchers")
        .queryParam("fromDate", "2020-04-01")
        .queryParam("toDate", "2023-01-01")
        .queryParam("voucherTypes", "All")
        .header("X-Organization-ID", "3619")  // Set the correct organization ID
        .check(status.is(200))
    ).pause(5)

  val allvoucherswithorgid3525 = scenario("GetAllVouchersByOrgID3525")
    .exec(
      http("GetAllVouchersByOrgID3525")
        .get("/finsightsorgandmastersmanagementapi/v1/vouchers")
        .queryParam("fromDate", "2023-04-01")
        .queryParam("toDate", "2024-09-11")
        .queryParam("voucherTypes", "All")
        .header("X-Organization-ID", "3525")  // Set the correct organization ID
        .check(status.is(200))
    ).pause(5)

  val allvoucherswithorgid2299 = scenario("GetAllVouchersByOrgID2299")
    .exec(
      http("GetAllVouchersByOrgID2299")
        .get("/finsightsorgandmastersmanagementapi/v1/vouchers")
        .queryParam("fromDate", "2021-04-01")
        .queryParam("toDate", "2023-08-31")
        .queryParam("voucherTypes", "All")
        .header("X-Organization-ID", "2299")  // Set the correct organization ID
        .check(status.is(200))
    ).pause(5)

  val allvoucherswithorgid704 = scenario("GetAllVouchersByOrgID704")
    .exec(
      http("GetAllVouchersByOrgID704")
        .get("/finsightsorgandmastersmanagementapi/v1/vouchers")
        .queryParam("fromDate", "2022-04-01")
        .queryParam("toDate", "2023-08-02")
        .queryParam("voucherTypes", "All")
        .header("X-Organization-ID", "704")  // Set the correct organization ID
        .check(status.is(200))
    ).pause(5)

  val allvoucherswithorgid1571 = scenario("GetAllVouchersByOrgID1571")
    .exec(
      http("GetAllVouchersByOrgID1571")
        .get("/finsightsorgandmastersmanagementapi/v1/vouchers")
        .queryParam("fromDate", "2021-04-01")
        .queryParam("toDate", "2022-03-31")
        .queryParam("voucherTypes", "All")
        .header("X-Organization-ID", "1571")  // Set the correct organization ID
        .check(status.is(200))
    )

  setUp(
    allvoucherswithorgid3619.inject(
      constantConcurrentUsers(concurrentUsers) during (30)
    ),
    allvoucherswithorgid3525.inject(
      constantConcurrentUsers(concurrentUsers) during (30)
    ),
    allvoucherswithorgid2299.inject(
      constantConcurrentUsers(concurrentUsers) during (30)
    ),
    allvoucherswithorgid704.inject(
      constantConcurrentUsers(concurrentUsers) during (30)
    ),
    allvoucherswithorgid1571.inject(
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
