package p125O4;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;

/* renamed from: O4.O0 */
/* loaded from: classes3.dex */
public final class C3307O0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f11895q;

    /* renamed from: r */
    public /* synthetic */ int f11896r;

    /* renamed from: s */
    public final /* synthetic */ C3355a1 f11897s;

    /* renamed from: t */
    public final /* synthetic */ String f11898t;

    /* renamed from: u */
    public final /* synthetic */ String f11899u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5044e f11900v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3307O0(C3355a1 c3355a1, String str, String str2, InterfaceC5044e interfaceC5044e, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f11897s = c3355a1;
        this.f11898t = str;
        this.f11899u = str2;
        this.f11900v = interfaceC5044e;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C3307O0) mo4m((InterfaceC2717d) obj2, Integer.valueOf(((Number) obj).intValue()))).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C3307O0 c3307o0 = new C3307O0(this.f11897s, this.f11898t, this.f11899u, this.f11900v, interfaceC2717d);
        c3307o0.f11896r = ((Number) obj).intValue();
        return c3307o0;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f11895q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            int i9 = this.f11896r;
            C3365c1 c3365c1 = new C3365c1(this.f11898t, EnumC3360b1.f12108n, new Integer(i9), this.f11899u, null, 16);
            C3355a1 c3355a1 = C3355a1.f12085a;
            this.f11897s.getClass();
            C3355a1.m5980p(c3365c1);
            Integer num = new Integer(i9);
            this.f11895q = 1;
            if (this.f11900v.mo3i(num, this) == enumC2975a) {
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
