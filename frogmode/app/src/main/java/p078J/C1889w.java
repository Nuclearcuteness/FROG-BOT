package p078J;

import p004A3.C0139m;
import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p189W0.C5176B;
import p189W0.C5177C;
import p189W0.C5183I;
import p189W0.C5200n;
import p189W0.InterfaceC5209w;
import p195W6.AbstractC5445l;
import p195W6.C5454u;
import p195W6.C5457x;
import p407v.C11379k;
import p432y.C11949F0;
import p432y.C12025m;

/* renamed from: J.w */
/* loaded from: classes3.dex */
public final class C1889w extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f6801n;

    /* renamed from: o */
    public final /* synthetic */ Object f6802o;

    /* renamed from: p */
    public final /* synthetic */ Object f6803p;

    /* renamed from: q */
    public final /* synthetic */ Object f6804q;

    /* renamed from: r */
    public final /* synthetic */ Object f6805r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1889w(Object obj, Object obj2, Object obj3, Object obj4, int i8) {
        super(1);
        this.f6801n = i8;
        this.f6802o = obj;
        this.f6803p = obj2;
        this.f6804q = obj3;
        this.f6805r = obj4;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f6801n) {
            case 0:
                C1860h0 c1860h0 = (C1860h0) this.f6802o;
                if (c1860h0.m3919b()) {
                    C5457x c5457x = new C5457x();
                    C0139m c0139m = new C0139m(c1860h0.f6645d, c1860h0.f6661t, c5457x, 5);
                    C5177C c5177c = (C5177C) this.f6803p;
                    InterfaceC5209w interfaceC5209w = c5177c.f20870a;
                    interfaceC5209w.mo4934f((C5176B) this.f6804q, (C5200n) this.f6805r, c0139m, c1860h0.f6662u);
                    C5183I c5183i = new C5183I(c5177c, interfaceC5209w);
                    c5177c.f20871b.set(c5183i);
                    c5457x.f22113m = c5183i;
                    c1860h0.f6646e = c5183i;
                }
                return new C1887v();
            default:
                C11379k c11379k = (C11379k) obj;
                float floatValue = ((Number) c11379k.f48287e.getValue()).floatValue();
                C5454u c5454u = (C5454u) this.f6802o;
                float f8 = floatValue - c5454u.f22110m;
                float mo19180a = ((C11949F0) this.f6803p).mo19180a(f8);
                c5454u.f22110m = ((Number) c11379k.f48287e.getValue()).floatValue();
                ((C5454u) this.f6804q).f22110m = ((Number) c11379k.f48283a.f48067b.mo350c(c11379k.f48288f)).floatValue();
                if (Math.abs(f8 - mo19180a) > 0.5f) {
                    c11379k.m18604a();
                }
                ((C12025m) this.f6805r).getClass();
                return C0900B.f3255a;
        }
    }
}
