package p329l5;

import android.net.ConnectivityManager;
import android.net.NetworkRequest;
import com.google.android.gms.internal.cast.AbstractC6569A;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p129P.AbstractC3489c;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p313j7.C8959q;
import p313j7.InterfaceC8960r;

/* renamed from: l5.a1 */
/* loaded from: classes3.dex */
public final class C9823a1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f41718q;

    /* renamed from: r */
    public /* synthetic */ Object f41719r;

    /* renamed from: s */
    public final /* synthetic */ ConnectivityManager f41720s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9823a1(ConnectivityManager connectivityManager, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f41720s = connectivityManager;
    }

    /* renamed from: s */
    public static final void m16014s(InterfaceC8960r interfaceC8960r, ConnectivityManager connectivityManager) {
        if (AbstractC6569A.m11627E(connectivityManager)) {
            ((C8959q) interfaceC8960r).mo14943s(C0900B.f3255a);
        }
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9823a1) mo4m((InterfaceC2717d) obj2, (InterfaceC8960r) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C9823a1 c9823a1 = new C9823a1(this.f41720s, interfaceC2717d);
        c9823a1.f41719r = obj;
        return c9823a1;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f41718q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC8960r interfaceC8960r = (InterfaceC8960r) this.f41719r;
            ConnectivityManager connectivityManager = this.f41720s;
            C9813Z0 c9813z0 = new C9813Z0(interfaceC8960r, connectivityManager);
            connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addCapability(12).build(), c9813z0);
            m16014s(interfaceC8960r, connectivityManager);
            C9804Y0 c9804y0 = new C9804Y0(connectivityManager, 0, c9813z0);
            this.f41718q = 1;
            if (AbstractC3489c.m6483t(interfaceC8960r, c9804y0, this) == enumC2975a) {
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
