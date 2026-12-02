package p091K4;

import p195W6.AbstractC5444k;

/* renamed from: K4.hc */
/* loaded from: classes3.dex */
public final class C2460hc {
    public static final C2446gc Companion = new C2446gc();

    /* renamed from: a */
    public final int f8909a;

    /* renamed from: b */
    public final String f8910b;

    /* renamed from: c */
    public final String f8911c;

    /* renamed from: d */
    public final String f8912d;

    /* renamed from: e */
    public final String f8913e;

    /* renamed from: f */
    public final String f8914f;

    /* renamed from: g */
    public final Double f8915g;

    public /* synthetic */ C2460hc(int i8, int i9, String str, String str2, String str3, String str4, String str5, Double d8) {
        this.f8909a = (i8 & 1) == 0 ? 0 : i9;
        if ((i8 & 2) == 0) {
            this.f8910b = null;
        } else {
            this.f8910b = str;
        }
        if ((i8 & 4) == 0) {
            this.f8911c = null;
        } else {
            this.f8911c = str2;
        }
        if ((i8 & 8) == 0) {
            this.f8912d = null;
        } else {
            this.f8912d = str3;
        }
        if ((i8 & 16) == 0) {
            this.f8913e = null;
        } else {
            this.f8913e = str4;
        }
        if ((i8 & 32) == 0) {
            this.f8914f = null;
        } else {
            this.f8914f = str5;
        }
        if ((i8 & 64) == 0) {
            this.f8915g = null;
        } else {
            this.f8915g = d8;
        }
    }

    /* renamed from: a */
    public final String m4670a() {
        return this.f8913e;
    }

    /* renamed from: b */
    public final int m4671b() {
        return this.f8909a;
    }

    /* renamed from: c */
    public final String m4672c() {
        return this.f8911c;
    }

    /* renamed from: d */
    public final String m4673d() {
        return this.f8914f;
    }

    /* renamed from: e */
    public final String m4674e() {
        return this.f8912d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2460hc)) {
            return false;
        }
        C2460hc c2460hc = (C2460hc) obj;
        return this.f8909a == c2460hc.f8909a && AbstractC5444k.m9023c(this.f8910b, c2460hc.f8910b) && AbstractC5444k.m9023c(this.f8911c, c2460hc.f8911c) && AbstractC5444k.m9023c(this.f8912d, c2460hc.f8912d) && AbstractC5444k.m9023c(this.f8913e, c2460hc.f8913e) && AbstractC5444k.m9023c(this.f8914f, c2460hc.f8914f) && AbstractC5444k.m9023c(this.f8915g, c2460hc.f8915g);
    }

    /* renamed from: f */
    public final String m4675f() {
        return this.f8910b;
    }

    /* renamed from: g */
    public final Double m4676g() {
        return this.f8915g;
    }

    public final int hashCode() {
        int i8 = this.f8909a * 31;
        String str = this.f8910b;
        int hashCode = (i8 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f8911c;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f8912d;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f8913e;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f8914f;
        int hashCode5 = (hashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Double d8 = this.f8915g;
        return hashCode5 + (d8 != null ? d8.hashCode() : 0);
    }

    public final String toString() {
        return "TmdbMovie(id=" + this.f8909a + ", title=" + this.f8910b + ", original_title=" + this.f8911c + ", release_date=" + this.f8912d + ", backdrop_path=" + this.f8913e + ", overview=" + this.f8914f + ", vote_average=" + this.f8915g + ")";
    }
}
