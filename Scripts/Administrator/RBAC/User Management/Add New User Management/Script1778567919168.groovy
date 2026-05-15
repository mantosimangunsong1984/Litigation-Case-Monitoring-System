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

WebUI.click(findTestObject('Administrator/RBAC/User Management/Page_Dashboard Perkara  MMSGI LCMS/span_User Management'))

WebUI.delay(2)

WebUI.click(findTestObject('Administrator/RBAC/User Management/Add User/Page_User Management  MMSGI LCMS/i_Add User'), FailureHandling.STOP_ON_FAILURE)

WebUI.setText(findTestObject('Administrator/RBAC/User Management/Add User/Page_User Management  MMSGI LCMS/input__name'), 
    'Hansen')

WebUI.setText(findTestObject('Administrator/RBAC/User Management/Add User/Page_User Management  MMSGI LCMS/input__email'), 
    'hansen@yopmail.com')

WebUI.setText(findTestObject('Administrator/RBAC/User Management/Add User/Page_User Management  MMSGI LCMS/input__password'), 
    '1234567890')

WebUI.click(findTestObject('Administrator/RBAC/User Management/Add User/Page_User Management  MMSGI LCMS/role_Administrator'))

WebUI.click(findTestObject('Administrator/RBAC/User Management/Add User/Page_User Management  MMSGI LCMS/role_Superadmin'))

WebUI.click(findTestObject('Administrator/RBAC/User Management/Add User/Page_User Management  MMSGI LCMS/button_Save'))

WebUI.delay(2)

WebUI.takeFullPageScreenshot()

WebUI.delay(2)

WebUI.closeBrowser()

