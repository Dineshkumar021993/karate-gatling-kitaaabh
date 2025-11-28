package API

import io.gatling.core.scenario.Simulation
import io.gatling.core.Predef._
import io.gatling.http.Predef._
import scala.concurrent.duration._

class FrontEndperformance extends Simulation {

    val baseUrl = "https://finsights.biz"
    val concurrentUsers = 50

    val httpProtocol = http.baseUrl(baseUrl)

    val scn = scenario("GUI performance test")
      .exec(
        http("open home page")
        .get("/")
        .check(status.is(200))
      )
      .pause(10)
      .exec(
        http("Tally on mobile")
        .get("/tally-on-mobile")
        .check(status.is(200))
      )
      .pause(10)
      .exec(http("GST reconciliation Page")
        .get("/gst-reconciliation-software")
        .check(status.is(200))
      )
      .pause(10)
      .exec(
        http("pricing page")
        .get(("/pricing"))
        .check(status.is(200))
      )


    setUp(scn
    .inject(constantConcurrentUsers(concurrentUsers) during (20)))
      .protocols(httpProtocol)
}
