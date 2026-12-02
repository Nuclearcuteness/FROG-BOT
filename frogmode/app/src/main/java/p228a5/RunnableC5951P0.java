package p228a5;

import android.os.SystemClock;
import android.util.Pair;
import android.webkit.WebView;
import java.io.IOException;
import java.util.LinkedHashMap;
import p003A2.C0034D;
import p003A2.C0039H;
import p003A2.C0105y;
import p050F6.AbstractC1154w;
import p091K4.C2620t4;
import p109M4.C3057n0;
import p188W.C5136g0;
import p188W.InterfaceC5122Z;
import p266e7.AbstractC7049p;
import p279g2.C7429c0;
import p288h2.C7547h;
import p300i5.AbstractC7979T1;

/* renamed from: a5.P0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC5951P0 implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f23557m = 0;

    /* renamed from: n */
    public final /* synthetic */ boolean f23558n;

    /* renamed from: o */
    public final /* synthetic */ Object f23559o;

    /* renamed from: p */
    public final /* synthetic */ Object f23560p;

    /* renamed from: q */
    public final /* synthetic */ Object f23561q;

    /* renamed from: r */
    public final /* synthetic */ Object f23562r;

    /* renamed from: s */
    public final /* synthetic */ Object f23563s;

    public /* synthetic */ RunnableC5951P0(C5953Q0 c5953q0, String str, boolean z8, String str2, String str3, String str4) {
        this.f23559o = c5953q0;
        this.f23560p = str;
        this.f23558n = z8;
        this.f23561q = str2;
        this.f23562r = str3;
        this.f23563s = str4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f23557m) {
            case 0:
                C5953Q0 c5953q0 = (C5953Q0) this.f23559o;
                if (c5953q0.f23566a.isAttachedToWindow()) {
                    C3057n0 c3057n0 = C3057n0.f11008a;
                    StringBuilder sb = new StringBuilder("TV OAuth editor opened type=");
                    String str = (String) this.f23560p;
                    sb.append(str);
                    sb.append(" hasNext=");
                    boolean z8 = this.f23558n;
                    sb.append(z8);
                    c3057n0.m5415e(sb.toString());
                    c5953q0.f23567b.mo350c(new C5973a1((String) this.f23561q, (String) this.f23562r, str, (String) this.f23563s, z8));
                    break;
                }
                break;
            case 1:
                C7547h c7547h = ((C7429c0) this.f23559o).f30558n.f30602h;
                Pair pair = (Pair) this.f23560p;
                c7547h.mo131g(((Integer) pair.first).intValue(), (C0039H) pair.second, (C0105y) this.f23561q, (C0034D) this.f23562r, (IOException) this.f23563s, this.f23558n);
                break;
            default:
                long elapsedRealtime = SystemClock.elapsedRealtime();
                LinkedHashMap linkedHashMap = (LinkedHashMap) this.f23559o;
                AbstractC1154w.m2365z0(linkedHashMap.entrySet(), new C2620t4(14, elapsedRealtime));
                boolean z9 = this.f23558n;
                String str2 = (String) this.f23560p;
                if (z9 && linkedHashMap.size() < 32) {
                    linkedHashMap.put(AbstractC7049p.m12332D1(80, str2), Long.valueOf(elapsedRealtime));
                } else if (!z9) {
                    linkedHashMap.remove(AbstractC7049p.m12332D1(80, str2));
                }
                boolean isEmpty = linkedHashMap.isEmpty();
                boolean z10 = !isEmpty;
                C5136g0 c5136g0 = (C5136g0) this.f23561q;
                if (z10 != AbstractC7979T1.m13634n(c5136g0)) {
                    C3057n0.f11008a.m5415e("EmbedWebView resume dialog visible=" + z10 + " inputOwner=" + (!isEmpty ? "page" : "app"));
                    c5136g0.setValue(Boolean.valueOf(z10));
                    if (!isEmpty) {
                        ((C5136g0) this.f23562r).setValue(Boolean.FALSE);
                        WebView webView = (WebView) ((InterfaceC5122Z) this.f23563s).getValue();
                        if (webView != null) {
                            webView.requestFocus();
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ RunnableC5951P0(C7429c0 c7429c0, Pair pair, C0105y c0105y, C0034D c0034d, IOException iOException, boolean z8) {
        this.f23559o = c7429c0;
        this.f23560p = pair;
        this.f23561q = c0105y;
        this.f23562r = c0034d;
        this.f23563s = iOException;
        this.f23558n = z8;
    }

    public /* synthetic */ RunnableC5951P0(LinkedHashMap linkedHashMap, boolean z8, String str, C5136g0 c5136g0, C5136g0 c5136g02, InterfaceC5122Z interfaceC5122Z) {
        this.f23559o = linkedHashMap;
        this.f23558n = z8;
        this.f23560p = str;
        this.f23561q = c5136g0;
        this.f23562r = c5136g02;
        this.f23563s = interfaceC5122Z;
    }
}
