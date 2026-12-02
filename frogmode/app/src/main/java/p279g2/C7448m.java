package p279g2;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.support.v4.media.session.C6062z;
import java.util.ArrayList;
import p003A2.C0093s;
import p020C2.C0448h;
import p020C2.InterfaceC0447g;
import p055G2.C1227l;
import p055G2.C1230o;
import p055G2.InterfaceC1211S;
import p064H2.C1422b;
import p129P.AbstractC3489c;
import p176U5.C4803b;
import p181V1.InterfaceC4885h;
import p297i2.C7746B;
import p297i2.C7776z;
import p297i2.InterfaceC7760j;
import p370q2.C10692f;
import p387s2.C10875c;
import p387s2.InterfaceC10874b;
import p403u3.C11272S;

/* renamed from: g2.m */
/* loaded from: classes3.dex */
public class C7448m implements InterfaceC7473y0 {

    /* renamed from: a */
    public final Context f30672a;

    /* renamed from: b */
    public final C4803b f30673b;

    /* renamed from: c */
    public boolean f30674c;

    public C7448m(Context context) {
        this.f30672a = context;
        this.f30673b = new C4803b(context);
    }

    @Override // p279g2.InterfaceC7473y0
    /* renamed from: a */
    public final InterfaceC7461s0[] mo12944a(Handler handler, InterfaceC1211S interfaceC1211S, InterfaceC7760j interfaceC7760j, InterfaceC0447g interfaceC0447g, InterfaceC10874b interfaceC10874b) {
        ArrayList arrayList = new ArrayList();
        boolean z8 = this.f30674c;
        Context context = this.f30672a;
        C1227l c1227l = new C1227l(context);
        C4803b c4803b = this.f30673b;
        c1227l.f4210c = c4803b;
        c1227l.f4211d = 5000L;
        c1227l.f4212e = z8;
        c1227l.f4213f = handler;
        c1227l.f4214g = interfaceC1211S;
        c1227l.f4215h = 50;
        AbstractC3489c.m6426F(!c1227l.f4209b);
        Handler handler2 = c1227l.f4213f;
        AbstractC3489c.m6426F((handler2 == null && c1227l.f4214g == null) || !(handler2 == null || c1227l.f4214g == null));
        c1227l.f4209b = true;
        arrayList.add(new C1230o(c1227l));
        C0093s c0093s = new C0093s(context);
        AbstractC3489c.m6426F(!c0093s.f336a);
        c0093s.f336a = true;
        if (((C6062z) c0093s.f339d) == null) {
            c0093s.f339d = new C6062z(new InterfaceC4885h[0]);
        }
        if (((C11272S) c0093s.f342g) == null) {
            c0093s.f342g = new C11272S(context, 29);
        }
        arrayList.add(new C7746B(context, c4803b, this.f30674c, handler, interfaceC7760j, new C7776z(c0093s)));
        mo5932c(context, interfaceC0447g, handler.getLooper(), arrayList);
        Looper looper = handler.getLooper();
        arrayList.add(new C10875c(interfaceC10874b, looper));
        arrayList.add(new C10875c(interfaceC10874b, looper));
        arrayList.add(new C1422b());
        arrayList.add(new C10692f(new C4803b(context)));
        return (InterfaceC7461s0[]) arrayList.toArray(new InterfaceC7461s0[0]);
    }

    @Override // p279g2.InterfaceC7473y0
    /* renamed from: b */
    public final void mo12945b(InterfaceC7461s0 interfaceC7461s0) {
        interfaceC7461s0.mo5918i();
    }

    /* renamed from: c */
    public void mo5932c(Context context, InterfaceC0447g interfaceC0447g, Looper looper, ArrayList arrayList) {
        arrayList.add(new C0448h(interfaceC0447g, looper));
    }
}
