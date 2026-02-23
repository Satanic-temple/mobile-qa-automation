package utils;

import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.SearchContext;

import java.lang.reflect.Field;
import java.time.Duration;
public class ThreadLocalFieldDecorator extends AppiumFieldDecorator {
    // This ensures that the metadata/proxy state is confined to the current thread
    private static final ThreadLocal<Boolean> isProcessing = ThreadLocal.withInitial(() -> false);
    public ThreadLocalFieldDecorator(SearchContext context, Duration duration) {
        super(context, duration);
    }
    @Override
    public Object decorate(ClassLoader loader, Field field) {
        // By the time we are here, we are already inside a specific thread's initialization.
        // We call super.decorate, but because each thread has its own Decorator instance
        // and its own Driver instance, we minimize shared state.
        return super.decorate(loader, field);
    }
}