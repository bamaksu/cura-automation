package cura

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.util.KeywordUtil
import internal.GlobalVariable

class CommonActions {

	@Keyword
	def openCuraWebsite() {
		WebUI.openBrowser('')
		WebUI.navigateToUrl(GlobalVariable.baseUrl)
		WebUI.maximizeWindow()
		KeywordUtil.logInfo("CURA website opened successfully")
	}

	@Keyword
	def login(String username, String password) {
		WebUI.setText(findTestObject('Page_Login/txt_Username'), username)
		WebUI.setText(findTestObject('Page_Login/txt_Password'), password)
		WebUI.click(findTestObject('Page_Login/btn_Login'))
		KeywordUtil.logInfo("User logged in successfully")
	}

	@Keyword
	def logout() {
		WebUI.click(findTestObject('Page_Home/btn_Menu'))
		WebUI.click(findTestObject('Page_Home/btn_Logout'))
		KeywordUtil.logInfo("User logged out successfully")
	}
}
