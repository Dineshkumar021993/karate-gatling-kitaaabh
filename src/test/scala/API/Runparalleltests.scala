package API

import io.gatling.core.Predef._
import io.gatling.http.Predef._

class Runparalleltests extends Simulation {

  // Global configuration
  val baseUrl = "https://devapi.finsights.biz/finsightsorgandmastersmanagementapi"
  val concurrentUsers = 50

  val httpProtocol = http.baseUrl(baseUrl)

  val scn = scenario("RunParallelTests")
    .exec(
      http("CostCategoryTree")
        .get("/v1/cost-categories/tree")
        .header("X-Organization-ID", "270010")
        .check(status.is(200))
    )
    .pause(10)
    .exec(
      http("CostCategoriesCheckUniqueAlias")
        .get("/v1/cost-categories/check-unique/alias/Primary%20Cost%20Category")
        .header("X-Organization-ID", "270010")
        .header("CostCategoryAlias", "E6")
        .check(status.is(200))
    )
    .pause(10)
    .exec(
      http("CostCategoriesCheckUniqueName")
        .get("/v1/cost-categories/check-unique/name/Primary%20Cost%20Category")
        .header("X-Organization-ID", "270010")
        .header("CostCategoryName", "Primary Cost Category")
        .check(status.is(200))
    )
    .pause(10)
    .exec(
      http("GetCentersByCostCategoriesByOrgIdByCateGoryId")
        .get("/v1/cost-categories/1530001/centers")
        .header("X-Organization-ID", "270010")
        .header("CategoryID", "1530001")
        .check(status.is(200))
    )
    .pause(10)
    .exec(
      http("GetCostCategories")
        .get("/v1/cost-categories")
        .header("X-Organization-ID", "270010")
        .check(status.is(200))
    )
    .pause(10)
    .exec(
      http("GetCostCatogoriesByCategoryId")
        .get("/v1/cost-categories/1530001")
        .header("X-Organization-ID", "270010")
        .header("CategoryID", "1530001")
        .check(status.is(200))
    )
    .pause(10)
    .exec(
      http("GetCostCategoryCentesByOrgIdCategoryIdCenterId")
        .get("/v1/cost-categories/0/centers/1500001")
        .header("X-Organization-ID", "270010")
        .header("CategoryID", "0")
        .header("CenterID", "1500001")
        .check(status.is(200))
    )
    .pause(10)
    .exec(
      http("GetCostCenterClassesByOrgId")
        .get("/v1/cost-center-classes")
        .header("X-Organization-ID", "1")
        .check(status.is(200))
    )
    .pause(10)
    .exec(
      http("GetCostCenterClassesBareBones")
        .get("/v1/cost-center-classes/bare-bones")
        .header("X-Organization-ID", "150028")
        .check(status.is(200))
    )
    .pause(10)
    .exec(
      http("GetCostCenterClassesByCostCenterClassId")
        .get("/v1/cost-center-classes/90001")
        .header("X-Organization-ID", "1")
        .header("costCenterClassID", "90001")
        .check(status.is(200))
    )
    .pause(10)
    .exec(
      http("GetCostCenterClassesCheckUniquenameByCostCenterClassName")
        .get("/v1/cost-center-classes/check-unique/name/Home%20Appliances-721")
        .header("X-Organization-ID", "1")
        .header("costCenterClassName", "Home Appliances-721")
        .check(status.is(200))
    )
    .pause(10)    
    .exec(
      http("GetCostCenterClassesGridTree")
        .get("/v1/cost-center-classes/grid-tree")
        .header("X-Organization-ID", "1")        
        .check(status.is(200))
    )
    .pause(10)
    .exec(
      http("GetCostCentresCheckUniqueNameByCostCenterName")
        .get("/v1/cost-centers/check-unique/name/AP31CT8359%20CLA")
        .header("X-Organization-ID", "1")
        .header("costCenterName","AP31CT8359 CLA")        
        .check(status.is(200))
    )
    .pause(10)
    .exec(
      http("GetCostCentersTreeByCategoryId")
        .get("/v1/cost-categories/0/cost-centers/tree")
        .header("X-Organization-ID", "270010")
        .header("categoryID","0")        
        .check(status.is(200))
    )
    .pause(10)
    .exec(
      http("GetCostCentersTreeByOrgId")
        .get("/v1/cost-centers/tree")
        .header("X-Organization-ID", "30502")              
        .check(status.is(200))
    )
    .pause(10)
    .exec(
      http("GetCostCentersByOrgId")
        .get("/v1/cost-centers")
        .header("X-Organization-ID", "1")              
        .check(status.is(200))
    )
    .pause(10)
   
  setUp(
    scn.inject(
      constantConcurrentUsers(concurrentUsers) during (20)
    )
  ).protocols(httpProtocol)
}
