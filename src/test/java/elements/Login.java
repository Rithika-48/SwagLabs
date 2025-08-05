package elements;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Login {

    @FindBy(name = "user-name")
    WebElement userName;

    @FindBy(name = "password")
    WebElement password;

    @FindBy(id = "login-button")
    WebElement loginButton;

    public void sendUserName(String username) {
        userName.sendKeys(username);
    }

    public void sendPassword(String pass) {
        password.sendKeys(pass);
    }

    public void clickLoginButton() {
        loginButton.click();
    }
}
