package automatizarqademo.web.Pages;


import automatizarqademo.web.PageObjects.DemoHRMPageObjects;
import config.web.WebDriverHelper;
import lombok.extern.java.Log;
import org.apache.commons.lang3.StringUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.SkipException;

@Log
public class DemoHRMPage extends WebDriverHelper {
    DemoHRMPageObjects demoHRMPageObjects = new DemoHRMPageObjects();

    // public void login(WebDriver driver, String user, String email, String curr, String per) {
    //   fillUsername(driver, user);
    // fillEmail(driver, email);
    //fillcurrent(driver, curr);
    //fillpermanent(driver, per);
    //clickLoginButton(driver);
    //}

    //  public void loginAdminUser(WebDriver driver) {
    //    JSONObject adminUser = adminUserCredentials();

    //String user = adminUser.get("userName").toString();
    //  String pass = adminUser.get("password").toString();

    // fillUsername(driver, user);
    // fillEmail(driver, pass);
    // clickLoginButton(driver);
    //}

    public void fillUsername(WebDriver driver, String user) {
        WebElement userNameElm = getElement(driver, demoHRMPageObjects.userNameLoc);

        if (StringUtils.isEmpty(user)) {
            throw new SkipException("Variable user is empty");
        }

        if (userNameElm != null) {
            userNameElm.sendKeys(user);
        } else {
            throw new SkipException("Username text box is not present");
        }
    }

    public void fillEmail(WebDriver driver, String email) {
        WebElement userEmailElm = getElement(driver, demoHRMPageObjects.emailLoc);

        if (StringUtils.isEmpty(email)) {
            throw new SkipException("Variable password is empty");
        }

        if (userEmailElm != null) {
            userEmailElm.sendKeys(email);
        } else {
            throw new SkipException("Password text box is not present");
        }
    }

    public void fillcurrent(WebDriver driver, String current) {
        WebElement usercurrentElm = getElement(driver, demoHRMPageObjects.currentLoc);

        if (StringUtils.isEmpty(current)) {
            throw new SkipException("Variable password is empty");
        }

        if (usercurrentElm != null) {
            usercurrentElm.sendKeys(current);
        } else {
            throw new SkipException("Password text box is not present");
        }
    }

    public void fillpermanent(WebDriver driver, String permanent) {
        WebElement usercurrentElm = getElement(driver, demoHRMPageObjects.permanentLoc);

        if (StringUtils.isEmpty(permanent)) {
            throw new SkipException("Variable password is empty");
        }

        if (usercurrentElm != null) {
            usercurrentElm.sendKeys(permanent);
        } else {
            throw new SkipException("Password text box is not present");
        }
    }

    public void clickLoginButton(WebDriver driver) {
        WebElement loginButtonElm = getElement(driver, demoHRMPageObjects.boton);

        if (loginButtonElm != null) {
            loginButtonElm.click();
        } else {
            throw new SkipException("Login Button is not present");
        }
    }


}
