package p057G4;

import p008B.AbstractC0203L;
import p136P7.C3591m;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p414v7.AbstractC11572P;

/* renamed from: G4.q */
/* loaded from: classes3.dex */
public final class C1288q implements InterfaceC1261T {
    public static final C1287p Companion = new C1287p();

    /* renamed from: a */
    public final int f4407a;

    /* renamed from: b */
    public final C3591m f4408b;

    /* renamed from: c */
    public final C3591m f4409c;

    /* renamed from: d */
    public final String f4410d;

    /* renamed from: e */
    public final String f4411e;

    public C1288q(C3591m c3591m, C3591m c3591m2, String str, String str2) {
        AbstractC5444k.m9028h(str, "label");
        this.f4407a = 1;
        this.f4408b = c3591m;
        this.f4409c = c3591m2;
        this.f4410d = str;
        this.f4411e = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1288q)) {
            return false;
        }
        C1288q c1288q = (C1288q) obj;
        return this.f4407a == c1288q.f4407a && AbstractC5444k.m9023c(this.f4408b, c1288q.f4408b) && AbstractC5444k.m9023c(this.f4409c, c1288q.f4409c) && AbstractC5444k.m9023c(this.f4410d, c1288q.f4410d) && AbstractC5444k.m9023c(this.f4411e, c1288q.f4411e);
    }

    public final int hashCode() {
        int m503d = AbstractC0203L.m503d((this.f4409c.hashCode() + ((this.f4408b.hashCode() + (this.f4407a * 31)) * 31)) * 31, 31, this.f4410d);
        String str = this.f4411e;
        return m503d + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HelloFrame(v=");
        sb.append(this.f4407a);
        sb.append(", key=");
        sb.append(this.f4408b);
        sb.append(", nonce=");
        sb.append(this.f4409c);
        sb.append(", label=");
        sb.append(this.f4410d);
        sb.append(", challenge=");
        return AbstractC5147m.m8448s(sb, this.f4411e, ")");
    }

    public /* synthetic */ C1288q(int i8, int i9, C3591m c3591m, C3591m c3591m2, String str, String str2) {
        if (14 != (i8 & 14)) {
            AbstractC11572P.m18854e(i8, 14, C1286o.INSTANCE.getDescriptor());
            throw null;
        }
        this.f4407a = (i8 & 1) == 0 ? 1 : i9;
        this.f4408b = c3591m;
        this.f4409c = c3591m2;
        this.f4410d = str;
        if ((i8 & 16) == 0) {
            this.f4411e = null;
        } else {
            this.f4411e = str2;
        }
    }
}
