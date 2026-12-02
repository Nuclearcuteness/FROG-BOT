package p116N3;

import android.os.Trace;

/* renamed from: N3.a */
/* loaded from: classes.dex */
public abstract class AbstractC3169a {
    /* renamed from: a */
    public static void m5547a(int i8, String str) {
        Trace.beginAsyncSection(str, i8);
    }

    /* renamed from: b */
    public static void m5548b(int i8, String str) {
        Trace.endAsyncSection(str, i8);
    }

    /* renamed from: c */
    public static boolean m5549c() {
        return Trace.isEnabled();
    }
}
