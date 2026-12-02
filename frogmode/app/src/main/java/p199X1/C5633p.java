package p199X1;

import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import p011B2.C0320d;
import p172U1.C4707q;
import p270f2.RunnableC7125f0;
import p279g2.C7452o;
import p288h2.C7541b;
import p395t2.C10982e;
import p395t2.C10983f;
import p396t3.C11046V;
import p396t3.C11057a0;
import p396t3.C11060b0;
import p411v3.AbstractC11491a0;
import p411v3.C11478N;
import p411v3.C11499e0;
import p411v3.C11515m0;

/* renamed from: X1.p */
/* loaded from: classes3.dex */
public final /* synthetic */ class C5633p implements Handler.Callback {

    /* renamed from: m */
    public final /* synthetic */ int f22505m;

    /* renamed from: n */
    public final /* synthetic */ Object f22506n;

    public /* synthetic */ C5633p(int i8, Object obj) {
        this.f22505m = i8;
        this.f22506n = obj;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i8 = 0;
        Object obj = this.f22506n;
        switch (this.f22505m) {
            case 0:
                C5637t c5637t = (C5637t) obj;
                Iterator it = c5637t.f22514d.iterator();
                while (it.hasNext()) {
                    C5636s c5636s = (C5636s) it.next();
                    if (!c5636s.f22510d && c5636s.f22509c) {
                        C4707q m815d = c5636s.f22508b.m815d();
                        c5636s.f22508b = new C0320d(5);
                        c5636s.f22509c = false;
                        c5637t.f22513c.mo321l(c5636s.f22507a, m815d);
                    }
                    if (c5637t.f22512b.f22438a.hasMessages(1)) {
                        return true;
                    }
                }
                return true;
            case 1:
                C10982e c10982e = (C10982e) obj;
                boolean z8 = c10982e.f46655w;
                if (z8) {
                    return false;
                }
                int i9 = message.what;
                C10983f c10983f = c10982e.f46646n;
                if (i9 == 1) {
                    try {
                        C10983f.m17942a(c10983f);
                    } catch (C7452o e3) {
                        c10982e.f46649q.obtainMessage(2, new IOException(e3)).sendToTarget();
                    }
                } else {
                    if (i9 != 2) {
                        return false;
                    }
                    if (!z8) {
                        c10982e.f46655w = true;
                        c10982e.f46651s.sendEmptyMessage(4);
                    }
                    Object obj2 = message.obj;
                    String str = AbstractC5617G.f22445a;
                    Handler handler = c10983f.f46663g;
                    handler.getClass();
                    handler.post(new RunnableC7125f0(c10983f, 19, (IOException) obj2));
                }
                return true;
            case 2:
                C7541b c7541b = (C7541b) obj;
                c7541b.getClass();
                if (message.what == 1) {
                    try {
                        C11046V c11046v = (C11046V) c7541b.f31040n;
                        c11046v.f46939D.mo18233H(c11046v.f46947c);
                    } catch (RemoteException unused) {
                        AbstractC5622e.m9364k("MCImplBase", "Error in sending flushCommandQueue");
                    }
                }
                return true;
            case 3:
                C11057a0 c11057a0 = (C11057a0) obj;
                c11057a0.getClass();
                if (message.what == 1) {
                    C11060b0 c11060b0 = c11057a0.f47005e;
                    c11060b0.m18197Y0(false, c11060b0.f47043n);
                }
                return true;
            default:
                C11515m0 c11515m0 = (C11515m0) obj;
                if (!c11515m0.f48981D || message.what == 4) {
                    try {
                        int i10 = message.what;
                        if (i10 == 1) {
                            while (true) {
                                ArrayList arrayList = c11515m0.f48992k;
                                if (i8 < arrayList.size()) {
                                    ((C11499e0) arrayList.get(i8)).start();
                                    i8++;
                                }
                            }
                        } else if (i10 == 2) {
                            c11515m0.f48995n.add((AbstractC11491a0) message.obj);
                            if (!c11515m0.f49005x) {
                                c11515m0.f48991j.m9247h(3);
                                c11515m0.f49005x = true;
                            }
                        } else if (i10 == 3) {
                            c11515m0.m18777b();
                        } else {
                            if (i10 != 4) {
                                return false;
                            }
                            c11515m0.m18778c(message.arg1, (C11478N) message.obj);
                        }
                    } catch (RuntimeException e8) {
                        c11515m0.m18778c(2, C11478N.m18735d(e8));
                    } catch (C11478N e9) {
                        c11515m0.m18778c(2, e9);
                    }
                }
                return true;
        }
    }
}
