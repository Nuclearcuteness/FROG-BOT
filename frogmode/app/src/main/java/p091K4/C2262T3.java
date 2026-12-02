package p091K4;

import java.util.concurrent.atomic.AtomicBoolean;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: K4.T3 */
/* loaded from: classes3.dex */
public final class C2262T3 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f8212q;

    /* renamed from: r */
    public final /* synthetic */ C2339Z2 f8213r;

    /* renamed from: s */
    public final /* synthetic */ AtomicBoolean f8214s;

    /* renamed from: t */
    public final /* synthetic */ C2382c4 f8215t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2262T3(C2339Z2 c2339z2, AtomicBoolean atomicBoolean, C2382c4 c2382c4, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f8213r = c2339z2;
        this.f8214s = atomicBoolean;
        this.f8215t = c2382c4;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2262T3) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C2262T3(this.f8213r, this.f8214s, this.f8215t, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f8212q;
        C2382c4 c2382c4 = this.f8215t;
        AtomicBoolean atomicBoolean = this.f8214s;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                C2339Z2 c2339z2 = this.f8213r;
                this.f8212q = 1;
                obj = c2339z2.mo350c(this);
                if (obj == enumC2975a) {
                    return enumC2975a;
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
            }
            return obj;
        } finally {
            C2382c4.m4536Y(atomicBoolean, c2382c4);
        }
    }
}
