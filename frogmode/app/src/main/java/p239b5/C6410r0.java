package p239b5;

import android.app.Activity;
import p041E6.C0900B;
import p066H4.C1447I;
import p066H4.C1453f;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: b5.r0 */
/* loaded from: classes3.dex */
public final class C6410r0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f25874q;

    /* renamed from: r */
    public final /* synthetic */ Activity f25875r;

    /* renamed from: s */
    public final /* synthetic */ C1453f f25876s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6410r0(Activity activity, C1453f c1453f, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f25875r = activity;
        this.f25876s = c1453f;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C6410r0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C6410r0(this.f25875r, this.f25876s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f25874q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C1447I c1447i = C1447I.f5064a;
            C1453f c1453f = this.f25876s;
            this.f25874q = 1;
            if (c1447i.m3150k(this.f25875r, c1453f.f5078a, this) == enumC2975a) {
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
