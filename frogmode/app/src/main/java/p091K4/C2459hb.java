package p091K4;

import p008B.AbstractC0203L;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: K4.hb */
/* loaded from: classes3.dex */
public final class C2459hb {

    /* renamed from: a */
    public final String f8904a;

    /* renamed from: b */
    public final String f8905b;

    /* renamed from: c */
    public final String f8906c;

    /* renamed from: d */
    public final String f8907d;

    /* renamed from: e */
    public final String f8908e;

    public C2459hb(String str, String str2, String str3, String str4, String str5) {
        AbstractC5444k.m9028h(str4, "deviceId");
        this.f8904a = str;
        this.f8905b = str2;
        this.f8906c = str3;
        this.f8907d = str4;
        this.f8908e = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2459hb)) {
            return false;
        }
        C2459hb c2459hb = (C2459hb) obj;
        return AbstractC5444k.m9023c(this.f8904a, c2459hb.f8904a) && AbstractC5444k.m9023c(this.f8905b, c2459hb.f8905b) && AbstractC5444k.m9023c(this.f8906c, c2459hb.f8906c) && AbstractC5444k.m9023c(this.f8907d, c2459hb.f8907d) && AbstractC5444k.m9023c(this.f8908e, c2459hb.f8908e);
    }

    public final int hashCode() {
        return this.f8908e.hashCode() + AbstractC0203L.m503d(AbstractC0203L.m503d(AbstractC0203L.m503d(this.f8904a.hashCode() * 31, 31, this.f8905b), 31, this.f8906c), 31, this.f8907d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Session(fid=");
        sb.append(this.f8904a);
        sb.append(", firebaseToken=");
        sb.append(this.f8905b);
        sb.append(", gateway=");
        sb.append(this.f8906c);
        sb.append(", deviceId=");
        sb.append(this.f8907d);
        sb.append(", buildId=");
        return AbstractC5147m.m8448s(sb, this.f8908e, ")");
    }
}
