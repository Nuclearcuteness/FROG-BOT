package p297i2;

import p246c3.C6473c;

/* renamed from: i2.e */
/* loaded from: classes3.dex */
public final class C7755e {

    /* renamed from: d */
    public static final C7755e f31710d = new C6473c().m11214a();

    /* renamed from: a */
    public final boolean f31711a;

    /* renamed from: b */
    public final boolean f31712b;

    /* renamed from: c */
    public final boolean f31713c;

    public C7755e(C6473c c6473c) {
        this.f31711a = c6473c.f26050a;
        this.f31712b = c6473c.f26051b;
        this.f31713c = c6473c.f26052c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C7755e.class != obj.getClass()) {
            return false;
        }
        C7755e c7755e = (C7755e) obj;
        return this.f31711a == c7755e.f31711a && this.f31712b == c7755e.f31712b && this.f31713c == c7755e.f31713c;
    }

    public final int hashCode() {
        return ((this.f31711a ? 1 : 0) << 2) + ((this.f31712b ? 1 : 0) << 1) + (this.f31713c ? 1 : 0);
    }
}
