package androidx.datastore.preferences.protobuf;

/* renamed from: androidx.datastore.preferences.protobuf.c */
/* loaded from: classes.dex */
public abstract class AbstractC6132c {

    /* renamed from: a */
    public static final Class f24672a;

    /* renamed from: b */
    public static final boolean f24673b;

    static {
        Class<?> cls;
        Class<?> cls2 = null;
        try {
            cls = Class.forName("libcore.io.Memory");
        } catch (Throwable unused) {
            cls = null;
        }
        f24672a = cls;
        try {
            cls2 = Class.forName("org.robolectric.Robolectric");
        } catch (Throwable unused2) {
        }
        f24673b = cls2 != null;
    }

    /* renamed from: a */
    public static boolean m10408a() {
        return (f24672a == null || f24673b) ? false : true;
    }
}
