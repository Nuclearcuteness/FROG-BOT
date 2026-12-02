package p320k5;

import java.util.LinkedHashMap;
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

/* renamed from: k5.l7 */
/* loaded from: classes3.dex */
public final class C9345l7 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f39365q;

    /* renamed from: r */
    public final /* synthetic */ LinkedHashMap f39366r;

    /* renamed from: s */
    public final /* synthetic */ C10730h f39367s;

    /* renamed from: t */
    public final /* synthetic */ ConcurrentHashMap f39368t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9345l7(LinkedHashMap linkedHashMap, C10730h c10730h, ConcurrentHashMap concurrentHashMap, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f39366r = linkedHashMap;
        this.f39367s = c10730h;
        this.f39368t = concurrentHashMap;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9345l7) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9345l7(this.f39366r, this.f39367s, this.f39368t, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f39365q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C9335k7 c9335k7 = new C9335k7(this.f39366r, this.f39367s, this.f39368t, null);
            this.f39365q = 1;
            if (AbstractC7635F.m13230k(c9335k7, this) == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        return C0900B.f3255a;
    }
}
