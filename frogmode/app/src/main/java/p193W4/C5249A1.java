package p193W4;

import android.content.Context;
import androidx.compose.foundation.layout.AbstractC6079e;
import java.util.List;
import p008B.AbstractC0240l;
import p008B.AbstractC0254s;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p017C.C0404d;
import p041E6.C0900B;
import p044F0.C1001N;
import p044F0.C1029i;
import p044F0.InterfaceC0997J;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p159S4.C4155i0;
import p162T.AbstractC4237E3;
import p162T.AbstractC4362g2;
import p184V4.C4997m1;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5046g;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5130d0;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p290h4.AbstractC7585p;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p349o.AbstractC10303E;
import p359p0.C10548x;
import p380r4.C10781h;

/* renamed from: W4.A1 */
/* loaded from: classes3.dex */
public final class C5249A1 extends AbstractC5445l implements InterfaceC5046g {

    /* renamed from: n */
    public final /* synthetic */ List f21146n;

    /* renamed from: o */
    public final /* synthetic */ boolean f21147o;

    /* renamed from: p */
    public final /* synthetic */ int f21148p;

    /* renamed from: q */
    public final /* synthetic */ Context f21149q;

    /* renamed from: r */
    public final /* synthetic */ boolean f21150r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5249A1(List list, boolean z8, int i8, Context context, boolean z9) {
        super(4);
        this.f21146n = list;
        this.f21147o = z8;
        this.f21148p = i8;
        this.f21149q = context;
        this.f21150r = z9;
    }

    @Override // p186V6.InterfaceC5046g
    /* renamed from: l */
    public final Object mo358l(Object obj, Object obj2, Object obj3, Object obj4) {
        int i8;
        boolean z8;
        boolean z9;
        C0404d c0404d = (C0404d) obj;
        int intValue = ((Number) obj2).intValue();
        C5155q c5155q = (C5155q) obj3;
        int intValue2 = ((Number) obj4).intValue();
        if ((intValue2 & 6) == 0) {
            i8 = (c5155q.m8520g(c0404d) ? 4 : 2) | intValue2;
        } else {
            i8 = intValue2;
        }
        if ((intValue2 & 48) == 0) {
            i8 |= c5155q.m8516e(intValue) ? 32 : 16;
        }
        if ((i8 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            String str = (String) this.f21146n.get(intValue);
            c5155q.m8506Y(755353143);
            c5155q.m8506Y(5004770);
            boolean m8520g = c5155q.m8520g(str);
            Object m8497O = c5155q.m8497O();
            Object obj5 = C5145l.f20694a;
            if (m8520g || m8497O == obj5) {
                m8497O = AbstractC5157r.m8562Q(0);
                c5155q.m8525i0(m8497O);
            }
            C5130d0 c5130d0 = (C5130d0) m8497O;
            c5155q.m8536q(false);
            c5155q.m8506Y(5004770);
            boolean m8520g2 = c5155q.m8520g(str);
            Object m8497O2 = c5155q.m8497O();
            if (m8520g2 || m8497O2 == obj5) {
                m8497O2 = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                c5155q.m8525i0(m8497O2);
            }
            InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O2;
            c5155q.m8536q(false);
            C7735n c7735n = C7735n.f31624m;
            InterfaceC7738q m10214e = AbstractC6079e.m10214e(c7735n, 1.0f);
            boolean z10 = this.f21147o;
            InterfaceC7738q m10218i = AbstractC6079e.m10218i(m10214e, z10 ? 620 : 430, 0.0f, 2);
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31603q, false);
            int i9 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10218i);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            C1386i c1386i = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i, c5155q, m587e);
            C1386i c1386i2 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n);
            C1386i c1386i3 = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i9))) {
                AbstractC10303E.m16437A(i9, c5155q, i9, c1386i3);
            }
            C1386i c1386i4 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c);
            int m8389f = c5130d0.m8389f();
            c5155q.m8506Y(-1746271574);
            boolean m8520g3 = c5155q.m8520g(str);
            int i10 = this.f21148p;
            boolean m8516e = c5155q.m8516e(m8389f) | m8520g3 | c5155q.m8516e(i10);
            Object m8497O3 = c5155q.m8497O();
            if (m8516e || m8497O3 == obj5) {
                m8497O3 = AbstractC5343e2.m8826k(this.f21149q, i10, this.f21150r, str, c5130d0.m8389f());
                c5155q.m8525i0(m8497O3);
            }
            C10781h c10781h = (C10781h) m8497O3;
            c5155q.m8536q(false);
            InterfaceC7738q m10218i2 = AbstractC6079e.m10218i(AbstractC6079e.m10214e(c7735n, z10 ? 0.48f : 1.0f), z10 ? 620 : 430, 0.0f, 2);
            C1001N c1001n = C1029i.f3682d;
            c5155q.m8506Y(5004770);
            boolean m8520g4 = c5155q.m8520g(interfaceC5122Z);
            Object m8497O4 = c5155q.m8497O();
            if (m8520g4 || m8497O4 == obj5) {
                m8497O4 = new C4997m1(1, interfaceC5122Z);
                c5155q.m8525i0(m8497O4);
            }
            InterfaceC5042c interfaceC5042c = (InterfaceC5042c) m8497O4;
            boolean m16445I = AbstractC10303E.m16445I(c5155q, false, 5004770, interfaceC5122Z);
            Object m8497O5 = c5155q.m8497O();
            if (m16445I || m8497O5 == obj5) {
                m8497O5 = new C4997m1(2, interfaceC5122Z);
                c5155q.m8525i0(m8497O5);
            }
            c5155q.m8536q(false);
            AbstractC7585p.m13183b(c10781h, "Manga page", m10218i2, null, null, null, null, interfaceC5042c, (InterfaceC5042c) m8497O5, null, c1001n, c5155q, 48, 6, 64120);
            c5155q.m8506Y(-1605000377);
            if (((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
                C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31612z, c5155q, 48);
                int i11 = c5155q.f20740P;
                InterfaceC5142j0 m8533n2 = c5155q.m8533n();
                InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, c7735n);
                c5155q.m8513c0();
                if (c5155q.f20739O) {
                    c5155q.m8532m(c1388j);
                } else {
                    c5155q.m8531l0();
                }
                AbstractC5157r.m8579d0(c1386i, c5155q, m591a);
                AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n2);
                if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i11))) {
                    AbstractC10303E.m16437A(i11, c5155q, i11, c1386i3);
                }
                AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c2);
                z8 = true;
                AbstractC4237E3.m7395b("Page could not load", null, C10548x.f44716d, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q, 390, 0, 131066);
                c5155q = c5155q;
                c5155q.m8506Y(-1633490746);
                boolean m8520g5 = c5155q.m8520g(interfaceC5122Z) | c5155q.m8520g(c5130d0);
                Object m8497O6 = c5155q.m8497O();
                if (m8520g5 || m8497O6 == obj5) {
                    m8497O6 = new C4155i0(interfaceC5122Z, 5, c5130d0);
                    c5155q.m8525i0(m8497O6);
                }
                z9 = false;
                c5155q.m8536q(false);
                AbstractC4362g2.m7470e((InterfaceC5040a) m8497O6, null, false, null, null, null, AbstractC5396s.f21946h, c5155q, 805306368, 510);
                c5155q.m8536q(true);
            } else {
                z8 = true;
                z9 = false;
            }
            AbstractC5147m.m8422A(c5155q, z9, z8, z9);
        }
        return C0900B.f3255a;
    }
}
