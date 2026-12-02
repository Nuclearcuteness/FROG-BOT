package p395t2;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import java.io.IOException;
import java.util.ArrayList;
import p003A2.AbstractC0057a;
import p003A2.C0039H;
import p003A2.C0052V;
import p003A2.C0074i0;
import p003A2.InterfaceC0036E;
import p003A2.InterfaceC0037F;
import p003A2.InterfaceC0040I;
import p003A2.InterfaceC0092r0;
import p037E2.C0723e;
import p072I2.InterfaceC1718C;
import p172U1.AbstractC4706p0;
import p172U1.C4704o0;
import p199X1.AbstractC5617G;
import p199X1.C5633p;
import p279g2.C7414P;
import p279g2.C7415Q;
import p288h2.C7557r;

/* renamed from: t2.e */
/* loaded from: classes3.dex */
public final class C10982e implements InterfaceC0040I, InterfaceC0036E, Handler.Callback {

    /* renamed from: m */
    public final AbstractC0057a f46645m;

    /* renamed from: n */
    public final C10983f f46646n;

    /* renamed from: o */
    public final C0723e f46647o = new C0723e();

    /* renamed from: p */
    public final ArrayList f46648p = new ArrayList();

    /* renamed from: q */
    public final Handler f46649q = AbstractC5617G.m9309o(new C5633p(1, this));

    /* renamed from: r */
    public final HandlerThread f46650r;

    /* renamed from: s */
    public final Handler f46651s;

    /* renamed from: t */
    public AbstractC4706p0 f46652t;

    /* renamed from: u */
    public InterfaceC1718C f46653u;

    /* renamed from: v */
    public InterfaceC0037F[] f46654v;

    /* renamed from: w */
    public boolean f46655w;

    public C10982e(AbstractC0057a abstractC0057a, C10983f c10983f) {
        this.f46645m = abstractC0057a;
        this.f46646n = c10983f;
        HandlerThread handlerThread = new HandlerThread("ExoPlayer:DownloadHelper");
        this.f46650r = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper(), this);
        this.f46651s = handler;
        handler.sendEmptyMessage(1);
    }

    @Override // p003A2.InterfaceC0040I
    /* renamed from: a */
    public final void mo86a(AbstractC0057a abstractC0057a, AbstractC4706p0 abstractC4706p0) {
        InterfaceC0037F[] interfaceC0037FArr;
        if (this.f46652t != null) {
            return;
        }
        if (abstractC4706p0.mo40m(0, new C4704o0(), 0L).m7790a()) {
            this.f46649q.obtainMessage(2, new C0052V()).sendToTarget();
            return;
        }
        this.f46652t = abstractC4706p0;
        this.f46654v = new InterfaceC0037F[abstractC4706p0.mo41h()];
        int i8 = 0;
        while (true) {
            interfaceC0037FArr = this.f46654v;
            if (i8 >= interfaceC0037FArr.length) {
                break;
            }
            InterfaceC0037F mo51c = this.f46645m.mo51c(new C0039H(abstractC4706p0.mo39l(i8)), this.f46647o, 0L);
            this.f46654v[i8] = mo51c;
            this.f46648p.add(mo51c);
            i8++;
        }
        for (InterfaceC0037F interfaceC0037F : interfaceC0037FArr) {
            interfaceC0037F.mo70d(this, 0L);
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i8 = message.what;
        Handler handler = this.f46651s;
        AbstractC0057a abstractC0057a = this.f46645m;
        if (i8 == 1) {
            if (abstractC0057a instanceof C0074i0) {
                ((C0074i0) abstractC0057a).f255F = this;
            }
            abstractC0057a.m169m(this, null, C7557r.f31200d);
            handler.sendEmptyMessage(2);
            return true;
        }
        ArrayList arrayList = this.f46648p;
        int i9 = 0;
        if (i8 == 2) {
            try {
                if (this.f46654v == null) {
                    abstractC0057a.mo162l();
                } else {
                    while (i9 < arrayList.size()) {
                        ((InterfaceC0037F) arrayList.get(i9)).mo75r();
                        i9++;
                    }
                }
                handler.sendEmptyMessageDelayed(2, 100L);
                return true;
            } catch (IOException e3) {
                this.f46649q.obtainMessage(2, e3).sendToTarget();
            }
        } else {
            if (i8 != 3) {
                if (i8 != 4) {
                    return false;
                }
                InterfaceC0037F[] interfaceC0037FArr = this.f46654v;
                if (interfaceC0037FArr != null) {
                    int length = interfaceC0037FArr.length;
                    while (i9 < length) {
                        abstractC0057a.mo52r(interfaceC0037FArr[i9]);
                        i9++;
                    }
                }
                if (abstractC0057a instanceof C0074i0) {
                    ((C0074i0) abstractC0057a).f255F = null;
                }
                abstractC0057a.m171s(this);
                handler.removeCallbacksAndMessages(null);
                this.f46650r.quit();
                return true;
            }
            InterfaceC0037F interfaceC0037F = (InterfaceC0037F) message.obj;
            if (arrayList.contains(interfaceC0037F)) {
                C7414P c7414p = new C7414P();
                c7414p.f30482a = 0L;
                interfaceC0037F.mo157j(new C7415Q(c7414p));
                return true;
            }
        }
        return true;
    }

    @Override // p003A2.InterfaceC0036E
    /* renamed from: k */
    public final void mo68k(InterfaceC0037F interfaceC0037F) {
        ArrayList arrayList = this.f46648p;
        arrayList.remove(interfaceC0037F);
        if (arrayList.isEmpty()) {
            this.f46651s.removeMessages(2);
            this.f46649q.sendEmptyMessage(1);
        }
    }

    @Override // p003A2.InterfaceC0090q0
    /* renamed from: v */
    public final void mo161v(InterfaceC0092r0 interfaceC0092r0) {
        InterfaceC0037F interfaceC0037F = (InterfaceC0037F) interfaceC0092r0;
        if (this.f46648p.contains(interfaceC0037F)) {
            this.f46651s.obtainMessage(3, interfaceC0037F).sendToTarget();
        }
    }
}
