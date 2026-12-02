package p195W6;

import android.net.Uri;
import java.util.Arrays;
import p008B.AbstractC0203L;
import p041E6.C0899A;
import p050F6.C1134c;
import p188W.AbstractC5147m;

/* renamed from: W6.k */
/* loaded from: classes.dex */
public abstract class AbstractC5444k {
    /* renamed from: a */
    public static boolean m9021a(double d8, Double d9) {
        return d9 != null && d8 == d9.doubleValue();
    }

    /* renamed from: b */
    public static boolean m9022b(Double d8, double d9) {
        return d8 != null && d8.doubleValue() == d9;
    }

    /* renamed from: c */
    public static boolean m9023c(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    /* renamed from: d */
    public static void m9024d(Uri uri) {
        if (uri != null) {
            return;
        }
        IllegalStateException illegalStateException = new IllegalStateException("Uri.parse(this) must not be null");
        m9031k(illegalStateException, AbstractC5444k.class.getName());
        throw illegalStateException;
    }

    /* renamed from: e */
    public static void m9025e(Object obj) {
        if (obj != null) {
            return;
        }
        NullPointerException nullPointerException = new NullPointerException();
        m9031k(nullPointerException, AbstractC5444k.class.getName());
        throw nullPointerException;
    }

    /* renamed from: f */
    public static void m9026f(Object obj, String str) {
        if (obj != null) {
            return;
        }
        NullPointerException nullPointerException = new NullPointerException(str);
        m9031k(nullPointerException, AbstractC5444k.class.getName());
        throw nullPointerException;
    }

    /* renamed from: g */
    public static void m9027g(Object obj, String str) {
        if (obj != null) {
            return;
        }
        NullPointerException nullPointerException = new NullPointerException(str.concat(" must not be null"));
        m9031k(nullPointerException, AbstractC5444k.class.getName());
        throw nullPointerException;
    }

    /* renamed from: h */
    public static void m9028h(Object obj, String str) {
        if (obj == null) {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            String name = AbstractC5444k.class.getName();
            int i8 = 0;
            while (!stackTrace[i8].getClassName().equals(name)) {
                i8++;
            }
            while (stackTrace[i8].getClassName().equals(name)) {
                i8++;
            }
            StackTraceElement stackTraceElement = stackTrace[i8];
            StringBuilder m519t = AbstractC0203L.m519t("Parameter specified as non-null is null: method ", stackTraceElement.getClassName(), ".", stackTraceElement.getMethodName(), ", parameter ");
            m519t.append(str);
            NullPointerException nullPointerException = new NullPointerException(m519t.toString());
            m9031k(nullPointerException, AbstractC5444k.class.getName());
            throw nullPointerException;
        }
    }

    /* renamed from: i */
    public static int m9029i(int i8, int i9) {
        if (i8 < i9) {
            return -1;
        }
        return i8 == i9 ? 0 : 1;
    }

    /* renamed from: j */
    public static final C1134c m9030j(Object[] objArr) {
        m9028h(objArr, "array");
        return new C1134c(objArr);
    }

    /* renamed from: k */
    public static void m9031k(RuntimeException runtimeException, String str) {
        StackTraceElement[] stackTrace = runtimeException.getStackTrace();
        int length = stackTrace.length;
        int i8 = -1;
        for (int i9 = 0; i9 < length; i9++) {
            if (str.equals(stackTrace[i9].getClassName())) {
                i8 = i9;
            }
        }
        runtimeException.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, i8 + 1, length));
    }

    /* renamed from: l */
    public static void m9032l(String str) {
        C0899A c0899a = new C0899A(AbstractC5147m.m8443n("lateinit property ", str, " has not been initialized"));
        m9031k(c0899a, AbstractC5444k.class.getName());
        throw c0899a;
    }
}
