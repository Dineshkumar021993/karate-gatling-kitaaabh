package API

import io.gatling.core.Predef._
import io.gatling.http.Predef._

class GETVoucherWithVoucherType extends Simulation {

  val httpProtocol = http.baseUrl("https://devapi.finsights.biz")

  val GETVoucherWithVoucherType = scenario("Get voucher with specification to voucherType")
    .exec(
      http("getVoucherType")
        .get("/finsightsorgandmastersmanagementapi/v1/vouchers/GetVoucherTypes/Journal")
        .header("X-Organization-ID", "1710001")
        .header("voucherType", "Journal")
        .check(status.is(200))
    )
    // .pause(10)
  
  setUp(
    GETVoucherWithVoucherType.inject(rampUsers(100).during(20))
    .protocols(httpProtocol),

  )
}

