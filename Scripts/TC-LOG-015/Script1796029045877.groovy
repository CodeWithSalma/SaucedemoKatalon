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

// 3. Jalankan langkah pengujian untuk setiap baris data
WebUI.openBrowser(null)

WebUI.navigateToUrl('https://www.saucedemo.com/inventory.html')

WebUI.waitForPageLoad(3)

WebUI.assertElementText(findTestObject('Page_Swag Labs/h3_Epic sadface_ Username and password do not ma'), 'Epic sadface: You can only access \'/inventory.html\' when you are logged in.', 
    0)

WebUI.assertElementVisible(findTestObject('Page_Swag Labs/svg_img'), 0)

WebUI.assertElementVisible(findTestObject('Page_Swag Labs/svg_img_1'), 0)

WebUI.closeBrowser()

