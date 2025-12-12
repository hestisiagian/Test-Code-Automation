import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.testobject.RequestObject
import com.kms.katalon.core.testobject.TestObjectProperty
import com.kms.katalon.core.testobject.impl.HttpTextBodyContent
import com.kms.katalon.core.testobject.impl.HttpHeader
import com.kms.katalon.core.testobject.impl.RestRequestObjectBuilder
import com.kms.katalon.core.util.KeywordUtil

/**
 * RESTfulApiTest.groovy
 *
 * Example Katalon test case script that:
 *  - Performs a POST (producer) to create a resource
 *  - Performs a GET (consumer) to verify the resource exists
 *
 * Edit endpoints, headers and payload to match your API.
 */

// Configuration - change these to your endpoints
String baseUrl = "http://localhost:8080/api"
String createPath = "/items"
String getPath = "/items"  // GET /items/{id} or /items

// Example JSON payload for creation
String jsonPayload = '{"name":"katalon-sample","value":123}'

// Build POST Request (producer)
RequestObject postReq = new RequestObject()
postReq.setRestUrl(baseUrl + createPath)
postReq.setRestRequestMethod("POST")
postReq.setHttpHeaderProperties([
    new TestObjectProperty("Content-Type", com.kms.katalon.core.testobject.ConditionType.EQUALS, "application/json")
])
postReq.setBodyContent(new HttpTextBodyContent(jsonPayload, "UTF-8", "application/json"))

// Send POST
def postResp = WS.sendRequest(postReq)
KeywordUtil.logInfo("POST status: " + postResp.getStatusCode())
WS.verifyResponseStatusCode(postResp, 201) // expect Created (adjust as needed)

// Parse ID from response (assumes JSON { id: 123, ... })
def postJson = new groovy.json.JsonSlurper().parseText(postResp.getResponseBodyContent())
def id = postJson.id ?: postJson.ID ?: postJson.data?.id
KeywordUtil.logInfo("Created id: " + id)

// Consumer: GET the created resource and verify fields
RequestObject getReq = new RequestObject()
getReq.setRestUrl(baseUrl + getPath + "/" + id)
getReq.setRestRequestMethod("GET")
getReq.setHttpHeaderProperties([
    new TestObjectProperty("Accept", com.kms.katalon.core.testobject.ConditionType.EQUALS, "application/json")
])

def getResp = WS.sendRequest(getReq)
KeywordUtil.logInfo("GET status: " + getResp.getStatusCode())
WS.verifyResponseStatusCode(getResp, 200)

def getJson = new groovy.json.JsonSlurper().parseText(getResp.getResponseBodyContent())
WS.verifyEqual(getJson.name, "katalon-sample")
WS.verifyEqual(getJson.value, 123)

KeywordUtil.logInfo("RESTful producer/consumer flow succeeded.")
