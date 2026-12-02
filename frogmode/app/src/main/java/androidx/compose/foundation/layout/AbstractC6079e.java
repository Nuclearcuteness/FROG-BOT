package androidx.compose.foundation.layout;

import p004A3.C0143q;
import p162T.AbstractC4274M0;
import p195W6.AbstractC5444k;
import p295i0.C7723b;
import p295i0.C7728g;
import p295i0.C7729h;
import p295i0.C7730i;
import p295i0.InterfaceC7724c;
import p295i0.InterfaceC7738q;

/* renamed from: androidx.compose.foundation.layout.e */
/* loaded from: classes.dex */
public abstract class AbstractC6079e {

    /* renamed from: a */
    public static final FillElement f24406a = new FillElement(2, 1.0f);

    /* renamed from: b */
    public static final FillElement f24407b = new FillElement(1, 1.0f);

    /* renamed from: c */
    public static final FillElement f24408c = new FillElement(3, 1.0f);

    /* renamed from: d */
    public static final WrapContentElement f24409d;

    /* renamed from: e */
    public static final WrapContentElement f24410e;

    /* renamed from: f */
    public static final WrapContentElement f24411f;

    /* renamed from: g */
    public static final WrapContentElement f24412g;

    /* renamed from: h */
    public static final WrapContentElement f24413h;

    /* renamed from: i */
    public static final WrapContentElement f24414i;

    static {
        C7728g c7728g = C7723b.f31612z;
        f24409d = new WrapContentElement(2, false, new C0143q(3, c7728g), c7728g);
        C7728g c7728g2 = C7723b.f31611y;
        f24410e = new WrapContentElement(2, false, new C0143q(3, c7728g2), c7728g2);
        C7729h c7729h = C7723b.f31609w;
        f24411f = new WrapContentElement(1, false, new C0143q(1, c7729h), c7729h);
        C7729h c7729h2 = C7723b.f31608v;
        f24412g = new WrapContentElement(1, false, new C0143q(1, c7729h2), c7729h2);
        C7730i c7730i = C7723b.f31603q;
        f24413h = new WrapContentElement(3, false, new C0143q(2, c7730i), c7730i);
        C7730i c7730i2 = C7723b.f31599m;
        f24414i = new WrapContentElement(3, false, new C0143q(2, c7730i2), c7730i2);
    }

    /* renamed from: a */
    public static final InterfaceC7738q m10210a(InterfaceC7738q interfaceC7738q, float f8, float f9) {
        return interfaceC7738q.mo483j(new UnspecifiedConstraintsElement(f8, f9));
    }

    /* renamed from: b */
    public static /* synthetic */ InterfaceC7738q m10211b(InterfaceC7738q interfaceC7738q, float f8, float f9, int i8) {
        if ((i8 & 1) != 0) {
            f8 = Float.NaN;
        }
        if ((i8 & 2) != 0) {
            f9 = Float.NaN;
        }
        return m10210a(interfaceC7738q, f8, f9);
    }

    /* renamed from: c */
    public static final InterfaceC7738q m10212c(InterfaceC7738q interfaceC7738q, float f8) {
        return interfaceC7738q.mo483j(f8 == 1.0f ? f24407b : new FillElement(1, f8));
    }

    /* renamed from: d */
    public static InterfaceC7738q m10213d(InterfaceC7738q interfaceC7738q) {
        return interfaceC7738q.mo483j(f24408c);
    }

    /* renamed from: e */
    public static final InterfaceC7738q m10214e(InterfaceC7738q interfaceC7738q, float f8) {
        return interfaceC7738q.mo483j(f8 == 1.0f ? f24406a : new FillElement(2, f8));
    }

    /* renamed from: f */
    public static /* synthetic */ InterfaceC7738q m10215f(InterfaceC7738q interfaceC7738q) {
        return m10214e(interfaceC7738q, 1.0f);
    }

    /* renamed from: g */
    public static final InterfaceC7738q m10216g(InterfaceC7738q interfaceC7738q, float f8) {
        return interfaceC7738q.mo483j(new SizeElement(0.0f, f8, 0.0f, f8, 5));
    }

    /* renamed from: h */
    public static final InterfaceC7738q m10217h(InterfaceC7738q interfaceC7738q, float f8, float f9) {
        return interfaceC7738q.mo483j(new SizeElement(0.0f, f8, 0.0f, f9, 5));
    }

    /* renamed from: i */
    public static /* synthetic */ InterfaceC7738q m10218i(InterfaceC7738q interfaceC7738q, float f8, float f9, int i8) {
        if ((i8 & 1) != 0) {
            f8 = Float.NaN;
        }
        if ((i8 & 2) != 0) {
            f9 = Float.NaN;
        }
        return m10217h(interfaceC7738q, f8, f9);
    }

    /* renamed from: j */
    public static final InterfaceC7738q m10219j(InterfaceC7738q interfaceC7738q, float f8, float f9) {
        return interfaceC7738q.mo483j(new SizeElement(f8, f9, f8, f9, false));
    }

    /* renamed from: k */
    public static InterfaceC7738q m10220k(InterfaceC7738q interfaceC7738q, float f8, float f9, float f10, float f11, int i8) {
        return interfaceC7738q.mo483j(new SizeElement(f8, (i8 & 2) != 0 ? Float.NaN : f9, (i8 & 4) != 0 ? Float.NaN : f10, (i8 & 8) != 0 ? Float.NaN : f11, false));
    }

    /* renamed from: l */
    public static final InterfaceC7738q m10221l(InterfaceC7738q interfaceC7738q, float f8) {
        return interfaceC7738q.mo483j(new SizeElement(f8, f8, f8, f8, true));
    }

    /* renamed from: m */
    public static final InterfaceC7738q m10222m(InterfaceC7738q interfaceC7738q, float f8, float f9) {
        return interfaceC7738q.mo483j(new SizeElement(f8, f9, f8, f9, true));
    }

    /* renamed from: n */
    public static final InterfaceC7738q m10223n(InterfaceC7738q interfaceC7738q, float f8, float f9, float f10, float f11) {
        return interfaceC7738q.mo483j(new SizeElement(f8, f9, f10, f11, true));
    }

    /* renamed from: o */
    public static /* synthetic */ InterfaceC7738q m10224o(InterfaceC7738q interfaceC7738q, float f8, float f9, int i8) {
        float f10 = AbstractC4274M0.f16165b;
        if ((i8 & 2) != 0) {
            f10 = Float.NaN;
        }
        return m10223n(interfaceC7738q, f8, f10, f9, Float.NaN);
    }

    /* renamed from: p */
    public static final InterfaceC7738q m10225p(InterfaceC7738q interfaceC7738q, float f8) {
        return interfaceC7738q.mo483j(new SizeElement(f8, 0.0f, f8, 0.0f, 10));
    }

    /* renamed from: q */
    public static final InterfaceC7738q m10226q(InterfaceC7738q interfaceC7738q, float f8, float f9) {
        return interfaceC7738q.mo483j(new SizeElement(f8, 0.0f, f9, 0.0f, 10));
    }

    /* renamed from: r */
    public static /* synthetic */ InterfaceC7738q m10227r(InterfaceC7738q interfaceC7738q, float f8, float f9, int i8) {
        if ((i8 & 1) != 0) {
            f8 = Float.NaN;
        }
        if ((i8 & 2) != 0) {
            f9 = Float.NaN;
        }
        return m10226q(interfaceC7738q, f8, f9);
    }

    /* renamed from: s */
    public static InterfaceC7738q m10228s(InterfaceC7738q interfaceC7738q) {
        C7729h c7729h = C7723b.f31609w;
        return interfaceC7738q.mo483j(AbstractC5444k.m9023c(c7729h, c7729h) ? f24411f : AbstractC5444k.m9023c(c7729h, C7723b.f31608v) ? f24412g : new WrapContentElement(1, false, new C0143q(1, c7729h), c7729h));
    }

    /* renamed from: t */
    public static InterfaceC7738q m10229t(InterfaceC7738q interfaceC7738q, C7730i c7730i) {
        return interfaceC7738q.mo483j(c7730i.equals(C7723b.f31603q) ? f24413h : c7730i.equals(C7723b.f31599m) ? f24414i : new WrapContentElement(3, false, new C0143q(2, c7730i), c7730i));
    }

    /* renamed from: u */
    public static final InterfaceC7738q m10230u(InterfaceC7738q interfaceC7738q, InterfaceC7724c interfaceC7724c, boolean z8) {
        return interfaceC7738q.mo483j((!AbstractC5444k.m9023c(interfaceC7724c, C7723b.f31612z) || z8) ? (!AbstractC5444k.m9023c(interfaceC7724c, C7723b.f31611y) || z8) ? new WrapContentElement(2, z8, new C0143q(3, interfaceC7724c), interfaceC7724c) : f24410e : f24409d);
    }
}
