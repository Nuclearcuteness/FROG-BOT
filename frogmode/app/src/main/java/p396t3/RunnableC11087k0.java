package p396t3;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.SparseBooleanArray;
import java.util.List;
import org.chromium.net.C10375b;
import p003A2.C0047P;
import p172U1.C4676a0;
import p172U1.C4707q;
import p279g2.C7472y;
import p304j$.util.Objects;
import p373q5.C10712i;
import p429x5.C11897g;
import p438y5.C12270g;
import p438y5.InterfaceC12267d;
import p447z5.C12463a;
import p447z5.InterfaceC12465c;

/* renamed from: t3.k0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC11087k0 implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f47149m;

    /* renamed from: n */
    public final /* synthetic */ int f47150n;

    /* renamed from: o */
    public final /* synthetic */ Object f47151o;

    /* renamed from: p */
    public final /* synthetic */ Object f47152p;

    /* renamed from: q */
    public final /* synthetic */ Object f47153q;

    public /* synthetic */ RunnableC11087k0(Object obj, int i8, Object obj2, Object obj3, int i9) {
        this.f47149m = i9;
        this.f47151o = obj;
        this.f47150n = i8;
        this.f47152p = obj2;
        this.f47153q = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f47149m) {
            case 0:
                C11096n0 c11096n0 = (C11096n0) this.f47151o;
                if (this.f47150n == c11096n0.f47240u) {
                    c11096n0.m18326h((C11120v0) this.f47152p, (C10375b) this.f47153q, c11096n0.m18323e(false));
                    return;
                }
                return;
            case 1:
                C11028L0 c11028l0 = (C11028L0) ((C0047P) this.f47151o).f107p;
                int i8 = this.f47150n;
                List list = (List) this.f47152p;
                if (i8 == -1) {
                    c11028l0.f46873h.f46807t.mo5727o0(list);
                } else {
                    c11028l0.f46873h.f46807t.mo5648A(i8, list);
                }
                C11008B0 c11008b0 = c11028l0.f46873h;
                SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
                sparseBooleanArray.append(20, true);
                c11008b0.m18009r((C11114t0) this.f47153q, new C4676a0(new C4707q(sparseBooleanArray)));
                return;
            default:
                C10712i c10712i = (C10712i) this.f47152p;
                int i9 = this.f47150n;
                Runnable runnable = (Runnable) this.f47153q;
                C11897g c11897g = (C11897g) this.f47151o;
                InterfaceC12465c interfaceC12465c = c11897g.f50293f;
                try {
                    try {
                        InterfaceC12267d interfaceC12267d = c11897g.f50290c;
                        Objects.requireNonNull(interfaceC12267d);
                        ((C12270g) interfaceC12465c).m19491l(new C11053Y0(8, interfaceC12267d));
                        NetworkInfo activeNetworkInfo = ((ConnectivityManager) c11897g.f50288a.getSystemService("connectivity")).getActiveNetworkInfo();
                        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                            ((C12270g) interfaceC12465c).m19491l(new C7472y(c11897g, c10712i, i9, 6));
                        } else {
                            c11897g.m19070a(c10712i, i9);
                        }
                    } catch (C12463a unused) {
                        c11897g.f50291d.m19069a(c10712i, i9 + 1, false);
                    }
                    runnable.run();
                    return;
                } catch (Throwable th) {
                    runnable.run();
                    throw th;
                }
        }
    }

    public /* synthetic */ RunnableC11087k0(C11897g c11897g, C10712i c10712i, int i8, Runnable runnable) {
        this.f47149m = 2;
        this.f47151o = c11897g;
        this.f47152p = c10712i;
        this.f47150n = i8;
        this.f47153q = runnable;
    }
}
