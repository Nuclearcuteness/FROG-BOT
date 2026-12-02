package androidx.lifecycle;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p106M1.AbstractC2997b;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;

/* renamed from: androidx.lifecycle.q */
/* loaded from: classes.dex */
public final class C6224q extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public /* synthetic */ Object f24882q;

    /* renamed from: r */
    public final /* synthetic */ C6225r f24883r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6224q(C6225r c6225r, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f24883r = c6225r;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C6224q c6224q = (C6224q) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c6224q.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C6224q c6224q = new C6224q(this.f24883r, interfaceC2717d);
        c6224q.f24882q = obj;
        return c6224q;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f24882q;
        C6225r c6225r = this.f24883r;
        AbstractC2997b abstractC2997b = c6225r.f24884m;
        if (abstractC2997b.mo5283b().compareTo(EnumC6223p.f24877n) >= 0) {
            abstractC2997b.mo5282a(c6225r);
        } else {
            AbstractC7635F.m13227h(interfaceC7631D.mo3532l(), null);
        }
        return C0900B.f3255a;
    }
}
