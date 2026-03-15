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

import groovy.json.JsonSlurper

//1. Definisi for Method and Endpoint
def userRequest = findTestObject('PetStore/Post-store-order')

def sendRequest = WS.sendRequest(userRequest)

WS.verifyResponseStatusCode(sendRequest, 200)

//2. Definisi Request Body/payload
def responseBody = sendRequest.getResponseBodyContent()

def jsonBody = new JsonSlurper().parseText(responseBody)

//3. Request assertion
assert jsonBody.id == 1
assert jsonBody.petId == 1
assert jsonBody.quantity == 1

//4. Request Response
WS.verifyElementPropertyValue(sendRequest, 'status', 'placed')
WS.verifyElementPropertyValue(sendRequest, 'complete', true)
