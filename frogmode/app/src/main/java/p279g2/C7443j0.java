package p279g2;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import java.io.IOException;
import p003A2.AbstractC0057a;
import p003A2.InterfaceC0037F;
import p172U1.AbstractC4706p0;
import p172U1.C4662M;
import p288h2.C7557r;

/* renamed from: g2.j0 */
/* loaded from: classes3.dex */
public final class C7443j0 implements Handler.Callback {

    /* renamed from: m */
    public final C7441i0 f30646m = new C7441i0(this);

    /* renamed from: n */
    public AbstractC0057a f30647n;

    /* renamed from: o */
    public InterfaceC0037F f30648o;

    /* renamed from: p */
    public AbstractC4706p0 f30649p;

    /* renamed from: q */
    public boolean f30650q;

    /* renamed from: r */
    public final /* synthetic */ C7445k0 f30651r;

    public C7443j0(C7445k0 c7445k0) {
        this.f30651r = c7445k0;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (!this.f30650q) {
            int i8 = message.what;
            if (i8 == 1) {
                AbstractC0057a mo82h = this.f30651r.f30662a.mo82h((C4662M) message.obj);
                this.f30647n = mo82h;
                mo82h.m169m(this.f30646m, null, C7557r.f31200d);
                this.f30651r.f30664c.m9247h(2);
                return true;
            }
            if (i8 != 2) {
                if (i8 == 3) {
                    InterfaceC0037F interfaceC0037F = this.f30648o;
                    interfaceC0037F.getClass();
                    C7414P c7414p = new C7414P();
                    c7414p.f30482a = 0L;
                    interfaceC0037F.mo157j(new C7415Q(c7414p));
                    return true;
                }
                if (i8 != 4) {
                    return false;
                }
                if (this.f30648o != null) {
                    AbstractC0057a abstractC0057a = this.f30647n;
                    abstractC0057a.getClass();
                    abstractC0057a.mo52r(this.f30648o);
                }
                AbstractC0057a abstractC0057a2 = this.f30647n;
                if (abstractC0057a2 != null) {
                    abstractC0057a2.m171s(this.f30646m);
                }
                this.f30651r.f30664c.f22438a.removeCallbacksAndMessages(null);
                C7447l0 c7447l0 = C7445k0.f30661f;
                synchronized (c7447l0) {
                    try {
                        int i9 = c7447l0.f30671c - 1;
                        c7447l0.f30671c = i9;
                        if (i9 == 0) {
                            HandlerThread handlerThread = c7447l0.f30670b;
                            handlerThread.getClass();
                            handlerThread.quit();
                            c7447l0.f30670b = null;
                            c7447l0.f30669a.clear();
                        } else {
                            c7447l0.m12943a();
                        }
                    } finally {
                    }
                }
                this.f30650q = true;
                return true;
            }
            try {
                InterfaceC0037F interfaceC0037F2 = this.f30648o;
                if (interfaceC0037F2 == null) {
                    AbstractC0057a abstractC0057a3 = this.f30647n;
                    abstractC0057a3.getClass();
                    abstractC0057a3.mo162l();
                } else {
                    interfaceC0037F2.mo75r();
                }
                this.f30651r.f30664c.f22438a.sendEmptyMessageDelayed(2, 100);
                return true;
            } catch (IOException e3) {
                this.f30651r.f30666e.m12938a(e3);
                this.f30651r.f30664c.m9241a(4).m9239b();
            }
        }
        return true;
    }
}
