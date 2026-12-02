package p320k5;

import java.util.ArrayList;
import p008B.AbstractC0203L;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: k5.k3 */
/* loaded from: classes3.dex */
public final class C9331k3 {

    /* renamed from: a */
    public final String f39308a;

    /* renamed from: b */
    public final String f39309b;

    /* renamed from: c */
    public final long f39310c;

    /* renamed from: d */
    public final EnumC9351m3 f39311d;

    /* renamed from: e */
    public final ArrayList f39312e;

    /* renamed from: f */
    public final String f39313f;

    public C9331k3(String str, String str2, long j8, EnumC9351m3 enumC9351m3, ArrayList arrayList, String str3) {
        AbstractC5444k.m9028h(str2, "league");
        this.f39308a = str;
        this.f39309b = str2;
        this.f39310c = j8;
        this.f39311d = enumC9351m3;
        this.f39312e = arrayList;
        this.f39313f = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9331k3)) {
            return false;
        }
        C9331k3 c9331k3 = (C9331k3) obj;
        return this.f39308a.equals(c9331k3.f39308a) && AbstractC5444k.m9023c(this.f39309b, c9331k3.f39309b) && this.f39310c == c9331k3.f39310c && this.f39311d == c9331k3.f39311d && this.f39312e.equals(c9331k3.f39312e) && this.f39313f.equals(c9331k3.f39313f);
    }

    public final int hashCode() {
        int m503d = AbstractC0203L.m503d(this.f39308a.hashCode() * 31, 31, this.f39309b);
        long j8 = this.f39310c;
        return this.f39313f.hashCode() + ((this.f39312e.hashCode() + ((this.f39311d.hashCode() + ((m503d + ((int) (j8 ^ (j8 >>> 32)))) * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Fixture(id=");
        sb.append(this.f39308a);
        sb.append(", league=");
        sb.append(this.f39309b);
        sb.append(", start=");
        sb.append(this.f39310c);
        sb.append(", state=");
        sb.append(this.f39311d);
        sb.append(", teams=");
        sb.append(this.f39312e);
        sb.append(", label=");
        return AbstractC5147m.m8448s(sb, this.f39313f, ")");
    }
}
