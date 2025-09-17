package com.threatmetrix.TrustDefender.RL;

import java.io.IOException;
import java.net.URL;
import java.util.Enumeration;

/* loaded from: classes8.dex */
public class TMXModuleClassLoader extends ClassLoader {
    private final ClassLoader ww0077ww00770077;

    public TMXModuleClassLoader(ClassLoader classLoader) {
        this.ww0077ww00770077 = classLoader;
    }

    @Override // java.lang.ClassLoader
    public Enumeration<URL> getResources(String str) throws IOException {
        return this.ww0077ww00770077.getResources(str.replace("META-INF/services", "assets/services"));
    }

    @Override // java.lang.ClassLoader
    public Class<?> loadClass(String str) throws ClassNotFoundException {
        return this.ww0077ww00770077.loadClass(str);
    }
}