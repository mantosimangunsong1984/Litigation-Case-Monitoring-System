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

WebUI.click(findTestObject('Administrator/General and Security/General Settings/Page_User Management  MMSGI LCMS/span_General Settings'))

WebUI.delay(2)

WebUI.click(findTestObject('Administrator/General and Security/General Settings/Meta and SEO/Page_General Settings  MMSGI LCMS/input_meta_index'))

WebUI.click(findTestObject('Administrator/General and Security/General Settings/Meta and SEO/Page_General Settings  MMSGI LCMS/input_meta_index'))

WebUI.click(findTestObject('Administrator/General and Security/General Settings/Meta and SEO/Page_General Settings  MMSGI LCMS/input_meta_follow'))

WebUI.click(findTestObject('Administrator/General and Security/General Settings/Meta and SEO/Page_General Settings  MMSGI LCMS/input_meta_follow'))

WebUI.click(findTestObject('Administrator/General and Security/General Settings/Meta and SEO/Page_General Settings  MMSGI LCMS/input_cookie'))

WebUI.click(findTestObject('Administrator/General and Security/General Settings/Meta and SEO/Page_General Settings  MMSGI LCMS/input_cookie'))

WebUI.click(findTestObject('Administrator/General and Security/General Settings/Meta and SEO/Page_General Settings  MMSGI LCMS/span_Save'))

WebUI.delay(2)

WebUI.takeFullPageScreenshot()

WebUI.delay(2)

WebUI.closeBrowser()

