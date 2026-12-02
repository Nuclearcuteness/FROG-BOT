package p091K4;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: K4.N6 */
/* loaded from: classes3.dex */
public final class C2182N6 {
    public static final C2168M6 Companion = new C2168M6();

    /* renamed from: a */
    public final String f7947a;

    /* renamed from: b */
    public final int f7948b;

    /* renamed from: c */
    public final String f7949c;

    /* renamed from: d */
    public final Integer f7950d;

    /* renamed from: e */
    public final String f7951e;

    /* renamed from: f */
    public final int f7952f;

    /* renamed from: g */
    public final String f7953g;

    public /* synthetic */ C2182N6(int i8, String str, int i9, String str2, Integer num, String str3, int i10, String str4) {
        this.f7947a = (i8 & 1) == 0 ? "" : str;
        if ((i8 & 2) == 0) {
            this.f7948b = 0;
        } else {
            this.f7948b = i9;
        }
        if ((i8 & 4) == 0) {
            this.f7949c = null;
        } else {
            this.f7949c = str2;
        }
        if ((i8 & 8) == 0) {
            this.f7950d = null;
        } else {
            this.f7950d = num;
        }
        if ((i8 & 16) == 0) {
            this.f7951e = null;
        } else {
            this.f7951e = str3;
        }
        if ((i8 & 32) == 0) {
            this.f7952f = 0;
        } else {
            this.f7952f = i10;
        }
        if ((i8 & 64) == 0) {
            this.f7953g = null;
        } else {
            this.f7953g = str4;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2182N6)) {
            return false;
        }
        C2182N6 c2182n6 = (C2182N6) obj;
        return AbstractC5444k.m9023c(this.f7947a, c2182n6.f7947a) && this.f7948b == c2182n6.f7948b && AbstractC5444k.m9023c(this.f7949c, c2182n6.f7949c) && AbstractC5444k.m9023c(this.f7950d, c2182n6.f7950d) && AbstractC5444k.m9023c(this.f7951e, c2182n6.f7951e) && this.f7952f == c2182n6.f7952f && AbstractC5444k.m9023c(this.f7953g, c2182n6.f7953g);
    }

    public final int hashCode() {
        int hashCode = ((this.f7947a.hashCode() * 31) + this.f7948b) * 31;
        String str = this.f7949c;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.f7950d;
        int hashCode3 = (hashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.f7951e;
        int hashCode4 = (((hashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f7952f) * 31;
        String str3 = this.f7953g;
        return hashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Season(_id=");
        sb.append(this.f7947a);
        sb.append(", seasonNumber=");
        sb.append(this.f7948b);
        sb.append(", title=");
        sb.append(this.f7949c);
        sb.append(", releaseYear=");
        sb.append(this.f7950d);
        sb.append(", slug=");
        sb.append(this.f7951e);
        sb.append(", episodeCount=");
        sb.append(this.f7952f);
        sb.append(", showId=");
        return AbstractC5147m.m8448s(sb, this.f7953g, ")");
    }
}
