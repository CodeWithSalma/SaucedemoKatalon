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

// 1. Panggil file data dari folder Data Files
'// 1. Panggil file data dari folder Data Files'
def data = findTestData('Data Files/DT-CHK-001')

// 2. Looping dari baris ke-1 sampai baris terakhir
//for (int row = 1; row <= data.getRowNumbers(); row++) {
// Ambil nilai berdasarkan nama kolom dan nomor baris
'// 2. Looping dari baris ke-1 sampai baris terakhir\n//for (int row = 1; row <= data.getRowNumbers(); row++) {\n// Ambil nilai berdasarkan nama kolom dan nomor baris'
int row = 1

String FirstName = data.getValue('FirstName', row)

String LastName = data.getValue('LastName', row)

String PostalCode = data.getValue('PostalCode', row)

WebUI.callTestCase(findTestCase('TC-CRT-001'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Page_Swag Labs/a_Cart, 1 items'))

WebUI.click(findTestObject('Page_Swag Labs/button_checkout'))

WebUI.setText(findTestObject('Page_Swag Labs/input_First Name'), FirstName)

WebUI.setText(findTestObject('Page_Swag Labs/input_Last Name'), LastName)

WebUI.setText(findTestObject('Page_Swag Labs/input_Zip_Postal Code'), PostalCode)

WebUI.click(findTestObject('Page_Swag Labs/input_continue'))

WebUI.verifyMatch(WebUI.getUrl(), 'https://www.saucedemo.com/checkout-step-two.html', true)

WebUI.assertElementText(findTestObject('Page_Swag Labs/span_Checkout_ Overview'), 'Checkout: Overview', 0)

WebUI.assertElementText(findTestObject('Page_Swag Labs/div_Sauce Labs Backpack'), 'Sauce Labs Backpack', 0)

WebUI.assertElementText(findTestObject('Page_Swag Labs/div_29.99'), '$29.99', 0)

