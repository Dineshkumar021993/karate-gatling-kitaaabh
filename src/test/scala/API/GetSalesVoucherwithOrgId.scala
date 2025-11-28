package API

import io.gatling.core.Predef._
import io.gatling.http.Predef._

class GetSalesVoucherwithOrgId extends Simulation{
  val httpProtocol = http.baseUrl("https://devapi.finsights.biz")

  val scn = scenario("Get Sales Vouchers by Organization ID")
    .exec(
      http("GetSalesVouchers")
        .get("/finsightsorgandmastersmanagementapi/v1/vouchers/GetVouchersList/2021-04-01/2022-03-31/Sales")
        .header("X-Organization-ID", "270010") // Change the organization ID accordingly
        .queryParam("fromDate", "2021-04-01")
        .queryParam("toDate", "2022-03-31")
        .queryParam("natureType", "Sales")
        .check(status.is(200))
    )

  setUp(
    scn.inject(rampUsers(50).during(20)).protocols(httpProtocol)
  )

}
