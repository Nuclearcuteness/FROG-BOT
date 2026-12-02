package p172U1;

import p129P.AbstractC3489c;

/* renamed from: U1.u */
/* loaded from: classes3.dex */
public final class C4715u {

    /* renamed from: a */
    public final C4711s f18589a;

    /* renamed from: b */
    public final long f18590b;

    public C4715u(C4711s c4711s, long j8) {
        AbstractC3489c.m6488y("format colorInfo must be set", c4711s.f18538D != null);
        int i8 = c4711s.f18571u;
        AbstractC3489c.m6488y("format width must be positive, but is: " + i8, i8 > 0);
        int i9 = c4711s.f18572v;
        AbstractC3489c.m6488y("format height must be positive, but is: " + i9, i9 > 0);
        this.f18589a = c4711s;
        this.f18590b = j8;
    }
}
