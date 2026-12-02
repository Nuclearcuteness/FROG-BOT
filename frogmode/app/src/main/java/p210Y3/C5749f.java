package p210Y3;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.os.Build;
import java.util.LinkedHashMap;
import p017C.C0399L;
import p041E6.C0900B;
import p062H0.C1355K;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p129P.AbstractC3489c;
import p166T3.C4503d;
import p166T3.C4521v;
import p174U3.AbstractC4759u;
import p184V4.C5000n1;
import p186V6.InterfaceC5044e;
import p195W6.C5453t;
import p266e7.AbstractC7056w;
import p293h7.AbstractC7635F;
import p313j7.C8959q;
import p313j7.InterfaceC8960r;

/* renamed from: Y3.f */
/* loaded from: classes3.dex */
public final class C5749f extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f22762q;

    /* renamed from: r */
    public /* synthetic */ Object f22763r;

    /* renamed from: s */
    public final /* synthetic */ C4503d f22764s;

    /* renamed from: t */
    public final /* synthetic */ C5750g f22765t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5749f(C4503d c4503d, C5750g c5750g, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f22764s = c4503d;
        this.f22765t = c5750g;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5749f) mo4m((InterfaceC2717d) obj2, (InterfaceC8960r) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C5749f c5749f = new C5749f(this.f22764s, this.f22765t, interfaceC2717d);
        c5749f.f22763r = obj;
        return c5749f;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        C1355K c1355k;
        Network activeNetwork;
        NetworkCapabilities networkCapabilities;
        boolean canBeSatisfiedBy;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f22762q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC8960r interfaceC8960r = (InterfaceC8960r) this.f22763r;
            NetworkRequest networkRequest = this.f22764s.f17437b.f27382a;
            if (networkRequest == null) {
                C8959q c8959q = (C8959q) interfaceC8960r;
                c8959q.getClass();
                c8959q.mo14934j(null);
                return C0900B.f3255a;
            }
            C5000n1 c5000n1 = new C5000n1(AbstractC7635F.m13243x(interfaceC8960r, null, null, new C5748e(this.f22765t, interfaceC8960r, null), 3), 8, interfaceC8960r);
            if (Build.VERSION.SDK_INT >= 30) {
                C5753j c5753j = C5753j.f22771a;
                ConnectivityManager connectivityManager = this.f22765t.f22766a;
                c5753j.getClass();
                synchronized (C5753j.f22772b) {
                    try {
                        LinkedHashMap linkedHashMap = C5753j.f22773c;
                        boolean isEmpty = linkedHashMap.isEmpty();
                        linkedHashMap.put(c5000n1, networkRequest);
                        if (isEmpty) {
                            C4521v.m7575e().m7577a(AbstractC5757n.f22783a, "NetworkRequestConstraintController register shared callback");
                            connectivityManager.registerDefaultNetworkCallback(c5753j);
                        }
                        C4521v.m7575e().m7577a(AbstractC5757n.f22783a, "NetworkRequestConstraintController send initial capabilities");
                        if (C5753j.f22775e) {
                            networkCapabilities = C5753j.f22774d;
                        } else {
                            activeNetwork = connectivityManager.getActiveNetwork();
                            networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
                            C5753j.f22774d = networkCapabilities;
                            C5753j.f22775e = true;
                        }
                        canBeSatisfiedBy = networkRequest.canBeSatisfiedBy(networkCapabilities);
                        c5000n1.mo350c(canBeSatisfiedBy ? C5744a.f22754a : new C5745b(7));
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                c1355k = new C1355K(c5000n1, connectivityManager, c5753j, 5);
            } else {
                int i9 = C5747d.f22756c;
                ConnectivityManager connectivityManager2 = this.f22765t.f22766a;
                C5747d c5747d = new C5747d(c5000n1);
                C5453t c5453t = new C5453t();
                try {
                    C4521v.m7575e().m7577a(AbstractC5757n.f22783a, "NetworkRequestConstraintController register callback");
                    connectivityManager2.registerNetworkCallback(networkRequest, c5747d);
                    c5453t.f22109m = true;
                } catch (RuntimeException e3) {
                    if (!AbstractC7056w.m12383A0(e3.getClass().getName(), "TooManyRequestsException", false)) {
                        throw e3;
                    }
                    C4521v.m7575e().m7578b(AbstractC5757n.f22783a, "NetworkRequestConstraintController couldn't register callback", e3);
                    c5000n1.mo350c(new C5745b(7));
                }
                c1355k = new C1355K(c5453t, connectivityManager2, c5747d, 4);
            }
            C0399L c0399l = new C0399L(c1355k);
            this.f22762q = 1;
            if (AbstractC3489c.m6483t(interfaceC8960r, c0399l, this) == enumC2975a) {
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
