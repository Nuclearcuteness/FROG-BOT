package p293h7;

import p041E6.C0899A;
import p041E6.C0900B;
import p041E6.C0907f;
import p041E6.C0914m;
import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2723j;
import p102L6.EnumC2975a;
import p111M6.AbstractC3095a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5433A;
import p195W6.AbstractC5444k;
import p248c5.AbstractC6537b;
import p333m0.AbstractC10102f;
import p340m7.AbstractC10203a;

/* renamed from: h7.a */
/* loaded from: classes.dex */
public abstract class AbstractC7669a extends C7716x0 implements InterfaceC2717d, InterfaceC7631D {

    /* renamed from: o */
    public final InterfaceC2723j f31493o;

    public AbstractC7669a(InterfaceC2723j interfaceC2723j, boolean z8) {
        super(z8);
        m13340Y((InterfaceC7692l0) interfaceC2723j.mo3363z(C7625A.f31439n));
        this.f31493o = interfaceC2723j.mo3362t(this);
    }

    @Override // p293h7.C7716x0
    /* renamed from: J */
    public final String mo13279J() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override // p293h7.C7716x0
    /* renamed from: X */
    public final void mo13280X(C0899A c0899a) {
        AbstractC6537b.m11487F(this.f31493o, c0899a);
    }

    @Override // p093K6.InterfaceC2717d
    /* renamed from: h */
    public final InterfaceC2723j mo620h() {
        return this.f31493o;
    }

    @Override // p293h7.C7716x0
    /* renamed from: h0 */
    public final void mo13281h0(Object obj) {
        if (!(obj instanceof C7707t)) {
            mo13283o0(obj);
        } else {
            C7707t c7707t = (C7707t) obj;
            mo13282n0(c7707t.f31547a, C7707t.f31546b.get(c7707t) != 0);
        }
    }

    @Override // p093K6.InterfaceC2717d
    /* renamed from: k */
    public final void mo623k(Object obj) {
        Throwable m1988a = C0914m.m1988a(obj);
        if (m1988a != null) {
            obj = new C7707t(m1988a, false);
        }
        Object m13345d0 = m13345d0(obj);
        if (m13345d0 == AbstractC7635F.f31452e) {
            return;
        }
        mo13261y(m13345d0);
    }

    @Override // p293h7.InterfaceC7631D
    /* renamed from: l */
    public final InterfaceC2723j mo3532l() {
        return this.f31493o;
    }

    /* renamed from: p0 */
    public final void m13284p0(EnumC7633E enumC7633E, AbstractC7669a abstractC7669a, InterfaceC5044e interfaceC5044e) {
        Object mo3i;
        int ordinal = enumC7633E.ordinal();
        if (ordinal == 0) {
            AbstractC10102f.m16034B0(interfaceC5044e, abstractC7669a, this);
            return;
        }
        if (ordinal != 1) {
            if (ordinal == 2) {
                AbstractC5444k.m9028h(interfaceC5044e, "<this>");
                AbstractC4759u.m7870L(AbstractC4759u.m7902y(abstractC7669a, this, interfaceC5044e)).mo623k(C0900B.f3255a);
                return;
            }
            if (ordinal != 3) {
                throw new C0907f();
            }
            try {
                InterfaceC2723j interfaceC2723j = this.f31493o;
                Object m16311l = AbstractC10203a.m16311l(interfaceC2723j, null);
                try {
                    if (interfaceC5044e instanceof AbstractC3095a) {
                        AbstractC5433A.m9010d(2, interfaceC5044e);
                        mo3i = interfaceC5044e.mo3i(abstractC7669a, this);
                    } else {
                        mo3i = AbstractC4759u.m7885c0(interfaceC5044e, abstractC7669a, this);
                    }
                    AbstractC10203a.m16305f(interfaceC2723j, m16311l);
                    if (mo3i != EnumC2975a.f10724m) {
                        mo623k(mo3i);
                    }
                } catch (Throwable th) {
                    AbstractC10203a.m16305f(interfaceC2723j, m16311l);
                    throw th;
                }
            } catch (Throwable th2) {
                mo623k(AbstractC4759u.m7903z(th2));
            }
        }
    }

    /* renamed from: o0 */
    public void mo13283o0(Object obj) {
    }

    /* renamed from: n0 */
    public void mo13282n0(Throwable th, boolean z8) {
    }
}
