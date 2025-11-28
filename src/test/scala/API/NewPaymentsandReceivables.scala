package API

import io.gatling.core.Predef._
import io.gatling.http.Predef._

class NewPaymentsandReceivables extends Simulation {

  // Global configuration
  val baseUrl = "https://devapi.finsights.biz"
  val concurrentUsers = 5

  val httpProtocol = http.baseUrl(baseUrl)

  val scn = scenario("NewPaymentsandReceivables")
    .exec(
      http("NewPaymentsandReceivables")
        .get("/kitaabreportsapi/v1/reports/LedgerWiseBillsPayableAndReceivableList")
        .header("X-Organization-ID", "2282")
        .queryParam("fromDate", "2023-04-01")
        .queryParam("toDate", "2024-07-24")
        .check(status.is(200))
    )

  setUp(
    scn.inject(
      constantConcurrentUsers(concurrentUsers) during (5)
    )
  ).protocols(httpProtocol)
   .throttle(
    reachRps(3) in (5),
    holdFor(5),
    jumpToRps(3),
    holdFor(2)
  )
}
