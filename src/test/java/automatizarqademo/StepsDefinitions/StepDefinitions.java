package automatizarqademo.StepsDefinitions;


import automatizarqademo.web.Pages.DemoHRMPage;
import config.web.WebDriverHelper;
import config.web.WebDriverProperties;
import io.cucumber.java.Scenario;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Y;
import lombok.extern.java.Log;
import org.openqa.selenium.WebDriver;


@Log
public class StepDefinitions extends WebDriverHelper {

    WebDriver driver = null;
    Scenario scenario = null;

    public StepDefinitions() {
        driver = Hooks.driver;
        scenario = Hooks.scenario;
        windowsHandle.put("main", driver.getWindowHandle());
    }

    DemoHRMPage demoHRMPage = new DemoHRMPage();


    WebDriverProperties wdp = new WebDriverProperties();


    @Dado("El usuario completa el cuadro de texto del nombre de usuario")
    public void el_usuario_completa_el_cuadro_de_texto_del_nombre_de_usuario() {
        demoHRMPage.fillUsername(driver, "roberto");
    }

    @Y("El usuario completa el cuadro de texto del email de usuario")
    public void el_usuario_completa_el_cuadro_de_texto_del_email_de_usuario() {
        demoHRMPage.fillEmail(driver, "krok_dj@hotmail.com");
    }

    @Y("El usuario completa el cuadro de texto del direccion actual  de usuario")
    public void el_usuario_completa_el_cuadro_de_texto_del_direccion_actual_de_usuario() {
        demoHRMPage.fillcurrent(driver, "xxxx");
    }

    @Y("El usuario completa el cuadro de texto del Direccion permanente  de usuario")
    public void el_usuario_completa_el_cuadro_de_texto_del_direccion_permanente_de_usuario() {
        demoHRMPage.fillpermanent(driver, "hotmail.com");
    }

    @Cuando("El usuario hace clic en el botón")
    public void el_usuario_hace_clic_en_el_botón() {
        demoHRMPage.clickLoginButton(driver);
    }

}