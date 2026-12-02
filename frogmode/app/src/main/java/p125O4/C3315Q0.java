package p125O4;

import android.content.Context;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p322k7.AbstractC9502Z;

/* renamed from: O4.Q0 */
/* loaded from: classes3.dex */
public final class C3315Q0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f11923q;

    /* renamed from: r */
    public final /* synthetic */ Context f11924r;

    /* renamed from: s */
    public final /* synthetic */ String f11925s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3315Q0(InterfaceC2717d interfaceC2717d, Context context, String str) {
        super(2, interfaceC2717d);
        this.f11924r = context;
        this.f11925s = str;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C3315Q0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C3315Q0(interfaceC2717d, this.f11924r, this.f11925s);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f11923q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return obj;
        }
        AbstractC4759u.m7881Y(obj);
        C3267E0 c3267e0 = new C3267E0(C3467y0.f12539a.m6270k(this.f11924r), this.f11925s, 1);
        this.f11923q = 1;
        Object m15756j = AbstractC9502Z.m15756j(c3267e0, this);
        return m15756j == enumC2975a ? enumC2975a : m15756j;
    }
}
