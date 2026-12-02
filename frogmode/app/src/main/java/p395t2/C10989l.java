package p395t2;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import p060G7.C1340h;
import p125O4.C3424o0;
import p199X1.AbstractC5617G;
import p216Z1.InterfaceC5786a;
import p236b2.C6319e;
import p236b2.C6336v;
import p247c4.C6491A;
import p418w2.C11723c;

/* renamed from: t2.l */
/* loaded from: classes.dex */
public final class C10989l {

    /* renamed from: o */
    public static final C11723c f46698o = new C11723c(1);

    /* renamed from: a */
    public final Context f46699a;

    /* renamed from: b */
    public final C10978a f46700b;

    /* renamed from: c */
    public final HandlerC10986i f46701c;

    /* renamed from: d */
    public final C3424o0 f46702d;

    /* renamed from: e */
    public final CopyOnWriteArraySet f46703e;

    /* renamed from: f */
    public int f46704f;

    /* renamed from: g */
    public int f46705g;

    /* renamed from: h */
    public boolean f46706h;

    /* renamed from: i */
    public boolean f46707i;

    /* renamed from: j */
    public int f46708j;

    /* renamed from: k */
    public int f46709k;

    /* renamed from: l */
    public boolean f46710l;

    /* renamed from: m */
    public List f46711m;

    /* renamed from: n */
    public C1340h f46712n;

    public C10989l(Context context, InterfaceC5786a interfaceC5786a, C6336v c6336v, C3424o0 c3424o0, Executor executor) {
        C10978a c10978a = new C10978a(interfaceC5786a);
        C6319e c6319e = new C6319e();
        c6319e.f25517m = c6336v;
        c6319e.f25519o = c3424o0;
        C6491A c6491a = new C6491A(c6319e, executor);
        this.f46699a = context.getApplicationContext();
        this.f46700b = c10978a;
        this.f46708j = 3;
        this.f46707i = true;
        this.f46711m = Collections.EMPTY_LIST;
        this.f46703e = new CopyOnWriteArraySet();
        Handler m9309o = AbstractC5617G.m9309o(new Handler.Callback() { // from class: t2.g
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                C10989l c10989l = C10989l.this;
                c10989l.getClass();
                int i8 = message.what;
                CopyOnWriteArraySet copyOnWriteArraySet = c10989l.f46703e;
                if (i8 == 1) {
                    List list = (List) message.obj;
                    c10989l.f46706h = true;
                    c10989l.f46711m = Collections.unmodifiableList(list);
                    boolean m17967e = c10989l.m17967e();
                    Iterator it = copyOnWriteArraySet.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC10987j) it.next()).mo6235c(c10989l);
                    }
                    if (m17967e) {
                        c10989l.m17963a();
                    }
                } else if (i8 == 2) {
                    int i9 = message.arg1;
                    int i10 = message.arg2;
                    int i11 = c10989l.f46704f - i9;
                    c10989l.f46704f = i11;
                    c10989l.f46705g = i10;
                    if (i10 != 0 || i11 != 0) {
                        return true;
                    }
                    Iterator it2 = copyOnWriteArraySet.iterator();
                    while (it2.hasNext()) {
                        ((InterfaceC10987j) it2.next()).mo6236d();
                    }
                } else {
                    if (i8 != 3) {
                        throw new IllegalStateException();
                    }
                    C10985h c10985h = (C10985h) message.obj;
                    c10989l.f46711m = Collections.unmodifiableList(c10985h.f46675c);
                    boolean m17967e2 = c10989l.m17967e();
                    boolean z8 = c10985h.f46674b;
                    C10979b c10979b = c10985h.f46673a;
                    if (z8) {
                        Iterator it3 = copyOnWriteArraySet.iterator();
                        while (it3.hasNext()) {
                            ((InterfaceC10987j) it3.next()).mo6237e(c10989l, c10979b);
                        }
                    } else {
                        Iterator it4 = copyOnWriteArraySet.iterator();
                        while (it4.hasNext()) {
                            ((InterfaceC10987j) it4.next()).mo6234b(c10989l, c10979b, c10985h.f46676d);
                        }
                    }
                    if (m17967e2) {
                        c10989l.m17963a();
                        return true;
                    }
                }
                return true;
            }
        });
        HandlerThread handlerThread = new HandlerThread("ExoPlayer:DownloadManager");
        handlerThread.start();
        HandlerC10986i handlerC10986i = new HandlerC10986i(handlerThread, c10978a, c6491a, m9309o, this.f46708j, this.f46707i);
        this.f46701c = handlerC10986i;
        C3424o0 c3424o02 = new C3424o0(5, this);
        this.f46702d = c3424o02;
        C1340h c1340h = new C1340h(context, c3424o02, f46698o);
        this.f46712n = c1340h;
        int m2820k = c1340h.m2820k();
        this.f46709k = m2820k;
        this.f46704f = 1;
        handlerC10986i.obtainMessage(1, m2820k, 0).sendToTarget();
    }

    /* renamed from: a */
    public final void m17963a() {
        Iterator it = this.f46703e.iterator();
        while (it.hasNext()) {
            ((InterfaceC10987j) it.next()).mo6238f(this, this.f46710l);
        }
    }

    /* renamed from: b */
    public final void m17964b(C1340h c1340h, int i8) {
        Object obj = c1340h.f4621d;
        if (this.f46709k != i8) {
            this.f46709k = i8;
            this.f46704f++;
            this.f46701c.obtainMessage(3, i8, 0).sendToTarget();
        }
        boolean m17967e = m17967e();
        Iterator it = this.f46703e.iterator();
        while (it.hasNext()) {
            ((InterfaceC10987j) it.next()).mo6233a();
        }
        if (m17967e) {
            m17963a();
        }
    }

    /* renamed from: c */
    public final void m17965c(boolean z8) {
        if (this.f46707i == z8) {
            return;
        }
        this.f46707i = z8;
        this.f46704f++;
        this.f46701c.obtainMessage(2, z8 ? 1 : 0, 0).sendToTarget();
        boolean m17967e = m17967e();
        Iterator it = this.f46703e.iterator();
        while (it.hasNext()) {
            ((InterfaceC10987j) it.next()).getClass();
        }
        if (m17967e) {
            m17963a();
        }
    }

    /* renamed from: d */
    public final void m17966d(int i8, String str) {
        this.f46704f++;
        this.f46701c.obtainMessage(4, i8, 0, str).sendToTarget();
    }

    /* renamed from: e */
    public final boolean m17967e() {
        boolean z8;
        if (!this.f46707i && this.f46709k != 0) {
            for (int i8 = 0; i8 < this.f46711m.size(); i8++) {
                if (((C10979b) this.f46711m.get(i8)).f46638b == 0) {
                    z8 = true;
                    break;
                }
            }
        }
        z8 = false;
        boolean z9 = this.f46710l != z8;
        this.f46710l = z8;
        return z9;
    }
}
