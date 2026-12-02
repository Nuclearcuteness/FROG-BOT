package p170U;

import p004A3.C0139m;
import p005A4.AbstractC0165m;
import p041E6.C0911j;
import p044F0.AbstractC1007U;
import p044F0.InterfaceC0996I;
import p044F0.InterfaceC0998K;
import p044F0.InterfaceC0999L;
import p050F6.C1119A;
import p062H0.AbstractC1364U;
import p062H0.InterfaceC1418y;
import p129P.AbstractC3487a;
import p159S4.AbstractC4069E1;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p244c1.C6446a;
import p244c1.C6457l;
import p295i0.AbstractC7737p;
import p375q7.C10725c;
import p432y.EnumC11999d0;

/* renamed from: U.u */
/* loaded from: classes3.dex */
public final class C4634u extends AbstractC7737p implements InterfaceC1418y {

    /* renamed from: A */
    public InterfaceC5044e f17964A;

    /* renamed from: B */
    public EnumC11999d0 f17965B;

    /* renamed from: C */
    public boolean f17966C;

    /* renamed from: z */
    public C4632s f17967z;

    @Override // p062H0.InterfaceC1418y
    /* renamed from: a */
    public final /* synthetic */ int mo471a(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        return AbstractC0165m.m400l(this, abstractC1364U, interfaceC0996I, i8);
    }

    @Override // p062H0.InterfaceC1418y
    /* renamed from: e */
    public final /* synthetic */ int mo472e(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        return AbstractC0165m.m391c(this, abstractC1364U, interfaceC0996I, i8);
    }

    @Override // p062H0.InterfaceC1418y
    /* renamed from: f */
    public final /* synthetic */ int mo473f(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        return AbstractC0165m.m397i(this, abstractC1364U, interfaceC0996I, i8);
    }

    @Override // p062H0.InterfaceC1418y
    /* renamed from: g */
    public final InterfaceC0998K mo474g(InterfaceC0999L interfaceC0999L, InterfaceC0996I interfaceC0996I, long j8) {
        AbstractC1007U mo2100d = interfaceC0996I.mo2100d(j8);
        if (!interfaceC0999L.mo1535t() || !this.f17966C) {
            C0911j c0911j = (C0911j) this.f17964A.mo3i(new C6457l(AbstractC3487a.m6332g(mo2100d.f3638m, mo2100d.f3639n)), new C6446a(j8));
            C4632s c4632s = this.f17967z;
            C4590B c4590b = (C4590B) c0911j.f3268m;
            if (!AbstractC5444k.m9023c(c4632s.m7678d(), c4590b)) {
                c4632s.f17961m.setValue(c4590b);
                C10725c c10725c = c4632s.f17953e.f17817b;
                boolean m17200e = c10725c.m17200e();
                Object obj = c0911j.f3269n;
                if (m17200e) {
                    try {
                        C4631r c4631r = c4632s.f17962n;
                        float m7668d = c4632s.m7678d().m7668d(obj);
                        if (!Float.isNaN(m7668d)) {
                            AbstractC4069E1.m7224j(c4631r, m7668d);
                            c4632s.m7682h(null);
                        }
                        c4632s.m7681g(obj);
                    } finally {
                        c10725c.m17201f(null);
                    }
                }
                if (!m17200e) {
                    c4632s.m7682h(obj);
                }
            }
        }
        this.f17966C = interfaceC0999L.mo1535t() || this.f17966C;
        return interfaceC0999L.mo1534l0(mo2100d.f3638m, mo2100d.f3639n, C1119A.f3913m, new C0139m(interfaceC0999L, this, mo2100d, 8));
    }

    @Override // p062H0.InterfaceC1418y
    /* renamed from: h */
    public final /* synthetic */ int mo475h(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        return AbstractC0165m.m394f(this, abstractC1364U, interfaceC0996I, i8);
    }

    @Override // p295i0.AbstractC7737p
    /* renamed from: r0 */
    public final void mo21r0() {
        this.f17966C = false;
    }
}
