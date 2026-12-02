package p162T;

import fr.acinq.secp256k1.Secp256k1CFunctions;
import p359p0.C10548x;
import p395t2.AbstractC10980c;

/* renamed from: T.i0 */
/* loaded from: classes.dex */
public final class C4370i0 {

    /* renamed from: A */
    public final long f16745A;

    /* renamed from: B */
    public final long f16746B;

    /* renamed from: C */
    public final long f16747C;

    /* renamed from: D */
    public final long f16748D;

    /* renamed from: E */
    public final long f16749E;

    /* renamed from: F */
    public final long f16750F;

    /* renamed from: G */
    public final long f16751G;

    /* renamed from: H */
    public final long f16752H;

    /* renamed from: I */
    public final long f16753I;

    /* renamed from: J */
    public final long f16754J;

    /* renamed from: K */
    public C4228D f16755K;

    /* renamed from: L */
    public C4228D f16756L;

    /* renamed from: M */
    public C4228D f16757M;

    /* renamed from: N */
    public C4228D f16758N;

    /* renamed from: O */
    public C4278N f16759O;

    /* renamed from: P */
    public C4290Q f16760P;

    /* renamed from: Q */
    public C4417r2 f16761Q;

    /* renamed from: R */
    public C4262J3 f16762R;

    /* renamed from: S */
    public C4224C0 f16763S;

    /* renamed from: T */
    public C4264K0 f16764T;

    /* renamed from: U */
    public C4431u1 f16765U;

    /* renamed from: V */
    public C4231D2 f16766V;

    /* renamed from: W */
    public C4458z3 f16767W;

    /* renamed from: a */
    public final long f16768a;

    /* renamed from: b */
    public final long f16769b;

    /* renamed from: c */
    public final long f16770c;

    /* renamed from: d */
    public final long f16771d;

    /* renamed from: e */
    public final long f16772e;

    /* renamed from: f */
    public final long f16773f;

    /* renamed from: g */
    public final long f16774g;

    /* renamed from: h */
    public final long f16775h;

    /* renamed from: i */
    public final long f16776i;

    /* renamed from: j */
    public final long f16777j;

    /* renamed from: k */
    public final long f16778k;

    /* renamed from: l */
    public final long f16779l;

    /* renamed from: m */
    public final long f16780m;

    /* renamed from: n */
    public final long f16781n;

    /* renamed from: o */
    public final long f16782o;

    /* renamed from: p */
    public final long f16783p;

    /* renamed from: q */
    public final long f16784q;

    /* renamed from: r */
    public final long f16785r;

    /* renamed from: s */
    public final long f16786s;

    /* renamed from: t */
    public final long f16787t;

    /* renamed from: u */
    public final long f16788u;

    /* renamed from: v */
    public final long f16789v;

    /* renamed from: w */
    public final long f16790w;

    /* renamed from: x */
    public final long f16791x;

    /* renamed from: y */
    public final long f16792y;

    /* renamed from: z */
    public final long f16793z;

    public C4370i0(long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42, long j43) {
        this.f16768a = j8;
        this.f16769b = j9;
        this.f16770c = j10;
        this.f16771d = j11;
        this.f16772e = j12;
        this.f16773f = j13;
        this.f16774g = j14;
        this.f16775h = j15;
        this.f16776i = j16;
        this.f16777j = j17;
        this.f16778k = j18;
        this.f16779l = j19;
        this.f16780m = j20;
        this.f16781n = j21;
        this.f16782o = j22;
        this.f16783p = j23;
        this.f16784q = j24;
        this.f16785r = j25;
        this.f16786s = j26;
        this.f16787t = j27;
        this.f16788u = j28;
        this.f16789v = j29;
        this.f16790w = j30;
        this.f16791x = j31;
        this.f16792y = j32;
        this.f16793z = j33;
        this.f16745A = j34;
        this.f16746B = j35;
        this.f16747C = j36;
        this.f16748D = j37;
        this.f16749E = j38;
        this.f16750F = j39;
        this.f16751G = j40;
        this.f16752H = j41;
        this.f16753I = j42;
        this.f16754J = j43;
    }

    /* renamed from: a */
    public static C4370i0 m7486a(C4370i0 c4370i0, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, int i8) {
        long j23 = (i8 & 4) != 0 ? c4370i0.f16770c : j10;
        long j24 = (i8 & 8) != 0 ? c4370i0.f16771d : j11;
        long j25 = c4370i0.f16772e;
        long j26 = (i8 & 32) != 0 ? c4370i0.f16773f : j12;
        long j27 = (i8 & 64) != 0 ? c4370i0.f16774g : j13;
        long j28 = (i8 & 128) != 0 ? c4370i0.f16775h : j14;
        long j29 = (i8 & 256) != 0 ? c4370i0.f16776i : j15;
        long j30 = (i8 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) != 0 ? c4370i0.f16777j : j16;
        long j31 = c4370i0.f16778k;
        long j32 = c4370i0.f16779l;
        long j33 = c4370i0.f16780m;
        long j34 = c4370i0.f16781n;
        long j35 = c4370i0.f16782o;
        long j36 = (i8 & 32768) != 0 ? c4370i0.f16783p : j17;
        long j37 = (i8 & 65536) != 0 ? c4370i0.f16784q : j18;
        long j38 = (i8 & 131072) != 0 ? c4370i0.f16785r : j19;
        long j39 = (i8 & 262144) != 0 ? c4370i0.f16786s : j20;
        long j40 = c4370i0.f16787t;
        long j41 = c4370i0.f16788u;
        long j42 = c4370i0.f16789v;
        long j43 = c4370i0.f16790w;
        long j44 = c4370i0.f16791x;
        long j45 = c4370i0.f16792y;
        long j46 = c4370i0.f16793z;
        long j47 = (i8 & 67108864) != 0 ? c4370i0.f16745A : j21;
        long j48 = (i8 & 134217728) != 0 ? c4370i0.f16746B : j22;
        long j49 = c4370i0.f16747C;
        long j50 = c4370i0.f16748D;
        long j51 = c4370i0.f16749E;
        long j52 = c4370i0.f16750F;
        long j53 = c4370i0.f16751G;
        long j54 = c4370i0.f16752H;
        long j55 = c4370i0.f16753I;
        long j56 = c4370i0.f16754J;
        c4370i0.getClass();
        return new C4370i0(j8, j9, j23, j24, j25, j26, j27, j28, j29, j30, j31, j32, j33, j34, j35, j36, j37, j38, j39, j40, j41, j42, j43, j44, j45, j46, j47, j48, j49, j50, j51, j52, j53, j54, j55, j56);
    }

    /* renamed from: b */
    public final long m7487b() {
        return this.f16786s;
    }

    /* renamed from: c */
    public final long m7488c() {
        return this.f16768a;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ColorScheme(primary=");
        AbstractC10980c.m17934p(this.f16768a, "onPrimary=", sb);
        AbstractC10980c.m17934p(this.f16769b, "primaryContainer=", sb);
        AbstractC10980c.m17934p(this.f16770c, "onPrimaryContainer=", sb);
        AbstractC10980c.m17934p(this.f16771d, "inversePrimary=", sb);
        AbstractC10980c.m17934p(this.f16772e, "secondary=", sb);
        AbstractC10980c.m17934p(this.f16773f, "onSecondary=", sb);
        AbstractC10980c.m17934p(this.f16774g, "secondaryContainer=", sb);
        AbstractC10980c.m17934p(this.f16775h, "onSecondaryContainer=", sb);
        AbstractC10980c.m17934p(this.f16776i, "tertiary=", sb);
        AbstractC10980c.m17934p(this.f16777j, "onTertiary=", sb);
        AbstractC10980c.m17934p(this.f16778k, "tertiaryContainer=", sb);
        AbstractC10980c.m17934p(this.f16779l, "onTertiaryContainer=", sb);
        AbstractC10980c.m17934p(this.f16780m, "background=", sb);
        AbstractC10980c.m17934p(this.f16781n, "onBackground=", sb);
        AbstractC10980c.m17934p(this.f16782o, "surface=", sb);
        AbstractC10980c.m17934p(this.f16783p, "onSurface=", sb);
        AbstractC10980c.m17934p(this.f16784q, "surfaceVariant=", sb);
        AbstractC10980c.m17934p(this.f16785r, "onSurfaceVariant=", sb);
        AbstractC10980c.m17934p(this.f16786s, "surfaceTint=", sb);
        AbstractC10980c.m17934p(this.f16787t, "inverseSurface=", sb);
        AbstractC10980c.m17934p(this.f16788u, "inverseOnSurface=", sb);
        AbstractC10980c.m17934p(this.f16789v, "error=", sb);
        AbstractC10980c.m17934p(this.f16790w, "onError=", sb);
        AbstractC10980c.m17934p(this.f16791x, "errorContainer=", sb);
        AbstractC10980c.m17934p(this.f16792y, "onErrorContainer=", sb);
        AbstractC10980c.m17934p(this.f16793z, "outline=", sb);
        AbstractC10980c.m17934p(this.f16745A, "outlineVariant=", sb);
        AbstractC10980c.m17934p(this.f16746B, "scrim=", sb);
        AbstractC10980c.m17934p(this.f16747C, "surfaceBright=", sb);
        AbstractC10980c.m17934p(this.f16748D, "surfaceDim=", sb);
        AbstractC10980c.m17934p(this.f16749E, "surfaceContainer=", sb);
        AbstractC10980c.m17934p(this.f16750F, "surfaceContainerHigh=", sb);
        AbstractC10980c.m17934p(this.f16751G, "surfaceContainerHighest=", sb);
        AbstractC10980c.m17934p(this.f16752H, "surfaceContainerLow=", sb);
        AbstractC10980c.m17934p(this.f16753I, "surfaceContainerLowest=", sb);
        sb.append((Object) C10548x.m17068j(this.f16754J));
        sb.append(')');
        return sb.toString();
    }
}
