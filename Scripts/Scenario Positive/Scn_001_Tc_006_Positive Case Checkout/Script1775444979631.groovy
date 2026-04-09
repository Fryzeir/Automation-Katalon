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

WebUI.openBrowser('')

WebUI.navigateToUrl('https://practice.automationtesting.in/')

WebUI.click(findTestObject('Object Repository/Page_Automation Practice Site/a_My Account'))

WebUI.setText(findTestObject('Object Repository/Page_My Account  Automation Practice Site/input__username'), 'katalon17@gmail.com')

WebUI.setText(findTestObject('Object Repository/Page_My Account  Automation Practice Site/input__password'), 'Automationkatalon.00')

WebUI.click(findTestObject('Object Repository/Page_My Account  Automation Practice Site/input_Remember me_rememberme'))

WebUI.click(findTestObject('Object Repository/Page_My Account  Automation Practice Site/input__login'))

WebUI.click(findTestObject('Object Repository/Page_My Account  Automation Practice Site/a_Shop'))

WebUI.click(findTestObject('Object Repository/Page_selenium  Automation Practice Site/a_Android'))

WebUI.click(findTestObject('Object Repository/Page_Android  Automation Practice Site/img_Sale_attachment-shop_catalog size-shop__dbdc79'))

WebUI.setText(findTestObject('Object Repository/Page_Android Quick Start Guide  Automation _24ec22/input_Android OS_quantity'), 
    '3')

WebUI.click(findTestObject('Object Repository/Page_Android Quick Start Guide  Automation _24ec22/button_Add to basket'))

WebUI.click(findTestObject('Object Repository/Page_Android Quick Start Guide  Automation _24ec22/a_View Basket'))

WebUI.click(findTestObject('Object Repository/Page_Basket  Automation Practice Site/div_Basket updated'))

WebUI.click(findTestObject('Object Repository/Page_Checkout  Automation Practice Site/Page_Basket  Automation Practice Site/a_Proceed to Checkout'))

