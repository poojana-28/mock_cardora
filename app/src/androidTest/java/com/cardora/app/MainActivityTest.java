package com.cardora.app;

import static org.junit.Assert.assertEquals;

import android.content.Context;

import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.platform.app.InstrumentationRegistry;

import org.junit.Test;
import org.junit.runner.RunWith;

/**
 * Instrumented test stub verifying the installed Cardora package name.
 */
@RunWith(AndroidJUnit4.class)
public class MainActivityTest {

    @Test
    public void useAppContext_hasCardoraPackage() {
        Context appContext = InstrumentationRegistry.getInstrumentation().getTargetContext();
        String packageName = appContext.getPackageName();
        assertEquals("com.cardora.app.debug", packageName);
    }
}
