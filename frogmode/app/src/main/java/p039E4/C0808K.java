package p039E4;

import android.content.Context;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;
import p304j$.util.concurrent.ConcurrentHashMap;

/* renamed from: E4.K */
/* loaded from: classes3.dex */
public final class C0808K extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ C0799B f2895q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0808K(C0799B c0799b, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f2895q = c0799b;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C0808K c0808k = (C0808K) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c0808k.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C0808K(this.f2895q, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        ConcurrentHashMap concurrentHashMap = AbstractC0836g0.f2994a;
        Context context = C0812O.f2916d;
        if (context != null) {
            AbstractC0836g0.m1889a(context, this.f2895q.f2861a);
            return C0900B.f3255a;
        }
        AbstractC5444k.m9032l("appContext");
        throw null;
    }
}
