package utility;

import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import constants.GlobalConstants;
import dataProvider.ConfigReader;
import net.masterthought.cucumber.Configuration;
import net.masterthought.cucumber.ReportBuilder;
import net.masterthought.cucumber.json.support.Status;
import net.masterthought.cucumber.presentation.PresentationMode;
import net.masterthought.cucumber.reducers.ReducingMethod;

public class ReportsUtility {
	
	public static void generateReport() {
		
		File reportOutputDirectory = new File("target");
		String projectName = ResourceUtility.getApplicationModule();
		List<String> jsonFiles = getJsonFiles();
		
		Set<Status> notFailingStatuses = new HashSet<Status>();
		notFailingStatuses.add(Status.PENDING);
		notFailingStatuses.add(Status.SKIPPED);
		
		Configuration config = new Configuration(reportOutputDirectory, projectName);
		config.setNotFailingStatuses(notFailingStatuses);
		config.addClassifications("Platform", "Windows");
		config.addClassifications("Browser", ResourceUtility.getBrowser());
		config.addClassifications("Environment",ResourceUtility.getApplicationEnvironment());
		config.addPresentationModes(PresentationMode.EXPAND_ALL_STEPS);
		config.addReducingMethod(ReducingMethod.SKIP_EMPTY_JSON_FILES);
		
		ReportBuilder reportBuilder = new ReportBuilder(jsonFiles, config);
		reportBuilder.generateReports();	
		
	}
	
	
	public static String getCucumberReportPath(String reportType) {
		return reportType.equalsIgnoreCase(".json") ? ConfigReader.getPropertyValue("cucumber.json.reports.path") : ConfigReader.getPropertyValue("cucumber.html.reports.path");
	}
	
	
	public static List<String> getJsonFiles() {
		
		 List<String> fileList = CommonUtility.getFileListFromFolder(getCucumberReportPath(GlobalConstants.JSON_EXTENSION));
		 List<String> jsonFileList = new ArrayList<String>();
		 
		 for(String file : fileList) {
			 
			 if(file.contains(GlobalConstants.JSON_EXTENSION) && (CommonUtility.getFileSize(getCucumberReportPath(GlobalConstants.JSON_EXTENSION) + file) > 0))
				 jsonFileList.add(getCucumberReportPath(GlobalConstants.JSON_EXTENSION) + file);
		 }	 
		 return jsonFileList;
	}
	
}
