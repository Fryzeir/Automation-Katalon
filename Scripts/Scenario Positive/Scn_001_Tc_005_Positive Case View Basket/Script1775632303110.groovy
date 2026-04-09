import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

WebUI.callTestCase(findTestCase('Scenario Positive/Scn_001_Tc_003_Positive Case View Product'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.setText(findTestObject('Object Repository/Page_Android Quick Start Guide  Automation _24ec22/input_Android OS_quantity'), 
    '3')

WebUI.click(findTestObject('Object Repository/Page_Android Quick Start Guide  Automation _24ec22/button_Add to basket'))

WebUI.click(findTestObject('Object Repository/Page_Android Quick Start Guide  Automation _24ec22/a_View Basket'))

WebUI.setText(findTestObject('Object Repository/Page_Basket  Automation Practice Site/input__cart3636638817772e42b59d74cff571fbb3qty'), 
    '1')

WebUI.click(findTestObject('Object Repository/Page_Basket  Automation Practice Site/input_Coupon_update_cart'))

WebUI.verifyElementVisible(findTestObject('Object Repository/Page_Basket  Automation Practice Site/div_Basket updated'))

