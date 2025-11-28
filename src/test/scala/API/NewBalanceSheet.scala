package API

import io.gatling.core.Predef._
import io.gatling.http.Predef._
import scala.concurrent.duration._


class NewBalanceSheet extends Simulation {

  // Global configuration
  val baseUrl = "https://devapi.finsights.biz"
  val concurrentUsers = 20
  val rampusers = 20
  val rampDuration = 10

  val httpProtocol = http.baseUrl(baseUrl)

  val scn = scenario("NewBalanceSheet-ORGID-2282")
    .exec(
      http("NewBalanceSheet-ORGID-2282")
        .get("/kitaabreportsapi/v1/reports/balanceSheet")
        .header("X-Organization-ID", "2282")
        .queryParam("orgId","2282")
        .queryParam("fromDate", "2023-04-01")
        .queryParam("toDate", "2024-04-28")
        .queryParam("showCNCSeperately","false")
        .queryParam("exchangeRate","10")
        .queryParam("reportingUnit","At%20Actuals")
        .check(status.is(200))
    )
  val scn1 = scenario("NewBalanceSheet-ORGID-2101")
    .exec(
      http("NewBalanceSheet-ORGID-2101")
        .get("/kitaabreportsapi/v1/reports/balanceSheet")
        .header("X-Organization-ID", "2101")
        .queryParam("orgId","2101")
        .queryParam("fromDate", "2021-04-01")
        .queryParam("toDate", "2022-01-03")
        .queryParam("showCNCSeperately","true")
        .queryParam("exchangeRate","1")
        .queryParam("reportingUnit","AtActuals")
        .check(status.is(200))
    )
   val scn2 = scenario("NewBalanceSheet-ORGID-2216")
    .exec(
      http("NewBalanceSheet-ORGID-2216")
        .get("/kitaabreportsapi/v1/reports/balanceSheet")
        .header("X-Organization-ID", "2216")
        .queryParam("orgId","2216")
        .queryParam("fromDate", "2017-04-01")
        .queryParam("toDate", "2023-07-24")
        .queryParam("showCNCSeperately","true")
        .queryParam("exchangeRate","1")
        .queryParam("reportingUnit","At%20Actuals")
        .check(status.is(200))
    )

  setUp(
    scn.inject(
      constantConcurrentUsers(concurrentUsers) during (10)
      // rampUsers(rampusers) during (rampDuration.seconds)          
      ),    

    scn1.inject(
      constantConcurrentUsers(concurrentUsers) during (10)   
      // rampUsers(rampusers) during (rampDuration.seconds)
      ),  
  
    scn2.inject(
      constantConcurrentUsers(concurrentUsers) during (10)     
      // rampUsers(rampusers) during (rampDuration.seconds)
      )
  ).protocols(httpProtocol)
//   .throttle(
//     reachRps(10) in (10),
//     holdFor(5),
//     jumpToRps(5),
//     holdFor(5)
//   )
}

