package p095L;

import android.os.SystemClock;
import android.view.KeyEvent;
import android.webkit.WebView;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.util.Iterator;
import java.util.Set;
import java.util.function.IntConsumer;
import p050F6.AbstractC1148q;
import p064H2.C1426f;
import p181V1.C4879b;
import p186V6.InterfaceC5042c;
import p188W.InterfaceC5122Z;
import p199X1.AbstractC5617G;
import p288h2.C7541b;
import p297i2.InterfaceC7760j;
import p300i5.AbstractC7979T1;
import p384s.C10826f;
import p396t3.C11046V;
import p396t3.C11130y1;
import p396t3.RunnableC11023J;

/* renamed from: L.h */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC2755h implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f9780m;

    /* renamed from: n */
    public final /* synthetic */ int f9781n;

    /* renamed from: o */
    public final /* synthetic */ Object f9782o;

    public /* synthetic */ RunnableC2755h(int i8, InterfaceC5122Z interfaceC5122Z) {
        this.f9780m = 4;
        this.f9781n = i8;
        this.f9782o = interfaceC5122Z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i8 = 1;
        int i9 = this.f9781n;
        Object obj = this.f9782o;
        switch (this.f9780m) {
            case 0:
                ((IntConsumer) obj).accept(i9);
                break;
            case 1:
                long uptimeMillis = SystemClock.uptimeMillis();
                Iterator it = AbstractC1148q.m2345h0(0, 1).iterator();
                while (it.hasNext()) {
                    ((WebView) obj).dispatchKeyEvent(new KeyEvent(uptimeMillis, uptimeMillis, ((Number) it.next()).intValue(), 61, 0, this.f9781n, -1, 0, 0, Secp256k1CFunctions.SECP256K1_CONTEXT_VERIFY));
                }
                break;
            case 2:
                ((C4879b) obj).f19486b.onAudioFocusChange(i9);
                break;
            case 3:
                C7541b c7541b = (C7541b) obj;
                c7541b.getClass();
                String str = AbstractC5617G.f22445a;
                ((InterfaceC7760j) c7541b.f31040n).mo8991m(i9);
                break;
            case 4:
                Set set = AbstractC7979T1.f33363a;
                ((InterfaceC5042c) ((InterfaceC5122Z) obj).getValue()).mo350c(Integer.valueOf(i9));
                break;
            case 5:
                ((C1426f) obj).m3121n(i9);
                break;
            default:
                Integer valueOf = Integer.valueOf(i9);
                C11046V c11046v = (C11046V) obj;
                C10826f c10826f = c11046v.f46955k;
                c10826f.remove(valueOf);
                C11130y1 c11130y1 = c11046v.f46957m;
                if (c11130y1 != null && c11130y1.f47383a.mo17987f() < 5 && c10826f.isEmpty()) {
                    c11046v.f46956l.postDelayed(new RunnableC11023J(c11046v, i8), 500L);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ RunnableC2755h(Object obj, int i8, int i9) {
        this.f9780m = i9;
        this.f9782o = obj;
        this.f9781n = i8;
    }
}
