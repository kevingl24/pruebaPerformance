package example;

import io.gatling.javaapi.core.*;
import io.gatling.javaapi.http.*;

import static io.gatling.javaapi.core.CoreDsl.*;
import static io.gatling.javaapi.http.HttpDsl.*;

public class BasicSimulation extends Simulation {

  HttpProtocolBuilder httpProtocol = http
          .baseUrl("https://automationexercise.com")
          .header("Content-Type", "application/x-www-form-urlencoded");

  ScenarioBuilder searchProductScenario = scenario("Search Product Load Test")
          .exec(
                  http("Search Product Request")
                          .post("/api/searchProduct")
                          .formParam("search_product", "tshirt")
                          .check(status().is(200))
          );

  {
    setUp(
            searchProductScenario.injectOpen(
                    rampUsers(50).during(60),
                    constantUsersPerSec(50).during(240)
            )
    ).protocols(httpProtocol);
  }
}
