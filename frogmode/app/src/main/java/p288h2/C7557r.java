package p288h2;

import android.media.metrics.LogSessionId;
import android.os.Build;
import p189W0.C5179E;
import p304j$.util.Objects;

/* renamed from: h2.r */
/* loaded from: classes3.dex */
public final class C7557r {

    /* renamed from: d */
    public static final C7557r f31200d = new C7557r("");

    /* renamed from: a */
    public final String f31201a;

    /* renamed from: b */
    public final C5179E f31202b;

    /* renamed from: c */
    public final Object f31203c;

    public C7557r(String str) {
        C5179E c5179e;
        LogSessionId logSessionId;
        this.f31201a = str;
        if (Build.VERSION.SDK_INT >= 31) {
            c5179e = new C5179E(11, false);
            logSessionId = LogSessionId.LOG_SESSION_ID_NONE;
            c5179e.f20878n = logSessionId;
        } else {
            c5179e = null;
        }
        this.f31202b = c5179e;
        this.f31203c = new Object();
    }

    /* renamed from: a */
    public final synchronized LogSessionId m13164a() {
        C5179E c5179e;
        c5179e = this.f31202b;
        c5179e.getClass();
        return (LogSessionId) c5179e.f20878n;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7557r)) {
            return false;
        }
        C7557r c7557r = (C7557r) obj;
        return Objects.equals(this.f31201a, c7557r.f31201a) && Objects.equals(this.f31202b, c7557r.f31202b) && Objects.equals(this.f31203c, c7557r.f31203c);
    }

    public final int hashCode() {
        return Objects.hash(this.f31201a, this.f31202b, this.f31203c);
    }
}
