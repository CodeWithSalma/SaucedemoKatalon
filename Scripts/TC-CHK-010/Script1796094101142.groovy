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

WebUI.callTestCase(findTestCase('TC-CRT-001'), [:], FailureHandling.STOP_ON_FAILURE)

//WebUI.click(findTestObject('Page_Swag Labs/button_add-to-cart-sauce-labs-bike-light'))

// Tinggal ganti nama produk sesuai kebutuhan tanpa peduli posisinya di urutan ke berapa
WebUI.click(findTestObject('Page_Swag Labs/btn_AddToCartByProductName', [('namaProduk') : 'Sauce Labs Bike Light']))

WebUI.assertElementText(findTestObject('Page_Swag Labs/span_2'), '2', 0)

WebUI.click(findTestObject('Page_Swag Labs/a_Cart'))

WebUI.click(findTestObject('Page_Swag Labs/button_checkout'))

WebUI.callTestCase(findTestCase('TC-INS-USER'), [:], FailureHandling.STOP_ON_FAILURE)

// CHK-010 (2 item)
CustomKeywords.'saucedemo.CheckoutKeywords.verifyTotals'(['Sauce Labs Backpack', 'Sauce Labs Bike Light'])

