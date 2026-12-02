package p125O4;

import java.util.List;
import p005A4.AbstractC0165m;
import p008B.AbstractC0203L;
import p041E6.EnumC0909h;
import p041E6.InterfaceC0908g;
import p050F6.C1157z;
import p091K4.C2294V9;
import p195W6.AbstractC5444k;
import p414v7.AbstractC11572P;
import p442z0.AbstractC12295c;

/* renamed from: O4.i1 */
/* loaded from: classes3.dex */
public final class C3395i1 {
    public static final C3390h1 Companion = new C3390h1();

    /* renamed from: h */
    public static final InterfaceC0908g[] f12269h = {null, null, null, null, null, null, AbstractC12295c.m19506A(EnumC0909h.f3265n, new C2294V9(18))};

    /* renamed from: a */
    public final String f12270a;

    /* renamed from: b */
    public final String f12271b;

    /* renamed from: c */
    public final String f12272c;

    /* renamed from: d */
    public final C3389h0 f12273d;

    /* renamed from: e */
    public final long f12274e;

    /* renamed from: f */
    public final long f12275f;

    /* renamed from: g */
    public final List f12276g;

    public /* synthetic */ C3395i1(int i8, String str, String str2, String str3, C3389h0 c3389h0, long j8, long j9, List list) {
        if (15 != (i8 & 15)) {
            AbstractC11572P.m18854e(i8, 15, C3385g1.INSTANCE.getDescriptor());
            throw null;
        }
        this.f12270a = str;
        this.f12271b = str2;
        this.f12272c = str3;
        this.f12273d = c3389h0;
        if ((i8 & 16) == 0) {
            this.f12274e = 0L;
        } else {
            this.f12274e = j8;
        }
        if ((i8 & 32) == 0) {
            this.f12275f = 0L;
        } else {
            this.f12275f = j9;
        }
        if ((i8 & 64) == 0) {
            this.f12276g = C1157z.f3959m;
        } else {
            this.f12276g = list;
        }
    }

    /* renamed from: a */
    public final String m6088a() {
        return this.f12270a;
    }

    /* renamed from: b */
    public final long m6089b() {
        return this.f12275f;
    }

    /* renamed from: c */
    public final String m6090c() {
        return this.f12272c;
    }

    /* renamed from: d */
    public final String m6091d() {
        return this.f12271b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3395i1)) {
            return false;
        }
        C3395i1 c3395i1 = (C3395i1) obj;
        return AbstractC5444k.m9023c(this.f12270a, c3395i1.f12270a) && AbstractC5444k.m9023c(this.f12271b, c3395i1.f12271b) && AbstractC5444k.m9023c(this.f12272c, c3395i1.f12272c) && AbstractC5444k.m9023c(this.f12273d, c3395i1.f12273d) && this.f12274e == c3395i1.f12274e && this.f12275f == c3395i1.f12275f && AbstractC5444k.m9023c(this.f12276g, c3395i1.f12276g);
    }

    public final int hashCode() {
        int hashCode = (this.f12273d.hashCode() + AbstractC0203L.m503d(AbstractC0203L.m503d(this.f12270a.hashCode() * 31, 31, this.f12271b), 31, this.f12272c)) * 31;
        long j8 = this.f12274e;
        int i8 = (hashCode + ((int) (j8 ^ (j8 >>> 32)))) * 31;
        long j9 = this.f12275f;
        return this.f12276g.hashCode() + ((i8 + ((int) (j9 ^ (j9 >>> 32)))) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ExportedEpisode(downloadId=");
        sb.append(this.f12270a);
        sb.append(", uri=");
        sb.append(this.f12271b);
        sb.append(", fileName=");
        sb.append(this.f12272c);
        sb.append(", metadata=");
        sb.append(this.f12273d);
        sb.append(", sizeBytes=");
        sb.append(this.f12274e);
        sb.append(", exportedAtMs=");
        sb.append(this.f12275f);
        sb.append(", subtitles=");
        return AbstractC0165m.m379B(sb, this.f12276g, ")");
    }

    public C3395i1(String str, String str2, String str3, C3389h0 c3389h0, long j8, long j9, List list) {
        AbstractC5444k.m9028h(str, "downloadId");
        AbstractC5444k.m9028h(str3, "fileName");
        AbstractC5444k.m9028h(c3389h0, "metadata");
        AbstractC5444k.m9028h(list, "subtitles");
        this.f12270a = str;
        this.f12271b = str2;
        this.f12272c = str3;
        this.f12273d = c3389h0;
        this.f12274e = j8;
        this.f12275f = j9;
        this.f12276g = list;
    }
}
