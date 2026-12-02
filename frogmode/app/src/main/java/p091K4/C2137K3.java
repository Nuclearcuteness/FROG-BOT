package p091K4;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p304j$.util.concurrent.ConcurrentHashMap;

/* renamed from: K4.K3 */
/* loaded from: classes3.dex */
public final class C2137K3 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f7733q;

    /* renamed from: r */
    public final /* synthetic */ C2382c4 f7734r;

    /* renamed from: s */
    public final /* synthetic */ int f7735s;

    /* renamed from: t */
    public final /* synthetic */ ConcurrentHashMap f7736t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC7631D f7737u;

    /* renamed from: v */
    public final /* synthetic */ int f7738v;

    /* renamed from: w */
    public final /* synthetic */ ConcurrentHashMap f7739w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2137K3(C2382c4 c2382c4, int i8, ConcurrentHashMap concurrentHashMap, InterfaceC7631D interfaceC7631D, int i9, ConcurrentHashMap concurrentHashMap2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f7734r = c2382c4;
        this.f7735s = i8;
        this.f7736t = concurrentHashMap;
        this.f7737u = interfaceC7631D;
        this.f7738v = i9;
        this.f7739w = concurrentHashMap2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2137K3) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C2137K3(this.f7734r, this.f7735s, this.f7736t, this.f7737u, this.f7738v, this.f7739w, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f7733q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return obj;
        }
        AbstractC4759u.m7881Y(obj);
        InterfaceC7631D interfaceC7631D = this.f7737u;
        C2382c4 c2382c4 = this.f7734r;
        C2123J3 c2123j3 = new C2123J3(this.f7736t, interfaceC7631D, c2382c4, this.f7738v, this.f7739w, null);
        this.f7733q = 1;
        Object m4539b = C2382c4.m4539b(c2382c4, this.f7735s, c2123j3, this);
        return m4539b == enumC2975a ? enumC2975a : m4539b;
    }
}
