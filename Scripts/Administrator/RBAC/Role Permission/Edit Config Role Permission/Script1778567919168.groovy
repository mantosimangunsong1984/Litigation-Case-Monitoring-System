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

WebUI.callTestCase(findTestCase('Login/Microsoft/Login Positive - Already Remembered'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Administrator/RBAC/Master Role/Page_Dashboard Perkara  MMSGI LCMS/span_Administrator'))

WebUI.click(findTestObject('Administrator/RBAC/Master Role/Page_Dashboard Perkara  MMSGI LCMS/span_RBAC'))

WebUI.click(findTestObject('Administrator/RBAC/Role Permission/Page_Master Role  MMSGI LCMS/span_Role Permission'))

WebUI.delay(2)

WebUI.selectOptionByLabel(findTestObject('Administrator/RBAC/Role Permission/Page_Role Permission  MMSGI LCMS/Select_Role'), 
    'Administrator 1', false)

WebUI.click(findTestObject('Administrator/RBAC/Role Permission/Page_Role Permission  MMSGI LCMS/button_Select All'))

WebUI.click(findTestObject('Administrator/RBAC/Role Permission/Page_Role Permission  MMSGI LCMS/button_Select All'))

WebUI.delay(2)

WebUI.click(findTestObject('Administrator/RBAC/Role Permission/Page_Role Permission  MMSGI LCMS/input_Dashboard-create'))

WebUI.click(findTestObject('Administrator/RBAC/Role Permission/Page_Role Permission  MMSGI LCMS/input_Dashboard-delete'))

WebUI.click(findTestObject('Administrator/RBAC/Role Permission/Page_Role Permission  MMSGI LCMS/input_Dashboard-read'))

WebUI.click(findTestObject('Administrator/RBAC/Role Permission/Page_Role Permission  MMSGI LCMS/input_Dashboard-update'))

WebUI.click(findTestObject('Administrator/RBAC/Role Permission/Page_Role Permission  MMSGI LCMS/button_Save Permissions'))

WebUI.delay(2)

WebUI.takeFullPageScreenshot()

WebUI.delay(2)

WebUI.closeBrowser()

