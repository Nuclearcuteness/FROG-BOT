package p069I;

/* renamed from: I.g */
/* loaded from: classes.dex */
public abstract class AbstractC1523g {

    /* renamed from: a */
    public static final C1522f f5359a = m3265a();

    /* renamed from: a */
    public static final C1522f m3265a() {
        C1521e c1521e = new C1521e(50);
        return new C1522f(c1521e, c1521e, c1521e, c1521e);
    }

    /* renamed from: b */
    public static final C1522f m3266b(float f8) {
        C1520d c1520d = new C1520d(f8);
        return new C1522f(c1520d, c1520d, c1520d, c1520d);
    }

    /* renamed from: c */
    public static C1522f m3267c(float f8, float f9, float f10, int i8) {
        if ((i8 & 2) != 0) {
            f9 = 0;
        }
        float f11 = 0;
        if ((i8 & 8) != 0) {
            f10 = 0;
        }
        return new C1522f(new C1520d(f8), new C1520d(f9), new C1520d(f11), new C1520d(f10));
    }

    /* renamed from: d */
    public static final C1522f m3268d() {
        return f5359a;
    }
}
