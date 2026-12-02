package p091K4;

import p109M4.AbstractC3079y0;
import p322k7.AbstractC9502Z;
import p322k7.C9497U;
import p322k7.C9528m0;

/* renamed from: K4.ab */
/* loaded from: classes.dex */
public final class C2361ab {

    /* renamed from: a */
    public final String f8494a;

    /* renamed from: b */
    public final Object f8495b = new Object();

    /* renamed from: c */
    public int f8496c;

    /* renamed from: d */
    public final C9528m0 f8497d;

    /* renamed from: e */
    public final C9497U f8498e;

    public C2361ab(String str) {
        this.f8494a = str;
        C9528m0 m15748b = AbstractC9502Z.m15748b(Boolean.FALSE);
        this.f8497d = m15748b;
        this.f8498e = new C9497U(m15748b);
    }

    /* renamed from: a */
    public final C2347Za m4495a() {
        synchronized (this.f8495b) {
            try {
                int i8 = this.f8496c + 1;
                this.f8496c = i8;
                if (i8 == 1) {
                    C9528m0 c9528m0 = this.f8497d;
                    Boolean bool = Boolean.TRUE;
                    c9528m0.getClass();
                    c9528m0.m15773k(null, bool);
                }
                Object obj = AbstractC3079y0.f11085a;
                AbstractC3079y0.m5454a(this.f8496c, this.f8494a);
            } catch (Throwable th) {
                throw th;
            }
        }
        return new C2347Za(this);
    }
}
