package p279g2;

import android.graphics.Bitmap;
import android.os.RemoteException;
import android.util.Pair;
import com.google.android.gms.internal.cast.AbstractC6577C;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import p003A2.C0034D;
import p003A2.C0039H;
import p003A2.C0064d0;
import p003A2.C0105y;
import p172U1.C4662M;
import p199X1.AbstractC5622e;
import p288h2.C7547h;
import p339m6.InterfaceFutureC10167G;
import p396t3.AbstractC11107r;
import p396t3.C11028L0;
import p396t3.C11060b0;
import p396t3.C11112s1;
import p396t3.C11114t0;
import p396t3.InterfaceC11026K0;
import p403u3.C11266L;
import p403u3.C11274U;

/* renamed from: g2.b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC7427b0 implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f30549m;

    /* renamed from: n */
    public final /* synthetic */ int f30550n;

    /* renamed from: o */
    public final /* synthetic */ Object f30551o;

    /* renamed from: p */
    public final /* synthetic */ Object f30552p;

    /* renamed from: q */
    public final /* synthetic */ Object f30553q;

    /* renamed from: r */
    public final /* synthetic */ Object f30554r;

    public /* synthetic */ RunnableC7427b0(Object obj, Object obj2, Object obj3, Object obj4, int i8, int i9) {
        this.f30549m = i9;
        this.f30551o = obj;
        this.f30552p = obj2;
        this.f30553q = obj3;
        this.f30554r = obj4;
        this.f30550n = i8;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmap;
        switch (this.f30549m) {
            case 0:
                C7547h c7547h = ((C7429c0) this.f30551o).f30558n.f30602h;
                Pair pair = (Pair) this.f30552p;
                c7547h.mo130e(((Integer) pair.first).intValue(), (C0039H) pair.second, (C0105y) this.f30553q, (C0034D) this.f30554r, this.f30550n);
                break;
            case 1:
                C11060b0 c11060b0 = (C11060b0) this.f30551o;
                c11060b0.getClass();
                int incrementAndGet = ((AtomicInteger) this.f30552p).incrementAndGet();
                List list = (List) this.f30553q;
                if (incrementAndGet == list.size()) {
                    int i8 = 0;
                    while (true) {
                        ArrayList arrayList = (ArrayList) this.f30554r;
                        if (i8 >= arrayList.size()) {
                            break;
                        } else {
                            InterfaceFutureC10167G interfaceFutureC10167G = (InterfaceFutureC10167G) arrayList.get(i8);
                            if (interfaceFutureC10167G != null) {
                                try {
                                    bitmap = (Bitmap) AbstractC6577C.m11691D(interfaceFutureC10167G);
                                } catch (CancellationException | ExecutionException e3) {
                                    AbstractC5622e.m9356c("MCImplLegacy", "Failed to get bitmap", e3);
                                }
                                c11060b0.f47038i.m13053a(AbstractC11107r.m18347g((C4662M) list.get(i8), bitmap), this.f30550n + i8);
                                i8++;
                            }
                            bitmap = null;
                            c11060b0.f47038i.m13053a(AbstractC11107r.m18347g((C4662M) list.get(i8), bitmap), this.f30550n + i8);
                            i8++;
                        }
                    }
                }
                break;
            default:
                InterfaceC11026K0 interfaceC11026K0 = (InterfaceC11026K0) this.f30554r;
                C11028L0 c11028l0 = (C11028L0) this.f30551o;
                if (!c11028l0.f46873h.m18003k()) {
                    boolean isActive = ((C11266L) c11028l0.f46877l.f47926n).f47904a.isActive();
                    C11112s1 c11112s1 = (C11112s1) this.f30552p;
                    int i9 = this.f30550n;
                    C11274U c11274u = (C11274U) this.f30553q;
                    if (!isActive) {
                        StringBuilder sb = new StringBuilder("Ignore incoming session command before initialization. command=");
                        sb.append(c11112s1 == null ? Integer.valueOf(i9) : c11112s1.f47303b);
                        sb.append(", pid=");
                        sb.append(c11274u.f47931a.f47933b);
                        AbstractC5622e.m9364k("MediaSessionLegacyStub", sb.toString());
                        break;
                    } else {
                        C11114t0 m18027a0 = c11028l0.m18027a0(c11274u);
                        C0064d0 c0064d0 = c11028l0.f46872g;
                        if (c11112s1 != null) {
                            if (!c0064d0.m196A(m18027a0, c11112s1)) {
                            }
                        } else if (!c0064d0.m230z(m18027a0, i9)) {
                        }
                        try {
                            interfaceC11026K0.mo88a(m18027a0);
                            break;
                        } catch (RemoteException e8) {
                            AbstractC5622e.m9365l("MediaSessionLegacyStub", "Exception in " + m18027a0, e8);
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ RunnableC7427b0(C11028L0 c11028l0, C11112s1 c11112s1, int i8, C11274U c11274u, InterfaceC11026K0 interfaceC11026K0) {
        this.f30549m = 2;
        this.f30551o = c11028l0;
        this.f30552p = c11112s1;
        this.f30550n = i8;
        this.f30553q = c11274u;
        this.f30554r = interfaceC11026K0;
    }
}
