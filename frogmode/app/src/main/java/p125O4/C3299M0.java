package p125O4;

import android.content.Context;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p095L.C2749b;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p244c1.AbstractC6453h;
import p293h7.InterfaceC7631D;
import p322k7.AbstractC9502Z;
import p322k7.C9497U;
import p322k7.InterfaceC9517h;

/* renamed from: O4.M0 */
/* loaded from: classes.dex */
public final class C3299M0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f11853q;

    /* renamed from: r */
    public final /* synthetic */ Context f11854r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3299M0(Context context, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f11854r = context;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C3299M0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C3299M0(this.f11854r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        int i8 = 1;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i9 = this.f11853q;
        if (i9 == 0) {
            AbstractC4759u.m7881Y(obj);
            C9497U c9497u = AbstractC3441r2.f12433b;
            C3467y0 c3467y0 = C3467y0.f12539a;
            Context context = this.f11854r;
            AbstractC5444k.m9025e(context);
            C9497U m6270k = c3467y0.m6270k(context);
            C3355a1 c3355a1 = C3355a1.f12085a;
            InterfaceC9517h m15754h = AbstractC9502Z.m15754h(AbstractC6453h.m11095o(c9497u, AbstractC9502Z.m15754h(new C3295L0(m6270k)), new C3279H0()));
            C2749b c2749b = new C2749b(i8, context);
            this.f11853q = 1;
            if (m15754h.mo5838b(c2749b, this) == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        return C0900B.f3255a;
    }
}
