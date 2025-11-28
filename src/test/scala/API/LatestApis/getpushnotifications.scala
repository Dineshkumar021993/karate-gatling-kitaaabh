package API

import io.gatling.core.Predef._
import io.gatling.http.Predef._

class PushNotification extends Simulation {

  // Global configuration
  val baseUrl = "https://devapi.finsights.biz"
  val concurrentUsers = 1

  val httpProtocol = http.baseUrl(baseUrl)

  val getpushnotification = scenario("GetPushNotification")
    .exec(
      http("GetPushNotification")
        .get("/finsightsorgandmastersmanagementapi/v1/assets/images/kitaab-icon")
        .check(status.is(200))
    )
    .pause(5) 

  // push notifications/messages
  val getpushnotificationmessages = scenario("GetPushNotificationMessages")
    .exec(
      http("GetPushNotificationMessages")
        .get("/finsightsorgandmastersmanagementapi/v1/pushNotification/messages")
        .header("X-Organization-ID", "4513")  // Set the correct organization ID
        .header("X-User-ID", "30002")  // Set the correct user ID
        .check(status.is(200))
    )
  // push notifications/un-read messages/count
   val getpushnotificationunreadmessagescount = scenario("GetPushNotificationUnreadMessagesCount")
    .exec(
      http("GetPushNotificationUnreadMessagesCount")
        .get("/finsightsorgandmastersmanagementapi/v1/pushNotification/unread-messages/count")
        .header("X-Organization-ID", "4513")  // Set the correct organization ID
        .header("X-User-ID", "30002")  // Set the correct user ID
        .check(status.is(200))
    )

  setUp(
    getpushnotification.inject(
      constantConcurrentUsers(concurrentUsers) during (10)
    ),
    getpushnotificationmessages.inject(
      constantConcurrentUsers(concurrentUsers) during (10)
    ),
    getpushnotificationunreadmessagescount.inject(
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
