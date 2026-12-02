package p004A3;

import androidx.lifecycle.EnumC6222o;
import androidx.lifecycle.InterfaceC6228u;
import androidx.lifecycle.InterfaceC6230w;
import p041E6.C0900B;
import p050F6.AbstractC1148q;
import p078J.C1798C;
import p078J.C1860h0;
import p121O0.C3223k;
import p129P.AbstractC3489c;
import p137Q0.C3616L;
import p137Q0.C3625f;
import p162T.C4221B2;
import p162T.EnumC4226C2;
import p186V6.InterfaceC5042c;
import p189W0.C5176B;
import p189W0.C5183I;
import p189W0.C5187a;
import p189W0.C5198l;
import p195W6.AbstractC5445l;
import p244c1.InterfaceC6447b;
import p266e7.AbstractC7049p;
import p277g0.C7365r;
import p445z3.C12391m;

/* renamed from: A3.t */
/* loaded from: classes3.dex */
public final class C0146t extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f543n = 0;

    /* renamed from: o */
    public final /* synthetic */ boolean f544o;

    /* renamed from: p */
    public final /* synthetic */ Object f545p;

    /* renamed from: q */
    public final /* synthetic */ Object f546q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0146t(C7365r c7365r, C12391m c12391m, boolean z8) {
        super(1);
        this.f545p = c12391m;
        this.f544o = z8;
        this.f546q = c7365r;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        int i8 = 0;
        final boolean z8 = this.f544o;
        Object obj2 = this.f546q;
        Object obj3 = this.f545p;
        switch (this.f543n) {
            case 0:
                final C12391m c12391m = (C12391m) obj3;
                final C7365r c7365r = (C7365r) obj2;
                InterfaceC6228u interfaceC6228u = new InterfaceC6228u() { // from class: A3.r
                    @Override // androidx.lifecycle.InterfaceC6228u
                    /* renamed from: i */
                    public final void mo368i(InterfaceC6230w interfaceC6230w, EnumC6222o enumC6222o) {
                        C12391m c12391m2 = c12391m;
                        boolean z9 = z8;
                        C7365r c7365r2 = c7365r;
                        if (z9 && !c7365r2.contains(c12391m2)) {
                            c7365r2.add(c12391m2);
                        }
                        if (enumC6222o == EnumC6222o.ON_START && !c7365r2.contains(c12391m2)) {
                            c7365r2.add(c12391m2);
                        }
                        if (enumC6222o == EnumC6222o.ON_STOP) {
                            c7365r2.remove(c12391m2);
                        }
                    }
                };
                c12391m.f52296t.mo5282a(interfaceC6228u);
                return new C0145s(c12391m, i8, interfaceC6228u);
            case 1:
                C3625f c3625f = (C3625f) obj;
                if (!z8) {
                    return Boolean.FALSE;
                }
                C1860h0 c1860h0 = (C1860h0) obj3;
                C5183I c5183i = c1860h0.f6646e;
                C1798C c1798c = c1860h0.f6661t;
                C0900B c0900b = null;
                if (c5183i != null) {
                    C5176B m5050h = c1860h0.f6645d.m5050h(AbstractC1148q.m2345h0(new C5198l(), new C5187a(c3625f, 1)));
                    c5183i.m8672a(null, m5050h);
                    c1798c.mo350c(m5050h);
                    c0900b = C0900B.f3255a;
                }
                if (c0900b == null) {
                    C5176B c5176b = (C5176B) obj2;
                    String str = c5176b.f20867a.f13147m;
                    int i9 = C3616L.f13120c;
                    long j8 = c5176b.f20868b;
                    int i10 = (int) (j8 >> 32);
                    String obj4 = AbstractC7049p.m12366o1(str, i10, (int) (j8 & 4294967295L), c3625f).toString();
                    int length = c3625f.f13147m.length() + i10;
                    c1798c.mo350c(new C5176B(obj4, AbstractC3489c.m6471m(length, length), 4));
                }
                return Boolean.TRUE;
            default:
                return new C4221B2(z8, (InterfaceC6447b) obj3, (EnumC4226C2) obj, (InterfaceC5042c) obj2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0146t(boolean z8, C1860h0 c1860h0, C3223k c3223k, C5176B c5176b) {
        super(1);
        this.f544o = z8;
        this.f545p = c1860h0;
        this.f546q = c5176b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0146t(boolean z8, InterfaceC6447b interfaceC6447b, InterfaceC5042c interfaceC5042c) {
        super(1);
        this.f544o = z8;
        this.f545p = interfaceC6447b;
        this.f546q = interfaceC5042c;
    }
}
