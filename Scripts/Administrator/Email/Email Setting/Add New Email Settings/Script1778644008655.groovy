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

WebUI.click(findTestObject('Administrator/Email/Email Settings/Page_Crud Create  MMSGI LCMS/span_Administrator'))

WebUI.click(findTestObject('Administrator/Email/Email Settings/Page_Crud Create  MMSGI LCMS/span_Email'))

WebUI.click(findTestObject('Administrator/Email/Email Settings/Page_Crud Create  MMSGI LCMS/span_Email Settings'))

WebUI.delay(2)

WebUI.click(findTestObject('Administrator/Email/Email Settings/Add Email Config/Page_Email Settings  MMSGI LCMS/i_Add Email Account'))

WebUI.setText(findTestObject('Administrator/Email/Email Settings/Add Email Config/Page_Email Settings  MMSGI LCMS/input_Account Name'), 
    'Office 365 Mailbox')

WebUI.setText(findTestObject('Administrator/Email/Email Settings/Add Email Config/Page_Email Settings  MMSGI LCMS/input_SMTP Host'), 
    'Sample Host')

WebUI.setText(findTestObject('Administrator/Email/Email Settings/Add Email Config/Page_Email Settings  MMSGI LCMS/input_smtp_username'), 
    'manto.manto@gmail.com')

WebUI.selectOptionByLabel(findTestObject('Administrator/Email/Email Settings/Add Email Config/Page_Email Settings  MMSGI LCMS/select_Auth-type'), 
    'SMTP', false)

WebUI.setText(findTestObject('Administrator/Email/Email Settings/Add Email Config/Page_Email Settings  MMSGI LCMS/input_smtp_port'), 
    '587')

WebUI.selectOptionByLabel(findTestObject('Administrator/Email/Email Settings/Add Email Config/Page_Email Settings  MMSGI LCMS/select_TLS'), 
    'Yes', false)

WebUI.setText(findTestObject('Administrator/Email/Email Settings/Add Email Config/Page_Email Settings  MMSGI LCMS/input_smtp_password'), 
    '1234567')

WebUI.click(findTestObject('Administrator/Email/Email Settings/Add Email Config/Page_Email Settings  MMSGI LCMS/button_Save Configuration'))

WebUI.delay(2)

WebUI.takeFullPageScreenshot()

WebUI.delay(2)

WebUI.closeBrowser()

