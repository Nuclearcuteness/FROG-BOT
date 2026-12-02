package p329l5;

import android.content.Context;
import android.net.ConnectivityManager;
import com.google.android.gms.internal.cast.AbstractC6569A;
import p041E6.C0900B;
import p093K6.C2724k;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;
import p313j7.EnumC8943a;
import p320k5.C9193W1;
import p322k7.AbstractC9502Z;
import p322k7.C9507c;

/* renamed from: l5.A0 */
/* loaded from: classes3.dex */
public final class C9589A0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f40418q;

    /* renamed from: r */
    public final /* synthetic */ C9193W1 f40419r;

    /* renamed from: s */
    public final /* synthetic */ Context f40420s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f40421t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9589A0(C9193W1 c9193w1, Context context, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f40419r = c9193w1;
        this.f40420s = context;
        this.f40421t = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9589A0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9589A0(this.f40419r, this.f40420s, this.f40421t, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object obj2;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f40418q;
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5122Z interfaceC5122Z = this.f40421t;
        C9193W1 c9193w1 = this.f40419r;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            if (c9193w1.m15348p() == null) {
                interfaceC5122Z.setValue(Boolean.FALSE);
                return c0900b;
            }
            if (c9193w1.m15346n().isEmpty() && !((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
                Context context = this.f40420s;
                AbstractC5444k.m9025e(context);
                this.f40418q = 1;
                Object systemService = context.getSystemService("connectivity");
                AbstractC5444k.m9026f(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
                ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
                if (AbstractC6569A.m11627E(connectivityManager) || (obj2 = AbstractC9502Z.m15756j(new C9507c(new C9823a1(connectivityManager, null), C2724k.f9706m, -2, EnumC8943a.f37468m), this)) != enumC2975a) {
                    obj2 = c0900b;
                }
                if (obj2 == enumC2975a) {
                    return enumC2975a;
                }
            }
            return c0900b;
        }
        if (i8 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC4759u.m7881Y(obj);
        interfaceC5122Z.setValue(Boolean.TRUE);
        c9193w1.m15353w(true);
        return c0900b;
    }
}
