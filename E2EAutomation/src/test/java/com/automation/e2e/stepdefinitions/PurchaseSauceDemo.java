package com.automation.e2e.stepdefinitions;

import com.automation.e2e.questions.OrderStatus;
import com.automation.e2e.tasks.AddProduct;
import com.automation.e2e.tasks.Checkout;
import com.automation.e2e.tasks.ViewCart;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import static org.hamcrest.Matchers.is;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class PurchaseSauceDemo {

    @When("I add two products to the cart")
    public void iAddTwoProductsToTheCart() {
        theActorInTheSpotlight().attemptsTo(AddProduct.ST());
    }
    @When("I view the shopping cart")
    public void iViewTheShoppingCart() {
        theActorInTheSpotlight().attemptsTo(ViewCart.ST());
    }
    @When("I complete the purchase form with my details")
    public void iCompleteThePurchaseFormWithMyDetails() {
        theActorInTheSpotlight().attemptsTo(Checkout.ST());
    }
    @Then("I should see the confirmation message")
    public void iShouldSeeTheConfirmationMessage() {
        theActorInTheSpotlight().should(
                seeThat(OrderStatus.validateMessage(), is(true))
        );
    }

}
