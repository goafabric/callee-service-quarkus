package org.goafabric.calleeservice.cucumber

import io.cucumber.java.en.Given
import io.cucumber.java.en.Then
import io.cucumber.java.en.When
import org.junit.jupiter.api.Assertions.assertEquals

class AccountSteps {
    private var balance = 0.0

    @Given("account balance is {double}")
    fun accountBalanceIs(balance: Double) {
        this.balance = balance
    }

    @When("the account is credited with {double}")
    fun theAccountIsCreditedWith(amount: Double) {
        balance += amount
    }

    @Then("account should have a balance of {double}")
    fun accountShouldHaveABalanceOf(expected: Double) {
        assertEquals(expected, balance)
    }
}