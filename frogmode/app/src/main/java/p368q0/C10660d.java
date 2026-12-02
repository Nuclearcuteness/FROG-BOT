package p368q0;

import p016B7.C0385a;

/* renamed from: q0.d */
/* loaded from: classes.dex */
public final class C10660d {

    /* renamed from: a */
    public static final float[] f45417a;

    /* renamed from: b */
    public static final float[] f45418b;

    /* renamed from: c */
    public static final C10673q f45419c;

    /* renamed from: d */
    public static final C10673q f45420d;

    /* renamed from: e */
    public static final C10673q f45421e;

    /* renamed from: f */
    public static final C10673q f45422f;

    /* renamed from: g */
    public static final C10673q f45423g;

    /* renamed from: h */
    public static final C10673q f45424h;

    /* renamed from: i */
    public static final C10673q f45425i;

    /* renamed from: j */
    public static final C10673q f45426j;

    /* renamed from: k */
    public static final C10673q f45427k;

    /* renamed from: l */
    public static final C10673q f45428l;

    /* renamed from: m */
    public static final C10673q f45429m;

    /* renamed from: n */
    public static final C10673q f45430n;

    /* renamed from: o */
    public static final C10673q f45431o;

    /* renamed from: p */
    public static final C10673q f45432p;

    /* renamed from: q */
    public static final C10667k f45433q;

    /* renamed from: r */
    public static final C10667k f45434r;

    /* renamed from: s */
    public static final C10673q f45435s;

    /* renamed from: t */
    public static final C10668l f45436t;

    /* renamed from: u */
    public static final AbstractC10659c[] f45437u;

    static {
        float[] fArr = {0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f};
        f45417a = fArr;
        float[] fArr2 = {0.67f, 0.33f, 0.21f, 0.71f, 0.14f, 0.08f};
        f45418b = fArr2;
        C10674r c10674r = new C10674r(2.4d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d);
        C10674r c10674r2 = new C10674r(2.2d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d);
        C10675s c10675s = AbstractC10666j.f45449d;
        C10673q c10673q = new C10673q("sRGB IEC61966-2.1", fArr, c10675s, c10674r, 0);
        f45419c = c10673q;
        C10673q c10673q2 = new C10673q("sRGB IEC61966-2.1 (Linear)", fArr, c10675s, 1.0d, 0.0f, 1.0f, 1);
        f45420d = c10673q2;
        C10673q c10673q3 = new C10673q("scRGB-nl IEC 61966-2-2:2003", fArr, c10675s, null, new C0385a(3), new C0385a(4), -0.799f, 2.399f, c10674r, 2);
        f45421e = c10673q3;
        C10673q c10673q4 = new C10673q("scRGB IEC 61966-2-2:2003", fArr, c10675s, 1.0d, -0.5f, 7.499f, 3);
        f45422f = c10673q4;
        C10673q c10673q5 = new C10673q("Rec. ITU-R BT.709-5", new float[]{0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f}, c10675s, new C10674r(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 4);
        f45423g = c10673q5;
        C10673q c10673q6 = new C10673q("Rec. ITU-R BT.2020-1", new float[]{0.708f, 0.292f, 0.17f, 0.797f, 0.131f, 0.046f}, c10675s, new C10674r(2.2222222222222223d, 0.9096697898662786d, 0.09033021013372146d, 0.2222222222222222d, 0.08145d), 5);
        f45424h = c10673q6;
        C10673q c10673q7 = new C10673q("SMPTE RP 431-2-2007 DCI (P3)", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, new C10675s(0.314f, 0.351f), 2.6d, 0.0f, 1.0f, 6);
        f45425i = c10673q7;
        C10673q c10673q8 = new C10673q("Display P3", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, c10675s, c10674r, 7);
        f45426j = c10673q8;
        double d8 = 0.2222222222222222d;
        double d9 = 0.081d;
        double d10 = 2.2222222222222223d;
        double d11 = 0.9099181073703367d;
        double d12 = 0.09008189262966333d;
        C10673q c10673q9 = new C10673q("NTSC (1953)", fArr2, AbstractC10666j.f45446a, new C10674r(d10, d11, d12, d8, d9), 8);
        f45427k = c10673q9;
        C10673q c10673q10 = new C10673q("SMPTE-C RGB", new float[]{0.63f, 0.34f, 0.31f, 0.595f, 0.155f, 0.07f}, c10675s, new C10674r(d10, d11, d12, d8, d9), 9);
        f45428l = c10673q10;
        C10673q c10673q11 = new C10673q("Adobe RGB (1998)", new float[]{0.64f, 0.33f, 0.21f, 0.71f, 0.15f, 0.06f}, c10675s, 2.2d, 0.0f, 1.0f, 10);
        f45429m = c10673q11;
        C10673q c10673q12 = new C10673q("ROMM RGB ISO 22028-2:2013", new float[]{0.7347f, 0.2653f, 0.1596f, 0.8404f, 0.0366f, 1.0E-4f}, AbstractC10666j.f45447b, new C10674r(1.8d, 1.0d, 0.0d, 0.0625d, 0.031248d), 11);
        f45430n = c10673q12;
        C10675s c10675s2 = AbstractC10666j.f45448c;
        C10673q c10673q13 = new C10673q("SMPTE ST 2065-1:2012 ACES", new float[]{0.7347f, 0.2653f, 0.0f, 1.0f, 1.0E-4f, -0.077f}, c10675s2, 1.0d, -65504.0f, 65504.0f, 12);
        f45431o = c10673q13;
        C10673q c10673q14 = new C10673q("Academy S-2014-004 ACEScg", new float[]{0.713f, 0.293f, 0.165f, 0.83f, 0.128f, 0.044f}, c10675s2, 1.0d, -65504.0f, 65504.0f, 13);
        f45432p = c10673q14;
        C10667k c10667k = new C10667k(14, 1, AbstractC10658b.f45410b, "Generic XYZ");
        f45433q = c10667k;
        long j8 = AbstractC10658b.f45411c;
        C10667k c10667k2 = new C10667k(15, 0, j8, "Generic L*a*b*");
        f45434r = c10667k2;
        C10673q c10673q15 = new C10673q("None", fArr, c10675s, c10674r2, 16);
        f45435s = c10673q15;
        C10668l c10668l = new C10668l("Oklab", j8, 17);
        f45436t = c10668l;
        f45437u = new AbstractC10659c[]{c10673q, c10673q2, c10673q3, c10673q4, c10673q5, c10673q6, c10673q7, c10673q8, c10673q9, c10673q10, c10673q11, c10673q12, c10673q13, c10673q14, c10667k, c10667k2, c10673q15, c10668l};
    }
}
