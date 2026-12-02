package p320k5;

import java.util.List;
import p008B.AbstractC0203L;
import p041E6.EnumC0909h;
import p041E6.InterfaceC0908g;
import p050F6.C1157z;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p239b5.C6365P;
import p349o.AbstractC10303E;
import p414v7.AbstractC11572P;
import p442z0.AbstractC12295c;

/* renamed from: k5.P2 */
/* loaded from: classes3.dex */
public final class C9132P2 {
    public static final C9123O2 Companion = new C9123O2();

    /* renamed from: y */
    public static final InterfaceC0908g[] f38349y = {null, null, null, null, null, null, null, null, null, null, null, null, null, null, AbstractC12295c.m19506A(EnumC0909h.f3265n, new C6365P(27)), null, null, null, null, null, null, null, null, null};

    /* renamed from: a */
    public final int f38350a;

    /* renamed from: b */
    public final int f38351b;

    /* renamed from: c */
    public final String f38352c;

    /* renamed from: d */
    public final String f38353d;

    /* renamed from: e */
    public final String f38354e;

    /* renamed from: f */
    public final int f38355f;

    /* renamed from: g */
    public final int f38356g;

    /* renamed from: h */
    public final int f38357h;

    /* renamed from: i */
    public final int f38358i;

    /* renamed from: j */
    public final boolean f38359j;

    /* renamed from: k */
    public final int f38360k;

    /* renamed from: l */
    public final String f38361l;

    /* renamed from: m */
    public final String f38362m;

    /* renamed from: n */
    public final String f38363n;

    /* renamed from: o */
    public final List f38364o;

    /* renamed from: p */
    public final String f38365p;

    /* renamed from: q */
    public final String f38366q;

    /* renamed from: r */
    public final String f38367r;

    /* renamed from: s */
    public final boolean f38368s;

    /* renamed from: t */
    public final boolean f38369t;

    /* renamed from: u */
    public final String f38370u;

    /* renamed from: v */
    public final int f38371v;

    /* renamed from: w */
    public final String f38372w;

    /* renamed from: x */
    public final String f38373x;

    public /* synthetic */ C9132P2(int i8, int i9, int i10, String str, String str2, String str3, int i11, int i12, int i13, int i14, boolean z8, int i15, String str4, String str5, String str6, List list, String str7, String str8, String str9, boolean z9, boolean z10, String str10, int i16, String str11, String str12) {
        if (2047 != (i8 & 2047)) {
            AbstractC11572P.m18854e(i8, 2047, C9114N2.INSTANCE.getDescriptor());
            throw null;
        }
        this.f38350a = i9;
        this.f38351b = i10;
        this.f38352c = str;
        this.f38353d = str2;
        this.f38354e = str3;
        this.f38355f = i11;
        this.f38356g = i12;
        this.f38357h = i13;
        this.f38358i = i14;
        this.f38359j = z8;
        this.f38360k = i15;
        if ((i8 & 2048) == 0) {
            this.f38361l = "";
        } else {
            this.f38361l = str4;
        }
        if ((i8 & 4096) == 0) {
            this.f38362m = "";
        } else {
            this.f38362m = str5;
        }
        if ((i8 & 8192) == 0) {
            this.f38363n = "";
        } else {
            this.f38363n = str6;
        }
        this.f38364o = (i8 & 16384) == 0 ? C1157z.f3959m : list;
        if ((32768 & i8) == 0) {
            this.f38365p = "";
        } else {
            this.f38365p = str7;
        }
        if ((65536 & i8) == 0) {
            this.f38366q = "";
        } else {
            this.f38366q = str8;
        }
        if ((131072 & i8) == 0) {
            this.f38367r = "";
        } else {
            this.f38367r = str9;
        }
        if ((262144 & i8) == 0) {
            this.f38368s = false;
        } else {
            this.f38368s = z9;
        }
        if ((524288 & i8) == 0) {
            this.f38369t = false;
        } else {
            this.f38369t = z10;
        }
        if ((1048576 & i8) == 0) {
            this.f38370u = "";
        } else {
            this.f38370u = str10;
        }
        if ((2097152 & i8) == 0) {
            this.f38371v = 0;
        } else {
            this.f38371v = i16;
        }
        if ((4194304 & i8) == 0) {
            this.f38372w = "";
        } else {
            this.f38372w = str11;
        }
        if ((i8 & 8388608) == 0) {
            this.f38373x = "";
        } else {
            this.f38373x = str12;
        }
    }

    /* renamed from: a */
    public static C9132P2 m15267a(C9132P2 c9132p2, String str, String str2, String str3, int i8, int i9, String str4, String str5, String str6, List list, String str7, String str8, String str9, int i10, String str10, String str11, int i11) {
        int i12;
        String str12;
        boolean z8;
        String str13;
        int i13 = c9132p2.f38350a;
        int i14 = c9132p2.f38351b;
        String str14 = (i11 & 4) != 0 ? c9132p2.f38352c : str;
        String str15 = (i11 & 8) != 0 ? c9132p2.f38353d : str2;
        String str16 = (i11 & 16) != 0 ? c9132p2.f38354e : str3;
        int i15 = (i11 & 32) != 0 ? c9132p2.f38355f : i8;
        int i16 = c9132p2.f38356g;
        int i17 = (i11 & 128) != 0 ? c9132p2.f38357h : i9;
        int i18 = c9132p2.f38358i;
        int i19 = i15;
        int i20 = i17;
        boolean z9 = c9132p2.f38359j;
        int i21 = c9132p2.f38360k;
        String str17 = (i11 & 2048) != 0 ? c9132p2.f38361l : str4;
        String str18 = (i11 & 4096) != 0 ? c9132p2.f38362m : str5;
        String str19 = (i11 & 8192) != 0 ? c9132p2.f38363n : str6;
        List list2 = (i11 & 16384) != 0 ? c9132p2.f38364o : list;
        String str20 = (i11 & 32768) != 0 ? c9132p2.f38365p : str7;
        if ((i11 & 65536) != 0) {
            i12 = i13;
            str12 = c9132p2.f38366q;
        } else {
            i12 = i13;
            str12 = str8;
        }
        String str21 = (i11 & 131072) != 0 ? c9132p2.f38367r : str9;
        boolean z10 = c9132p2.f38368s;
        boolean z11 = c9132p2.f38369t;
        String str22 = c9132p2.f38370u;
        int i22 = (i11 & 2097152) != 0 ? c9132p2.f38371v : i10;
        String str23 = (i11 & 4194304) != 0 ? c9132p2.f38372w : str10;
        if ((i11 & 8388608) != 0) {
            z8 = z9;
            str13 = c9132p2.f38373x;
        } else {
            z8 = z9;
            str13 = str11;
        }
        c9132p2.getClass();
        AbstractC5444k.m9028h(str14, "title");
        AbstractC5444k.m9028h(str15, "category");
        AbstractC5444k.m9028h(str16, "format");
        AbstractC5444k.m9028h(str17, "coverUrl");
        AbstractC5444k.m9028h(str18, "bannerUrl");
        AbstractC5444k.m9028h(str19, "synopsis");
        AbstractC5444k.m9028h(list2, "genres");
        AbstractC5444k.m9028h(str20, "sourceKey");
        AbstractC5444k.m9028h(str12, "sourceUrl");
        AbstractC5444k.m9028h(str21, "creatorName");
        AbstractC5444k.m9028h(str22, "originalLanguage");
        AbstractC5444k.m9028h(str23, "musicReleaseType");
        AbstractC5444k.m9028h(str13, "audioAlbum");
        return new C9132P2(i12, i14, str14, str15, str16, i19, i16, i20, i18, z8, i21, str17, str18, str19, list2, str20, str12, str21, z10, z11, str22, i22, str23, str13);
    }

    /* renamed from: b */
    public final String m15268b() {
        return this.f38361l;
    }

    /* renamed from: c */
    public final int m15269c() {
        return this.f38350a;
    }

    /* renamed from: d */
    public final String m15270d() {
        return this.f38352c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9132P2)) {
            return false;
        }
        C9132P2 c9132p2 = (C9132P2) obj;
        return this.f38350a == c9132p2.f38350a && this.f38351b == c9132p2.f38351b && AbstractC5444k.m9023c(this.f38352c, c9132p2.f38352c) && AbstractC5444k.m9023c(this.f38353d, c9132p2.f38353d) && AbstractC5444k.m9023c(this.f38354e, c9132p2.f38354e) && this.f38355f == c9132p2.f38355f && this.f38356g == c9132p2.f38356g && this.f38357h == c9132p2.f38357h && this.f38358i == c9132p2.f38358i && this.f38359j == c9132p2.f38359j && this.f38360k == c9132p2.f38360k && AbstractC5444k.m9023c(this.f38361l, c9132p2.f38361l) && AbstractC5444k.m9023c(this.f38362m, c9132p2.f38362m) && AbstractC5444k.m9023c(this.f38363n, c9132p2.f38363n) && AbstractC5444k.m9023c(this.f38364o, c9132p2.f38364o) && AbstractC5444k.m9023c(this.f38365p, c9132p2.f38365p) && AbstractC5444k.m9023c(this.f38366q, c9132p2.f38366q) && AbstractC5444k.m9023c(this.f38367r, c9132p2.f38367r) && this.f38368s == c9132p2.f38368s && this.f38369t == c9132p2.f38369t && AbstractC5444k.m9023c(this.f38370u, c9132p2.f38370u) && this.f38371v == c9132p2.f38371v && AbstractC5444k.m9023c(this.f38372w, c9132p2.f38372w) && AbstractC5444k.m9023c(this.f38373x, c9132p2.f38373x);
    }

    public final int hashCode() {
        return this.f38373x.hashCode() + AbstractC0203L.m503d((AbstractC0203L.m503d((((AbstractC0203L.m503d(AbstractC0203L.m503d(AbstractC0203L.m503d(AbstractC10303E.m16462p(AbstractC0203L.m503d(AbstractC0203L.m503d(AbstractC0203L.m503d((((((((((((AbstractC0203L.m503d(AbstractC0203L.m503d(AbstractC0203L.m503d(((this.f38350a * 31) + this.f38351b) * 31, 31, this.f38352c), 31, this.f38353d), 31, this.f38354e) + this.f38355f) * 31) + this.f38356g) * 31) + this.f38357h) * 31) + this.f38358i) * 31) + (this.f38359j ? 1231 : 1237)) * 31) + this.f38360k) * 31, 31, this.f38361l), 31, this.f38362m), 31, this.f38363n), 31, this.f38364o), 31, this.f38365p), 31, this.f38366q), 31, this.f38367r) + (this.f38368s ? 1231 : 1237)) * 31) + (this.f38369t ? 1231 : 1237)) * 31, 31, this.f38370u) + this.f38371v) * 31, 31, this.f38372w);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Item(id=");
        sb.append(this.f38350a);
        sb.append(", index=");
        sb.append(this.f38351b);
        sb.append(", title=");
        sb.append(this.f38352c);
        sb.append(", category=");
        sb.append(this.f38353d);
        sb.append(", format=");
        sb.append(this.f38354e);
        sb.append(", year=");
        sb.append(this.f38355f);
        sb.append(", score=");
        sb.append(this.f38356g);
        sb.append(", entries=");
        sb.append(this.f38357h);
        sb.append(", minutes=");
        sb.append(this.f38358i);
        sb.append(", complete=");
        sb.append(this.f38359j);
        sb.append(", seed=");
        sb.append(this.f38360k);
        sb.append(", coverUrl=");
        sb.append(this.f38361l);
        sb.append(", bannerUrl=");
        sb.append(this.f38362m);
        sb.append(", synopsis=");
        sb.append(this.f38363n);
        sb.append(", genres=");
        sb.append(this.f38364o);
        sb.append(", sourceKey=");
        sb.append(this.f38365p);
        sb.append(", sourceUrl=");
        sb.append(this.f38366q);
        sb.append(", creatorName=");
        sb.append(this.f38367r);
        sb.append(", upcoming=");
        sb.append(this.f38368s);
        sb.append(", earlyRelease=");
        sb.append(this.f38369t);
        sb.append(", originalLanguage=");
        sb.append(this.f38370u);
        sb.append(", audioSeconds=");
        sb.append(this.f38371v);
        sb.append(", musicReleaseType=");
        sb.append(this.f38372w);
        sb.append(", audioAlbum=");
        return AbstractC5147m.m8448s(sb, this.f38373x, ")");
    }

    public /* synthetic */ C9132P2(int i8, int i9, String str, String str2, String str3, int i10, int i11, int i12, int i13, boolean z8, int i14, String str4, String str5, String str6, List list, String str7, String str8, String str9, boolean z9, boolean z10, String str10, int i15) {
        this(i8, i9, str, str2, str3, i10, i11, i12, i13, z8, i14, (i15 & 2048) != 0 ? "" : str4, (i15 & 4096) != 0 ? "" : str5, (i15 & 8192) != 0 ? "" : str6, (i15 & 16384) != 0 ? C1157z.f3959m : list, (32768 & i15) != 0 ? "" : str7, (65536 & i15) != 0 ? "" : str8, (131072 & i15) != 0 ? "" : str9, (262144 & i15) != 0 ? false : z9, (524288 & i15) != 0 ? false : z10, (i15 & 1048576) != 0 ? "" : str10, 0, "", "");
    }

    public C9132P2(int i8, int i9, String str, String str2, String str3, int i10, int i11, int i12, int i13, boolean z8, int i14, String str4, String str5, String str6, List list, String str7, String str8, String str9, boolean z9, boolean z10, String str10, int i15, String str11, String str12) {
        AbstractC5444k.m9028h(str, "title");
        AbstractC5444k.m9028h(str2, "category");
        AbstractC5444k.m9028h(str4, "coverUrl");
        AbstractC5444k.m9028h(str5, "bannerUrl");
        AbstractC5444k.m9028h(str6, "synopsis");
        AbstractC5444k.m9028h(list, "genres");
        AbstractC5444k.m9028h(str7, "sourceKey");
        AbstractC5444k.m9028h(str8, "sourceUrl");
        AbstractC5444k.m9028h(str9, "creatorName");
        AbstractC5444k.m9028h(str10, "originalLanguage");
        this.f38350a = i8;
        this.f38351b = i9;
        this.f38352c = str;
        this.f38353d = str2;
        this.f38354e = str3;
        this.f38355f = i10;
        this.f38356g = i11;
        this.f38357h = i12;
        this.f38358i = i13;
        this.f38359j = z8;
        this.f38360k = i14;
        this.f38361l = str4;
        this.f38362m = str5;
        this.f38363n = str6;
        this.f38364o = list;
        this.f38365p = str7;
        this.f38366q = str8;
        this.f38367r = str9;
        this.f38368s = z9;
        this.f38369t = z10;
        this.f38370u = str10;
        this.f38371v = i15;
        this.f38372w = str11;
        this.f38373x = str12;
    }
}
