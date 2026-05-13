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

WebUI.click(findTestObject('Administrator/General and Security/General Settings/Page_User Management  MMSGI LCMS/span_General and Security'))

WebUI.click(findTestObject('Administrator/General and Security/Login and Security/Page_General Settings  MMSGI LCMS/span_Login Security'))

WebUI.delay(2)

WebUI.click(findTestObject('Administrator/General and Security/Login and Security/Page_Login  Security  MMSGI LCMS/span_Enable Rate Limit'))

WebUI.click(findTestObject('Administrator/General and Security/Login and Security/Page_Login  Security  MMSGI LCMS/span_Enable Rate Limit'))

WebUI.clearText(findTestObject('Administrator/General and Security/Login and Security/Page_Login  Security  MMSGI LCMS/input_Max Login Attempts'), 
    FailureHandling.STOP_ON_FAILURE)

WebUI.setText(findTestObject('Administrator/General and Security/Login and Security/Page_Login  Security  MMSGI LCMS/input_Max Login Attempts'), 
    '3')

WebUI.clearText(findTestObject('Administrator/General and Security/Login and Security/Page_Login  Security  MMSGI LCMS/input_Block Duration'), 
    FailureHandling.STOP_ON_FAILURE)

WebUI.setText(findTestObject('Administrator/General and Security/Login and Security/Page_Login  Security  MMSGI LCMS/input_Block Duration'), 
    '15')

WebUI.clearText(findTestObject('Administrator/General and Security/Login and Security/Page_Login  Security  MMSGI LCMS/textarea_allowed domain'), 
    FailureHandling.STOP_ON_FAILURE)

WebUI.setText(findTestObject('Administrator/General and Security/Login and Security/Page_Login  Security  MMSGI LCMS/textarea_allowed domain'), 
    'mmsgroup.co.id,mmsgi.co.id')

WebUI.click(findTestObject('Administrator/General and Security/Login and Security/Page_Login  Security  MMSGI LCMS/span_Enable Allowed Domains'))

WebUI.click(findTestObject('Administrator/General and Security/Login and Security/Page_Login  Security  MMSGI LCMS/span_Enable Allowed Domains'))

WebUI.delay(2)

WebUI.takeFullPageScreenshot()

WebUI.delay(2)

WebUI.closeBrowser()

