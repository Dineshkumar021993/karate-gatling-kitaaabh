package API

import io.gatling.core.Predef._
import io.gatling.http.Predef._

class Groups extends Simulation {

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

  // dashboard/groups-list
  val getdashboardGroupsList = scenario("GetDashboardGroupsList")
    .exec(
      http("GetDashboardGroupsList")
        .get("/finsightsorgandmastersmanagementapi/v1/dashboard/groups-list")
        .header("X-Organization-ID", "7336")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)
   
  // groups
  val getgroups = scenario("GetGroups")
    .exec(
      http("GetGroups")
        .get("/finsightsorgandmastersmanagementapi/v1/groups")
        .header("X-Organization-ID", "7336")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)
  
  // groups/by-group-ids/{groupIds}
  val getgroupsbygroupids = scenario("GetGroupsByGroupIds") 
    .exec(
      http("GetGroupsByGroupIds")
        .get("/finsightsorgandmastersmanagementapi/v1/groups/by-group-ids/430279")
        .header("X-Organization-ID", "7336")
        .queryParam("groupIDs", "430279")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)
   
   // groups/chart-of-accounts
  val getgroupschartofaccounts = scenario("GetGroupsChartOfAccounts")
    .exec(
      http("GetGroupsChartOfAccounts")
        .get("/finsightsorgandmastersmanagementapi/v1/groups/chart-of-accounts")
        .header("X-Organization-ID", "7336")
        .queryParam("from","2024-04-01")
        .queryParam("to","2025-03-30")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    ) 
    .exec(session => logTestResult(session))
    .pause(5)

   // groups/check-unique/name/{name}
  val getgroupcheckuniquenamebyname = scenario("GetGroupsCheckUniqueNameByName")
    .exec(
      http("GetGroupsCheckUniqueNameByName")
        .get("/finsightsorgandmastersmanagementapi/v1/groups/check-unique/name/GroupTest")
        .header("X-Organization-ID", "7336")
        .queryParam("name", "GroupTest")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

    // groups/master-data
  val getgroupsmasterdata = scenario("GetGroupsMasterData")
    .exec(
      http("GetGroupsMasterData")
        .get("/finsightsorgandmastersmanagementapi/v1/groups/master-data")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

   // groups/previous
  val getgroupsprevious = scenario("GetGroupsPrevious")
    .exec(
      http("GetGroupsPrevious")
        .get("/finsightsorgandmastersmanagementapi/v1/groups/previous")
        .header("X-Organization-ID", "7336")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    .exec(session => logTestResult(session))
    .pause(5)

   // groups/{groupid}
  val getgroupsbygroupid = scenario("GetGroupsByGroupID")
    .exec(
      http("GetGroupsByGroupID")
        .get("/finsightsorgandmastersmanagementapi/v1/groups/430279")
        .header("X-Organization-ID", "7336")
        .queryParam("groupID", "430279")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    
    .exec(session => logTestResult(session))
    .pause(5)

    // groups/{groupid}/path
  val getgroupsbygroupidpath = scenario("GetGroupsByGroupIDPath")
    .exec(
      http("GetGroupsByGroupIDPath")
        .get("/finsightsorgandmastersmanagementapi/v1/groups/430279/path")
        .header("X-Organization-ID", "7336")
        .queryParam("groupID", "430279")
        .check(status.saveAs("responseStatus")) // Save status code
        .check(bodyString.saveAs("responseBody")) // Save error response
    )
    
    .exec(session => logTestResult(session))
    .pause(5)
   


  setUp(
    getdashboardGroupsList.inject(injectionProfile),
    getgroups.inject(injectionProfile),
    getgroupsbygroupids.inject(injectionProfile),
    getgroupschartofaccounts.inject(injectionProfile),
    getgroupcheckuniquenamebyname.inject(injectionProfile),
    getgroupsmasterdata.inject(injectionProfile),
    getgroupsprevious.inject(injectionProfile),
    getgroupsbygroupid.inject(injectionProfile),
    getgroupsbygroupidpath.inject(injectionProfile)
  ).protocols(httpProtocol)

}