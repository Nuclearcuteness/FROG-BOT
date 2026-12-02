package p150R4;

import android.os.Build;
import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.BorderModifierNodeElement;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.C6077c;
import dev.chrisbanes.haze.AbstractC6912a;
import java.util.List;
import p008B.AbstractC0240l;
import p008B.AbstractC0261v0;
import p008B.C0265x0;
import p013B4.C0340b;
import p015B6.C0377o;
import p015B6.C0378p;
import p015B6.C0380r;
import p041E6.C0900B;
import p041E6.C0911j;
import p061H.C1341a;
import p062H0.C1386i;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p069I.C1519c;
import p076I6.AbstractC1790a;
import p100L4.C2792A;
import p121O0.AbstractC3225m;
import p141Q4.C3684h;
import p162T.C4370i0;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5148m0;
import p188W.AbstractC5157r;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p244c1.C6450e;
import p282g5.AbstractC7504j;
import p282g5.AbstractC7506l;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p316k1.AbstractC8970b;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;
import p359p0.AbstractC10543s;
import p359p0.C10548x;

/* renamed from: R4.N1 */
/* loaded from: classes.dex */
public final class C3808N1 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ C0377o f13799m;

    /* renamed from: n */
    public final /* synthetic */ List f13800n;

    /* renamed from: o */
    public final /* synthetic */ String f13801o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5042c f13802p;

    public C3808N1(C0377o c0377o, List list, String str, InterfaceC5042c interfaceC5042c) {
        this.f13799m = c0377o;
        this.f13800n = list;
        this.f13801o = str;
        this.f13802p = interfaceC5042c;
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x0175, code lost:
    
        if (r8 == r3) goto L45;
     */
    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        InterfaceC7738q interfaceC7738q;
        float f8;
        Object obj4;
        InterfaceC7738q interfaceC7738q2;
        List<C3784H1> list;
        float f9;
        boolean z8;
        C6077c c6077c = (C6077c) obj;
        C5155q c5155q = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        AbstractC5444k.m9028h(c6077c, "$this$BoxWithConstraints");
        if ((intValue & 6) == 0) {
            intValue |= c5155q.m8520g(c6077c) ? 4 : 2;
        }
        if ((intValue & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C0377o c0377o = this.f13799m;
            boolean z9 = c0377o != null && Build.VERSION.SDK_INT >= 31;
            float m10204c = c6077c.m10204c();
            float f10 = AbstractC3812O1.f13819e;
            float f11 = m10204c - (2 * f10);
            List list2 = this.f13800n;
            float f12 = list2.isEmpty() ? AbstractC3812O1.f13817c : ((C6450e) AbstractC1790a.m3865S(new C6450e(AbstractC3812O1.f13817c), new C6450e(f11 / (list2.size() + 1)))).f25985m;
            int size = list2.size() - 1;
            if (size < 0) {
                size = 0;
            }
            float f13 = f11 - (size * f12);
            C7735n c7735n = C7735n.f31624m;
            C1519c c1519c = AbstractC3812O1.f13820f;
            InterfaceC7738q m16047N = AbstractC10102f.m16047N(AbstractC8970b.m15013Q(AbstractC6079e.m10216g(AbstractC6079e.m10214e(c7735n, 1.0f), AbstractC3812O1.f13815a), 6, c1519c), c1519c);
            Object obj5 = C5145l.f20694a;
            if (z9) {
                c5155q.m8506Y(18793975);
                AbstractC5444k.m9025e(c0377o);
                c5155q.m8506Y(1486120379);
                C4370i0 c4370i0 = AbstractC7504j.m13023a(c5155q).f30948a;
                interfaceC7738q = m16047N;
                long m13026d = AbstractC7504j.m13026d(c5155q);
                c5155q.m8506Y(-1633490746);
                f8 = f13;
                long j8 = c4370i0.f16781n;
                boolean m8518f = c5155q.m8518f(j8) | c5155q.m8518f(m13026d);
                Object m8497O = c5155q.m8497O();
                if (m8518f || m8497O == obj5) {
                    m8497O = new C0378p(j8, new C0380r(C10548x.m17061c(0.62f, m13026d)), 22, 0.04f);
                    c5155q.m8525i0(m8497O);
                }
                C0378p c0378p = (C0378p) m8497O;
                c5155q.m8536q(false);
                c5155q.m8536q(false);
                c5155q.m8506Y(1849434622);
                Object m8497O2 = c5155q.m8497O();
                if (m8497O2 == obj5) {
                    m8497O2 = new C0340b(19);
                    c5155q.m8525i0(m8497O2);
                }
                c5155q.m8536q(false);
                interfaceC7738q2 = AbstractC6912a.m12214a(c7735n, c0377o, c0378p, (InterfaceC5042c) m8497O2);
                c5155q.m8536q(false);
                obj4 = obj5;
            } else {
                interfaceC7738q = m16047N;
                f8 = f13;
                c5155q.m8506Y(19190620);
                c5155q.m8506Y(-488233987);
                long j9 = AbstractC7504j.m13023a(c5155q).f30951d;
                long m13026d2 = AbstractC7504j.m13026d(c5155q);
                C4370i0 c4370i02 = AbstractC7504j.m13023a(c5155q).f30948a;
                c5155q.m8506Y(-1746271574);
                boolean m8518f2 = c5155q.m8518f(j9) | c5155q.m8518f(m13026d2);
                long j10 = c4370i02.f16754J;
                boolean m8518f3 = c5155q.m8518f(j10) | m8518f2;
                Object m8497O3 = c5155q.m8497O();
                if (m8518f3) {
                    obj4 = obj5;
                } else {
                    obj4 = obj5;
                }
                m8497O3 = C2792A.m5119z(new C0911j[]{new C0911j(Float.valueOf(0.0f), new C10548x(C10548x.m17061c(0.88f, j9))), new C0911j(Float.valueOf(0.4f), new C10548x(C10548x.m17061c(0.96f, m13026d2))), new C0911j(Float.valueOf(1.0f), new C10548x(C10548x.m17061c(0.98f, j10)))}, 0.0f, 0.0f, 14);
                c5155q.m8525i0(m8497O3);
                c5155q.m8536q(false);
                c5155q.m8536q(false);
                InterfaceC7738q m10175a = AbstractC6065a.m10175a(c7735n, (AbstractC10543s) m8497O3);
                c5155q.m8536q(false);
                interfaceC7738q2 = m10175a;
            }
            InterfaceC7738q mo483j = interfaceC7738q.mo483j(interfaceC7738q2);
            float f14 = 1;
            c5155q.m8506Y(-381757085);
            AbstractC5148m0 abstractC5148m0 = AbstractC7506l.f30966a;
            long j11 = ((C10548x) c5155q.m8530l(abstractC5148m0)).f44723a;
            long m7101e = AbstractC3918m0.m7101e(j11);
            c5155q.m8506Y(5004770);
            boolean m8518f4 = c5155q.m8518f(j11);
            Object m8497O4 = c5155q.m8497O();
            if (m8518f4 || m8497O4 == obj4) {
                list = list2;
                f9 = f12;
                z8 = false;
                m8497O4 = C2792A.m5119z(new C0911j[]{new C0911j(Float.valueOf(0.0f), new C10548x(C10548x.m17061c(0.9f, j11))), new C0911j(Float.valueOf(0.5f), new C10548x(C10548x.m17061c(0.62f, m7101e))), new C0911j(Float.valueOf(1.0f), new C10548x(C10548x.m17061c(0.82f, j11)))}, 0.0f, 0.0f, 14);
                c5155q.m8525i0(m8497O4);
            } else {
                list = list2;
                f9 = f12;
                z8 = false;
            }
            c5155q.m8536q(z8);
            c5155q.m8536q(z8);
            InterfaceC7738q m5612a = AbstractC3225m.m5612a(AbstractC6075a.m10199j(AbstractC3918m0.m7098b(mo483j.mo483j(new BorderModifierNodeElement(f14, (AbstractC10543s) m8497O4, c1519c)), ((C10548x) c5155q.m8530l(abstractC5148m0)).f44723a), f10, 0.0f, 2), false, C1341a.f4625n);
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f812g, C7723b.f31609w, c5155q, 54);
            int i8 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m5612a);
            InterfaceC1392l.f4899d.getClass();
            InterfaceC5040a interfaceC5040a = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(interfaceC5040a);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m589b);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i8))) {
                AbstractC10303E.m16437A(i8, c5155q, i8, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
            c5155q.m8506Y(-1257559895);
            for (C3784H1 c3784h1 : list) {
                boolean equals = c3784h1.f13693a.equals(this.f13801o);
                c5155q.m8506Y(-1633490746);
                Object obj6 = this.f13802p;
                boolean m8520g = c5155q.m8520g(obj6) | c5155q.m8520g(c3784h1);
                Object m8497O5 = c5155q.m8497O();
                if (m8520g || m8497O5 == obj4) {
                    m8497O5 = new C3684h(obj6, 1, c3784h1);
                    c5155q.m8525i0(m8497O5);
                }
                c5155q.m8536q(false);
                float f15 = f8;
                AbstractC3812O1.m7048a(c3784h1, equals, f9, f15, (InterfaceC5040a) m8497O5, c5155q, 0);
                f8 = f15;
            }
            c5155q.m8536q(false);
            c5155q.m8536q(true);
        }
        return C0900B.f3255a;
    }
}
