package enums;

public enum APPS {
    SEVEN_NOW( "7Now"),
    SEVEN_ELEVEN ("7Eleven"),
    STORE("Store");

    private String appName;

    APPS(String appName) {
        this.appName = appName;
    }
    public String getAppName() {
        return appName;
    }
}
