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

WebUI.click(findTestObject('Manajemen Perkara/Page_Dashboard Perkara  MMSGI LCMS/span_Manajemen Perkara'))

WebUI.delay(2)

WebUI.click(findTestObject('Manajemen Perkara/Filter Data/Page_Manajemen Perkara  MMSGI LCMS/i_Filter_Arrow'))

WebUI.setText(findTestObject('Manajemen Perkara/Filter Data/Page_Manajemen Perkara  MMSGI LCMS/input_Filter_search'), '492/Pdt.G/2026/PN JKT.SEL')

not_run: WebUI.selectOptionByLabel(findTestObject('Manajemen Perkara/Filter Data/Page_Manajemen Perkara  MMSGI LCMS/select_Pillars'), 
    'MMS Solution', false)

not_run: WebUI.selectOptionByLabel(findTestObject('Manajemen Perkara/Filter Data/Page_Manajemen Perkara  MMSGI LCMS/select_Tipe'), 
    'Perdata Gugatan', false)

not_run: WebUI.selectOptionByLabel(findTestObject('Manajemen Perkara/Filter Data/Page_Manajemen Perkara  MMSGI LCMS/select_Hasil'), 
    'Berlangsung', false)

not_run: WebUI.selectOptionByLabel(findTestObject('Manajemen Perkara/Filter Data/Page_Manajemen Perkara  MMSGI LCMS/select_Pengadilan'), 
    'PN Jakarta Selatan', false)

WebUI.click(findTestObject('Manajemen Perkara/Filter Data/Page_Manajemen Perkara  MMSGI LCMS/button_Cari'))

WebUI.delay(2)

WebUI.takeFullPageScreenshot()

WebUI.click(findTestObject('Manajemen Perkara/Filter Data/Page_Manajemen Perkara  MMSGI LCMS/a_Reset'))

WebUI.delay(2)

WebUI.takeFullPageScreenshot()

WebUI.delay(2)

WebUI.closeBrowser()

