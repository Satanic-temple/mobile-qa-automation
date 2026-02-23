package driver;

import io.appium.java_client.ios.IOSDriver;

import io.appium.java_client.android.AndroidDriver;

import java.util.Objects;

public class DriverManager {
    private static final ThreadLocal<AndroidDriver> threadLocalAndroidDriver = new ThreadLocal<>();
    private static final ThreadLocal<IOSDriver> threadLocalIOSDriver = new ThreadLocal<>();


    public static AndroidDriver getAndroidDriver() {

        return threadLocalAndroidDriver.get();
    }

    public static IOSDriver getIOSdDriver() {
        return threadLocalIOSDriver.get();
    }

    public static void setAndroidDriver(AndroidDriver driver) {
        if (Objects.nonNull(driver))
            threadLocalAndroidDriver.set(driver);
    }

    public static void setIosDriver(IOSDriver driver) {
        if (Objects.nonNull(driver))
            threadLocalIOSDriver.set(driver);
    }

    public static void unloadAndroid() {
        threadLocalAndroidDriver.remove();
    }

    public static void unloadIosDriver() {
        threadLocalIOSDriver.remove();
    }

}
