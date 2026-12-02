package p194W5;

import dalvik.system.PathClassLoader;

/* renamed from: W5.f */
/* loaded from: classes3.dex */
public final class C5428f extends PathClassLoader {
    @Override // java.lang.ClassLoader
    public final Class loadClass(String str, boolean z8) {
        if (!str.startsWith("java.") && !str.startsWith("android.")) {
            try {
                return findClass(str);
            } catch (ClassNotFoundException unused) {
            }
        }
        return super.loadClass(str, z8);
    }
}
