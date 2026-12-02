package p066H4;

import p008B.AbstractC0203L;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p414v7.AbstractC11572P;

/* renamed from: H4.f */
/* loaded from: classes3.dex */
public final class C1453f {
    public static final C1452e Companion = new C1452e();

    /* renamed from: a */
    public final String f5078a;

    /* renamed from: b */
    public final String f5079b;

    /* renamed from: c */
    public final String f5080c;

    /* renamed from: d */
    public final int f5081d;

    /* renamed from: e */
    public final long f5082e;

    /* renamed from: f */
    public final boolean f5083f;

    /* renamed from: g */
    public final String f5084g;

    public /* synthetic */ C1453f(int i8, String str, String str2, String str3, int i9, long j8, boolean z8, String str4) {
        if (3 != (i8 & 3)) {
            AbstractC11572P.m18854e(i8, 3, C1451d.INSTANCE.getDescriptor());
            throw null;
        }
        this.f5078a = str;
        this.f5079b = str2;
        if ((i8 & 4) == 0) {
            this.f5080c = null;
        } else {
            this.f5080c = str3;
        }
        if ((i8 & 8) == 0) {
            this.f5081d = 0;
        } else {
            this.f5081d = i9;
        }
        if ((i8 & 16) == 0) {
            this.f5082e = 0L;
        } else {
            this.f5082e = j8;
        }
        if ((i8 & 32) == 0) {
            this.f5083f = false;
        } else {
            this.f5083f = z8;
        }
        if ((i8 & 64) == 0) {
            this.f5084g = null;
        } else {
            this.f5084g = str4;
        }
    }

    /* renamed from: a */
    public static C1453f m3151a(C1453f c1453f, String str, String str2, String str3, int i8) {
        if ((i8 & 2) != 0) {
            str = c1453f.f5079b;
        }
        String str4 = str;
        if ((i8 & 4) != 0) {
            str2 = c1453f.f5080c;
        }
        String str5 = str2;
        boolean z8 = (i8 & 32) != 0 ? c1453f.f5083f : true;
        if ((i8 & 64) != 0) {
            str3 = c1453f.f5084g;
        }
        String str6 = c1453f.f5078a;
        AbstractC5444k.m9028h(str6, "id");
        AbstractC5444k.m9028h(str4, "name");
        return new C1453f(str6, str4, str5, c1453f.f5081d, c1453f.f5082e, z8, str3);
    }

    /* renamed from: b */
    public final boolean m3152b() {
        return this.f5084g != null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1453f)) {
            return false;
        }
        C1453f c1453f = (C1453f) obj;
        return AbstractC5444k.m9023c(this.f5078a, c1453f.f5078a) && AbstractC5444k.m9023c(this.f5079b, c1453f.f5079b) && AbstractC5444k.m9023c(this.f5080c, c1453f.f5080c) && this.f5081d == c1453f.f5081d && this.f5082e == c1453f.f5082e && this.f5083f == c1453f.f5083f && AbstractC5444k.m9023c(this.f5084g, c1453f.f5084g);
    }

    public final int hashCode() {
        int m503d = AbstractC0203L.m503d(this.f5078a.hashCode() * 31, 31, this.f5079b);
        String str = this.f5080c;
        int hashCode = (((m503d + (str == null ? 0 : str.hashCode())) * 31) + this.f5081d) * 31;
        long j8 = this.f5082e;
        int i8 = (((hashCode + ((int) (j8 ^ (j8 >>> 32)))) * 31) + (this.f5083f ? 1231 : 1237)) * 31;
        String str2 = this.f5084g;
        return i8 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LocalProfile(id=");
        sb.append(this.f5078a);
        sb.append(", name=");
        sb.append(this.f5079b);
        sb.append(", avatarUrl=");
        sb.append(this.f5080c);
        sb.append(", colorIndex=");
        sb.append(this.f5081d);
        sb.append(", createdAt=");
        sb.append(this.f5082e);
        sb.append(", accountStepDone=");
        sb.append(this.f5083f);
        sb.append(", pinHash=");
        return AbstractC5147m.m8448s(sb, this.f5084g, ")");
    }

    public C1453f(String str, String str2, String str3, int i8, long j8, boolean z8, String str4) {
        this.f5078a = str;
        this.f5079b = str2;
        this.f5080c = str3;
        this.f5081d = i8;
        this.f5082e = j8;
        this.f5083f = z8;
        this.f5084g = str4;
    }
}
