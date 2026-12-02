package p029D2;

import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.LocaleList;
import android.text.TextUtils;
import p172U1.C4708q0;
import p172U1.C4711s;
import p172U1.C4714t0;
import p199X1.AbstractC5617G;
import p271f3.AbstractC7166j;
import p301i6.AbstractC8304C;
import p301i6.AbstractC8350l0;
import p301i6.C8348k0;
import p301i6.C8354n0;
import p304j$.util.Objects;

/* renamed from: D2.i */
/* loaded from: classes3.dex */
public final class C0568i extends AbstractC0578s implements Comparable {

    /* renamed from: A */
    public final int f1985A;

    /* renamed from: B */
    public final int f1986B;

    /* renamed from: C */
    public final boolean f1987C;

    /* renamed from: D */
    public final int f1988D;

    /* renamed from: E */
    public final int f1989E;

    /* renamed from: F */
    public final int f1990F;

    /* renamed from: G */
    public final int f1991G;

    /* renamed from: H */
    public final boolean f1992H;

    /* renamed from: I */
    public final boolean f1993I;

    /* renamed from: J */
    public final boolean f1994J;

    /* renamed from: q */
    public final int f1995q;

    /* renamed from: r */
    public final boolean f1996r;

    /* renamed from: s */
    public final String f1997s;

    /* renamed from: t */
    public final C0572m f1998t;

    /* renamed from: u */
    public final boolean f1999u;

    /* renamed from: v */
    public final int f2000v;

    /* renamed from: w */
    public final int f2001w;

    /* renamed from: x */
    public final int f2002x;

    /* renamed from: y */
    public final boolean f2003y;

    /* renamed from: z */
    public final boolean f2004z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:101:0x013f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:102:0x011c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0101 A[LOOP:1: B:39:0x00fe->B:41:0x0101, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0149  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C0568i(int i8, C4708q0 c4708q0, int i9, C0572m c0572m, int i10, boolean z8, C0567h c0567h, int i11) {
        super(i8, c4708q0, i9);
        int i12;
        int i13;
        boolean z9;
        String[] strArr;
        int i14;
        int i15;
        int i16;
        int i17;
        C8354n0 c8354n0;
        C0572m c0572m2;
        boolean z10;
        int i18;
        LocaleList locales;
        String languageTags;
        char c6;
        int i19 = 2;
        this.f1998t = c0572m;
        int i20 = c0572m.f2041r0 ? 24 : 16;
        this.f2003y = false;
        this.f1997s = C0580u.m1424n(this.f2064p.f18554d);
        this.f1999u = AbstractC7166j.m12516j(i10, false);
        int i21 = 0;
        while (true) {
            C8354n0 c8354n02 = c0572m.f18677p;
            i12 = Integer.MAX_VALUE;
            if (i21 >= c8354n02.f35982p) {
                i21 = Integer.MAX_VALUE;
                i13 = 0;
                break;
            } else {
                i13 = C0580u.m1423k(this.f2064p, (String) c8354n02.get(i21), false);
                if (i13 > 0) {
                    break;
                } else {
                    i21++;
                }
            }
        }
        this.f2001w = i21;
        this.f2000v = i13;
        int i22 = this.f2064p.f18556f;
        int i23 = c0572m.f18678q;
        this.f2002x = (i22 == 0 || i22 != i23) ? Integer.bitCount(i22 & i23) : Integer.MAX_VALUE;
        C4711s c4711s = this.f2064p;
        int i24 = c4711s.f18556f;
        this.f2004z = i24 == 0 || (i24 & 1) != 0;
        this.f1987C = (c4711s.f18555e & 1) != 0;
        String str = c4711s.f18564n;
        if (str != null) {
            switch (str.hashCode()) {
                case -2123537834:
                    if (str.equals("audio/eac3-joc")) {
                        c6 = 0;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 187078297:
                    if (str.equals("audio/ac4")) {
                        c6 = 1;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 1504698186:
                    if (str.equals("audio/iamf")) {
                        c6 = 2;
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
                case 1:
                case 2:
                    z9 = true;
                    break;
            }
            this.f1994J = z9;
            int i25 = c4711s.f18540F;
            this.f1988D = i25;
            this.f1989E = c4711s.f18541G;
            int i26 = c4711s.f18560j;
            this.f1990F = i26;
            this.f1996r = (i26 != -1 || i26 <= c0572m.f18680s) && (i25 == -1 || i25 <= c0572m.f18679r) && c0567h.apply(c4711s);
            Configuration configuration = Resources.getSystem().getConfiguration();
            if (Build.VERSION.SDK_INT < 24) {
                locales = configuration.getLocales();
                languageTags = locales.toLanguageTags();
                strArr = languageTags.split(",", -1);
            } else {
                strArr = new String[]{configuration.locale.toLanguageTag()};
            }
            for (i14 = 0; i14 < strArr.length; i14++) {
                strArr[i14] = AbstractC5617G.m9278W(strArr[i14]);
            }
            i15 = 0;
            while (true) {
                if (i15 >= strArr.length) {
                    i16 = C0580u.m1423k(this.f2064p, strArr[i15], false);
                    if (i16 <= 0) {
                        i15++;
                    }
                } else {
                    i15 = Integer.MAX_VALUE;
                    i16 = 0;
                }
            }
            this.f1985A = i15;
            this.f1986B = i16;
            i17 = 0;
            while (true) {
                c8354n0 = c0572m.f18681t;
                if (i17 < c8354n0.f35982p) {
                    String str2 = this.f2064p.f18564n;
                    if (str2 == null || !str2.equals(c8354n0.get(i17))) {
                        i17++;
                    } else {
                        i12 = i17;
                    }
                }
            }
            this.f1991G = i12;
            this.f1992H = (i10 & 384) != 128;
            this.f1993I = (i10 & 64) != 64;
            c0572m2 = this.f1998t;
            if (AbstractC7166j.m12516j(i10, c0572m2.f2043t0) && ((z10 = this.f1996r) || c0572m2.f2040q0)) {
                C4714t0 c4714t0 = c0572m2.f18682u;
                i18 = c4714t0.f18586a;
                C4711s c4711s2 = this.f2064p;
                if (i18 == 2 || C0580u.m1425p(c0572m2, i10, c4711s2)) {
                    if (AbstractC7166j.m12516j(i10, false) || !z10 || c4711s2.f18560j == -1 || c0572m2.f18659C || c0572m2.f18658B || ((!c0572m2.f2044u0 && z8) || c4714t0.f18586a == 2 || (i20 & i10) == 0)) {
                        i19 = 1;
                    }
                    this.f1995q = i19;
                }
            }
            i19 = 0;
            this.f1995q = i19;
        }
        z9 = false;
        this.f1994J = z9;
        int i252 = c4711s.f18540F;
        this.f1988D = i252;
        this.f1989E = c4711s.f18541G;
        int i262 = c4711s.f18560j;
        this.f1990F = i262;
        this.f1996r = (i262 != -1 || i262 <= c0572m.f18680s) && (i252 == -1 || i252 <= c0572m.f18679r) && c0567h.apply(c4711s);
        Configuration configuration2 = Resources.getSystem().getConfiguration();
        if (Build.VERSION.SDK_INT < 24) {
        }
        while (i14 < strArr.length) {
        }
        i15 = 0;
        while (true) {
            if (i15 >= strArr.length) {
            }
            i15++;
        }
        this.f1985A = i15;
        this.f1986B = i16;
        i17 = 0;
        while (true) {
            c8354n0 = c0572m.f18681t;
            if (i17 < c8354n0.f35982p) {
            }
            i17++;
        }
        this.f1991G = i12;
        this.f1992H = (i10 & 384) != 128;
        this.f1993I = (i10 & 64) != 64;
        c0572m2 = this.f1998t;
        if (AbstractC7166j.m12516j(i10, c0572m2.f2043t0)) {
            C4714t0 c4714t02 = c0572m2.f18682u;
            i18 = c4714t02.f18586a;
            C4711s c4711s22 = this.f2064p;
            if (i18 == 2) {
            }
            if (AbstractC7166j.m12516j(i10, false)) {
            }
            i19 = 1;
            this.f1995q = i19;
        }
        i19 = 0;
        this.f1995q = i19;
    }

    @Override // p029D2.AbstractC0578s
    /* renamed from: a */
    public final int mo1387a() {
        return this.f1995q;
    }

    @Override // p029D2.AbstractC0578s
    /* renamed from: b */
    public final boolean mo1388b(AbstractC0578s abstractC0578s) {
        int i8;
        String str;
        C0568i c0568i = (C0568i) abstractC0578s;
        this.f1998t.getClass();
        C4711s c4711s = this.f2064p;
        int i9 = c4711s.f18540F;
        if (i9 == -1) {
            return false;
        }
        C4711s c4711s2 = c0568i.f2064p;
        if (i9 != c4711s2.f18540F) {
            return false;
        }
        if ((this.f2003y || ((str = c4711s.f18564n) != null && TextUtils.equals(str, c4711s2.f18564n))) && (i8 = c4711s.f18541G) != -1 && i8 == c4711s2.f18541G) {
            return this.f1992H == c0568i.f1992H && this.f1993I == c0568i.f1993I;
        }
        return false;
    }

    @Override // java.lang.Comparable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C0568i c0568i) {
        boolean z8 = this.f1999u;
        boolean z9 = this.f1996r;
        AbstractC8350l0 mo13960a = (z9 && z8) ? C0580u.f2083k : C0580u.f2083k.mo13960a();
        AbstractC8304C mo13892d = AbstractC8304C.f35887a.mo13892d(z8, c0568i.f1999u);
        Integer valueOf = Integer.valueOf(this.f2001w);
        Integer valueOf2 = Integer.valueOf(c0568i.f2001w);
        C8348k0 c8348k0 = C8348k0.f35964o;
        AbstractC8304C mo13891c = mo13892d.mo13891c(valueOf, valueOf2, c8348k0).mo13889a(this.f2000v, c0568i.f2000v).mo13889a(this.f2002x, c0568i.f2002x).mo13892d(this.f1987C, c0568i.f1987C).mo13892d(this.f2004z, c0568i.f2004z).mo13891c(Integer.valueOf(this.f1985A), Integer.valueOf(c0568i.f1985A), c8348k0).mo13889a(this.f1986B, c0568i.f1986B).mo13892d(z9, c0568i.f1996r).mo13891c(Integer.valueOf(this.f1991G), Integer.valueOf(c0568i.f1991G), c8348k0);
        boolean z10 = this.f1998t.f18658B;
        int i8 = this.f1990F;
        int i9 = c0568i.f1990F;
        if (z10) {
            mo13891c = mo13891c.mo13891c(Integer.valueOf(i8), Integer.valueOf(i9), C0580u.f2083k.mo13960a());
        }
        AbstractC8304C mo13891c2 = mo13891c.mo13892d(this.f1992H, c0568i.f1992H).mo13892d(this.f1993I, c0568i.f1993I).mo13892d(this.f1994J, c0568i.f1994J).mo13891c(Integer.valueOf(this.f1988D), Integer.valueOf(c0568i.f1988D), mo13960a).mo13891c(Integer.valueOf(this.f1989E), Integer.valueOf(c0568i.f1989E), mo13960a);
        if (Objects.equals(this.f1997s, c0568i.f1997s)) {
            mo13891c2 = mo13891c2.mo13891c(Integer.valueOf(i8), Integer.valueOf(i9), mo13960a);
        }
        return mo13891c2.mo13894f();
    }
}
