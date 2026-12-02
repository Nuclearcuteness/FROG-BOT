package p091K4;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: K4.a9 */
/* loaded from: classes3.dex */
public final class C2359a9 implements InterfaceC2373b9 {

    /* renamed from: a */
    public final int f8486a;

    /* renamed from: b */
    public final int f8487b;

    /* renamed from: c */
    public final int f8488c;

    /* renamed from: d */
    public final Integer f8489d;

    /* renamed from: e */
    public final int f8490e;

    /* renamed from: f */
    public final String f8491f;

    /* renamed from: g */
    public final String f8492g;

    public C2359a9(int i8, int i9, int i10, Integer num, int i11, String str, String str2) {
        this.f8486a = i8;
        this.f8487b = i9;
        this.f8488c = i10;
        this.f8489d = num;
        this.f8490e = i11;
        this.f8491f = str;
        this.f8492g = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2359a9)) {
            return false;
        }
        C2359a9 c2359a9 = (C2359a9) obj;
        return this.f8486a == c2359a9.f8486a && this.f8487b == c2359a9.f8487b && this.f8488c == c2359a9.f8488c && AbstractC5444k.m9023c(this.f8489d, c2359a9.f8489d) && this.f8490e == c2359a9.f8490e && AbstractC5444k.m9023c(this.f8491f, c2359a9.f8491f) && AbstractC5444k.m9023c(this.f8492g, c2359a9.f8492g);
    }

    public final int hashCode() {
        int i8 = ((((this.f8486a * 31) + this.f8487b) * 31) + this.f8488c) * 31;
        Integer num = this.f8489d;
        int hashCode = (((i8 + (num == null ? 0 : num.hashCode())) * 31) + this.f8490e) * 31;
        String str = this.f8491f;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f8492g;
        return hashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Updated(anilistId=");
        sb.append(this.f8486a);
        sb.append(", targetProgress=");
        sb.append(this.f8487b);
        sb.append(", malId=");
        sb.append(this.f8488c);
        sb.append(", previousProgress=");
        sb.append(this.f8489d);
        sb.append(", confirmedProgress=");
        sb.append(this.f8490e);
        sb.append(", status=");
        sb.append(this.f8491f);
        sb.append(", confirmedStatus=");
        return AbstractC5147m.m8448s(sb, this.f8492g, ")");
    }
}
