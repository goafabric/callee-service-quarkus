package org.goafabric.calleeservice.cucumber

import io.quarkiverse.cucumber.CucumberOptions
import io.quarkiverse.cucumber.CucumberQuarkusTest

@CucumberOptions(
    features = ["classpath:features"],
    glue = ["org.goafabric.calleeservice.cucumber"],
    plugin = ["pretty", "html:build/reports/cucumber.html"]
)
class RunCucumberTest : CucumberQuarkusTest()