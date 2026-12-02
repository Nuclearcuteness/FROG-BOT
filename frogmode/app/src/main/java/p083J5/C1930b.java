package p083J5;

import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import java.util.Locale;
import p134P5.AbstractC3556s;
import p188W.AbstractC5147m;

/* renamed from: J5.b */
/* loaded from: classes3.dex */
public final class C1930b {

    /* renamed from: a */
    public final String f6967a;

    /* renamed from: b */
    public final boolean f6968b;

    /* renamed from: c */
    public final String f6969c;

    public C1930b(String str, String str2) {
        AbstractC3556s.m6543d(str, "The log tag cannot be null or empty.");
        this.f6967a = str;
        this.f6968b = str.length() <= 23;
        this.f6969c = TextUtils.isEmpty(str2) ? null : AbstractC5147m.m8443n("[", str2, "] ");
    }

    /* renamed from: a */
    public final void m3976a(Exception exc, String str, Object... objArr) {
        if (Build.TYPE.equals("user") || !this.f6968b) {
            return;
        }
        String str2 = this.f6967a;
        if (Log.isLoggable(str2, 3)) {
            Log.d(str2, m3979d(str, objArr), exc);
        }
    }

    /* renamed from: b */
    public final void m3977b(String str, Object... objArr) {
        if (Build.TYPE.equals("user") || !this.f6968b) {
            return;
        }
        String str2 = this.f6967a;
        if (Log.isLoggable(str2, 3)) {
            Log.d(str2, m3979d(str, objArr));
        }
    }

    /* renamed from: c */
    public final void m3978c(Object... objArr) {
        Log.e(this.f6967a, m3979d("Bundle is null", objArr));
    }

    /* renamed from: d */
    public final String m3979d(String str, Object... objArr) {
        if (objArr.length != 0) {
            str = String.format(Locale.ROOT, str, objArr);
        }
        String str2 = this.f6969c;
        if (TextUtils.isEmpty(str2)) {
            return str;
        }
        return String.valueOf(str2).concat(String.valueOf(str));
    }
}
