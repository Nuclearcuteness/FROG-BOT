package p300i5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p141Q4.C3679c;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5136g0;
import p293h7.InterfaceC7631D;

/* renamed from: i5.k0 */
/* loaded from: classes3.dex */
public final class C8141k0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ C3679c f34683q;

    /* renamed from: r */
    public final /* synthetic */ boolean f34684r;

    /* renamed from: s */
    public final /* synthetic */ boolean f34685s;

    /* renamed from: t */
    public final /* synthetic */ C5136g0 f34686t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8141k0(C3679c c3679c, boolean z8, boolean z9, C5136g0 c5136g0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f34683q = c3679c;
        this.f34684r = z8;
        this.f34685s = z9;
        this.f34686t = c5136g0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C8141k0 c8141k0 = (C8141k0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c8141k0.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C8141k0(this.f34683q, this.f34684r, this.f34685s, this.f34686t, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        if (this.f34683q.m6847i() && this.f34684r && this.f34685s) {
            AbstractC7979T1.m13636p(this.f34686t, true);
        }
        return C0900B.f3255a;
    }
}
