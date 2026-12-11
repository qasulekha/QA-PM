package biz.promanage.tests;

import org.testng.annotations.Test;
import org.testng.Assert;

import biz.promanage.Pages.SonicWallPage;
import biz.promanage.base.BaseTest;

public class SonicWallTest extends BaseTest {

   
        @Test
        public void sonicWallLogin() {

            String url =
                "https://rmz.sulekha.net/sonicui/7/login/#/";

            getDriver().get(url);
            getDriver().manage().window().maximize();

            SonicWallPage sonicwallPage =
                new SonicWallPage(getDriver(), getTest());

            // Hardcoded SonicWall credentials
            String userName = "QA";
            String password = "!@QATesting@2026";

            sonicwallPage.login(userName, password);
            
           
        }
    }
