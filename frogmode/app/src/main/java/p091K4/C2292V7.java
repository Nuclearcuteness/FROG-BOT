package p091K4;

import p195W6.AbstractC5444k;

/* renamed from: K4.V7 */
/* loaded from: classes.dex */
public final class C2292V7 {
    public static final C2279U7 Companion = new C2279U7();

    /* renamed from: a */
    public final Double f8291a;

    /* renamed from: b */
    public final String f8292b;

    /* renamed from: c */
    public final String f8293c;

    /* renamed from: d */
    public final String f8294d;

    /* renamed from: e */
    public final String f8295e;

    /* renamed from: f */
    public final Integer f8296f;

    /* renamed from: g */
    public final Double f8297g;

    public /* synthetic */ C2292V7(int i8, Double d8, String str, String str2, String str3, String str4, Integer num, Double d9) {
        if ((i8 & 1) == 0) {
            this.f8291a = null;
        } else {
            this.f8291a = d8;
        }
        if ((i8 & 2) == 0) {
            this.f8292b = null;
        } else {
            this.f8292b = str;
        }
        if ((i8 & 4) == 0) {
            this.f8293c = null;
        } else {
            this.f8293c = str2;
        }
        if ((i8 & 8) == 0) {
            this.f8294d = null;
        } else {
            this.f8294d = str3;
        }
        if ((i8 & 16) == 0) {
            this.f8295e = null;
        } else {
            this.f8295e = str4;
        }
        if ((i8 & 32) == 0) {
            this.f8296f = null;
        } else {
            this.f8296f = num;
        }
        if ((i8 & 64) == 0) {
            this.f8297g = null;
        } else {
            this.f8297g = d9;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2292V7)) {
            return false;
        }
        C2292V7 c2292v7 = (C2292V7) obj;
        return AbstractC5444k.m9023c(this.f8291a, c2292v7.f8291a) && AbstractC5444k.m9023c(this.f8292b, c2292v7.f8292b) && AbstractC5444k.m9023c(this.f8293c, c2292v7.f8293c) && AbstractC5444k.m9023c(this.f8294d, c2292v7.f8294d) && AbstractC5444k.m9023c(this.f8295e, c2292v7.f8295e) && AbstractC5444k.m9023c(this.f8296f, c2292v7.f8296f) && AbstractC5444k.m9023c(this.f8297g, c2292v7.f8297g);
    }

    public final int hashCode() {
        Double d8 = this.f8291a;
        int hashCode = (d8 == null ? 0 : d8.hashCode()) * 31;
        String str = this.f8292b;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f8293c;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f8294d;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f8295e;
        int hashCode5 = (hashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.f8296f;
        int hashCode6 = (hashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        Double d9 = this.f8297g;
        return hashCode6 + (d9 != null ? d9.hashCode() : 0);
    }

    public final String toString() {
        return "KonohaEpisode(number=" + this.f8291a + ", title=" + this.f8292b + ", overview=" + this.f8293c + ", air_date=" + this.f8294d + ", still=" + this.f8295e + ", runtime=" + this.f8296f + ", rating=" + this.f8297g + ")";
    }
}
