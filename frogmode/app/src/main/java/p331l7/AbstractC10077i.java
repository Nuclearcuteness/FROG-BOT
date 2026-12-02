package p331l7;

import p041E6.C0900B;
import p093K6.C2718e;
import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2723j;
import p102L6.EnumC2975a;
import p195W6.AbstractC5444k;
import p244c1.AbstractC6463r;
import p293h7.AbstractC7635F;
import p293h7.C7713w;
import p313j7.EnumC8943a;
import p313j7.InterfaceC8960r;
import p322k7.InterfaceC9517h;
import p322k7.InterfaceC9519i;
import p340m7.AbstractC10203a;

/* renamed from: l7.i */
/* loaded from: classes.dex */
public abstract class AbstractC10077i extends AbstractC10075g {

    /* renamed from: p */
    public final InterfaceC9517h f43211p;

    public AbstractC10077i(InterfaceC9517h interfaceC9517h, InterfaceC2723j interfaceC2723j, int i8, EnumC8943a enumC8943a) {
        super(interfaceC2723j, i8, enumC8943a);
        this.f43211p = interfaceC9517h;
    }

    @Override // p331l7.AbstractC10075g, p322k7.InterfaceC9517h
    /* renamed from: b */
    public final Object mo5838b(InterfaceC9519i interfaceC9519i, InterfaceC2717d interfaceC2717d) {
        Object m11178L;
        C0900B c0900b = C0900B.f3255a;
        if (this.f43206n == -3) {
            InterfaceC2723j mo620h = interfaceC2717d.mo620h();
            Boolean bool = Boolean.FALSE;
            C7713w c7713w = C7713w.f31557n;
            InterfaceC2723j interfaceC2723j = this.f43205m;
            InterfaceC2723j mo3362t = !((Boolean) interfaceC2723j.mo3361m(bool, c7713w)).booleanValue() ? mo620h.mo3362t(interfaceC2723j) : AbstractC7635F.m13234o(mo620h, interfaceC2723j, false);
            if (AbstractC5444k.m9023c(mo3362t, mo620h)) {
                Object mo16027h = mo16027h(interfaceC9519i, interfaceC2717d);
                if (mo16027h == EnumC2975a.f10724m) {
                    return mo16027h;
                }
            } else {
                C2718e c2718e = C2718e.f9704m;
                if (AbstractC5444k.m9023c(mo3362t.mo3363z(c2718e), mo620h.mo3363z(c2718e))) {
                    m11178L = AbstractC6463r.m11178L(mo3362t, AbstractC6463r.m11203w(interfaceC9519i, interfaceC2717d.mo620h()), AbstractC10203a.m16310k(mo3362t), new C10076h(this, null), interfaceC2717d);
                    if (m11178L == EnumC2975a.f10724m) {
                        return m11178L;
                    }
                }
            }
        }
        Object mo5838b = super.mo5838b(interfaceC9519i, interfaceC2717d);
        return mo5838b == EnumC2975a.f10724m ? mo5838b : c0900b;
    }

    @Override // p331l7.AbstractC10075g
    /* renamed from: d */
    public final Object mo15765d(InterfaceC8960r interfaceC8960r, InterfaceC2717d interfaceC2717d) {
        Object mo16027h = mo16027h(new C10065D(interfaceC8960r), interfaceC2717d);
        return mo16027h == EnumC2975a.f10724m ? mo16027h : C0900B.f3255a;
    }

    /* renamed from: h */
    public abstract Object mo16027h(InterfaceC9519i interfaceC9519i, InterfaceC2717d interfaceC2717d);

    @Override // p331l7.AbstractC10075g
    public final String toString() {
        return this.f43211p + " -> " + super.toString();
    }
}
