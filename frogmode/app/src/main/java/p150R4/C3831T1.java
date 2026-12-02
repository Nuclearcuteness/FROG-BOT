package p150R4;

import p008B.AbstractC0203L;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p408v0.C11428g;

/* renamed from: R4.T1 */
/* loaded from: classes3.dex */
public final class C3831T1 {

    /* renamed from: a */
    public final String f13916a;

    /* renamed from: b */
    public final String f13917b;

    /* renamed from: c */
    public final C11428g f13918c;

    /* renamed from: d */
    public final String f13919d;

    public C3831T1(String str, String str2, C11428g c11428g, String str3) {
        this.f13916a = str;
        this.f13917b = str2;
        this.f13918c = c11428g;
        this.f13919d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3831T1)) {
            return false;
        }
        C3831T1 c3831t1 = (C3831T1) obj;
        return AbstractC5444k.m9023c(this.f13916a, c3831t1.f13916a) && AbstractC5444k.m9023c(this.f13917b, c3831t1.f13917b) && AbstractC5444k.m9023c(this.f13918c, c3831t1.f13918c) && AbstractC5444k.m9023c(this.f13919d, c3831t1.f13919d);
    }

    public final int hashCode() {
        return this.f13919d.hashCode() + ((this.f13918c.hashCode() + AbstractC0203L.m503d(this.f13916a.hashCode() * 31, 31, this.f13917b)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ListDestination(status=");
        sb.append(this.f13916a);
        sb.append(", label=");
        sb.append(this.f13917b);
        sb.append(", icon=");
        sb.append(this.f13918c);
        sb.append(", hint=");
        return AbstractC5147m.m8448s(sb, this.f13919d, ")");
    }
}
