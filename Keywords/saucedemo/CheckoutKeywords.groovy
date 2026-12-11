package saucedemo

import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.checkpoint.Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.llm.keyword.LlmKeywords as LLM
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testcase.TestCase
import com.kms.katalon.core.testdata.TestData
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows

import internal.GlobalVariable
import java.math.RoundingMode


public class CheckoutKeywords {
	
	// Katalog harga = sumber kebenaran, terpisah dari halaman
	static final Map<String, BigDecimal> PRICES = [
		'Sauce Labs Backpack'               : 29.99,
		'Sauce Labs Bike Light'             : 9.99,
		'Sauce Labs Bolt T-Shirt'           : 15.99,
		'Sauce Labs Fleece Jacket'          : 49.99,
		'Sauce Labs Onesie'                 : 7.99,
		'Test.allTheThings() T-Shirt (Red)' : 15.99
	]
	static final BigDecimal TAX_RATE = 0.08

	@Keyword
	def verifyTotals(List<String> itemNames) {
		itemNames.each { assert PRICES.containsKey(it) : "Produk tidak ada di katalog: ${it}" }

		BigDecimal expItem  = itemNames.collect { PRICES[it] }.sum().setScale(2)
		BigDecimal expTax   = (expItem * TAX_RATE).setScale(2, RoundingMode.HALF_UP)
		BigDecimal expTotal = (expItem + expTax).setScale(2)

		WebUI.verifyMatch(WebUI.getText(findTestObject('Page_Swag Labs/lbl_ItemTotal')),
			"Item total: \$${expItem.toPlainString()}", false)
		WebUI.verifyMatch(WebUI.getText(findTestObject('Page_Swag Labs/lbl_Tax')),
			"Tax: \$${expTax.toPlainString()}", false)
		WebUI.verifyMatch(WebUI.getText(findTestObject('Page_Swag Labs/lbl_Total')),
			"Total: \$${expTotal.toPlainString()}", false)
	}
}
