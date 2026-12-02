package p091K4;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p304j$.util.concurrent.ConcurrentHashMap;

/* renamed from: K4.N3 */
/* loaded from: classes3.dex */
public final class C2179N3 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f7933q;

    /* renamed from: r */
    public /* synthetic */ int f7934r;

    /* renamed from: s */
    public final /* synthetic */ ConcurrentHashMap f7935s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC7631D f7936t;

    /* renamed from: u */
    public final /* synthetic */ C2382c4 f7937u;

    /* renamed from: v */
    public final /* synthetic */ int f7938v;

    /* renamed from: w */
    public final /* synthetic */ ConcurrentHashMap f7939w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2179N3(ConcurrentHashMap concurrentHashMap, InterfaceC7631D interfaceC7631D, C2382c4 c2382c4, int i8, ConcurrentHashMap concurrentHashMap2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f7935s = concurrentHashMap;
        this.f7936t = interfaceC7631D;
        this.f7937u = c2382c4;
        this.f7938v = i8;
        this.f7939w = concurrentHashMap2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2179N3) mo4m((InterfaceC2717d) obj2, Integer.valueOf(((Number) obj).intValue()))).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C2179N3 c2179n3 = new C2179N3(this.f7935s, this.f7936t, this.f7937u, this.f7938v, this.f7939w, interfaceC2717d);
        c2179n3.f7934r = ((Number) obj).intValue();
        return c2179n3;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f7933q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return obj;
        }
        AbstractC4759u.m7881Y(obj);
        int i9 = this.f7934r;
        this.f7933q = 1;
        Object m4355u = C2207P3.m4355u(this.f7935s, this.f7936t, this.f7937u, this.f7938v, this.f7939w, "sub", i9, this);
        return m4355u == enumC2975a ? enumC2975a : m4355u;
    }
}
