package testCases;

import org.apache.commons.lang3.RandomStringUtils;
import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.HomePage;
import pageObjects.RegistrationPage;

public class TC001_AccountRegistrationTest extends BaseClass {

    @Test(groups={"Regression","Master"})
    public void verify_account_registration() {

        logger.info("===== Account Registration Test Started =====");

        try {

            HomePage hp = new HomePage(driver);
            logger.info("HomePage object created");

            hp.clickMyAccount();
            logger.info("Clicked on My Account");

            hp.clickRegister();
            logger.info("Clicked on Register option");

            RegistrationPage regpage = new RegistrationPage(driver);
            logger.info("RegistrationPage object created");

            regpage.setFirstName(
                RandomStringUtils.randomAlphabetic(1).toUpperCase() +
                RandomStringUtils.randomAlphabetic(5).toLowerCase()
            );
            logger.info("Entered First Name");

            regpage.setLastName(randomString());
            logger.info("Entered Last Name");

            regpage.setEmail(randomString() + "@gmail.com");
            logger.info("Entered Email address");

            regpage.setTelephone(randomNumber());
            logger.info("Entered Telephone number");

            String password = randomAlphaNumeric();
            regpage.setPassword(password);
            regpage.setConfirmPwd(password);
            logger.info("Entered Password and Confirm Password");

            regpage.setPrivacyPolicy();
            logger.info("Accepted Privacy Policy");

            regpage.clickContinue();
            logger.info("Clicked on Continue button");

            if (regpage.isAccountCreated()) {
                logger.info("Account created successfully – Test PASSED");
            } else {
                logger.error("Account creation failed – Test FAILED");
                Assert.fail("Account was not created");
            }

        } catch (Exception e) {

            logger.error("Exception occurred during account registration test", e);
            Assert.fail("Test failed due to exception: " + e.getMessage());

        } finally {
            logger.info("===== Account Registration Test Finished =====");
        }
    }
}

