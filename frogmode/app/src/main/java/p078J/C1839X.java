package p078J;

import androidx.compose.foundation.layout.AbstractC6079e;
import p070I0.AbstractC1652w0;
import p129P.AbstractC3487a;
import p137Q0.C3608D;
import p137Q0.C3617M;
import p180V0.AbstractC4860i;
import p180V0.C4861j;
import p180V0.C4867p;
import p180V0.C4868q;
import p180V0.C4871t;
import p180V0.InterfaceC4859h;
import p186V6.InterfaceC5045f;
import p188W.C5112U;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5113U0;
import p195W6.AbstractC5445l;
import p213Y6.AbstractC5779a;
import p244c1.EnumC6458m;
import p244c1.InterfaceC6447b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;

/* renamed from: J.X */
/* loaded from: classes3.dex */
public final class C1839X extends AbstractC5445l implements InterfaceC5045f {

    /* renamed from: n */
    public final /* synthetic */ int f6578n;

    /* renamed from: o */
    public final /* synthetic */ int f6579o;

    /* renamed from: p */
    public final /* synthetic */ C3617M f6580p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1839X(int i8, int i9, C3617M c3617m) {
        super(3);
        this.f6578n = i8;
        this.f6579o = i9;
        this.f6580p = c3617m;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        C5155q c5155q = (C5155q) obj2;
        ((Number) obj3).intValue();
        c5155q.m8506Y(408240218);
        int i8 = this.f6578n;
        int i9 = this.f6579o;
        AbstractC5779a.m9582Z(i8, i9);
        C7735n c7735n = C7735n.f31624m;
        if (i8 == 1 && i9 == Integer.MAX_VALUE) {
            c5155q.m8536q(false);
            return c7735n;
        }
        InterfaceC6447b interfaceC6447b = (InterfaceC6447b) c5155q.m8530l(AbstractC1652w0.f5726f);
        InterfaceC4859h interfaceC4859h = (InterfaceC4859h) c5155q.m8530l(AbstractC1652w0.f5729i);
        EnumC6458m enumC6458m = (EnumC6458m) c5155q.m8530l(AbstractC1652w0.f5732l);
        C3617M c3617m = this.f6580p;
        boolean m8520g = c5155q.m8520g(c3617m) | c5155q.m8520g(enumC6458m);
        Object m8497O = c5155q.m8497O();
        C5112U c5112u = C5145l.f20694a;
        if (m8520g || m8497O == c5112u) {
            m8497O = AbstractC3487a.m6323b0(c3617m, enumC6458m);
            c5155q.m8525i0(m8497O);
        }
        C3617M c3617m2 = (C3617M) m8497O;
        boolean m8520g2 = c5155q.m8520g(interfaceC4859h) | c5155q.m8520g(c3617m2);
        Object m8497O2 = c5155q.m8497O();
        if (m8520g2 || m8497O2 == c5112u) {
            C3608D c3608d = c3617m2.f13123a;
            AbstractC4860i abstractC4860i = c3608d.f13077f;
            C4871t c4871t = c3608d.f13074c;
            if (c4871t == null) {
                c4871t = C4871t.f19472s;
            }
            C4867p c4867p = c3608d.f13075d;
            int i10 = c4867p != null ? c4867p.f19464a : 0;
            C4868q c4868q = c3608d.f13076e;
            m8497O2 = ((C4861j) interfaceC4859h).m8030b(abstractC4860i, c4871t, i10, c4868q != null ? c4868q.f19465a : 1);
            c5155q.m8525i0(m8497O2);
        }
        InterfaceC5113U0 interfaceC5113U0 = (InterfaceC5113U0) m8497O2;
        boolean m8520g3 = c5155q.m8520g(interfaceC5113U0.getValue()) | c5155q.m8520g(interfaceC6447b) | c5155q.m8520g(interfaceC4859h) | c5155q.m8520g(c3617m) | c5155q.m8520g(enumC6458m);
        Object m8497O3 = c5155q.m8497O();
        if (m8520g3 || m8497O3 == c5112u) {
            m8497O3 = Integer.valueOf((int) (AbstractC1896z0.m3932a(c3617m2, interfaceC6447b, interfaceC4859h, AbstractC1896z0.f6849a, 1) & 4294967295L));
            c5155q.m8525i0(m8497O3);
        }
        int intValue = ((Number) m8497O3).intValue();
        boolean m8520g4 = c5155q.m8520g(interfaceC5113U0.getValue()) | c5155q.m8520g(interfaceC6447b) | c5155q.m8520g(interfaceC4859h) | c5155q.m8520g(c3617m) | c5155q.m8520g(enumC6458m);
        Object m8497O4 = c5155q.m8497O();
        if (m8520g4 || m8497O4 == c5112u) {
            StringBuilder sb = new StringBuilder();
            String str = AbstractC1896z0.f6849a;
            sb.append(str);
            sb.append('\n');
            sb.append(str);
            m8497O4 = Integer.valueOf((int) (AbstractC1896z0.m3932a(c3617m2, interfaceC6447b, interfaceC4859h, sb.toString(), 2) & 4294967295L));
            c5155q.m8525i0(m8497O4);
        }
        int intValue2 = ((Number) m8497O4).intValue() - intValue;
        Integer valueOf = i8 == 1 ? null : Integer.valueOf(((i8 - 1) * intValue2) + intValue);
        Integer valueOf2 = i9 != Integer.MAX_VALUE ? Integer.valueOf(((i9 - 1) * intValue2) + intValue) : null;
        InterfaceC7738q m10217h = AbstractC6079e.m10217h(c7735n, valueOf != null ? interfaceC6447b.mo622i0(valueOf.intValue()) : Float.NaN, valueOf2 != null ? interfaceC6447b.mo622i0(valueOf2.intValue()) : Float.NaN);
        c5155q.m8536q(false);
        return m10217h;
    }
}
