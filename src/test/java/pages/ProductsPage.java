package pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import java.time.Duration;

import static com.codeborne.selenide.CollectionCondition.*;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.*;

public class ProductsPage {
    final SelenideElement title = $x("//*[text()='Products']");
    final SelenideElement titleName = $(byText("Products"));
    final SelenideElement shoppingCartButton = $x("//*[@data-test='shopping-cart-link']");
    final SelenideElement itemName = $x("//*[@data-test='inventory-item-name']");

    final ElementsCollection items = $$x("//*[@data-test='inventory-item']");
    final ElementsCollection itemsPrice = $$(".inventory_item_price");
    final ElementsCollection socialButtons = $$x("//*[contains(@data-test,'social')]");

    public ProductsPage checkPageOpen() {
        title.shouldBe(visible, Duration.ofSeconds(5));
        titleName.shouldBe(exist);
        shoppingCartButton.shouldHave(attribute("aria-label", "Cart, empty"));

        return this;
    }

    public ProductsPage checkSizeCollections() {
        items.shouldHave(sizeGreaterThanOrEqual(6));
        itemsPrice.shouldHave(size(6));

        return this;
    }

    public ProductsPage checkColorElements() {
        itemName.should(cssValue("color", "rgba(24, 88, 58, 1)"));

        return this;
    }

    public ProductsPage checkTexts() {
        items.texts().contains("Add to cart");
        items.findBy(text("Test.allTheThings() T-Shirt (Red)")).should(exist);
        items.first().shouldHave(text("Sauce Labs Backpack"));
        itemsPrice.first().shouldHave(Condition.matchText("^\\$\\d+\\.\\d{2}$"));
        socialButtons.shouldHave(texts("X", "Facebook", "LinkedIn"));

        return this;
    }
}
