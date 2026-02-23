package utils;

import io.cucumber.plugin.EventListener;
import io.cucumber.plugin.Plugin;
import io.cucumber.plugin.event.EventHandler;
import io.cucumber.plugin.event.EventPublisher;
import io.cucumber.plugin.event.TestRunFinished;
import net.masterthought.cucumber.Configuration;
import net.masterthought.cucumber.ReportBuilder;
import net.masterthought.cucumber.Reportable;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class CucReporter implements EventListener {
    String buildNumber = "0";
    String projectName = "Mobile E2E automation test Execution report";
    File outputDir;
    private config.Configuration config1;

    public CucReporter(String file){
        this.outputDir = new File(file + "_" + new SimpleDateFormat("yyyyMMddHHmmss").format(new Date()));
    }

    public void generateReport(){
        config1 = config.Configuration.getInstance().loadConfiguration();
        List<String> jsonFiles = new ArrayList<>();
        jsonFiles.add("target/cucumber/cucumber.json");
        Configuration configuration = new Configuration(outputDir, projectName);
        configuration.addClassifications("Release", buildNumber);
        //configuration.addClassifications("Java Version", System.getProperty("java.runtime.version"));
        configuration.addClassifications("App Name",config1.getAppName());
        configuration.addClassifications("Platform",config1.getPlatform());
        ReportBuilder reportBuilder = new ReportBuilder(jsonFiles, configuration);
        reportBuilder.generateReports();
        System.out.println("Report generated at .......... :" + configuration.getReportDirectory().getAbsolutePath());
    }



    public void setEventPublisher(EventPublisher eventPublisher){
        eventPublisher.registerHandlerFor(TestRunFinished.class, runFinishedEventHandler);
    }

    private EventHandler <TestRunFinished> runFinishedEventHandler = new
        EventHandler<TestRunFinished>() {
        @Override
            public void receive(TestRunFinished testRunFinished) {
            generateReport();
        }
    };
}
