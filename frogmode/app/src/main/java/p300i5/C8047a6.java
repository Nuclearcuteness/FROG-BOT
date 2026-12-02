package p300i5;

import p008B.AbstractC0203L;
import p172U1.C4708q0;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: i5.a6 */
/* loaded from: classes3.dex */
public final class C8047a6 {

    /* renamed from: a */
    public final C4708q0 f33851a;

    /* renamed from: b */
    public final int f33852b;

    /* renamed from: c */
    public final String f33853c;

    /* renamed from: d */
    public final boolean f33854d;

    /* renamed from: e */
    public final String f33855e;

    public C8047a6(C4708q0 c4708q0, int i8, String str, boolean z8, String str2) {
        AbstractC5444k.m9028h(c4708q0, "trackGroup");
        AbstractC5444k.m9028h(str, "name");
        this.f33851a = c4708q0;
        this.f33852b = i8;
        this.f33853c = str;
        this.f33854d = z8;
        this.f33855e = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8047a6)) {
            return false;
        }
        C8047a6 c8047a6 = (C8047a6) obj;
        return AbstractC5444k.m9023c(this.f33851a, c8047a6.f33851a) && this.f33852b == c8047a6.f33852b && AbstractC5444k.m9023c(this.f33853c, c8047a6.f33853c) && this.f33854d == c8047a6.f33854d && AbstractC5444k.m9023c(this.f33855e, c8047a6.f33855e);
    }

    public final int hashCode() {
        int m503d = (AbstractC0203L.m503d(((this.f33851a.hashCode() * 31) + this.f33852b) * 31, 31, this.f33853c) + (this.f33854d ? 1231 : 1237)) * 31;
        String str = this.f33855e;
        return m503d + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TrackOption(trackGroup=");
        sb.append(this.f33851a);
        sb.append(", trackIndex=");
        sb.append(this.f33852b);
        sb.append(", name=");
        sb.append(this.f33853c);
        sb.append(", selected=");
        sb.append(this.f33854d);
        sb.append(", castContentId=");
        return AbstractC5147m.m8448s(sb, this.f33855e, ")");
    }
}
