package p091K4;

import p195W6.AbstractC5444k;

/* renamed from: K4.Mb */
/* loaded from: classes3.dex */
public final class C2173Mb {
    public static final C2159Lb Companion = new C2159Lb();

    /* renamed from: a */
    public final int f7904a;

    /* renamed from: b */
    public final int f7905b;

    /* renamed from: c */
    public final String f7906c;

    /* renamed from: d */
    public final String f7907d;

    /* renamed from: e */
    public final String f7908e;

    /* renamed from: f */
    public final String f7909f;

    /* renamed from: g */
    public final Integer f7910g;

    /* renamed from: h */
    public final Double f7911h;

    public /* synthetic */ C2173Mb(int i8, int i9, int i10, String str, String str2, String str3, String str4, Integer num, Double d8) {
        if ((i8 & 1) == 0) {
            this.f7904a = 0;
        } else {
            this.f7904a = i9;
        }
        if ((i8 & 2) == 0) {
            this.f7905b = 0;
        } else {
            this.f7905b = i10;
        }
        if ((i8 & 4) == 0) {
            this.f7906c = null;
        } else {
            this.f7906c = str;
        }
        if ((i8 & 8) == 0) {
            this.f7907d = null;
        } else {
            this.f7907d = str2;
        }
        if ((i8 & 16) == 0) {
            this.f7908e = null;
        } else {
            this.f7908e = str3;
        }
        if ((i8 & 32) == 0) {
            this.f7909f = null;
        } else {
            this.f7909f = str4;
        }
        if ((i8 & 64) == 0) {
            this.f7910g = null;
        } else {
            this.f7910g = num;
        }
        if ((i8 & 128) == 0) {
            this.f7911h = null;
        } else {
            this.f7911h = d8;
        }
    }

    /* renamed from: a */
    public final String m4316a() {
        return this.f7908e;
    }

    /* renamed from: b */
    public final int m4317b() {
        return this.f7905b;
    }

    /* renamed from: c */
    public final String m4318c() {
        return this.f7906c;
    }

    /* renamed from: d */
    public final String m4319d() {
        return this.f7909f;
    }

    /* renamed from: e */
    public final Integer m4320e() {
        return this.f7910g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2173Mb)) {
            return false;
        }
        C2173Mb c2173Mb = (C2173Mb) obj;
        return this.f7904a == c2173Mb.f7904a && this.f7905b == c2173Mb.f7905b && AbstractC5444k.m9023c(this.f7906c, c2173Mb.f7906c) && AbstractC5444k.m9023c(this.f7907d, c2173Mb.f7907d) && AbstractC5444k.m9023c(this.f7908e, c2173Mb.f7908e) && AbstractC5444k.m9023c(this.f7909f, c2173Mb.f7909f) && AbstractC5444k.m9023c(this.f7910g, c2173Mb.f7910g) && AbstractC5444k.m9023c(this.f7911h, c2173Mb.f7911h);
    }

    /* renamed from: f */
    public final int m4321f() {
        return this.f7904a;
    }

    /* renamed from: g */
    public final String m4322g() {
        return this.f7907d;
    }

    /* renamed from: h */
    public final Double m4323h() {
        return this.f7911h;
    }

    public final int hashCode() {
        int i8 = ((this.f7904a * 31) + this.f7905b) * 31;
        String str = this.f7906c;
        int hashCode = (i8 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f7907d;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f7908e;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f7909f;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.f7910g;
        int hashCode5 = (hashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Double d8 = this.f7911h;
        return hashCode5 + (d8 != null ? d8.hashCode() : 0);
    }

    public final String toString() {
        return "TmdbEpisode(season_number=" + this.f7904a + ", episode_number=" + this.f7905b + ", name=" + this.f7906c + ", still_path=" + this.f7907d + ", air_date=" + this.f7908e + ", overview=" + this.f7909f + ", runtime=" + this.f7910g + ", vote_average=" + this.f7911h + ")";
    }

    public C2173Mb(int i8, String str, String str2, String str3, String str4, Double d8) {
        this.f7904a = 0;
        this.f7905b = i8;
        this.f7906c = str;
        this.f7907d = str2;
        this.f7908e = str3;
        this.f7909f = str4;
        this.f7910g = null;
        this.f7911h = d8;
    }
}
