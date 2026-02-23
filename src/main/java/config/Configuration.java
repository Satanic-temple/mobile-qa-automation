package config;

public class Configuration {

    private String appName;
    private String platform;
    private String deviceName;
    private String appPath;
    private String appPackage;
    private String appActivity;
    private String bundleId;
    private String uri;
    private String deviceFarm;
    private String platformName;
    private String FetchExcelData;
    private String browserStack;
    private String UpdateTestCycle;
    private String ZephyrToken;
    private String TestCycleId;
    private String ProjectID;
    private String ProjectKey;
    private String VersionName;
    private String  captureBuild;
    private String environment;
//    private String forceZephyrUpdate;


    static final ThreadLocal<Configuration> instance = new ThreadLocal<>();

    private Configuration() {
    }

    public static Configuration getInstance() {
        if (instance.get() == null) {
            instance.set(new Configuration());
        }
        return instance.get();
    }

    public Configuration loadConfiguration() {
        this.init();
        return this;
    }

    private String getPlatformConfigKey() {
        if (getPlatform() == null) {
            return null;
        }
        if (getPlatform().equalsIgnoreCase("android")) {
            return "android";
        }
        if (getPlatform().equalsIgnoreCase("ios")) {
            return "iOS";
        }
        return getPlatform();
    }

    private void init() {
        setAppName(ConfigReader.getConfigProperty("test.app"));
        setPlatform(ConfigReader.getConfigProperty("platform"));
        String platformKey = getPlatformConfigKey();
        setDeviceName(ConfigReader.getConfigProperty(platformKey + ".device.name"));
        setAppPath(this.getAppFullPathPath());
        setAppPackage(ConfigReader.getConfigProperty(getAppName() + "." + platformKey + ".app.package"));
        setAppActivity(ConfigReader.getConfigProperty(getAppName() + "." + platformKey + ".app.activity"));
        setBundleId(ConfigReader.getConfigProperty(getAppName() + "." + platformKey + ".bundleID"));
        setUri(ConfigReader.getConfigProperty("uri"));
        setDeviceFarm((ConfigReader.getConfigProperty("deviceFarm")));
        setAppWaitPackage(ConfigReader.getConfigProperty(getAppName() + "." + platformKey + ".app.package"));
        setPlatformName(ConfigReader.getConfigProperty(getAppName() + "." + platformKey));
        setFetchExcelData(ConfigReader.getConfigProperty("FetchExcelData"));
        setBrowserStack(ConfigReader.getConfigProperty("browserStack"));
        setZephyrToken(ConfigReader.getConfigProperty("ZephyrToken"));
        setProjectID(ConfigReader.getConfigProperty("ProjectID"));
        setProjectKey(ConfigReader.getConfigProperty("ProjectKey"));
        setTestCycleId(ConfigReader.getConfigProperty("TestCycleId"));
        setUpdateTestCycle(ConfigReader.getConfigProperty("UpdateTestCycle"));
        setCaptureBuild(ConfigReader.getConfigProperty("captureBuild"));
        setEnvironment(ConfigReader.getConfigProperty("environment"));
//        setForceZephyrUpdate(ConfigReader.getConfigProperty("forceZephyrUpdate"));

    }

    private String getAppFullPathPath() {
        return System.getProperty("user.dir") + ConfigReader.getConfigProperty(getAppName() + "." + getPlatformConfigKey() + ".app.path");

    }

    public String getProjectKey() {
        return ProjectKey;
    }

    public void setProjectKey(String ProjectKey) {
        this.ProjectKey = ProjectKey;
    }

    public String getProjectID() {
        return ProjectID;
    }

    public void setProjectID(String ProjectID) {
        this.ProjectID = ProjectID;
    }

    public String getTestCycleId() {
        return TestCycleId;
    }

    public void setTestCycleId(String TestCycleId) {
        this.TestCycleId = TestCycleId;
    }

    public String getZephyrToken() {
        return ZephyrToken;
    }

    public void setZephyrToken(String ZephyrToken) {
        this.ZephyrToken = ZephyrToken;
    }

    public String getUpdateTestCycle() {
        return UpdateTestCycle;
    }

    public void setUpdateTestCycle(String UpdateTestCycle) {
        this.UpdateTestCycle = UpdateTestCycle;
    }

    public String getAppName() {
        return appName;
    }

    public void setAppName(String appName) {
        this.appName = appName;
    }

    public String getEnvironment() {return environment; }

    public void setEnvironment(String environment) {
        this.environment = environment;
    }

    public String getPlatform() {
        return platform;
    }

    public void setPlatform(String platform) {
        this.platform = platform;
    }

    public String getDeviceName() {
        return deviceName;
    }

    public void setDeviceName(String deviceName) {
        this.deviceName = deviceName;
    }

    public String getAppPath() {
        return appPath;
    }

    public void setAppPath(String appPath) {
        this.appPath = appPath;
    }

    public String getAppPackage() {
        return appPackage;
    }

    public void setAppPackage(String appPackage) {
        this.appPackage = appPackage;
    }

    public String getAppActivity() {
        return appActivity;
    }

    public void setAppActivity(String appActivity) {
        this.appActivity = appActivity;
    }

    public String getBundleId() {
        return bundleId;
    }

    public void setBundleId(String bundleId) {
        this.bundleId = bundleId;
    }

    public String getUri() {
        return uri;
    }

    public void setUri(String uri) {
        this.uri = uri;
    }

    public void setInstance(Configuration instance) {
        Configuration.instance.set(instance);
    }

    public String getDeviceFarm() {
        return deviceFarm;
    }

    public void setDeviceFarm(String deviceFarm) {
        this.deviceFarm = deviceFarm;
    }

    public String getAppWaitPackage() {
        return appPackage;
    }

    public void setAppWaitPackage(String appPackage) {
        this.appPackage = appPackage;
    }

    public String getPlatformName() {
        return platformName;
    }

    public void setPlatformName(String platformName) {
        this.platformName = platformName;
    }

    public String getFetchExcelData() {
        return FetchExcelData;
    }

    public void setFetchExcelData(String fetchExcelData) {
        this.FetchExcelData = fetchExcelData;
    }

    public String getBrowserStack() {
        return browserStack;
    }

    public void setBrowserStack(String browserStack) {
        this.browserStack = browserStack;
    }

    public String getCaptureBuild() {
        return captureBuild;
    }

    public void setCaptureBuild(String captureBuild) {
        this.captureBuild = captureBuild;
    }

//    public String getForceZephyrUpdate() {
//        return forceZephyrUpdate;
//    }
//
//    public void setForceZephyrUpdate(String forceZephyrUpdate) {
//        this.forceZephyrUpdate = forceZephyrUpdate;
//    }
}
