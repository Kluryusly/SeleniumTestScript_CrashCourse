package com.saucedemo.pages;

import com.base.BasePage;
import org.openqa.selenium.By;

public class LoginPage extends BasePage {

    private By usernameField = By.id("user-name");
    private By passwordField = By.id("password");
    private By loginbutton = By.id("login-button");
    private By errormessage = By.cssSelector("#login_button_container h3");
    //html is xpath
    //css is cssselector

    //=============================
    //MANUAL WORK ======================================
    public void setUsername(String username)
    {
        set(usernameField, username);

    }
    public void setPassword(String password)
    {
        set(passwordField, password);
    }
    /// whenever changing pages, always use return the new pages!
    public ProductPage clickLoginButton()
    {
        //transition method needed because it transitiioned to another page
        //this is why its an object!
        click(loginbutton);
        return new ProductPage();
    }
    //MANUAL WORK ======================================
    //AUTOMATIC NEXT PAGE ==============================
    public ProductPage logIntoApplication(String username, String password)
    {
        //permanant getter setter function
        setUsername(username);
        setPassword(password);
        return clickLoginButton();

    }
    //AUTOMATIC NEXT PAGE ==============================
    public String getErrorMessage()
    {
        return find(errormessage).getText();

    }










}
