package API

import io.gatling.core.Predef._
import io.gatling.http.Predef._

class GetVoucherTypesByOrgId extends Simulation {
  val httpProtocol = http.baseUrl("https://devapi.finsights.biz")

  val getVoucherTypesByOrgId = scenario("GetVoucherTypesByOrgId(id=1710001)")
    .exec(
      http("GetVoucherwithId1710001")
        .get("/finsightsorgandmastersmanagementapi/v1/vouchers/GetVoucherTypes")
        .header("X-Organization-ID", "1710001") // Change the organization ID accordingly
        .check(status.is(200))
    )
    .pause(10)
  val getVoucherTypesByOrgId1 = scenario("GetVoucherTypesByOrgId(id=1620002)")
    .exec(
      http("GetVoucherwithId1620002")
        .get("/finsightsorgandmastersmanagementapi/v1/vouchers/GetVoucherTypes")
        .header("X-Organization-ID", "1620002") // Change the organization ID accordingly
        .check(status.is(200))
    )
    .pause(10) 

  val getVoucherTypesByOrgId2 = scenario("GetVoucherTypesByOrgId(id=870019)")
    .exec(
      http("GetVoucherwithId870019")
        .get("/finsightsorgandmastersmanagementapi/v1/vouchers/GetVoucherTypes")
        .header("X-Organization-ID", "870019") // Change the organization ID accordingly
        .check(status.is(200))
    )
    .pause(10)

  // Simulation setup
  setUp(
    getVoucherTypesByOrgId.inject(atOnceUsers(10)).protocols(httpProtocol),
    getVoucherTypesByOrgId1.inject(rampUsers(30).during(20)).protocols(httpProtocol),
    getVoucherTypesByOrgId2.inject(rampUsers(30).during(20)).protocols(httpProtocol)
    
  )
}

