package p396t3;

import p112N.C3113J;
import p172U1.C4662M;
import p172U1.C4681d;
import p301i6.AbstractC8318Q;
import p339m6.AbstractC10183h;
import p339m6.EnumC10198w;
import p339m6.InterfaceFutureC10167G;
import p339m6.RunnableC10201z;

/* renamed from: t3.O */
/* loaded from: classes3.dex */
public final /* synthetic */ class C11033O implements InterfaceC11037Q, InterfaceC11026K0 {

    /* renamed from: m */
    public final /* synthetic */ boolean f46902m;

    /* renamed from: n */
    public final /* synthetic */ Object f46903n;

    /* renamed from: o */
    public final /* synthetic */ Object f46904o;

    public /* synthetic */ C11033O(Object obj, Object obj2, boolean z8) {
        this.f46903n = obj;
        this.f46904o = obj2;
        this.f46902m = z8;
    }

    @Override // p396t3.InterfaceC11026K0
    /* renamed from: a */
    public void mo88a(C11114t0 c11114t0) {
        C11028L0 c11028l0 = (C11028L0) this.f46903n;
        c11028l0.getClass();
        InterfaceFutureC10167G m18010s = c11028l0.f46873h.m18010s(c11114t0, AbstractC8318Q.m13924t((C4662M) this.f46904o), -1, -9223372036854775807L);
        C3113J c3113j = new C3113J(c11028l0, c11114t0, this.f46902m);
        EnumC10198w enumC10198w = EnumC10198w.f43564m;
        ((AbstractC10183h) m18010s).mo11832c(new RunnableC10201z(m18010s, 0, c3113j), enumC10198w);
    }

    @Override // p396t3.InterfaceC11037Q
    /* renamed from: g */
    public void mo320g(InterfaceC11095n interfaceC11095n, int i8) {
        C11046V c11046v = (C11046V) this.f46903n;
        c11046v.getClass();
        interfaceC11095n.mo18247T(c11046v.f46947c, i8, ((C4681d) this.f46904o).m7762c(), this.f46902m);
    }
}
