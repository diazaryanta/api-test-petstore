import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

def responseDelete = WS.sendRequest(findTestObject('Petstore/delete-user'))

WS.verifyResponseStatusCode(responseDelete, 200)

WS.verifyElementPropertyValue(responseDelete, 'code', 200)

WS.verifyElementPropertyValue(responseDelete, 'type', 'unknown')

WS.verifyElementPropertyValue(responseDelete, 'message', 'mbg')

WebUI.delay(2)

def responseGet = WS.sendRequest(findTestObject('Petstore/get-user-mbg'))

WS.verifyResponseStatusCode(responseGet, 404)

