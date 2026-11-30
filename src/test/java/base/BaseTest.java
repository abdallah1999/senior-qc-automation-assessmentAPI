package base;

import io.restassured.RestAssured;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import config.ConfigReader;

public class BaseTest {

    @BeforeClass(alwaysRun = true)
    public void setUp() {

        RestAssured.baseURI =
                ConfigReader.getProperty("base.url");

        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {

        RestAssured.reset();
    }
}