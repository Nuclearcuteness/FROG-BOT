package p125O4;

import android.content.Context;
import p041E6.C0900B;
import p041E6.C0907f;
import p078J.C1862i0;
import p093K6.InterfaceC2717d;
import p100L4.C2880c2;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p236b2.C6336v;
import p293h7.InterfaceC7631D;
import p322k7.C9497U;
import p322k7.C9528m0;

/* renamed from: O4.U1 */
/* loaded from: classes3.dex */
public final class C3331U1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f11974q;

    /* renamed from: r */
    public final /* synthetic */ Context f11975r;

    /* renamed from: s */
    public final /* synthetic */ C6336v f11976s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3331U1(Context context, C6336v c6336v, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f11975r = context;
        this.f11976s = c6336v;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        ((C3331U1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
        return EnumC2975a.f10724m;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C3331U1(this.f11975r, this.f11976s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f11974q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            throw new C0907f();
        }
        AbstractC4759u.m7881Y(obj);
        C9497U c9497u = C2880c2.f10186V0;
        C1862i0 c1862i0 = new C1862i0(this.f11975r, 2, this.f11976s);
        this.f11974q = 1;
        ((C9528m0) c9497u.f40064m).mo5838b(c1862i0, this);
        return enumC2975a;
    }
}
