package p134P5;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import p188W.AbstractC5147m;

/* renamed from: P5.s */
/* loaded from: classes3.dex */
public abstract class AbstractC3556s {

    /* renamed from: a */
    public static final Object f12912a = new Object();

    /* renamed from: b */
    public static boolean f12913b;

    /* renamed from: c */
    public static int f12914c;

    /* renamed from: a */
    public static void m6540a(Handler handler) {
        Looper myLooper = Looper.myLooper();
        if (myLooper != handler.getLooper()) {
            throw new IllegalStateException(AbstractC5147m.m8445p("Must be called on ", handler.getLooper().getThread().getName(), " thread, but got ", myLooper != null ? myLooper.getThread().getName() : "null current looper", "."));
        }
    }

    /* renamed from: b */
    public static void m6541b() {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new IllegalStateException("Must be called from the main thread.");
        }
    }

    /* renamed from: c */
    public static void m6542c(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Given String is empty or null");
        }
    }

    /* renamed from: d */
    public static void m6543d(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException(str2);
        }
    }

    /* renamed from: e */
    public static void m6544e(Object obj) {
        if (obj == null) {
            throw new NullPointerException("null reference");
        }
    }

    /* renamed from: f */
    public static void m6545f(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    /* renamed from: g */
    public static void m6546g(String str, boolean z8) {
        if (!z8) {
            throw new IllegalStateException(str);
        }
    }

    /* renamed from: h */
    public static boolean m6547h(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }
}
