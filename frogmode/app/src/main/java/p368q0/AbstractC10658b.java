package p368q0;

/* renamed from: q0.b */
/* loaded from: classes.dex */
public abstract class AbstractC10658b {

    /* renamed from: a */
    public static final long f45409a;

    /* renamed from: b */
    public static final long f45410b;

    /* renamed from: c */
    public static final long f45411c;

    /* renamed from: d */
    public static final long f45412d;

    /* renamed from: e */
    public static final /* synthetic */ int f45413e = 0;

    static {
        long j8 = 3;
        long j9 = j8 << 32;
        f45409a = (0 & 4294967295L) | j9;
        f45410b = (1 & 4294967295L) | j9;
        f45411c = j9 | (2 & 4294967295L);
        f45412d = (j8 & 4294967295L) | (4 << 32);
    }

    /* renamed from: a */
    public static final boolean m17150a(long j8, long j9) {
        return j8 == j9;
    }

    /* renamed from: b */
    public static String m17151b(long j8) {
        return m17150a(j8, f45409a) ? "Rgb" : m17150a(j8, f45410b) ? "Xyz" : m17150a(j8, f45411c) ? "Lab" : m17150a(j8, f45412d) ? "Cmyk" : "Unknown";
    }
}
