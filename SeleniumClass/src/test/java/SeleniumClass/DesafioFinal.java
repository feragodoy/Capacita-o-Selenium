package SeleniumClass;

import java.util.List;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import junit.framework.Assert;

public class DesafioFinal {
    private final String URL = "file:///C:/Users/falvesg/Downloads/desafio_final_selenium_java.html";
    private WebDriver driver;


    @Before
    public final void iniciar(){
        driver = new ChromeDriver();
        driver.get(URL);
        // Assert.assertTrue(driver.findElement(By.id("page-title")).isDisplayed());
    }

    @After
    public void fechar() throws InterruptedException{
        Thread.sleep(3000);
        driver.quit();

    }
    
// Login inválido (teste 01)

    @Test
    public void validarLoginError(){
        driver.findElement(By.id("login-username")).sendKeys("xxxx");
        driver.findElement(By.id("login-password")).sendKeys("12534");
        driver.findElement(By.id("login-submit")).click();

        String mensagem = driver.findElement (By.id("login-error")).getText();
        Assert.assertEquals("❌ Usuário ou senha inválidos. Use admin / 123456",mensagem);
    }

// Login válido (teste 02)

    @Test
    public void validarLoginSucesso(){
        driver.findElement(By.id("login-username")).sendKeys("admin");
        driver.findElement(By.id("login-password")).sendKeys("123456");
        driver.findElement(By.id("login-submit")).click();

        String mensagem = driver.findElement (By.id("login-success")).getText();
        Assert.assertEquals("✅ Login realizado! Redirecionando...",mensagem);
        
}

//Ver Promoção (teste 03)

 @Test
    public void verPromocao() throws InterruptedException{
        validarLoginSucesso();
        Thread.sleep(3000);
        driver.findElement(By.id("promotion-button")).click();
        driver.switchTo().alert().accept();

        String mensagem = driver.findElement (By.id("promotion-message")).getText();
        Assert.assertEquals("🎉 Promoção especial: banho completo com 20% OFF + brinde!",mensagem);

}

// Novo cadastro (teste 04)

/**
 * @throws InterruptedException
 */
@Test
    public void realizarCadastro() throws InterruptedException{
        validarLoginSucesso();
        Thread.sleep(3000);

        driver.findElement(By.id("open-register-page")).click();
        Thread.sleep(2000);

        driver.findElement(By.id("pet-name")).sendKeys("Thor");
        Thread.sleep(2000);

        driver.findElement(By.id("pet-owner")).sendKeys("Fernanda Godoy");
        Thread.sleep(2000);

        WebElement selectEspécie = driver.findElement(By.id("pet-species"));
        Select selectOpcao = new Select(selectEspécie);
        selectOpcao.selectByValue("Cachorro");
        Thread.sleep(3000);

        driver.findElement(By.id("pet-age")).sendKeys("5 anos");
        Thread.sleep(2000);

        driver.findElement(By.id("pet-notes")).sendKeys("Alergias, comportamento, medicamentos...");
        Thread.sleep(2000);

        WebElement checkbox = driver.findElement(By.id("pet-vaccinated"));
        checkbox.click();
        Thread.sleep(2000);

         driver.findElement(By.id("save-pet-button")).click();

        String mensagem = driver.findElement (By.id("pet-success")).getText();
        Assert.assertEquals("✅ Pet cadastrado com sucesso!",mensagem);

    }

    // Sair da conta (teste 05)
@Test
    public void validarLogoutSucesso() throws InterruptedException{
        validarLoginSucesso();
        Thread.sleep(3000);
        
        driver.findElement(By.id("logout-button")).click();
        Thread.sleep(3000);

        Assert.assertTrue(driver.findElement(By.id("user-status")).isDisplayed());
        
    }
}