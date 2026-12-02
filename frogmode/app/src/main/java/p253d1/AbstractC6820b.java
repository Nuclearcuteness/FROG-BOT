package p253d1;

import com.google.android.gms.internal.cast.AbstractC6581D;
import p244c1.AbstractC6453h;
import p384s.AbstractC10819J;
import p384s.C10818I;
import p392t.AbstractC10901a;

/* renamed from: d1.b */
/* loaded from: classes.dex */
public abstract class AbstractC6820b {

    /* renamed from: a */
    public static final float[] f27296a = {8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f};

    /* renamed from: b */
    public static volatile C10818I f27297b = new C10818I(0);

    /* renamed from: c */
    public static final Object[] f27298c;

    static {
        Object[] objArr = new Object[0];
        f27298c = objArr;
        synchronized (objArr) {
            f27297b.m17380e((int) 115.0f, new C6821c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{9.2f, 11.5f, 13.8f, 16.4f, 19.8f, 21.8f, 25.2f, 30.0f, 100.0f}));
            f27297b.m17380e((int) 130.0f, new C6821c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{10.4f, 13.0f, 15.6f, 18.8f, 21.6f, 23.6f, 26.4f, 30.0f, 100.0f}));
            f27297b.m17380e((int) 150.0f, new C6821c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{12.0f, 15.0f, 18.0f, 22.0f, 24.0f, 26.0f, 28.0f, 30.0f, 100.0f}));
            f27297b.m17380e((int) 180.0f, new C6821c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{14.4f, 18.0f, 21.6f, 24.4f, 27.6f, 30.8f, 32.8f, 34.8f, 100.0f}));
            f27297b.m17380e((int) 200.0f, new C6821c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{16.0f, 20.0f, 24.0f, 26.0f, 30.0f, 34.0f, 36.0f, 38.0f, 100.0f}));
        }
        if ((f27297b.m17379d(0) / 100.0f) - 0.01f > 1.03f) {
            return;
        }
        AbstractC6453h.m11078G("You should only apply non-linear scaling to font scales > 1");
        throw null;
    }

    /* renamed from: a */
    public static InterfaceC6819a m12140a(float f8) {
        float m17379d;
        InterfaceC6819a interfaceC6819a;
        if (f8 < 1.03f) {
            return null;
        }
        int i8 = (int) (f8 * 100.0f);
        InterfaceC6819a interfaceC6819a2 = (InterfaceC6819a) f27297b.m17378c(i8);
        if (interfaceC6819a2 != null) {
            return interfaceC6819a2;
        }
        C10818I c10818i = f27297b;
        if (c10818i.f46026m) {
            AbstractC10819J.m17383a(c10818i);
        }
        int m17734a = AbstractC10901a.m17734a(c10818i.f46029p, i8, c10818i.f46027n);
        if (m17734a >= 0) {
            return (InterfaceC6819a) f27297b.m17382g(m17734a);
        }
        int i9 = -(m17734a + 1);
        int i10 = i9 - 1;
        if (i9 >= f27297b.m17381f()) {
            C6821c c6821c = new C6821c(new float[]{1.0f}, new float[]{f8});
            m12141b(f8, c6821c);
            return c6821c;
        }
        float[] fArr = f27296a;
        if (i10 < 0) {
            interfaceC6819a = new C6821c(fArr, fArr);
            m17379d = 1.0f;
        } else {
            m17379d = f27297b.m17379d(i10) / 100.0f;
            interfaceC6819a = (InterfaceC6819a) f27297b.m17382g(i10);
        }
        float m11790o = AbstractC6581D.m11790o(0.0f, 1.0f, m17379d, f27297b.m17379d(i9) / 100.0f, f8);
        InterfaceC6819a interfaceC6819a3 = (InterfaceC6819a) f27297b.m17382g(i9);
        float[] fArr2 = new float[9];
        for (int i11 = 0; i11 < 9; i11++) {
            float f9 = fArr[i11];
            fArr2[i11] = AbstractC6581D.m11795t(interfaceC6819a.mo11150b(f9), interfaceC6819a3.mo11150b(f9), m11790o);
        }
        C6821c c6821c2 = new C6821c(fArr, fArr2);
        m12141b(f8, c6821c2);
        return c6821c2;
    }

    /* renamed from: b */
    public static void m12141b(float f8, C6821c c6821c) {
        synchronized (f27298c) {
            C10818I clone = f27297b.clone();
            clone.m17380e((int) (f8 * 100.0f), c6821c);
            f27297b = clone;
        }
    }
}
