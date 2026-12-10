package GenericUtility;

public interface FrameWorkConstants { // accesccing 2 folders in src/test/resourse

	Java_Utility javaUtil = new Java_Utility();

	static String propertyFileString = "./src/test/resources/testData/data.properties";

	static String excelFilepath = "./src/test/resources/testData/addressData.xlsx";

	static String screenshotPath = "./screenshots/" + javaUtil.LocalDateAndTime() + ".png";

	static String reportsPath = "/reports/" + javaUtil.LocalDateAndTime() + "html";

}
