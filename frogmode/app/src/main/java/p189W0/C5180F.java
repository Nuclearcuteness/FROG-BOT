package p189W0;

import android.graphics.Rect;
import android.view.Choreographer;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import p001A0.C0020b;
import p004A3.C0139m;
import p008B.C0208P;
import p041E6.EnumC0909h;
import p055G2.RunnableC1218c;
import p070I0.C1660z;
import p078J.C1798C;
import p137Q0.C3613I;
import p137Q0.C3616L;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p206Y.C5707d;
import p213Y6.AbstractC5779a;
import p247c4.C6491A;
import p350o0.C10334d;
import p442z0.AbstractC12295c;

/* renamed from: W0.F */
/* loaded from: classes.dex */
public final class C5180F implements InterfaceC5209w {

    /* renamed from: a */
    public final View f20879a;

    /* renamed from: b */
    public final C6491A f20880b;

    /* renamed from: c */
    public final ExecutorC5181G f20881c;

    /* renamed from: d */
    public boolean f20882d;

    /* renamed from: e */
    public AbstractC5445l f20883e;

    /* renamed from: f */
    public AbstractC5445l f20884f;

    /* renamed from: g */
    public C5176B f20885g;

    /* renamed from: h */
    public C5200n f20886h;

    /* renamed from: i */
    public final ArrayList f20887i;

    /* renamed from: j */
    public final Object f20888j;

    /* renamed from: k */
    public Rect f20889k;

    /* renamed from: l */
    public final C5192f f20890l;

    /* renamed from: m */
    public final C5707d f20891m;

    /* renamed from: n */
    public RunnableC1218c f20892n;

    public C5180F(View view, C1660z c1660z) {
        C6491A c6491a = new C6491A(view);
        ExecutorC5181G executorC5181G = new ExecutorC5181G(Choreographer.getInstance());
        this.f20879a = view;
        this.f20880b = c6491a;
        this.f20881c = executorC5181G;
        this.f20883e = C5191e.f20908p;
        this.f20884f = C5191e.f20909q;
        this.f20885g = new C5176B("", C3616L.f13119b, 4);
        this.f20886h = C5200n.f20940g;
        this.f20887i = new ArrayList();
        this.f20888j = AbstractC12295c.m19506A(EnumC0909h.f3266o, new C0020b(23, this));
        this.f20890l = new C5192f(c1660z, c6491a);
        this.f20891m = new C5707d(new EnumC5178D[16]);
    }

    @Override // p189W0.InterfaceC5209w
    /* renamed from: a */
    public final void mo4929a(C5176B c5176b, InterfaceC5207u interfaceC5207u, C3613I c3613i, C0208P c0208p, C10334d c10334d, C10334d c10334d2) {
        C5192f c5192f = this.f20890l;
        synchronized (c5192f.f20913c) {
            try {
                c5192f.f20920j = c5176b;
                c5192f.f20922l = interfaceC5207u;
                c5192f.f20921k = c3613i;
                c5192f.f20923m = c0208p;
                c5192f.f20924n = c10334d;
                c5192f.f20925o = c10334d2;
                if (!c5192f.f20915e) {
                    if (c5192f.f20914d) {
                    }
                }
                c5192f.m8675a();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p189W0.InterfaceC5209w
    /* renamed from: b */
    public final void mo4930b(C10334d c10334d) {
        Rect rect;
        this.f20889k = new Rect(AbstractC5779a.m9570M(c10334d.f44135a), AbstractC5779a.m9570M(c10334d.f44136b), AbstractC5779a.m9570M(c10334d.f44137c), AbstractC5779a.m9570M(c10334d.f44138d));
        if (!this.f20887i.isEmpty() || (rect = this.f20889k) == null) {
            return;
        }
        this.f20879a.requestRectangleOnScreen(new Rect(rect));
    }

    /* JADX WARN: Type inference failed for: r10v14, types: [E6.g, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v6, types: [E6.g, java.lang.Object] */
    @Override // p189W0.InterfaceC5209w
    /* renamed from: c */
    public final void mo4931c(C5176B c5176b, C5176B c5176b2) {
        boolean z8 = (C3616L.m6716a(this.f20885g.f20868b, c5176b2.f20868b) && AbstractC5444k.m9023c(this.f20885g.f20869c, c5176b2.f20869c)) ? false : true;
        this.f20885g = c5176b2;
        int size = this.f20887i.size();
        for (int i8 = 0; i8 < size; i8++) {
            InputConnectionC5210x inputConnectionC5210x = (InputConnectionC5210x) ((WeakReference) this.f20887i.get(i8)).get();
            if (inputConnectionC5210x != null) {
                inputConnectionC5210x.m8693d(c5176b2);
            }
        }
        C5192f c5192f = this.f20890l;
        synchronized (c5192f.f20913c) {
            c5192f.f20920j = null;
            c5192f.f20922l = null;
            c5192f.f20921k = null;
            c5192f.f20923m = C5190d.f20903o;
            c5192f.f20924n = null;
            c5192f.f20925o = null;
        }
        if (AbstractC5444k.m9023c(c5176b, c5176b2)) {
            if (z8) {
                C6491A c6491a = this.f20880b;
                int m6720e = C3616L.m6720e(c5176b2.f20868b);
                int m6719d = C3616L.m6719d(c5176b2.f20868b);
                C3616L c3616l = this.f20885g.f20869c;
                int m6720e2 = c3616l != null ? C3616L.m6720e(c3616l.f13121a) : -1;
                C3616L c3616l2 = this.f20885g.f20869c;
                ((InputMethodManager) c6491a.f26215o.getValue()).updateSelection((View) c6491a.f26214n, m6720e, m6719d, m6720e2, c3616l2 != null ? C3616L.m6719d(c3616l2.f13121a) : -1);
                return;
            }
            return;
        }
        if (c5176b != null && (!AbstractC5444k.m9023c(c5176b.f20867a.f13147m, c5176b2.f20867a.f13147m) || (C3616L.m6716a(c5176b.f20868b, c5176b2.f20868b) && !AbstractC5444k.m9023c(c5176b.f20869c, c5176b2.f20869c)))) {
            C6491A c6491a2 = this.f20880b;
            ((InputMethodManager) c6491a2.f26215o.getValue()).restartInput((View) c6491a2.f26214n);
            return;
        }
        int size2 = this.f20887i.size();
        for (int i9 = 0; i9 < size2; i9++) {
            InputConnectionC5210x inputConnectionC5210x2 = (InputConnectionC5210x) ((WeakReference) this.f20887i.get(i9)).get();
            if (inputConnectionC5210x2 != null) {
                inputConnectionC5210x2.m8694e(this.f20885g, this.f20880b);
            }
        }
    }

    @Override // p189W0.InterfaceC5209w
    /* renamed from: d */
    public final void mo4932d() {
        m8671i(EnumC5178D.f20872m);
    }

    @Override // p189W0.InterfaceC5209w
    /* renamed from: e */
    public final void mo4933e() {
        m8671i(EnumC5178D.f20874o);
    }

    @Override // p189W0.InterfaceC5209w
    /* renamed from: f */
    public final void mo4934f(C5176B c5176b, C5200n c5200n, C0139m c0139m, C1798C c1798c) {
        this.f20882d = true;
        this.f20885g = c5176b;
        this.f20886h = c5200n;
        this.f20883e = c0139m;
        this.f20884f = c1798c;
        m8671i(EnumC5178D.f20872m);
    }

    @Override // p189W0.InterfaceC5209w
    /* renamed from: g */
    public final void mo4935g() {
        m8671i(EnumC5178D.f20875p);
    }

    @Override // p189W0.InterfaceC5209w
    /* renamed from: h */
    public final void mo4936h() {
        this.f20882d = false;
        this.f20883e = C5190d.f20904p;
        this.f20884f = C5190d.f20905q;
        this.f20889k = null;
        m8671i(EnumC5178D.f20873n);
    }

    /* renamed from: i */
    public final void m8671i(EnumC5178D enumC5178D) {
        this.f20891m.m9502b(enumC5178D);
        if (this.f20892n == null) {
            RunnableC1218c runnableC1218c = new RunnableC1218c(9, this);
            this.f20881c.execute(runnableC1218c);
            this.f20892n = runnableC1218c;
        }
    }
}
