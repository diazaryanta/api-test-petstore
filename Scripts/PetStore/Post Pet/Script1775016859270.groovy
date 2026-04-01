import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS

def response = WS.sendRequest(findTestObject('Petstore/Post-Pet'))

WS.verifyResponseStatusCode(response, 200)

WS.verifyElementPropertyValue(response, 'id', 15)

WS.verifyElementPropertyValue(response, 'name', 'dinoraurus')

WS.verifyElementPropertyValue(response, 'status', 'available')

