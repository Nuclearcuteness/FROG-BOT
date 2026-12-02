package p125O4;

import p008B.AbstractC0203L;
import p050F6.AbstractC1130L;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;

/* renamed from: O4.e0 */
/* loaded from: classes3.dex */
public final class C3374e0 {

    /* renamed from: a */
    public final String f12175a;

    /* renamed from: b */
    public final String f12176b;

    /* renamed from: c */
    public final C3389h0 f12177c;

    /* renamed from: d */
    public final EnumC3399j0 f12178d;

    /* renamed from: e */
    public final Float f12179e;

    /* renamed from: f */
    public final long f12180f;

    /* renamed from: g */
    public final Long f12181g;

    /* renamed from: h */
    public final long f12182h;

    /* renamed from: i */
    public final int f12183i;

    /* renamed from: j */
    public final int f12184j;

    /* renamed from: k */
    public final boolean f12185k;

    /* renamed from: l */
    public final int f12186l;

    public C3374e0(String str, String str2, C3389h0 c3389h0, EnumC3399j0 enumC3399j0, Float f8, long j8, Long l8, long j9, int i8, int i9, boolean z8, int i10) {
        AbstractC5444k.m9028h(str, "id");
        this.f12175a = str;
        this.f12176b = str2;
        this.f12177c = c3389h0;
        this.f12178d = enumC3399j0;
        this.f12179e = f8;
        this.f12180f = j8;
        this.f12181g = l8;
        this.f12182h = j9;
        this.f12183i = i8;
        this.f12184j = i9;
        this.f12185k = z8;
        this.f12186l = i10;
    }

    /* renamed from: a */
    public final long m6056a() {
        return this.f12180f;
    }

    /* renamed from: b */
    public final Long m6057b() {
        return this.f12181g;
    }

    /* renamed from: c */
    public final String m6058c() {
        return this.f12175a;
    }

    /* renamed from: d */
    public final C3389h0 m6059d() {
        return this.f12177c;
    }

    /* renamed from: e */
    public final String m6060e() {
        int i8;
        int i9 = this.f12183i;
        if (i9 <= 0 || (i8 = this.f12184j) >= i9) {
            return null;
        }
        if (this.f12185k) {
            return "Saving subtitles…";
        }
        if (i8 <= 0) {
            return "Subtitles unavailable offline";
        }
        return i8 + " of " + i9 + " subtitles available offline";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3374e0)) {
            return false;
        }
        C3374e0 c3374e0 = (C3374e0) obj;
        return AbstractC5444k.m9023c(this.f12175a, c3374e0.f12175a) && AbstractC5444k.m9023c(this.f12176b, c3374e0.f12176b) && AbstractC5444k.m9023c(this.f12177c, c3374e0.f12177c) && this.f12178d == c3374e0.f12178d && AbstractC5444k.m9023c(this.f12179e, c3374e0.f12179e) && this.f12180f == c3374e0.f12180f && AbstractC5444k.m9023c(this.f12181g, c3374e0.f12181g) && this.f12182h == c3374e0.f12182h && this.f12183i == c3374e0.f12183i && this.f12184j == c3374e0.f12184j && this.f12185k == c3374e0.f12185k && this.f12186l == c3374e0.f12186l;
    }

    /* renamed from: f */
    public final Float m6061f() {
        return this.f12179e;
    }

    /* renamed from: g */
    public final boolean m6062g() {
        return m6066k() && AbstractC1130L.m2244W(2, 3).contains(Integer.valueOf(this.f12186l));
    }

    /* renamed from: h */
    public final EnumC3399j0 m6063h() {
        return this.f12178d;
    }

    public final int hashCode() {
        int hashCode = (this.f12178d.hashCode() + ((this.f12177c.hashCode() + AbstractC0203L.m503d(this.f12175a.hashCode() * 31, 31, this.f12176b)) * 31)) * 31;
        Float f8 = this.f12179e;
        int hashCode2 = (hashCode + (f8 == null ? 0 : f8.hashCode())) * 31;
        long j8 = this.f12180f;
        int i8 = (hashCode2 + ((int) (j8 ^ (j8 >>> 32)))) * 31;
        Long l8 = this.f12181g;
        int hashCode3 = (i8 + (l8 != null ? l8.hashCode() : 0)) * 31;
        long j9 = this.f12182h;
        return ((((((((hashCode3 + ((int) (j9 ^ (j9 >>> 32)))) * 31) + this.f12183i) * 31) + this.f12184j) * 31) + (this.f12185k ? 1231 : 1237)) * 31) + this.f12186l;
    }

    /* renamed from: i */
    public final boolean m6064i() {
        String str = this.f12177c.f12248q;
        return str != null ? str.equalsIgnoreCase("hls") : AbstractC7049p.m12340O0(this.f12176b, ".m3u8", true);
    }

    /* renamed from: j */
    public final boolean m6065j() {
        return this.f12178d == EnumC3399j0.f12289o;
    }

    /* renamed from: k */
    public final boolean m6066k() {
        return this.f12178d == EnumC3399j0.f12293s;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EpisodeDownload(id=");
        sb.append(this.f12175a);
        sb.append(", uri=");
        sb.append(this.f12176b);
        sb.append(", metadata=");
        sb.append(this.f12177c);
        sb.append(", state=");
        sb.append(this.f12178d);
        sb.append(", percent=");
        sb.append(this.f12179e);
        sb.append(", bytesDownloaded=");
        sb.append(this.f12180f);
        sb.append(", contentLength=");
        sb.append(this.f12181g);
        sb.append(", updatedAtMs=");
        sb.append(this.f12182h);
        sb.append(", subtitleTotal=");
        sb.append(this.f12183i);
        sb.append(", subtitleDownloaded=");
        sb.append(this.f12184j);
        sb.append(", subtitlesPending=");
        sb.append(this.f12185k);
        sb.append(", stopReason=");
        return AbstractC0203L.m514o(sb, this.f12186l, ")");
    }
}
