package p271f3;

import p129P.AbstractC3489c;
import p194W5.C5429g;
import p199X1.C5642y;
import p199X1.InterfaceC5627j;
import p301i6.C8354n0;
import p396t3.BinderC11082i1;
import p396t3.C11008B0;
import p396t3.C11046V;
import p396t3.C11100o1;
import p396t3.C11114t0;
import p396t3.InterfaceC11037Q;
import p396t3.InterfaceC11073f1;
import p396t3.InterfaceC11079h1;
import p396t3.InterfaceC11095n;

/* renamed from: f3.n */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7170n implements InterfaceC5627j, InterfaceC11037Q, InterfaceC11073f1, InterfaceC11079h1 {

    /* renamed from: m */
    public final /* synthetic */ int f28848m;

    /* renamed from: n */
    public final /* synthetic */ long f28849n;

    /* renamed from: o */
    public final /* synthetic */ Object f28850o;

    public /* synthetic */ C7170n(long j8, Object obj, int i8) {
        this.f28850o = obj;
        this.f28848m = i8;
        this.f28849n = j8;
    }

    @Override // p396t3.InterfaceC11073f1
    /* renamed from: a */
    public void mo12533a(C11100o1 c11100o1, C11114t0 c11114t0) {
        c11100o1.mo5748z(((BinderC11082i1) this.f28850o).m18243Q1(c11114t0, c11100o1, this.f28848m), this.f28849n);
    }

    @Override // p199X1.InterfaceC5627j
    public void accept(Object obj) {
        C7157a c7157a = (C7157a) obj;
        C7171o c7171o = (C7171o) this.f28850o;
        AbstractC3489c.m6427G(c7171o.f28858h);
        byte[] m8944f0 = C5429g.m8944f0(c7157a.f28822c, c7157a.f28820a);
        C5642y c5642y = c7171o.f28853c;
        c5642y.getClass();
        c5642y.m9406L(m8944f0.length, m8944f0);
        c7171o.f28851a.mo296d(m8944f0.length, c5642y);
        long j8 = this.f28849n;
        long j9 = c7157a.f28821b;
        if (j9 == -9223372036854775807L) {
            AbstractC3489c.m6426F(c7171o.f28858h.f18569s == Long.MAX_VALUE);
        } else {
            long j10 = c7171o.f28858h.f18569s;
            j8 = j10 == Long.MAX_VALUE ? j8 + j9 : j9 + j10;
        }
        c7171o.f28851a.mo294b(j8, this.f28848m | 1, m8944f0.length, 0, null);
    }

    @Override // p396t3.InterfaceC11079h1
    /* renamed from: f */
    public Object mo319f(C11008B0 c11008b0, C11114t0 c11114t0, int i8) {
        int i9 = this.f28848m;
        return c11008b0.m18010s(c11114t0, (C8354n0) this.f28850o, i9 == -1 ? c11008b0.f46807t.mo5699a0() : i9, i9 == -1 ? c11008b0.f46807t.mo5670L0() : this.f28849n);
    }

    @Override // p396t3.InterfaceC11037Q
    /* renamed from: g */
    public void mo320g(InterfaceC11095n interfaceC11095n, int i8) {
        interfaceC11095n.mo18256a0(((C11046V) this.f28850o).f46947c, i8, this.f28848m, this.f28849n);
    }

    public /* synthetic */ C7170n(C7171o c7171o, long j8, int i8) {
        this.f28850o = c7171o;
        this.f28849n = j8;
        this.f28848m = i8;
    }
}
