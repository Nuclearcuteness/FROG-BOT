package p329l5;

import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.LayoutWeightElement;
import com.google.android.gms.internal.cast.AbstractC6569A;
import java.util.Arrays;
import java.util.List;
import p005A4.AbstractC0165m;
import p008B.AbstractC0240l;
import p008B.AbstractC0261v0;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p008B.C0265x0;
import p017C.C0404d;
import p041E6.C0900B;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p121O0.C3220h;
import p162T.AbstractC4237E3;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5046g;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p266e7.AbstractC7049p;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p320k5.C9132P2;
import p320k5.C9180U6;
import p320k5.C9181U7;
import p320k5.EnumC9062H4;
import p349o.AbstractC10303E;

/* renamed from: l5.l6 */
/* loaded from: classes3.dex */
public final class C9931l6 extends AbstractC5445l implements InterfaceC5046g {

    /* renamed from: n */
    public final /* synthetic */ List f42431n;

    /* renamed from: o */
    public final /* synthetic */ C9181U7 f42432o;

    /* renamed from: p */
    public final /* synthetic */ boolean f42433p;

    /* renamed from: q */
    public final /* synthetic */ C9180U6 f42434q;

    /* renamed from: r */
    public final /* synthetic */ C9132P2 f42435r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9931l6(List list, C9181U7 c9181u7, boolean z8, C9180U6 c9180u6, C9132P2 c9132p2) {
        super(4);
        this.f42431n = list;
        this.f42432o = c9181u7;
        this.f42433p = z8;
        this.f42434q = c9180u6;
        this.f42435r = c9132p2;
    }

    @Override // p186V6.InterfaceC5046g
    /* renamed from: l */
    public final Object mo358l(Object obj, Object obj2, Object obj3, Object obj4) {
        int i8;
        C9180U6 c9180u6;
        C1386i c1386i;
        C1386i c1386i2;
        C1386i c1386i3;
        C1388j c1388j;
        C1386i c1386i4;
        float f8;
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
            C9132P2 c9132p2 = (C9132P2) this.f42431n.get(intValue);
            c5155q.m8506Y(-1202916595);
            C7735n c7735n = C7735n.f31624m;
            float f9 = 6;
            InterfaceC7738q m15938B = AbstractC9778V1.m15938B(f9, 2, c5155q, AbstractC6079e.m10214e(c7735n, 1.0f));
            C3220h m412x = AbstractC0165m.m412x(0, -1633490746, c5155q);
            C9181U7 c9181u7 = this.f42432o;
            boolean m8520g = c5155q.m8520g(c9181u7) | c5155q.m8520g(c9132p2);
            Object m8497O = c5155q.m8497O();
            if (m8520g || m8497O == C5145l.f20694a) {
                m8497O = new C9714O(c9132p2, c9181u7, 7);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            InterfaceC7738q m10198i = AbstractC6075a.m10198i(AbstractC6065a.m10179e(m15938B, false, null, m412x, (InterfaceC5040a) m8497O, 3), 18, f9);
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.m577h(12), C7723b.f31609w, c5155q, 54);
            int i9 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10198i);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j2 = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j2);
            } else {
                c5155q.m8531l0();
            }
            C1386i c1386i5 = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i5, c5155q, m589b);
            C1386i c1386i6 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i6, c5155q, m8533n);
            C1386i c1386i7 = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i9))) {
                AbstractC10303E.m16437A(i9, c5155q, i9, c1386i7);
            }
            C1386i c1386i8 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i8, c5155q, m13360c);
            boolean z8 = this.f42433p;
            C9180U6 c9180u62 = this.f42434q;
            if (z8) {
                c5155q.m8506Y(-673278716);
                c9180u6 = c9180u62;
                c1386i = c1386i7;
                c1386i2 = c1386i5;
                AbstractC6569A.m11648a(c9132p2.f38361l, EnumC9062H4.f37943x, AbstractC6079e.m10221l(c7735n, 44), null, c5155q, 432, 8);
                c5155q.m8536q(false);
                c1386i3 = c1386i6;
                c1386i4 = c1386i8;
                c1388j = c1388j2;
                f8 = 1.0f;
            } else {
                c9180u6 = c9180u62;
                c1386i = c1386i7;
                c1386i2 = c1386i5;
                c5155q.m8506Y(603283799);
                c1386i3 = c1386i6;
                c1388j = c1388j2;
                c1386i4 = c1386i8;
                f8 = 1.0f;
                AbstractC4237E3.m7395b(String.valueOf(intValue + 1), null, c9180u6.f38620a, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41710i, c5155q, 0, 1572864, 65530);
                c5155q = c5155q;
                c5155q.m8536q(false);
            }
            if (f8 <= 0.0d) {
                throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", f8, "; must be greater than zero").toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(f8 <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true);
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q, 0);
            int i10 = c5155q.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, layoutWeightElement);
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i2, c5155q, m591a);
            AbstractC5157r.m8579d0(c1386i3, c5155q, m8533n2);
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i10))) {
                AbstractC10303E.m16437A(i10, c5155q, i10, c1386i);
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c2);
            C5155q c5155q2 = c5155q;
            AbstractC4237E3.m7395b(c9132p2.f38352c, null, c9180u6.f38630k, 0L, null, null, 0L, null, 0L, 2, false, 2, 0, null, AbstractC9820Z7.f41707f, c5155q2, 0, 1575984, 55290);
            C5155q c5155q3 = c5155q2;
            c5155q3.m8506Y(562764598);
            String str = c9132p2.f38367r;
            if (!AbstractC7049p.m12354c1(str)) {
                C9132P2 c9132p22 = this.f42435r;
                if (!str.equals(c9132p22.f38367r) && !str.equals(c9132p22.f38352c)) {
                    AbstractC4237E3.m7395b(c9132p2.f38367r, null, c9180u6.f38631l, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, null, AbstractC9820Z7.f41708g, c5155q3, 0, 1575984, 55290);
                    c5155q3 = c5155q3;
                }
            }
            c5155q3.m8536q(false);
            c5155q3.m8536q(true);
            c5155q3.m8506Y(-673257462);
            int i11 = c9132p2.f38371v;
            if (i11 > 0) {
                C5155q c5155q4 = c5155q3;
                AbstractC4237E3.m7395b(String.format("%d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i11 / 60), Integer.valueOf(i11 % 60)}, 2)), null, c9180u6.f38631l, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41710i, c5155q4, 0, 1572864, 65530);
                c5155q3 = c5155q4;
            }
            AbstractC5147m.m8422A(c5155q3, false, true, false);
        }
        return C0900B.f3255a;
    }
}
