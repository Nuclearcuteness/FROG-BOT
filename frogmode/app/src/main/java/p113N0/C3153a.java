package p113N0;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: N0.a */
/* loaded from: classes3.dex */
public final class C3153a extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f11296q;

    /* renamed from: r */
    public final /* synthetic */ ScrollCaptureCallbackC3158f f11297r;

    /* renamed from: s */
    public final /* synthetic */ Runnable f11298s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3153a(ScrollCaptureCallbackC3158f scrollCaptureCallbackC3158f, Runnable runnable, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f11297r = scrollCaptureCallbackC3158f;
        this.f11298s = runnable;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C3153a) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C3153a(this.f11297r, this.f11298s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f11296q;
        ScrollCaptureCallbackC3158f scrollCaptureCallbackC3158f = this.f11297r;
        C0900B c0900b = C0900B.f3255a;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C3161i c3161i = scrollCaptureCallbackC3158f.f11324e;
            this.f11296q = 1;
            Object m5537b = c3161i.m5537b(0.0f - c3161i.f11331b, this);
            if (m5537b != enumC2975a) {
                m5537b = c0900b;
            }
            if (m5537b == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        C3163k c3163k = scrollCaptureCallbackC3158f.f11322c;
        c3163k.f11333a.setValue(Boolean.FALSE);
        this.f11298s.run();
        return c0900b;
    }
}
