package p320k5;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p223a0.AbstractC5855c;

/* renamed from: k5.S7 */
/* loaded from: classes3.dex */
public final class C9163S7 {

    /* renamed from: a */
    public final String f38528a;

    /* renamed from: b */
    public final String f38529b;

    /* renamed from: c */
    public final int f38530c;

    /* renamed from: d */
    public final AbstractC5855c f38531d;

    /* renamed from: e */
    public final int f38532e;

    /* renamed from: f */
    public final int f38533f;

    /* renamed from: g */
    public final String f38534g;

    public C9163S7(String str, String str2, int i8, AbstractC5855c abstractC5855c, int i9, int i10, String str3) {
        AbstractC5444k.m9028h(str, "query");
        AbstractC5444k.m9028h(abstractC5855c, "formats");
        this.f38528a = str;
        this.f38529b = str2;
        this.f38530c = i8;
        this.f38531d = abstractC5855c;
        this.f38532e = i9;
        this.f38533f = i10;
        this.f38534g = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9163S7)) {
            return false;
        }
        C9163S7 c9163s7 = (C9163S7) obj;
        return AbstractC5444k.m9023c(this.f38528a, c9163s7.f38528a) && AbstractC5444k.m9023c(this.f38529b, c9163s7.f38529b) && this.f38530c == c9163s7.f38530c && AbstractC5444k.m9023c(this.f38531d, c9163s7.f38531d) && this.f38532e == c9163s7.f38532e && this.f38533f == c9163s7.f38533f && AbstractC5444k.m9023c(this.f38534g, c9163s7.f38534g);
    }

    public final int hashCode() {
        int hashCode = this.f38528a.hashCode() * 31;
        String str = this.f38529b;
        int hashCode2 = (((((this.f38531d.hashCode() + ((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f38530c) * 31)) * 31) + this.f38532e) * 31) + this.f38533f) * 31;
        String str2 = this.f38534g;
        return hashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SearchViewKey(query=");
        sb.append(this.f38528a);
        sb.append(", category=");
        sb.append(this.f38529b);
        sb.append(", sort=");
        sb.append(this.f38530c);
        sb.append(", formats=");
        sb.append(this.f38531d);
        sb.append(", status=");
        sb.append(this.f38532e);
        sb.append(", minScore=");
        sb.append(this.f38533f);
        sb.append(", adultScope=");
        return AbstractC5147m.m8448s(sb, this.f38534g, ")");
    }
}
