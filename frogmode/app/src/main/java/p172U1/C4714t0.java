package p172U1;

import p199X1.AbstractC5617G;

/* renamed from: U1.t0 */
/* loaded from: classes3.dex */
public final class C4714t0 {

    /* renamed from: d */
    public static final C4714t0 f18582d = new C4714t0(new C4712s0());

    /* renamed from: e */
    public static final String f18583e;

    /* renamed from: f */
    public static final String f18584f;

    /* renamed from: g */
    public static final String f18585g;

    /* renamed from: a */
    public final int f18586a;

    /* renamed from: b */
    public final boolean f18587b;

    /* renamed from: c */
    public final boolean f18588c;

    static {
        String str = AbstractC5617G.f22445a;
        f18583e = Integer.toString(1, 36);
        f18584f = Integer.toString(2, 36);
        f18585g = Integer.toString(3, 36);
    }

    public C4714t0(C4712s0 c4712s0) {
        this.f18586a = c4712s0.f18577a;
        this.f18587b = c4712s0.f18578b;
        this.f18588c = c4712s0.f18579c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C4714t0.class == obj.getClass()) {
            C4714t0 c4714t0 = (C4714t0) obj;
            if (this.f18586a == c4714t0.f18586a && this.f18587b == c4714t0.f18587b && this.f18588c == c4714t0.f18588c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f18586a + 31) * 31) + (this.f18587b ? 1 : 0)) * 31) + (this.f18588c ? 1 : 0);
    }
}
