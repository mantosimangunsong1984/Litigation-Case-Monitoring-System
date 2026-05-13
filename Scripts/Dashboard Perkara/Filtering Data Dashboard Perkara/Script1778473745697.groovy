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

WebUI.click(findTestObject('Dashboard Perkara/Page_Dashboard Perkara  MMSGI LCMS/span_Dashboard Perkara'))

WebUI.setText(findTestObject('Dashboard Perkara/Filtering Data/Page_Dashboard Perkara  MMSGI LCMS/input_Periode_dari'), 
    '01/05/2025')

WebUI.setText(findTestObject('Dashboard Perkara/Filtering Data/Page_Dashboard Perkara  MMSGI LCMS/input_sd_sampai'), '31/05/2026')

WebUI.selectOptionByLabel(findTestObject('Dashboard Perkara/Filtering Data/Page_Dashboard Perkara  MMSGI LCMS/select_Semua Pillars'), 
    'MMSGI', false)

WebUI.click(findTestObject('Dashboard Perkara/Filtering Data/Page_Dashboard Perkara  MMSGI LCMS/button_Terapkan'))

WebUI.takeFullPageScreenshot()

WebUI.click(findTestObject('Dashboard Perkara/Page_Dashboard Perkara  MMSGI LCMS/i_Refresh'))

WebUI.delay(2)

WebUI.click(findTestObject('Dashboard Perkara/Filtering Data/Page_Dashboard Perkara  MMSGI LCMS/a_Reset'))

WebUI.takeFullPageScreenshot()

WebUI.delay(2)

WebUI.closeBrowser()

