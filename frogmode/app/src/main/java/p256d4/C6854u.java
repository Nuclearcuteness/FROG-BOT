package p256d4;

import java.util.HashMap;
import p009B0.C0307x;
import p166T3.C4521v;
import p247c4.C6503l;

/* renamed from: d4.u */
/* loaded from: classes3.dex */
public final class C6854u {

    /* renamed from: e */
    public static final String f27407e = C4521v.m7576g("WorkTimer");

    /* renamed from: a */
    public final C0307x f27408a;

    /* renamed from: b */
    public final HashMap f27409b = new HashMap();

    /* renamed from: c */
    public final HashMap f27410c = new HashMap();

    /* renamed from: d */
    public final Object f27411d = new Object();

    public C6854u(C0307x c0307x) {
        this.f27408a = c0307x;
    }

    /* renamed from: a */
    public final void m12167a(C6503l c6503l) {
        synchronized (this.f27411d) {
            try {
                if (((RunnableC6853t) this.f27409b.remove(c6503l)) != null) {
                    C4521v.m7575e().m7577a(f27407e, "Stopping timer for " + c6503l);
                    this.f27410c.remove(c6503l);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
