package p300i5;

import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;
import p271f3.AbstractC7166j;

/* renamed from: i5.v2 */
/* loaded from: classes3.dex */
public final class C8253v2 {

    /* renamed from: a */
    public final int f35486a;

    /* renamed from: b */
    public final String f35487b;

    /* renamed from: c */
    public final String f35488c;

    /* renamed from: d */
    public final boolean f35489d;

    public C8253v2(int i8, String str, String str2, boolean z8) {
        AbstractC5444k.m9028h(str2, "category");
        this.f35486a = i8;
        this.f35487b = str;
        this.f35488c = str2;
        this.f35489d = z8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8253v2)) {
            return false;
        }
        C8253v2 c8253v2 = (C8253v2) obj;
        return this.f35486a == c8253v2.f35486a && this.f35487b.equals(c8253v2.f35487b) && AbstractC5444k.m9023c(this.f35488c, c8253v2.f35488c) && this.f35489d == c8253v2.f35489d;
    }

    public final int hashCode() {
        return AbstractC0203L.m503d(AbstractC0203L.m503d(this.f35486a * 31, 31, this.f35487b), 31, this.f35488c) + (this.f35489d ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NextSeasonRequest(anilistId=");
        sb.append(this.f35486a);
        sb.append(", provider=");
        sb.append(this.f35487b);
        sb.append(", category=");
        sb.append(this.f35488c);
        sb.append(", autoAdvanced=");
        return AbstractC7166j.m12520n(")", sb, this.f35489d);
    }
}
