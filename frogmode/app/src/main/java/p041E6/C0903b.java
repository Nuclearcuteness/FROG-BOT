package p041E6;

import p093K6.C2724k;
import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2723j;
import p102L6.EnumC2975a;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5433A;
import p195W6.AbstractC5444k;
import p431x7.C11902B;
import p431x7.C11903C;

/* renamed from: E6.b */
/* loaded from: classes3.dex */
public final class C0903b implements InterfaceC2717d {

    /* renamed from: m */
    public final C11902B f3259m;

    /* renamed from: n */
    public InterfaceC2717d f3260n = this;

    /* renamed from: o */
    public Object f3261o = AbstractC0902a.f3258a;

    public C0903b(C11902B c11902b) {
        this.f3259m = c11902b;
    }

    /* renamed from: a */
    public final void m1984a(C11903C c11903c) {
        this.f3260n = c11903c;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
    }

    /* renamed from: b */
    public final Object m1985b() {
        while (true) {
            Object obj = this.f3261o;
            InterfaceC2717d interfaceC2717d = this.f3260n;
            if (interfaceC2717d == null) {
                AbstractC4759u.m7881Y(obj);
                return obj;
            }
            EnumC2975a enumC2975a = AbstractC0902a.f3258a;
            if (AbstractC5444k.m9023c(enumC2975a, obj)) {
                try {
                    C11902B c11902b = this.f3259m;
                    AbstractC5433A.m9010d(3, c11902b);
                    C11902B c11902b2 = new C11902B(c11902b.f50312q, interfaceC2717d);
                    c11902b2.f50311p = this;
                    Object mo5p = c11902b2.mo5p(C0900B.f3255a);
                    if (mo5p != EnumC2975a.f10724m) {
                        interfaceC2717d.mo623k(mo5p);
                    }
                } catch (Throwable th) {
                    interfaceC2717d.mo623k(AbstractC4759u.m7903z(th));
                }
            } else {
                this.f3261o = enumC2975a;
                interfaceC2717d.mo623k(obj);
            }
        }
    }

    @Override // p093K6.InterfaceC2717d
    /* renamed from: h */
    public final InterfaceC2723j mo620h() {
        return C2724k.f9706m;
    }

    @Override // p093K6.InterfaceC2717d
    /* renamed from: k */
    public final void mo623k(Object obj) {
        this.f3260n = null;
        this.f3261o = obj;
    }
}
