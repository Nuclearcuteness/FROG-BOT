package p091K4;

import p008B.AbstractC0203L;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: K4.H4 */
/* loaded from: classes3.dex */
public final class C2096H4 {

    /* renamed from: a */
    public final int f7605a;

    /* renamed from: b */
    public final String f7606b;

    /* renamed from: c */
    public final String f7607c;

    public C2096H4(String str, int i8, String str2) {
        this.f7605a = i8;
        this.f7606b = str;
        this.f7607c = str2;
    }

    /* renamed from: a */
    public final String m4250a() {
        return this.f7607c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2096H4)) {
            return false;
        }
        C2096H4 c2096h4 = (C2096H4) obj;
        return this.f7605a == c2096h4.f7605a && AbstractC5444k.m9023c(this.f7606b, c2096h4.f7606b) && AbstractC5444k.m9023c(this.f7607c, c2096h4.f7607c);
    }

    public final int hashCode() {
        return this.f7607c.hashCode() + AbstractC0203L.m503d(this.f7605a * 31, 31, this.f7606b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CapProof(index=");
        sb.append(this.f7605a);
        sb.append(", salt=");
        sb.append(this.f7606b);
        sb.append(", target=");
        return AbstractC5147m.m8448s(sb, this.f7607c, ")");
    }
}
