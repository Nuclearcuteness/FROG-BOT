package p029D2;

import p172U1.C4708q0;
import p172U1.C4711s;
import p271f3.AbstractC7166j;
import p301i6.AbstractC8304C;
import p301i6.AbstractC8350l0;
import p301i6.C8348k0;
import p301i6.C8354n0;
import p304j$.util.Objects;

/* renamed from: D2.t */
/* loaded from: classes3.dex */
public final class C0579t extends AbstractC0578s {

    /* renamed from: A */
    public final int f2065A;

    /* renamed from: B */
    public final boolean f2066B;

    /* renamed from: C */
    public final int f2067C;

    /* renamed from: D */
    public final boolean f2068D;

    /* renamed from: E */
    public final int f2069E;

    /* renamed from: F */
    public final boolean f2070F;

    /* renamed from: G */
    public final boolean f2071G;

    /* renamed from: H */
    public final int f2072H;

    /* renamed from: q */
    public final boolean f2073q;

    /* renamed from: r */
    public final C0572m f2074r;

    /* renamed from: s */
    public final boolean f2075s;

    /* renamed from: t */
    public final boolean f2076t;

    /* renamed from: u */
    public final boolean f2077u;

    /* renamed from: v */
    public final int f2078v;

    /* renamed from: w */
    public final int f2079w;

    /* renamed from: x */
    public final int f2080x;

    /* renamed from: y */
    public final int f2081y;

    /* renamed from: z */
    public final int f2082z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0114 A[EDGE_INSN: B:138:0x0114->B:75:0x0114 BREAK  A[LOOP:1: B:67:0x00fa->B:136:0x0112], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x00b8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ca A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0186  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C0579t(int i8, C4708q0 c4708q0, int i9, C0572m c0572m, int i10, String str, int i11, boolean z8) {
        super(i8, c4708q0, i9);
        boolean z9;
        boolean z10;
        int i12;
        C8354n0 c8354n0;
        int i13;
        int i14;
        int i15;
        C8354n0 c8354n02;
        C4711s c4711s;
        String str2;
        boolean z11;
        char c6;
        C4711s c4711s2;
        int i16;
        int i17;
        float f8;
        int i18;
        C4711s c4711s3;
        int i19;
        int i20;
        int i21;
        int i22 = 4;
        int i23 = 2;
        this.f2074r = c0572m;
        int i24 = c0572m.f2039p0 ? 24 : 16;
        this.f2068D = false;
        if (z8 && (((i19 = (c4711s3 = this.f2064p).f18571u) == -1 || i19 <= c0572m.f18662a) && ((i20 = c4711s3.f18572v) == -1 || i20 <= c0572m.f18663b))) {
            float f9 = c4711s3.f18575y;
            if ((f9 == -1.0f || f9 <= c0572m.f18664c) && ((i21 = c4711s3.f18560j) == -1 || i21 <= c0572m.f18665d)) {
                z9 = true;
                this.f2073q = z9;
                if (z8 && (((i16 = (c4711s2 = this.f2064p).f18571u) == -1 || i16 >= c0572m.f18666e) && ((i17 = c4711s2.f18572v) == -1 || i17 >= c0572m.f18667f))) {
                    f8 = c4711s2.f18575y;
                    if ((f8 != -1.0f || f8 >= c0572m.f18668g) && ((i18 = c4711s2.f18560j) == -1 || i18 >= c0572m.f18669h)) {
                        z10 = true;
                        this.f2075s = z10;
                        this.f2076t = AbstractC7166j.m12516j(i10, false);
                        C4711s c4711s4 = this.f2064p;
                        float f10 = c4711s4.f18575y;
                        this.f2077u = f10 == -1.0f && f10 >= 10.0f;
                        this.f2078v = c4711s4.f18560j;
                        this.f2079w = c4711s4.m7811b();
                        i12 = 0;
                        while (true) {
                            c8354n0 = c0572m.f18675n;
                            i13 = Integer.MAX_VALUE;
                            if (i12 < c8354n0.f35982p) {
                                i12 = Integer.MAX_VALUE;
                                i14 = 0;
                                break;
                            } else {
                                i14 = C0580u.m1423k(this.f2064p, (String) c8354n0.get(i12), false);
                                if (i14 > 0) {
                                    break;
                                } else {
                                    i12++;
                                }
                            }
                        }
                        this.f2081y = i12;
                        this.f2082z = i14;
                        int i25 = this.f2064p.f18556f;
                        AbstractC8350l0 abstractC8350l0 = C0580u.f2083k;
                        int i26 = c0572m.f18676o;
                        this.f2065A = (i25 == 0 && i25 == i26) ? Integer.MAX_VALUE : Integer.bitCount(i25 & i26);
                        int i27 = this.f2064p.f18556f;
                        this.f2066B = (i27 == 0 && (i27 & 1) == 0) ? false : true;
                        this.f2067C = C0580u.m1423k(this.f2064p, str, C0580u.m1424n(str) != null);
                        i15 = 0;
                        while (true) {
                            c8354n02 = c0572m.f18674m;
                            if (i15 < c8354n02.f35982p) {
                                String str3 = this.f2064p.f18564n;
                                if (str3 != null && str3.equals(c8354n02.get(i15))) {
                                    i13 = i15;
                                    break;
                                }
                                i15++;
                            } else {
                                break;
                            }
                        }
                        this.f2080x = i13;
                        this.f2070F = (i10 & 384) != 128;
                        this.f2071G = (i10 & 64) != 64;
                        c4711s = this.f2064p;
                        str2 = c4711s.f18564n;
                        if (str2 != null) {
                            switch (str2.hashCode()) {
                                case -1851077871:
                                    if (str2.equals("video/dolby-vision")) {
                                        c6 = 0;
                                        break;
                                    }
                                    c6 = 65535;
                                    break;
                                case -1662735862:
                                    if (str2.equals("video/av01")) {
                                        c6 = 1;
                                        break;
                                    }
                                    c6 = 65535;
                                    break;
                                case -1662541442:
                                    if (str2.equals("video/hevc")) {
                                        c6 = 2;
                                        break;
                                    }
                                    c6 = 65535;
                                    break;
                                case 1331836730:
                                    if (str2.equals("video/avc")) {
                                        c6 = 3;
                                        break;
                                    }
                                    c6 = 65535;
                                    break;
                                case 1599127257:
                                    if (str2.equals("video/x-vnd.on2.vp9")) {
                                        c6 = 4;
                                        break;
                                    }
                                    c6 = 65535;
                                    break;
                                default:
                                    c6 = 65535;
                                    break;
                            }
                            switch (c6) {
                                case 0:
                                    i22 = 5;
                                    break;
                                case 2:
                                    i22 = 3;
                                    break;
                                case 3:
                                    i22 = 1;
                                    break;
                                case 4:
                                    i22 = 2;
                                    break;
                            }
                            this.f2072H = i22;
                            if ((c4711s.f18556f & 16384) == 0) {
                                C0572m c0572m2 = this.f2074r;
                                if (AbstractC7166j.m12516j(i10, c0572m2.f2043t0) && ((z11 = this.f2073q) || c0572m2.f2038o0)) {
                                    if (!AbstractC7166j.m12516j(i10, false) || !this.f2075s || !z11 || c4711s.f18560j == -1 || c0572m2.f18659C || c0572m2.f18658B || (i24 & i10) == 0) {
                                        i23 = 1;
                                    }
                                    this.f2069E = i23;
                                }
                            }
                            i23 = 0;
                            this.f2069E = i23;
                        }
                        i22 = 0;
                        this.f2072H = i22;
                        if ((c4711s.f18556f & 16384) == 0) {
                        }
                        i23 = 0;
                        this.f2069E = i23;
                    }
                }
                z10 = false;
                this.f2075s = z10;
                this.f2076t = AbstractC7166j.m12516j(i10, false);
                C4711s c4711s42 = this.f2064p;
                float f102 = c4711s42.f18575y;
                this.f2077u = f102 == -1.0f && f102 >= 10.0f;
                this.f2078v = c4711s42.f18560j;
                this.f2079w = c4711s42.m7811b();
                i12 = 0;
                while (true) {
                    c8354n0 = c0572m.f18675n;
                    i13 = Integer.MAX_VALUE;
                    if (i12 < c8354n0.f35982p) {
                    }
                    i12++;
                }
                this.f2081y = i12;
                this.f2082z = i14;
                int i252 = this.f2064p.f18556f;
                AbstractC8350l0 abstractC8350l02 = C0580u.f2083k;
                int i262 = c0572m.f18676o;
                this.f2065A = (i252 == 0 && i252 == i262) ? Integer.MAX_VALUE : Integer.bitCount(i252 & i262);
                int i272 = this.f2064p.f18556f;
                this.f2066B = (i272 == 0 && (i272 & 1) == 0) ? false : true;
                this.f2067C = C0580u.m1423k(this.f2064p, str, C0580u.m1424n(str) != null);
                i15 = 0;
                while (true) {
                    c8354n02 = c0572m.f18674m;
                    if (i15 < c8354n02.f35982p) {
                    }
                    i15++;
                }
                this.f2080x = i13;
                this.f2070F = (i10 & 384) != 128;
                this.f2071G = (i10 & 64) != 64;
                c4711s = this.f2064p;
                str2 = c4711s.f18564n;
                if (str2 != null) {
                }
                i22 = 0;
                this.f2072H = i22;
                if ((c4711s.f18556f & 16384) == 0) {
                }
                i23 = 0;
                this.f2069E = i23;
            }
        }
        z9 = false;
        this.f2073q = z9;
        if (z8) {
            f8 = c4711s2.f18575y;
            if (f8 != -1.0f) {
            }
            z10 = true;
            this.f2075s = z10;
            this.f2076t = AbstractC7166j.m12516j(i10, false);
            C4711s c4711s422 = this.f2064p;
            float f1022 = c4711s422.f18575y;
            this.f2077u = f1022 == -1.0f && f1022 >= 10.0f;
            this.f2078v = c4711s422.f18560j;
            this.f2079w = c4711s422.m7811b();
            i12 = 0;
            while (true) {
                c8354n0 = c0572m.f18675n;
                i13 = Integer.MAX_VALUE;
                if (i12 < c8354n0.f35982p) {
                }
                i12++;
            }
            this.f2081y = i12;
            this.f2082z = i14;
            int i2522 = this.f2064p.f18556f;
            AbstractC8350l0 abstractC8350l022 = C0580u.f2083k;
            int i2622 = c0572m.f18676o;
            this.f2065A = (i2522 == 0 && i2522 == i2622) ? Integer.MAX_VALUE : Integer.bitCount(i2522 & i2622);
            int i2722 = this.f2064p.f18556f;
            this.f2066B = (i2722 == 0 && (i2722 & 1) == 0) ? false : true;
            this.f2067C = C0580u.m1423k(this.f2064p, str, C0580u.m1424n(str) != null);
            i15 = 0;
            while (true) {
                c8354n02 = c0572m.f18674m;
                if (i15 < c8354n02.f35982p) {
                }
                i15++;
            }
            this.f2080x = i13;
            this.f2070F = (i10 & 384) != 128;
            this.f2071G = (i10 & 64) != 64;
            c4711s = this.f2064p;
            str2 = c4711s.f18564n;
            if (str2 != null) {
            }
            i22 = 0;
            this.f2072H = i22;
            if ((c4711s.f18556f & 16384) == 0) {
            }
            i23 = 0;
            this.f2069E = i23;
        }
        z10 = false;
        this.f2075s = z10;
        this.f2076t = AbstractC7166j.m12516j(i10, false);
        C4711s c4711s4222 = this.f2064p;
        float f10222 = c4711s4222.f18575y;
        this.f2077u = f10222 == -1.0f && f10222 >= 10.0f;
        this.f2078v = c4711s4222.f18560j;
        this.f2079w = c4711s4222.m7811b();
        i12 = 0;
        while (true) {
            c8354n0 = c0572m.f18675n;
            i13 = Integer.MAX_VALUE;
            if (i12 < c8354n0.f35982p) {
            }
            i12++;
        }
        this.f2081y = i12;
        this.f2082z = i14;
        int i25222 = this.f2064p.f18556f;
        AbstractC8350l0 abstractC8350l0222 = C0580u.f2083k;
        int i26222 = c0572m.f18676o;
        this.f2065A = (i25222 == 0 && i25222 == i26222) ? Integer.MAX_VALUE : Integer.bitCount(i25222 & i26222);
        int i27222 = this.f2064p.f18556f;
        this.f2066B = (i27222 == 0 && (i27222 & 1) == 0) ? false : true;
        this.f2067C = C0580u.m1423k(this.f2064p, str, C0580u.m1424n(str) != null);
        i15 = 0;
        while (true) {
            c8354n02 = c0572m.f18674m;
            if (i15 < c8354n02.f35982p) {
            }
            i15++;
        }
        this.f2080x = i13;
        this.f2070F = (i10 & 384) != 128;
        this.f2071G = (i10 & 64) != 64;
        c4711s = this.f2064p;
        str2 = c4711s.f18564n;
        if (str2 != null) {
        }
        i22 = 0;
        this.f2072H = i22;
        if ((c4711s.f18556f & 16384) == 0) {
        }
        i23 = 0;
        this.f2069E = i23;
    }

    /* renamed from: c */
    public static int m1421c(C0579t c0579t, C0579t c0579t2) {
        AbstractC8304C mo13892d = AbstractC8304C.f35887a.mo13892d(c0579t.f2076t, c0579t2.f2076t);
        Integer valueOf = Integer.valueOf(c0579t.f2081y);
        Integer valueOf2 = Integer.valueOf(c0579t2.f2081y);
        C8348k0 c8348k0 = C8348k0.f35964o;
        AbstractC8304C mo13891c = mo13892d.mo13891c(valueOf, valueOf2, c8348k0).mo13889a(c0579t.f2082z, c0579t2.f2082z).mo13889a(c0579t.f2065A, c0579t2.f2065A).mo13892d(c0579t.f2066B, c0579t2.f2066B).mo13889a(c0579t.f2067C, c0579t2.f2067C).mo13892d(c0579t.f2077u, c0579t2.f2077u).mo13892d(c0579t.f2073q, c0579t2.f2073q).mo13892d(c0579t.f2075s, c0579t2.f2075s).mo13891c(Integer.valueOf(c0579t.f2080x), Integer.valueOf(c0579t2.f2080x), c8348k0);
        boolean z8 = c0579t2.f2070F;
        boolean z9 = c0579t.f2070F;
        AbstractC8304C mo13892d2 = mo13891c.mo13892d(z9, z8);
        boolean z10 = c0579t2.f2071G;
        boolean z11 = c0579t.f2071G;
        AbstractC8304C mo13892d3 = mo13892d2.mo13892d(z11, z10);
        if (z9 && z11) {
            mo13892d3 = mo13892d3.mo13889a(c0579t.f2072H, c0579t2.f2072H);
        }
        return mo13892d3.mo13894f();
    }

    @Override // p029D2.AbstractC0578s
    /* renamed from: a */
    public final int mo1387a() {
        return this.f2069E;
    }

    @Override // p029D2.AbstractC0578s
    /* renamed from: b */
    public final boolean mo1388b(AbstractC0578s abstractC0578s) {
        C0579t c0579t = (C0579t) abstractC0578s;
        if (!this.f2068D && !Objects.equals(this.f2064p.f18564n, c0579t.f2064p.f18564n)) {
            return false;
        }
        this.f2074r.getClass();
        return this.f2070F == c0579t.f2070F && this.f2071G == c0579t.f2071G;
    }
}
