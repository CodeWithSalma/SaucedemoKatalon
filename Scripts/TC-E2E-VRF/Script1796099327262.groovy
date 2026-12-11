import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.llm.keyword.LlmKeywords as LLM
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

WebUI.click(findTestObject('Page_Swag Labs/button_finish'))

WebUI.assertElementText(findTestObject('Page_Swag Labs/span_Checkout_ Complete'), 'Checkout: Complete!', 0)

WebUI.assertElementText(findTestObject('Page_Swag Labs/h2_Thank you for your order'), 'Thank you for your order!', 0)

WebUI.assertElementText(findTestObject('Page_Swag Labs/div_Your order has been dispatched, and will arr'), 'Your order has been dispatched, and will arrive just as fast as the pony can get there!', 
    0)

WebUI.assertElementPresent(findTestObject('Page_Swag Labs/img_Pony Express'), 0)

WebUI.assertElementPresent(findTestObject('Page_Swag Labs/button_generate-pdf-order'), 0)

