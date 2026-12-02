package p329l5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p193W4.C5359i2;
import p195W6.AbstractC5444k;
import p320k5.C9406s4;

/* renamed from: l5.k4 */
/* loaded from: classes3.dex */
public final class C9920k4 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public /* synthetic */ Object f42346q;

    /* renamed from: r */
    public final /* synthetic */ C5359i2 f42347r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9920k4(C5359i2 c5359i2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f42347r = c5359i2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9920k4) mo4m((InterfaceC2717d) obj2, (C9406s4) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C9920k4 c9920k4 = new C9920k4(this.f42347r, interfaceC2717d);
        c9920k4.f42346q = obj;
        return c9920k4;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        return Boolean.valueOf(!AbstractC5444k.m9023c(((C9406s4) this.f42346q).f39729a.f21756b, this.f42347r.f21756b));
    }
}
