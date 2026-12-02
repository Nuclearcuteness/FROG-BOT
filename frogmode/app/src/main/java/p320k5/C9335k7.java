package p320k5;

import java.util.LinkedHashMap;
import java.util.Map;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p304j$.util.concurrent.ConcurrentHashMap;
import p375q7.C10730h;

/* renamed from: k5.k7 */
/* loaded from: classes3.dex */
public final class C9335k7 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public /* synthetic */ Object f39323q;

    /* renamed from: r */
    public final /* synthetic */ LinkedHashMap f39324r;

    /* renamed from: s */
    public final /* synthetic */ C10730h f39325s;

    /* renamed from: t */
    public final /* synthetic */ ConcurrentHashMap f39326t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9335k7(LinkedHashMap linkedHashMap, C10730h c10730h, ConcurrentHashMap concurrentHashMap, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f39324r = linkedHashMap;
        this.f39325s = c10730h;
        this.f39326t = concurrentHashMap;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C9335k7 c9335k7 = (C9335k7) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c9335k7.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C9335k7 c9335k7 = new C9335k7(this.f39324r, this.f39325s, this.f39326t, interfaceC2717d);
        c9335k7.f39323q = obj;
        return c9335k7;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f39323q;
        for (Map.Entry entry : this.f39324r.entrySet()) {
            C9370o4 c9370o4 = (C9370o4) entry.getKey();
            C9361n4 c9361n4 = (C9361n4) entry.getValue();
            if (c9361n4 == null || !c9361n4.f39479b) {
                AbstractC7635F.m13243x(interfaceC7631D, null, null, new C9325j7(this.f39325s, c9370o4, this.f39326t, null), 3);
            }
        }
        return C0900B.f3255a;
    }
}
