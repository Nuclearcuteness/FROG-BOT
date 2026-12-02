package p035E;

import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p247c4.C6491A;

/* renamed from: E.d0 */
/* loaded from: classes.dex */
public final class C0676d0 {

    /* renamed from: a */
    public final AbstractC5445l f2386a;

    /* renamed from: b */
    public final C0704r0 f2387b = new C0704r0();

    /* renamed from: c */
    public C6491A f2388c;

    /* JADX WARN: Multi-variable type inference failed */
    public C0676d0(InterfaceC5042c interfaceC5042c) {
        this.f2386a = (AbstractC5445l) interfaceC5042c;
    }

    /* renamed from: a */
    public final InterfaceC0674c0 m1545a(int i8, long j8) {
        C6491A c6491a = this.f2388c;
        if (c6491a == null) {
            return C0681g.f2392a;
        }
        C0702q0 c0702q0 = new C0702q0(c6491a, i8, j8, this.f2387b);
        ((InterfaceC0706s0) c6491a.f26216p).mo1531a(c0702q0);
        return c0702q0;
    }
}
