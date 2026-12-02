package p043F;

import android.graphics.Typeface;
import android.support.v4.media.session.C6062z;
import android.text.Spannable;
import com.google.android.gms.internal.cast.AbstractC6569A;
import com.google.android.gms.internal.cast.AbstractC6689e;
import java.io.Serializable;
import p008B.C0242m;
import p017C.C0411k;
import p041E6.C0900B;
import p044F0.AbstractC1007U;
import p044F0.InterfaceC0996I;
import p044F0.InterfaceC0999L;
import p050F6.C1119A;
import p129P.AbstractC3487a;
import p137Q0.C3608D;
import p163T0.C4460b;
import p180V0.AbstractC4860i;
import p180V0.C4850E;
import p180V0.C4861j;
import p180V0.C4867p;
import p180V0.C4868q;
import p180V0.C4871t;
import p180V0.InterfaceC4851F;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p207Y0.C5712c;
import p244c1.C6446a;
import p244c1.EnumC6458m;
import p333m0.AbstractC10102f;
import p407v.C11400u0;
import p432y.EnumC11999d0;

/* renamed from: F.p */
/* loaded from: classes.dex */
public final class C0977p extends AbstractC5445l implements InterfaceC5045f {

    /* renamed from: n */
    public final /* synthetic */ int f3547n;

    /* renamed from: o */
    public final /* synthetic */ Object f3548o;

    /* renamed from: p */
    public final /* synthetic */ Object f3549p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0977p(InterfaceC5042c interfaceC5042c, C11400u0 c11400u0) {
        super(3);
        this.f3547n = 2;
        this.f3548o = (AbstractC5445l) interfaceC5042c;
        this.f3549p = c11400u0;
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [V6.c, W6.l] */
    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        boolean m16063k0;
        Typeface typeface;
        long m6332g;
        switch (this.f3547n) {
            case 0:
                float floatValue = ((Number) obj).floatValue();
                float floatValue2 = ((Number) obj2).floatValue();
                float floatValue3 = ((Number) obj3).floatValue();
                C0966e c0966e = (C0966e) this.f3548o;
                if (c0966e.m2051k().f3402e == EnumC11999d0.f50656m) {
                    m16063k0 = AbstractC10102f.m16063k0(c0966e);
                } else {
                    m16063k0 = ((EnumC6458m) this.f3549p) == EnumC6458m.f25999m ? AbstractC10102f.m16063k0(c0966e) : !AbstractC10102f.m16063k0(c0966e);
                }
                int i8 = c0966e.m2051k().f3399b;
                float m16050W = i8 == 0 ? 0.0f : AbstractC10102f.m16050W(c0966e) / i8;
                float f8 = m16050W - ((int) m16050W);
                int m11630H = AbstractC6569A.m11630H(floatValue, c0966e.f3457p);
                if (!AbstractC6689e.m11941J(m11630H, 0)) {
                    if (!AbstractC6689e.m11941J(m11630H, 1)) {
                        if (!AbstractC6689e.m11941J(m11630H, 2)) {
                            floatValue2 = 0.0f;
                        }
                    }
                    floatValue2 = floatValue3;
                } else if (Math.abs(f8) <= 0.5f) {
                    floatValue2 = floatValue3;
                    break;
                } else {
                    floatValue2 = floatValue3;
                }
                return Float.valueOf(floatValue2);
            case 1:
                C3608D c3608d = (C3608D) obj;
                int intValue = ((Number) obj2).intValue();
                int intValue2 = ((Number) obj3).intValue();
                AbstractC4860i abstractC4860i = c3608d.f13077f;
                C4871t c4871t = c3608d.f13074c;
                if (c4871t == null) {
                    c4871t = C4871t.f19472s;
                }
                C4867p c4867p = c3608d.f13075d;
                int i9 = c4867p != null ? c4867p.f19464a : 0;
                C4868q c4868q = c3608d.f13076e;
                int i10 = c4868q != null ? c4868q.f19465a : 1;
                C5712c c5712c = (C5712c) ((C0411k) this.f3549p).f1410o;
                InterfaceC4851F m8030b = ((C4861j) c5712c.f22649e).m8030b(abstractC4860i, c4871t, i9, i10);
                if (m8030b instanceof C4850E) {
                    Object obj4 = ((C4850E) m8030b).f19429m;
                    AbstractC5444k.m9026f(obj4, "null cannot be cast to non-null type android.graphics.Typeface");
                    typeface = (Typeface) obj4;
                } else {
                    C6062z c6062z = new C6062z(m8030b, c5712c.f22654j);
                    c5712c.f22654j = c6062z;
                    typeface = c6062z.m10075I();
                }
                ((Spannable) this.f3548o).setSpan(new C4460b(1, typeface), intValue, intValue2, 33);
                return C0900B.f3255a;
            default:
                InterfaceC0999L interfaceC0999L = (InterfaceC0999L) obj;
                AbstractC1007U mo2100d = ((InterfaceC0996I) obj2).mo2100d(((C6446a) obj3).f25979a);
                if (interfaceC0999L.mo1535t()) {
                    if (!((Boolean) ((AbstractC5445l) this.f3548o).mo350c(((C11400u0) this.f3549p).f48377d.getValue())).booleanValue()) {
                        m6332g = 0;
                        return interfaceC0999L.mo1534l0((int) (m6332g >> 32), (int) (m6332g & 4294967295L), C1119A.f3913m, new C0242m(mo2100d, 8));
                    }
                }
                m6332g = AbstractC3487a.m6332g(mo2100d.f3638m, mo2100d.f3639n);
                return interfaceC0999L.mo1534l0((int) (m6332g >> 32), (int) (m6332g & 4294967295L), C1119A.f3913m, new C0242m(mo2100d, 8));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0977p(Object obj, Serializable serializable, int i8) {
        super(3);
        this.f3547n = i8;
        this.f3548o = obj;
        this.f3549p = serializable;
    }
}
