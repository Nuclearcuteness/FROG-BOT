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

/* renamed from: i5.n5 */
/* loaded from: classes3.dex */
public final class C8176n5 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ C3679c f34874q;

    /* renamed from: r */
    public final /* synthetic */ boolean f34875r;

    /* renamed from: s */
    public final /* synthetic */ boolean f34876s;

    /* renamed from: t */
    public final /* synthetic */ C5136g0 f34877t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8176n5(C3679c c3679c, boolean z8, boolean z9, C5136g0 c5136g0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f34874q = c3679c;
        this.f34875r = z8;
        this.f34876s = z9;
        this.f34877t = c5136g0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C8176n5 c8176n5 = (C8176n5) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c8176n5.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C8176n5(this.f34874q, this.f34875r, this.f34876s, this.f34877t, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        if (this.f34874q.m6847i() && this.f34875r && this.f34876s) {
            AbstractC8276x5.m13829f(this.f34877t, true);
        }
        return C0900B.f3255a;
    }
}
