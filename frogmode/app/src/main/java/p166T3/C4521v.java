package p166T3;

import android.util.Log;

/* renamed from: T3.v */
/* loaded from: classes.dex */
public final class C4521v {

    /* renamed from: b */
    public static final Object f17476b = new Object();

    /* renamed from: c */
    public static volatile C4521v f17477c;

    /* renamed from: a */
    public final int f17478a;

    public C4521v(int i8) {
        this.f17478a = i8;
    }

    /* renamed from: e */
    public static C4521v m7575e() {
        C4521v c4521v;
        synchronized (f17476b) {
            try {
                if (f17477c == null) {
                    f17477c = new C4521v(3);
                }
                c4521v = f17477c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c4521v;
    }

    /* renamed from: g */
    public static String m7576g(String str) {
        int length = str.length();
        StringBuilder sb = new StringBuilder(23);
        sb.append("WM-");
        if (length >= 20) {
            sb.append(str.substring(0, 20));
        } else {
            sb.append(str);
        }
        return sb.toString();
    }

    /* renamed from: a */
    public final void m7577a(String str, String str2) {
        if (this.f17478a <= 3) {
            Log.d(str, str2);
        }
    }

    /* renamed from: b */
    public final void m7578b(String str, String str2, Throwable th) {
        if (this.f17478a <= 3) {
            Log.d(str, str2, th);
        }
    }

    /* renamed from: c */
    public final void m7579c(String str, String str2) {
        if (this.f17478a <= 6) {
            Log.e(str, str2);
        }
    }

    /* renamed from: d */
    public final void m7580d(String str, String str2, Throwable th) {
        if (this.f17478a <= 6) {
            Log.e(str, str2, th);
        }
    }

    /* renamed from: f */
    public final void m7581f(String str, String str2) {
        if (this.f17478a <= 4) {
            Log.i(str, str2);
        }
    }

    /* renamed from: h */
    public final void m7582h(String str, String str2) {
        if (this.f17478a <= 5) {
            Log.w(str, str2);
        }
    }
}
