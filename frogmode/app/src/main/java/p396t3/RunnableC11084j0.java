package p396t3;

import android.os.Bundle;
import com.google.android.gms.internal.cast.AbstractC6577C;
import p028D1.C0548t;
import p246c3.C6483m;
import p301i6.AbstractC8303B0;
import p339m6.EnumC10198w;
import p339m6.InterfaceFutureC10167G;
import p339m6.RunnableC10201z;

/* renamed from: t3.j0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC11084j0 implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f47142m = 0;

    /* renamed from: n */
    public final /* synthetic */ C11096n0 f47143n;

    /* renamed from: o */
    public final /* synthetic */ C11122w f47144o;

    /* renamed from: p */
    public final /* synthetic */ String f47145p;

    /* renamed from: q */
    public final /* synthetic */ Bundle f47146q;

    public /* synthetic */ RunnableC11084j0(C11096n0 c11096n0, C11122w c11122w, String str, Bundle bundle) {
        this.f47143n = c11096n0;
        this.f47144o = c11122w;
        this.f47145p = str;
        this.f47146q = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        C11112s1 c11112s1;
        switch (this.f47142m) {
            case 0:
                C11096n0 c11096n0 = this.f47143n;
                C6483m c6483m = c11096n0.f47239t;
                c11096n0.f47236q.execute(new RunnableC11084j0(c11096n0, this.f47144o, this.f47145p, this.f47146q));
                break;
            default:
                this.f47143n.getClass();
                C11122w c11122w = this.f47144o;
                c11122w.m18390a1();
                InterfaceC11119v interfaceC11119v = c11122w.f47353o;
                AbstractC8303B0 it = (!interfaceC11119v.mo18156v() ? C11115t1.f47314b : interfaceC11119v.mo18080O0()).f47316a.iterator();
                while (true) {
                    boolean hasNext = it.hasNext();
                    str = this.f47145p;
                    if (hasNext) {
                        c11112s1 = (C11112s1) it.next();
                        if (c11112s1.f47302a != 0 || !c11112s1.f47303b.equals(str)) {
                        }
                    } else {
                        c11112s1 = null;
                    }
                }
                if (c11112s1 != null) {
                    c11122w.m18390a1();
                    C11115t1 mo18080O0 = !interfaceC11119v.mo18156v() ? C11115t1.f47314b : interfaceC11119v.mo18080O0();
                    mo18080O0.getClass();
                    if (mo18080O0.f47316a.contains(c11112s1)) {
                        C11112s1 c11112s12 = new C11112s1(str, this.f47146q);
                        Bundle bundle = Bundle.EMPTY;
                        c11122w.m18390a1();
                        InterfaceFutureC10167G mo18078N0 = interfaceC11119v.mo18156v() ? interfaceC11119v.mo18078N0(c11112s12) : AbstractC6577C.m11693F(new C11124w1(-100));
                        mo18078N0.mo11832c(new RunnableC10201z(mo18078N0, 0, new C0548t(str, false)), EnumC10198w.f43564m);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ RunnableC11084j0(C11096n0 c11096n0, C11120v0 c11120v0, String str, Bundle bundle, C11122w c11122w) {
        this.f47143n = c11096n0;
        this.f47145p = str;
        this.f47146q = bundle;
        this.f47144o = c11122w;
    }
}
