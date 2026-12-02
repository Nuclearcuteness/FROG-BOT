package p057G4;

import p008B.AbstractC0203L;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: G4.W */
/* loaded from: classes3.dex */
public final class C1264W {

    /* renamed from: a */
    public final InterfaceC1255M f4361a;

    /* renamed from: b */
    public final String f4362b;

    /* renamed from: c */
    public final String f4363c;

    public C1264W(InterfaceC1255M interfaceC1255M, String str, String str2) {
        AbstractC5444k.m9028h(interfaceC1255M, "credential");
        AbstractC5444k.m9028h(str, "service");
        AbstractC5444k.m9028h(str2, "malVerifier");
        this.f4361a = interfaceC1255M;
        this.f4362b = str;
        this.f4363c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1264W)) {
            return false;
        }
        C1264W c1264w = (C1264W) obj;
        return AbstractC5444k.m9023c(this.f4361a, c1264w.f4361a) && AbstractC5444k.m9023c(this.f4362b, c1264w.f4362b) && AbstractC5444k.m9023c(this.f4363c, c1264w.f4363c);
    }

    public final int hashCode() {
        return this.f4363c.hashCode() + AbstractC0203L.m503d(this.f4361a.hashCode() * 31, 31, this.f4362b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PairingResult(credential=");
        sb.append(this.f4361a);
        sb.append(", service=");
        sb.append(this.f4362b);
        sb.append(", malVerifier=");
        return AbstractC5147m.m8448s(sb, this.f4363c, ")");
    }
}
