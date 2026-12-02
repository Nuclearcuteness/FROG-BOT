package p415w;

import p044F0.AbstractC1007U;
import p044F0.InterfaceC0996I;
import p044F0.InterfaceC0998K;
import p044F0.InterfaceC0999L;
import p050F6.C1119A;
import p062H0.AbstractC1364U;
import p062H0.InterfaceC1418y;
import p186V6.InterfaceC5042c;
import p188W.C5130d0;
import p188W.C5152o0;
import p244c1.C6446a;
import p277g0.AbstractC7354g;
import p277g0.AbstractC7366s;
import p295i0.AbstractC7737p;
import p333m0.AbstractC10102f;
import p432y.EnumC11999d0;

/* renamed from: w.E0 */
/* loaded from: classes.dex */
public final class C11635E0 extends AbstractC7737p implements InterfaceC1418y {

    /* renamed from: A */
    public boolean f49313A;

    /* renamed from: z */
    public C11633D0 f49314z;

    @Override // p062H0.InterfaceC1418y
    /* renamed from: a */
    public final int mo471a(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        return this.f49313A ? interfaceC0996I.mo2097O(Integer.MAX_VALUE) : interfaceC0996I.mo2097O(i8);
    }

    @Override // p062H0.InterfaceC1418y
    /* renamed from: e */
    public final int mo472e(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        return this.f49313A ? interfaceC0996I.mo2101e(i8) : interfaceC0996I.mo2101e(Integer.MAX_VALUE);
    }

    @Override // p062H0.InterfaceC1418y
    /* renamed from: f */
    public final int mo473f(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        return this.f49313A ? interfaceC0996I.mo2099W(i8) : interfaceC0996I.mo2099W(Integer.MAX_VALUE);
    }

    @Override // p062H0.InterfaceC1418y
    /* renamed from: g */
    public final InterfaceC0998K mo474g(InterfaceC0999L interfaceC0999L, InterfaceC0996I interfaceC0996I, long j8) {
        AbstractC10102f.m16045L(j8, this.f49313A ? EnumC11999d0.f50656m : EnumC11999d0.f50657n);
        AbstractC1007U mo2100d = interfaceC0996I.mo2100d(C6446a.m11054a(j8, 0, this.f49313A ? C6446a.m11061h(j8) : Integer.MAX_VALUE, 0, this.f49313A ? Integer.MAX_VALUE : C6446a.m11060g(j8), 5));
        int i8 = mo2100d.f3638m;
        int m11061h = C6446a.m11061h(j8);
        if (i8 > m11061h) {
            i8 = m11061h;
        }
        int i9 = mo2100d.f3639n;
        int m11060g = C6446a.m11060g(j8);
        if (i9 > m11060g) {
            i9 = m11060g;
        }
        int i10 = mo2100d.f3639n - i9;
        int i11 = mo2100d.f3638m - i8;
        if (!this.f49313A) {
            i10 = i11;
        }
        C11633D0 c11633d0 = this.f49314z;
        C5130d0 c5130d0 = c11633d0.f49304d;
        C5130d0 c5130d02 = c11633d0.f49301a;
        c5130d0.m8390g(i10);
        AbstractC7354g m12742c = AbstractC7366s.m12742c();
        InterfaceC5042c mo12681f = m12742c != null ? m12742c.mo12681f() : null;
        AbstractC7354g m12743d = AbstractC7366s.m12743d(m12742c);
        try {
            if (c5130d02.m8389f() > i10) {
                c5130d02.m8390g(i10);
            }
            AbstractC7366s.m12746g(m12742c, m12743d, mo12681f);
            this.f49314z.f49302b.m8390g(this.f49313A ? i9 : i8);
            return interfaceC0999L.mo1534l0(i8, i9, C1119A.f3913m, new C5152o0(this, i10, mo2100d, 1));
        } catch (Throwable th) {
            AbstractC7366s.m12746g(m12742c, m12743d, mo12681f);
            throw th;
        }
    }

    @Override // p062H0.InterfaceC1418y
    /* renamed from: h */
    public final int mo475h(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        return this.f49313A ? interfaceC0996I.mo2098U(Integer.MAX_VALUE) : interfaceC0996I.mo2098U(i8);
    }
}
