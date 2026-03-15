import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS

// 1. Definisi Method dan Endpoint
// Simpan hasil ke variabel bernama 'response'
def response = WS.sendRequest(findTestObject('Petstore/Put-User'))

// 2. Assertion Status Code
//
WS.verifyResponseStatusCode(response, 200)

// 3. Assertion Body Property
WS.verifyElementPropertyValue(response, 'code', 200)
WS.verifyElementPropertyValue(response, 'type', 'unknown')
WS.verifyElementPropertyValue(response, 'message', '5')

