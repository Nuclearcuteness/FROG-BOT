package p221Z6;

import p143Q6.AbstractC3704a;
import p153R7.AbstractC4002a;
import p230a7.C6027a;

/* renamed from: Z6.d */
/* loaded from: classes.dex */
public abstract class AbstractC5851d {

    /* renamed from: m */
    public static final C5850c f23061m = new C5850c();

    /* renamed from: n */
    public static final AbstractC5848a f23062n;

    static {
        Integer num = AbstractC3704a.f13430a;
        f23062n = (num == null || num.intValue() >= 34) ? new C6027a() : new C5849b();
    }

    /* renamed from: a */
    public abstract int mo9633a(int i8);

    /* renamed from: b */
    public abstract int mo9634b();

    /* renamed from: c */
    public abstract int mo9635c(int i8);

    /* renamed from: d */
    public int mo9637d(int i8, int i9) {
        int mo9634b;
        int i10;
        int i11;
        AbstractC4002a.m7165g(i8, i9);
        int i12 = i9 - i8;
        if (i12 > 0 || i12 == Integer.MIN_VALUE) {
            if (((-i12) & i12) == i12) {
                i11 = mo9633a(AbstractC4002a.m7170l(i12));
            } else {
                do {
                    mo9634b = mo9634b() >>> 1;
                    i10 = mo9634b % i12;
                } while ((i12 - 1) + (mo9634b - i10) < 0);
                i11 = i10;
            }
            return i8 + i11;
        }
        while (true) {
            int mo9634b2 = mo9634b();
            if (i8 <= mo9634b2 && mo9634b2 < i9) {
                return mo9634b2;
            }
        }
    }
}
