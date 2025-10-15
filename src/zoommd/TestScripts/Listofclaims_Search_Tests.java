package zoommd.TestScripts;

import org.testng.annotations.Test;

import zoommd.CreateClaim_Pages.Billing_Mainmenu;
import zoommd.CommonLibrary.SupertestScript;

@Test
public class Listofclaims_Search_Tests extends SupertestScript {
	public void clickonlistofclaimsbutton()
	{
	Billing_Mainmenu locbm = new Billing_Mainmenu();
	locbm.clickonBillingMainmenuButton();
	locbm.clickonClaimsLink();
	locbm.clickonlistofclaimslink();
	}
}
