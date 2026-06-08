package pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$x;

public class BasePage {

    public static SelenideElement waiter = $x("//span[@class='loading']");
}
