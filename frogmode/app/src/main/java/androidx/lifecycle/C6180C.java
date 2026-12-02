package androidx.lifecycle;

import android.os.Looper;
import java.util.Map;
import p034D7.RunnableC0642c;
import p129P.AbstractC3487a;
import p166T3.C4486B;
import p166T3.C4525z;
import p188W.AbstractC5147m;
import p367q.C10654b;
import p376r.C10736d;
import p376r.C10738f;

/* renamed from: androidx.lifecycle.C */
/* loaded from: classes.dex */
public class C6180C {

    /* renamed from: k */
    public static final Object f24774k = new Object();

    /* renamed from: a */
    public final Object f24775a;

    /* renamed from: b */
    public final C10738f f24776b;

    /* renamed from: c */
    public int f24777c;

    /* renamed from: d */
    public boolean f24778d;

    /* renamed from: e */
    public volatile Object f24779e;

    /* renamed from: f */
    public volatile Object f24780f;

    /* renamed from: g */
    public int f24781g;

    /* renamed from: h */
    public boolean f24782h;

    /* renamed from: i */
    public boolean f24783i;

    /* renamed from: j */
    public final RunnableC0642c f24784j;

    public C6180C(int i8) {
        C4525z c4525z = C4486B.f17373c;
        this.f24775a = new Object();
        this.f24776b = new C10738f();
        this.f24777c = 0;
        this.f24780f = f24774k;
        this.f24784j = new RunnableC0642c(4, this);
        this.f24779e = c4525z;
        this.f24781g = 0;
    }

    /* renamed from: a */
    public static void m10560a(String str) {
        C10654b.m17147y0().f45402a.getClass();
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException(AbstractC5147m.m8443n("Cannot invoke ", str, " on a background thread"));
        }
    }

    /* renamed from: b */
    public final void m10561b(C6179B c6179b) {
        if (this.f24782h) {
            this.f24783i = true;
            return;
        }
        this.f24782h = true;
        do {
            this.f24783i = false;
            if (c6179b != null) {
                if (c6179b.f24771b) {
                    int i8 = c6179b.f24772c;
                    int i9 = this.f24781g;
                    if (i8 < i9) {
                        c6179b.f24772c = i9;
                        c6179b.f24770a.m1063G(this.f24779e);
                    }
                }
                c6179b = null;
            } else {
                C10738f c10738f = this.f24776b;
                c10738f.getClass();
                C10736d c10736d = new C10736d(c10738f);
                c10738f.f45694o.put(c10736d, Boolean.FALSE);
                while (c10736d.hasNext()) {
                    C6179B c6179b2 = (C6179B) ((Map.Entry) c10736d.next()).getValue();
                    if (c6179b2.f24771b) {
                        int i10 = c6179b2.f24772c;
                        int i11 = this.f24781g;
                        if (i10 < i11) {
                            c6179b2.f24772c = i11;
                            c6179b2.f24770a.m1063G(this.f24779e);
                        }
                    }
                    if (this.f24783i) {
                        break;
                    }
                }
            }
        } while (this.f24783i);
        this.f24782h = false;
    }

    /* renamed from: c */
    public final void m10562c(AbstractC3487a abstractC3487a) {
        boolean z8;
        synchronized (this.f24775a) {
            z8 = this.f24780f == f24774k;
            this.f24780f = abstractC3487a;
        }
        if (z8) {
            C10654b.m17147y0().m17148z0(this.f24784j);
        }
    }

    /* renamed from: d */
    public final void m10563d(Object obj) {
        m10560a("setValue");
        this.f24781g++;
        this.f24779e = obj;
        m10561b(null);
    }

    public C6180C() {
        this.f24775a = new Object();
        this.f24776b = new C10738f();
        this.f24777c = 0;
        Object obj = f24774k;
        this.f24780f = obj;
        this.f24784j = new RunnableC0642c(4, this);
        this.f24779e = obj;
        this.f24781g = -1;
    }
}
