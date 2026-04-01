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

def responseDelete = WS.sendRequest(findTestObject('Petstore/Delete-pet'))

// 1. WAJIB: Validasi Status Code dulu sebelum membedah isinya!
// Jika ini gagal (karena data sudah tidak ada), test akan langsung merah di sini dengan pesan yang jelas.
WS.verifyResponseStatusCode(responseDelete, 200)

// 2. Jika baris di atas sukses (status 200), baru Katalon boleh membedah isi JSON-nya
WS.verifyElementPropertyValue(responseDelete, 'code', 200)
WS.verifyElementPropertyValue(responseDelete, 'type', 'unknown')
WS.verifyElementPropertyValue(responseDelete, 'message', '3')

// 3. Validasi Chaining (Pastikan datanya benar-benar hilang)
def responseGet = WS.sendRequest(findTestObject('Petstore/Get-pet-id'))
WS.verifyResponseStatusCode(responseGet, 404)
WS.verifyElementPropertyValue(responseGet, 'message', 'Pet not found')

