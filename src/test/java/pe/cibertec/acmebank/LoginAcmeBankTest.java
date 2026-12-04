package pe.cibertec.acmebank;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.nio.file.Path;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;

class LoginAcmeBankTest {

    private WebDriver driver;

    @BeforeEach
    void setUp() {
        // 1 y 2. Configurar WebDriver para Chrome e inicializar el driver
        //        (Selenium Manager descarga automáticamente el chromedriver)
        driver = new ChromeDriver();

        // 3. Maximizar ventana
        driver.manage().window().maximize();

        // 4. Eliminar cookies
        driver.manage().deleteAllCookies();

        // 5. Implicit Wait de 10 segundos
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // 6. Navegar a la página del ejercicio
        String url = Path.of("src/test/resources/login_acmebank.html").toUri().toString();
        driver.get(url);
    }



    @AfterEach
    void tearDown() {
        // C. Cerrar la sesión: cierra todas las ventanas y termina el chromedriver
        if (driver != null) {
            driver.quit();
        }
    }



    @Test
    @DisplayName("A: la página de login de ACME Bank se abre correctamente")
    void abrePaginaDeLogin() {
        assertEquals("ACME Bank - Login", driver.getTitle());
        pausa();
    }


    @Test
    @DisplayName("Escenario 1: login exitoso muestra 'Bienvenido, admin'")
    void loginExitoso() {
        driver.findElement(By.id("username")).sendKeys("admin");
        driver.findElement(By.id("password")).sendKeys("12345");
        driver.findElement(By.id("loginBtn")).click();

        String mensaje = driver.findElement(By.id("mensaje")).getText();
        pausa();

        assertEquals("Bienvenido, admin", mensaje);
    }


    @Test
    @DisplayName("Escenario 2: credenciales inválidas muestra 'Credenciales inválidas'")
    void credencialesInvalidas() {
        driver.findElement(By.id("username")).sendKeys("usuario_falso");
        driver.findElement(By.id("password")).sendKeys("clave_mala");
        driver.findElement(By.id("loginBtn")).click();

        String mensaje = driver.findElement(By.id("mensaje")).getText();
        pausa();

        assertEquals("Credenciales inválidas", mensaje);
    }


    @Test
    @DisplayName("Escenario 3: campos vacíos muestra 'Todos los campos son obligatorios'")
    void camposVacios() {
        driver.findElement(By.id("loginBtn")).click();

        String mensaje = driver.findElement(By.id("mensaje")).getText();
        pausa();

        assertEquals("Todos los campos son obligatorios", mensaje);
    }



    // Pausa de 2 segundos (sleep) para poder ver y capturar el navegador
    private void pausa() {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}