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

WebUI.click(findTestObject('Master Data/Kantor Pengadilan/Page_Tipe Perkara  MMSGI LCMS/a_Kantor Pengadilan'))

WebUI.click(findTestObject('Master Data/Kantor Pengadilan/Tambah Data/Page_Kantor Pengadilan  MMSGI LCMS/button_Tambah Data'))

WebUI.setText(findTestObject('Master Data/Kantor Pengadilan/Tambah Data/Page_Kantor Pengadilan  MMSGI LCMS/input_kode'), 
    'BTK Kalteng')

WebUI.setText(findTestObject('Master Data/Kantor Pengadilan/Tambah Data/Page_Kantor Pengadilan  MMSGI LCMS/input_nama'), 
    'PN BUNTOK Kalteng')

WebUI.setText(findTestObject('Master Data/Kantor Pengadilan/Tambah Data/Page_Kantor Pengadilan  MMSGI LCMS/input_Kota'), 
    'BUNTOK Kalteng')

WebUI.click(findTestObject('Master Data/Kantor Pengadilan/Tambah Data/Page_Kantor Pengadilan  MMSGI LCMS/button_Simpan'))

WebUI.takeFullPageScreenshot()

WebUI.delay(2)

WebUI.closeBrowser()

