package p329l5;

import com.google.android.gms.internal.cast.AbstractC6569A;
import java.util.ArrayList;
import java.util.List;
import p008B.AbstractC0240l;
import p008B.AbstractC0261v0;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p008B.C0222c;
import p008B.C0230g;
import p008B.C0265x0;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p159S4.C4066D1;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7729h;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p320k5.C9181U7;
import p320k5.C9402s0;
import p320k5.EnumC9062H4;
import p349o.AbstractC10303E;

/* renamed from: l5.b7 */
/* loaded from: classes3.dex */
public final class C9839b7 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ ArrayList f41854m;

    /* renamed from: n */
    public final /* synthetic */ int f41855n;

    /* renamed from: o */
    public final /* synthetic */ float f41856o;

    /* renamed from: p */
    public final /* synthetic */ float f41857p;

    /* renamed from: q */
    public final /* synthetic */ C9181U7 f41858q;

    /* renamed from: r */
    public final /* synthetic */ C9402s0 f41859r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f41860s;

    public C9839b7(ArrayList arrayList, int i8, float f8, float f9, C9181U7 c9181u7, C9402s0 c9402s0, InterfaceC5122Z interfaceC5122Z) {
        this.f41854m = arrayList;
        this.f41855n = i8;
        this.f41856o = f8;
        this.f41857p = f9;
        this.f41858q = c9181u7;
        this.f41859r = c9402s0;
        this.f41860s = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        EnumC9062H4 enumC9062H4;
        boolean z8 = true;
        C5155q c5155q = (C5155q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C0230g m577h = AbstractC0240l.m577h(4);
            C7735n c7735n = C7735n.f31624m;
            C0181A m591a = AbstractC0266y.m591a(m577h, C7723b.f31611y, c5155q, 6);
            int i8 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, c7735n);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m591a);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i8))) {
                AbstractC10303E.m16437A(i8, c5155q, i8, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
            c5155q.m8506Y(1408092668);
            ArrayList arrayList = this.f41854m;
            int i9 = this.f41855n;
            ArrayList m2293E0 = AbstractC1147p.m2293E0(arrayList, i9);
            int size = m2293E0.size();
            int i10 = 0;
            int i11 = 0;
            while (i10 < size) {
                Object obj3 = m2293E0.get(i10);
                int i12 = i10 + 1;
                int i13 = i11 + 1;
                if (i11 < 0) {
                    AbstractC1148q.m2353p0();
                    throw null;
                }
                List list = (List) obj3;
                C7729h c7729h = C7723b.f31609w;
                C0222c c0222c = AbstractC0240l.f806a;
                C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.m577h(this.f41856o), c7729h, c5155q, 54);
                int i14 = c5155q.f20740P;
                InterfaceC5142j0 m8533n2 = c5155q.m8533n();
                InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, c7735n);
                InterfaceC1392l.f4899d.getClass();
                C1388j c1388j2 = C1390k.f4891b;
                c5155q.m8513c0();
                if (c5155q.f20739O) {
                    c5155q.m8532m(c1388j2);
                } else {
                    c5155q.m8531l0();
                }
                AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m589b);
                AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n2);
                C1386i c1386i2 = C1390k.f4896g;
                if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i14))) {
                    AbstractC10303E.m16437A(i14, c5155q, i14, c1386i2);
                }
                AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c2);
                c5155q.m8506Y(-78581812);
                int i15 = 0;
                for (Object obj4 : list) {
                    int i16 = i15 + 1;
                    if (i15 < 0) {
                        AbstractC1148q.m2353p0();
                        throw null;
                    }
                    EnumC9062H4 enumC9062H42 = (EnumC9062H4) obj4;
                    int i17 = (i11 * i9) + i15;
                    C9181U7 c9181u7 = this.f41858q;
                    boolean z9 = enumC9062H42 == c9181u7.f38639a;
                    c5155q.m8506Y(-1224400529);
                    boolean m8516e = c5155q.m8516e(enumC9062H42.ordinal()) | c5155q.m8520g(c9181u7);
                    C9402s0 c9402s0 = this.f41859r;
                    boolean m8520g = m8516e | c5155q.m8520g(c9402s0);
                    Object m8497O = c5155q.m8497O();
                    if (m8520g || m8497O == C5145l.f20694a) {
                        m8497O = new C4066D1(enumC9062H42, c9181u7, c9402s0, this.f41860s, 28);
                        enumC9062H4 = enumC9062H42;
                        c5155q.m8525i0(m8497O);
                    } else {
                        enumC9062H4 = enumC9062H42;
                    }
                    c5155q.m8536q(false);
                    AbstractC6569A.m11657h(enumC9062H4, i17, this.f41857p, z9, (InterfaceC5040a) m8497O, c5155q, 0);
                    i15 = i16;
                }
                c5155q.m8536q(false);
                z8 = true;
                c5155q.m8536q(true);
                i10 = i12;
                i11 = i13;
            }
            c5155q.m8536q(false);
            c5155q.m8536q(z8);
        }
        return C0900B.f3255a;
    }
}
