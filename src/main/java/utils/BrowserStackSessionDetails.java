package utils;

public class BrowserStackSessionDetails {
    private String status;
    private String appFilename;
    private String browserUrl;
    private String OS;
    private String os_version;
    private String device;
    private String app_name;
    private String app_version;

    // ✅ Fixed constructor
    public BrowserStackSessionDetails(
            String status,
            String appFilename,
            String browserUrl,
            String OS,
            String os_version,
            String device,
            String app_name,
            String app_version
    ) {
        this.status = status;
        this.appFilename = appFilename;
        this.browserUrl = browserUrl;
        this.OS = OS;
        this.os_version = os_version;
        this.device = device;
        this.app_name = app_name;
        this.app_version = app_version;
    }

    public String getStatus() { return status; }
    public String getAppFilename() { return appFilename; }
    public String getBrowserUrl() { return browserUrl; }
    public String getOS() { return OS; }
    public String getOs_version() { return os_version; }
    public String getDevice() { return device; }
    public String getApp_name() { return app_name; }
    public String getApp_version() { return app_version; }
}
