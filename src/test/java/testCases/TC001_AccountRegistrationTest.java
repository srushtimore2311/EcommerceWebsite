  package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass{

	
	@Test(groups= {"regression","master"})
	public void verify_account_registration() {
		try {
		HomePage hp=new HomePage(driver);
		
		hp.clickMyAccount();
		logger.info("click my account..");
		hp.clickRegister();
		logger.info("click register link..");
		AccountRegistrationPage repage=new AccountRegistrationPage(driver);
		logger.info("create customer details..");
		repage.setFirstName(randomeString().toUpperCase());
		repage.setLastName(randomeString().toUpperCase());
		repage.setEmail(randomeString()+"@gmail.com");
		repage.setTelephone(randomeNumber());
		
		String password=randomAlphaNumeric();
		repage.setPassword(password);
		repage.setConfirmPassword(password);
		repage.setPrivacyPolicy();
		repage.clickContinue();
		logger.info("validating excepting message..");
		String confmsg=repage.getConfirmationMsg();
		Assert.assertEquals(confmsg, "Your Account Has Been Created!");
		
	}catch(Exception e) {
		logger.error("Test failed...");
		Assert.fail();
	}
	
	}
	
	
}
