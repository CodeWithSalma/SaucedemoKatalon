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
import org.openqa.selenium.WebElement

// 1. Panggil file data dari folder Data Files
'// 1. Panggil file data dari folder Data Files'
def data = findTestData('Data Files/DT-LOG-001-Username')

// 2. Looping dari baris ke-1 sampai baris terakhir
//for (int row = 1; row <= data.getRowNumbers(); row++) {
// Ambil nilai berdasarkan nama kolom dan nomor baris
'// 2. Looping dari baris ke-1 sampai baris terakhir\n//for (int row = 1; row <= data.getRowNumbers(); row++) {\n// Ambil nilai berdasarkan nama kolom dan nomor baris'
int row = 1

String Username = data.getValue('Username', row)

String Password = data.getValue('Password', row)

// 3. Jalankan langkah pengujian untuk setiap baris data
'// 3. Jalankan langkah pengujian untuk setiap baris data'
WebUI.openBrowser(null)

WebUI.navigateToUrl('https://www.saucedemo.com/')

WebUI.setText(findTestObject('Page_Swag Labs/input_Username'), Username)

WebUI.setEncryptedText(findTestObject('Page_Swag Labs/input_Password'), Password)

WebUI.click(findTestObject('Page_Swag Labs/input_login-button'))

WebUI.waitForPageLoad(3)

WebUI.verifyMatch(WebUI.getUrl(), 'https://www.saucedemo.com/inventory.html', true)

WebUI.assertElementText(findTestObject('Page_Swag Labs/span_Products'), 'Products', 0)

// 1. Tunggu minimal 1 produk muncul di layar
WebUI.waitForElementVisible(findTestObject('Page_Swag Labs/item_InventoryProduct'), 10)

// 2. Ambil semua elemen yang cocok dengan XPath tersebut dan hitung jumlahnya
List<WebElement> daftarProduk = WebUI.findWebElements(findTestObject('Page_Swag Labs/item_InventoryProduct'), 10)
int jumlahProduk = daftarProduk.size()

// 3. Verifikasi bahwa jumlahnya adalah 6
WebUI.verifyEqual(jumlahProduk, 6)

//WebUI.assertElementPresent(findTestObject('Page_Swag Labs/div_Sauce Labs Bolt T-ShirtGet your testing supe'), 0)

//WebUI.assertElementPresent(findTestObject('Page_Swag Labs/div_Sauce Labs OnesieRib snap infant onesie for'), 0)

//WebUI.assertElementPresent(findTestObject('Page_Swag Labs/div_Sauce Labs Bike LightA red light isnt the d'), 0)

//WebUI.assertElementPresent(findTestObject('Page_Swag Labs/div_Sauce Labs Fleece JacketIts not every day t'), 0)

//WebUI.assertElementPresent(findTestObject('Page_Swag Labs/div_Test.allTheThings() T-Shirt (Red)This classi'), 0)

//WebUI.assertElementPresent(findTestObject('Page_Products/Page_Swag Labs/div_Sauce Labs Backpackcarry.allTheThings() with'), 0)

