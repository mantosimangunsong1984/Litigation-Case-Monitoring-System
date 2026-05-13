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

WebUI.click(findTestObject('Master Data/Pillars/Page_Manajemen Perkara  MMSGI LCMS/span_Master Data'))

WebUI.delay(1)

WebUI.click(findTestObject('Master Data/Pillars/Page_Manajemen Perkara  MMSGI LCMS/span_Pillars'))

WebUI.delay(2)

WebUI.click(findTestObject('Master Data/Pillars/Tambah Data/Page_Pillars  MMSGI LCMS/i_Tambah Data'), FailureHandling.STOP_ON_FAILURE)

WebUI.setText(findTestObject('Master Data/Pillars/Tambah Data/Page_Pillars  MMSGI LCMS/input__kode'), 'MMSC')

WebUI.setText(findTestObject('Master Data/Pillars/Tambah Data/Page_Pillars  MMSGI LCMS/input__nama'), 'MMS CERIA')

WebUI.setText(findTestObject('Master Data/Pillars/Tambah Data/Page_Pillars  MMSGI LCMS/textarea_Deskripsi_deskripsi'), 'CHEERSSSS')

WebUI.selectOptionByLabel(findTestObject('Master Data/Pillars/Tambah Data/Page_Pillars  MMSGI LCMS/select_status'), 'Aktif', 
    false)

WebUI.click(findTestObject('Master Data/Pillars/Tambah Data/Page_Pillars  MMSGI LCMS/button_Simpan'))

WebUI.takeFullPageScreenshot()

WebUI.delay(2)

WebUI.closeBrowser()

