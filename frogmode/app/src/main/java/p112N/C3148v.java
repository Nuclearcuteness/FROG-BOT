package p112N;

import com.google.android.gms.internal.cast.AbstractC6581D;
import p003A2.C0047P;
import p009B0.C0283N;
import p020C2.C0445e;
import p041E6.C0900B;
import p062H0.AbstractC1382g;
import p078J.InterfaceC1886u0;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;

/* renamed from: N.v */
/* loaded from: classes3.dex */
public final class C3148v extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f11277q;

    /* renamed from: r */
    public /* synthetic */ Object f11278r;

    /* renamed from: s */
    public final /* synthetic */ C0445e f11279s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC1886u0 f11280t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3148v(C0445e c0445e, InterfaceC1886u0 interfaceC1886u0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f11279s = c0445e;
        this.f11280t = interfaceC1886u0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C3148v) mo4m((InterfaceC2717d) obj2, (C0283N) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C3148v c3148v = new C3148v(this.f11279s, this.f11280t, interfaceC2717d);
        c3148v.f11278r = obj;
        return c3148v;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f11277q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C0283N c0283n = (C0283N) this.f11278r;
            c0283n.getClass();
            C3147u c3147u = new C3147u(this.f11279s, new C0047P(AbstractC1382g.m3016q(c0283n).f4648G), this.f11280t, null);
            this.f11277q = 1;
            if (AbstractC6581D.m11788m(c0283n, c3147u, this) == enumC2975a) {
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
