package p273f5;

import p008B.AbstractC0203L;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: f5.v */
/* loaded from: classes3.dex */
public final class C7305v {

    /* renamed from: a */
    public final String f30000a;

    /* renamed from: b */
    public final String f30001b;

    /* renamed from: c */
    public final String f30002c;

    public C7305v(String str, String str2, String str3) {
        this.f30000a = str;
        this.f30001b = str2;
        this.f30002c = str3;
    }

    /* renamed from: a */
    public final String m12656a() {
        return this.f30000a;
    }

    /* renamed from: b */
    public final String m12657b() {
        return this.f30001b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7305v)) {
            return false;
        }
        C7305v c7305v = (C7305v) obj;
        return AbstractC5444k.m9023c(this.f30000a, c7305v.f30000a) && AbstractC5444k.m9023c(this.f30001b, c7305v.f30001b) && AbstractC5444k.m9023c(this.f30002c, c7305v.f30002c);
    }

    public final int hashCode() {
        return this.f30002c.hashCode() + AbstractC0203L.m503d(this.f30000a.hashCode() * 31, 31, this.f30001b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MalHandoffRequest(state=");
        sb.append(this.f30000a);
        sb.append(", verifier=");
        sb.append(this.f30001b);
        sb.append(", passphrase=");
        return AbstractC5147m.m8448s(sb, this.f30002c, ")");
    }
}
