package androidx.compose.foundation.layout;

import p008B.C0253r0;
import p008B.InterfaceC0251q0;
import p244c1.EnumC6458m;
import p295i0.InterfaceC7738q;

/* renamed from: androidx.compose.foundation.layout.a */
/* loaded from: classes.dex */
public abstract class AbstractC6075a {
    /* renamed from: a */
    public static C0253r0 m10190a(int i8, float f8) {
        if ((i8 & 1) != 0) {
            f8 = 0;
        }
        float f9 = 0;
        return new C0253r0(f8, f9, f8, f9);
    }

    /* renamed from: b */
    public static final C0253r0 m10191b(float f8, float f9, float f10, float f11) {
        return new C0253r0(f8, f9, f10, f11);
    }

    /* renamed from: c */
    public static C0253r0 m10192c(float f8, float f9, float f10, float f11, int i8) {
        if ((i8 & 1) != 0) {
            f8 = 0;
        }
        if ((i8 & 2) != 0) {
            f9 = 0;
        }
        if ((i8 & 4) != 0) {
            f10 = 0;
        }
        return new C0253r0(f8, f9, f10, f11);
    }

    /* renamed from: d */
    public static InterfaceC7738q m10193d(InterfaceC7738q interfaceC7738q, float f8) {
        return interfaceC7738q.mo483j(new AspectRatioElement(f8));
    }

    /* renamed from: e */
    public static final float m10194e(InterfaceC0251q0 interfaceC0251q0, EnumC6458m enumC6458m) {
        return enumC6458m == EnumC6458m.f25999m ? interfaceC0251q0.mo565b(enumC6458m) : interfaceC0251q0.mo567d(enumC6458m);
    }

    /* renamed from: f */
    public static final float m10195f(InterfaceC0251q0 interfaceC0251q0, EnumC6458m enumC6458m) {
        return enumC6458m == EnumC6458m.f25999m ? interfaceC0251q0.mo567d(enumC6458m) : interfaceC0251q0.mo565b(enumC6458m);
    }

    /* renamed from: g */
    public static final InterfaceC7738q m10196g(InterfaceC7738q interfaceC7738q, InterfaceC0251q0 interfaceC0251q0) {
        return interfaceC7738q.mo483j(new PaddingValuesElement(interfaceC0251q0));
    }

    /* renamed from: h */
    public static final InterfaceC7738q m10197h(InterfaceC7738q interfaceC7738q, float f8) {
        return interfaceC7738q.mo483j(new PaddingElement(f8, f8, f8, f8));
    }

    /* renamed from: i */
    public static final InterfaceC7738q m10198i(InterfaceC7738q interfaceC7738q, float f8, float f9) {
        return interfaceC7738q.mo483j(new PaddingElement(f8, f9, f8, f9));
    }

    /* renamed from: j */
    public static InterfaceC7738q m10199j(InterfaceC7738q interfaceC7738q, float f8, float f9, int i8) {
        if ((i8 & 1) != 0) {
            f8 = 0;
        }
        if ((i8 & 2) != 0) {
            f9 = 0;
        }
        return m10198i(interfaceC7738q, f8, f9);
    }

    /* renamed from: k */
    public static final InterfaceC7738q m10200k(InterfaceC7738q interfaceC7738q, float f8, float f9, float f10, float f11) {
        return interfaceC7738q.mo483j(new PaddingElement(f8, f9, f10, f11));
    }

    /* renamed from: l */
    public static InterfaceC7738q m10201l(InterfaceC7738q interfaceC7738q, float f8, float f9, float f10, float f11, int i8) {
        if ((i8 & 1) != 0) {
            f8 = 0;
        }
        if ((i8 & 2) != 0) {
            f9 = 0;
        }
        if ((i8 & 4) != 0) {
            f10 = 0;
        }
        if ((i8 & 8) != 0) {
            f11 = 0;
        }
        return m10200k(interfaceC7738q, f8, f9, f10, f11);
    }
}
