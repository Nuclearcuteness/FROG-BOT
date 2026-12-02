package p091K4;

import p008B.AbstractC0203L;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: K4.n7 */
/* loaded from: classes3.dex */
public final class C2539n7 {

    /* renamed from: a */
    public final int f9154a;

    /* renamed from: b */
    public final String f9155b;

    /* renamed from: c */
    public final String f9156c;

    public C2539n7(String str, int i8, String str2) {
        this.f9154a = i8;
        this.f9155b = str;
        this.f9156c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2539n7)) {
            return false;
        }
        C2539n7 c2539n7 = (C2539n7) obj;
        return this.f9154a == c2539n7.f9154a && AbstractC5444k.m9023c(this.f9155b, c2539n7.f9155b) && AbstractC5444k.m9023c(this.f9156c, c2539n7.f9156c);
    }

    public final int hashCode() {
        int m503d = AbstractC0203L.m503d(this.f9154a * 31, 31, this.f9155b);
        String str = this.f9156c;
        return m503d + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Episode(number=");
        sb.append(this.f9154a);
        sb.append(", slug=");
        sb.append(this.f9155b);
        sb.append(", title=");
        return AbstractC5147m.m8448s(sb, this.f9156c, ")");
    }
}
