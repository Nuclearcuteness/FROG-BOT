package p057G4;

import p008B.AbstractC0203L;
import p136P7.C3591m;
import p195W6.AbstractC5444k;
import p414v7.AbstractC11572P;

/* renamed from: G4.g */
/* loaded from: classes3.dex */
public final class C1278g implements InterfaceC1261T {
    public static final C1277f Companion = new C1277f();

    /* renamed from: a */
    public final int f4398a;

    /* renamed from: b */
    public final String f4399b;

    /* renamed from: c */
    public final C3591m f4400c;

    public C1278g(C3591m c3591m, String str) {
        AbstractC5444k.m9028h(str, "svc");
        this.f4398a = 1;
        this.f4399b = str;
        this.f4400c = c3591m;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1278g)) {
            return false;
        }
        C1278g c1278g = (C1278g) obj;
        return this.f4398a == c1278g.f4398a && AbstractC5444k.m9023c(this.f4399b, c1278g.f4399b) && AbstractC5444k.m9023c(this.f4400c, c1278g.f4400c);
    }

    public final int hashCode() {
        return this.f4400c.hashCode() + AbstractC0203L.m503d(this.f4398a * 31, 31, this.f4399b);
    }

    public final String toString() {
        return "CommitFrame(v=" + this.f4398a + ", svc=" + this.f4399b + ", commit=" + this.f4400c + ")";
    }

    public /* synthetic */ C1278g(int i8, int i9, String str, C3591m c3591m) {
        if (6 != (i8 & 6)) {
            AbstractC11572P.m18854e(i8, 6, C1276e.INSTANCE.getDescriptor());
            throw null;
        }
        if ((i8 & 1) == 0) {
            this.f4398a = 1;
        } else {
            this.f4398a = i9;
        }
        this.f4399b = str;
        this.f4400c = c3591m;
    }
}
