package p329l5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p159S4.C4077H0;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: l5.v3 */
/* loaded from: classes3.dex */
public final class C10018v3 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ boolean f42955q;

    /* renamed from: r */
    public final /* synthetic */ C4077H0 f42956r;

    /* renamed from: s */
    public final /* synthetic */ int f42957s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10018v3(boolean z8, C4077H0 c4077h0, int i8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f42955q = z8;
        this.f42956r = c4077h0;
        this.f42957s = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C10018v3 c10018v3 = (C10018v3) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c10018v3.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C10018v3(this.f42955q, this.f42956r, this.f42957s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        if (!this.f42955q) {
            this.f42956r.m7248l(this.f42957s, false);
        }
        return C0900B.f3255a;
    }
}
