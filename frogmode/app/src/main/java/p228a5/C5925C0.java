package p228a5;

import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p008B.AbstractC0240l;
import p008B.AbstractC0261v0;
import p008B.C0265x0;
import p008B.C0269z0;
import p017C.C0404d;
import p041E6.C0900B;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5046g;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5442i;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p349o.AbstractC10303E;

/* renamed from: a5.C0 */
/* loaded from: classes3.dex */
public final class C5925C0 extends AbstractC5445l implements InterfaceC5046g {

    /* renamed from: n */
    public final /* synthetic */ ArrayList f23391n;

    /* renamed from: o */
    public final /* synthetic */ float f23392o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5042c f23393p;

    /* renamed from: q */
    public final /* synthetic */ AbstractC5442i f23394q;

    /* renamed from: r */
    public final /* synthetic */ int f23395r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C5925C0(ArrayList arrayList, float f8, InterfaceC5042c interfaceC5042c, InterfaceC5040a interfaceC5040a, int i8) {
        super(4);
        this.f23391n = arrayList;
        this.f23392o = f8;
        this.f23393p = interfaceC5042c;
        this.f23394q = (AbstractC5442i) interfaceC5040a;
        this.f23395r = i8;
    }

    /* JADX WARN: Type inference failed for: r2v6, types: [V6.a, W6.i] */
    @Override // p186V6.InterfaceC5046g
    /* renamed from: l */
    public final Object mo358l(Object obj, Object obj2, Object obj3, Object obj4) {
        C0404d c0404d = (C0404d) obj;
        int intValue = ((Number) obj2).intValue();
        C5155q c5155q = (C5155q) obj3;
        int intValue2 = ((Number) obj4).intValue();
        int i8 = (intValue2 & 6) == 0 ? (c5155q.m8520g(c0404d) ? 4 : 2) | intValue2 : intValue2;
        if ((intValue2 & 48) == 0) {
            i8 |= c5155q.m8516e(intValue) ? 32 : 16;
        }
        if ((i8 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            List list = (List) this.f23391n.get(intValue);
            c5155q.m8506Y(1095853226);
            C7735n c7735n = C7735n.f31624m;
            InterfaceC7738q m10198i = AbstractC6075a.m10198i(AbstractC6079e.m10214e(c7735n, 1.0f), this.f23392o, 4);
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.m577h(12), C7723b.f31608v, c5155q, 6);
            int i9 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10198i);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m589b);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i9))) {
                AbstractC10303E.m16437A(i9, c5155q, i9, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
            C0269z0 c0269z0 = C0269z0.f889a;
            c5155q.m8506Y(-569882275);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AbstractC5927D0.m9794A((C5949O0) it.next(), this.f23393p, this.f23394q, c0269z0.mo536a(c7735n, 1.0f, true), c5155q, 0, 0);
            }
            c5155q.m8536q(false);
            c5155q.m8506Y(-569872368);
            int size = this.f23395r - list.size();
            for (int i10 = 0; i10 < size; i10++) {
                AbstractC4759u.m7893n(c5155q, c0269z0.mo536a(c7735n, 1.0f, true));
            }
            AbstractC5147m.m8422A(c5155q, false, true, false);
        }
        return C0900B.f3255a;
    }
}
