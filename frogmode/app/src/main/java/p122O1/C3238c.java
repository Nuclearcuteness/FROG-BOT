package p122O1;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import p008B.AbstractC0203L;

/* renamed from: O1.c */
/* loaded from: classes.dex */
public final class C3238c {

    /* renamed from: a */
    public final C3239d f11690a = new C3239d();

    /* renamed from: b */
    public final LinkedHashMap f11691b = new LinkedHashMap();

    /* renamed from: c */
    public final LinkedHashSet f11692c = new LinkedHashSet();

    /* renamed from: d */
    public volatile boolean f11693d;

    /* renamed from: a */
    public static void m5643a(AutoCloseable autoCloseable) {
        if (autoCloseable != null) {
            try {
                AbstractC0203L.m523x(autoCloseable);
            } catch (Exception e3) {
                throw new RuntimeException(e3);
            }
        }
    }
}
