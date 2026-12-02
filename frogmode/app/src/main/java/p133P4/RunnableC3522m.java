package p133P4;

import android.app.PendingIntent;
import android.graphics.Bitmap;
import android.media.AudioTrack;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.RemoteException;
import android.webkit.WebView;
import com.google.android.gms.internal.cast.AbstractC6577C;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import p003A2.C0064d0;
import p041E6.C0911j;
import p050F6.AbstractC1147p;
import p109M4.C3057n0;
import p117N4.C3173d;
import p129P.AbstractC3489c;
import p159S4.C4115U0;
import p172U1.C4662M;
import p172U1.C4676a0;
import p186V6.InterfaceC5040a;
import p188W.AbstractC5147m;
import p188W.C5132e0;
import p188W.InterfaceC5122Z;
import p189W0.C5179E;
import p195W6.AbstractC5444k;
import p195W6.C5453t;
import p199X1.AbstractC5622e;
import p199X1.C5625h;
import p199X1.InterfaceC5627j;
import p266e7.AbstractC7049p;
import p270f2.RunnableC7125f0;
import p297i2.C7761k;
import p297i2.C7776z;
import p300i5.AbstractC7979T1;
import p300i5.C7935O1;
import p301i6.AbstractC8318Q;
import p320k5.C9013C0;
import p339m6.C10173M;
import p339m6.InterfaceFutureC10167G;
import p396t3.AbstractC11085j1;
import p396t3.AbstractC11107r;
import p396t3.BinderC11075g0;
import p396t3.BinderC11080i;
import p396t3.BinderC11082i1;
import p396t3.C11008B0;
import p396t3.C11028L0;
import p396t3.C11070e1;
import p396t3.C11074g;
import p396t3.C11083j;
import p396t3.C11093m0;
import p396t3.C11094m1;
import p396t3.C11096n0;
import p396t3.C11100o1;
import p396t3.C11108r0;
import p396t3.C11114t0;
import p396t3.C11120v0;
import p396t3.C11122w;
import p396t3.C11125x;
import p396t3.InterfaceC11076g1;
import p396t3.InterfaceC11089l;
import p396t3.ServiceC11036P0;
import p403u3.C11266L;
import p403u3.C11269O;

/* renamed from: P4.m */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC3522m implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f12800m;

    /* renamed from: n */
    public final /* synthetic */ Object f12801n;

    /* renamed from: o */
    public final /* synthetic */ Object f12802o;

    /* renamed from: p */
    public final /* synthetic */ Object f12803p;

    /* renamed from: q */
    public final /* synthetic */ Object f12804q;

    public /* synthetic */ RunnableC3522m(C0064d0 c0064d0, AtomicBoolean atomicBoolean, C11074g c11074g, AtomicBoolean atomicBoolean2) {
        this.f12800m = 4;
        this.f12802o = c0064d0;
        this.f12801n = atomicBoolean;
        this.f12803p = c11074g;
        this.f12804q = atomicBoolean2;
    }

    /* renamed from: a */
    private final void m6504a() {
        C0064d0 c0064d0 = (C0064d0) this.f12802o;
        AtomicBoolean atomicBoolean = (AtomicBoolean) this.f12801n;
        C11074g c11074g = (C11074g) this.f12803p;
        AtomicBoolean atomicBoolean2 = (AtomicBoolean) this.f12804q;
        synchronized (c0064d0.f163n) {
            try {
                if (atomicBoolean.get()) {
                    atomicBoolean2.set(true);
                } else {
                    c0064d0.m211g(c11074g);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01c3  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Bitmap bitmap;
        Bundle m18285b;
        int i8 = 10;
        int i9 = 1;
        int i10 = 0;
        switch (this.f12800m) {
            case 0:
                if (((AtomicBoolean) this.f12801n).get()) {
                    return;
                }
                List list = AbstractC3524o.f12810a;
                ((WebView) this.f12802o).evaluateJavascript(AbstractC5147m.m8443n("(function(){try{return [", AbstractC1147p.m2306R0(AbstractC3524o.f12810a, ",", null, null, 0, null, new C3173d(28), 30), "].some(function(s){return !!document.querySelector(s)})}catch(e){return true}})()"), new C3517h((String) this.f12803p, i10, (InterfaceC5040a) ((InterfaceC5122Z) this.f12804q).getValue()));
                return;
            case 1:
                AudioTrack audioTrack = (AudioTrack) this.f12801n;
                C5179E c5179e = (C5179E) this.f12802o;
                Handler handler = (Handler) this.f12803p;
                C7761k c7761k = (C7761k) this.f12804q;
                try {
                    audioTrack.flush();
                    audioTrack.release();
                    if (c5179e != null && handler.getLooper().getThread().isAlive()) {
                        handler.post(new RunnableC7125f0(c5179e, i8, c7761k));
                    }
                    synchronized (C7776z.f31809o0) {
                        try {
                            int i11 = C7776z.f31811q0 - 1;
                            C7776z.f31811q0 = i11;
                            if (i11 == 0) {
                                C7776z.f31810p0.shutdown();
                                C7776z.f31810p0 = null;
                            }
                        } finally {
                        }
                    }
                    return;
                } catch (Throwable th) {
                    if (c5179e != null && handler.getLooper().getThread().isAlive()) {
                        handler.post(new RunnableC7125f0(c5179e, i8, c7761k));
                    }
                    synchronized (C7776z.f31809o0) {
                        try {
                            int i12 = C7776z.f31811q0 - 1;
                            C7776z.f31811q0 = i12;
                            if (i12 == 0) {
                                C7776z.f31810p0.shutdown();
                                C7776z.f31810p0 = null;
                            }
                            throw th;
                        } finally {
                        }
                    }
                }
            case 2:
                String str = ((C7935O1) this.f12801n).f33119a;
                if (str == null) {
                    return;
                }
                Set set = AbstractC7979T1.f33363a;
                InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) this.f12804q;
                C0911j c0911j = (C0911j) interfaceC5122Z.getValue();
                if (AbstractC5444k.m9023c(c0911j != null ? (String) c0911j.f3268m : null, str)) {
                    return;
                }
                C3057n0 c3057n0 = C3057n0.f11008a;
                String str2 = (String) this.f12803p;
                c3057n0.m5415e("EmbedWebView page player error " + AbstractC7049p.m12332D1(200, str2) + " positionMs=" + ((C5132e0) this.f12802o).m8391f());
                interfaceC5122Z.setValue(new C0911j(str, AbstractC7049p.m12332D1(200, str2)));
                return;
            case 3:
                InterfaceFutureC10167G interfaceFutureC10167G = (InterfaceFutureC10167G) this.f12802o;
                InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) this.f12804q;
                if (((C5453t) this.f12801n).f22109m) {
                    try {
                        interfaceC5122Z2.setValue((C11122w) interfaceFutureC10167G.get());
                        return;
                    } catch (Exception unused) {
                        ((InterfaceC5122Z) this.f12803p).setValue("Could not connect to the audio player.");
                        return;
                    }
                }
                return;
            case 4:
                m6504a();
                return;
            case 5:
                C11125x c11125x = (C11125x) this.f12802o;
                C11093m0 c11093m0 = (C11093m0) this.f12803p;
                C11120v0 c11120v0 = (C11120v0) this.f12804q;
                C11096n0 c11096n0 = (C11096n0) this.f12801n;
                c11096n0.getClass();
                try {
                    C11122w c11122w = (C11122w) c11125x.get(0L, TimeUnit.MILLISECONDS);
                    if (c11096n0.m18324f(c11120v0)) {
                        c11093m0.f47164m.m18037f(c11093m0.f47165n, false);
                    }
                    c11122w.mo5656E0(c11093m0);
                    return;
                } catch (InterruptedException | CancellationException | ExecutionException | TimeoutException unused2) {
                    c11096n0.f47232m.m18038g(c11120v0);
                    return;
                }
            case 6:
                C9013C0 c9013c0 = (C9013C0) this.f12801n;
                c9013c0.getClass();
                int incrementAndGet = ((AtomicInteger) this.f12802o).incrementAndGet();
                ArrayList arrayList = (ArrayList) this.f12803p;
                if (incrementAndGet != arrayList.size()) {
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                while (true) {
                    ArrayList arrayList3 = (ArrayList) this.f12804q;
                    if (i10 >= arrayList3.size()) {
                        C11028L0.m18018R(((C11028L0) c9013c0.f37737q).f46877l, arrayList2);
                        return;
                    }
                    InterfaceFutureC10167G interfaceFutureC10167G2 = (InterfaceFutureC10167G) arrayList3.get(i10);
                    if (interfaceFutureC10167G2 != null) {
                        try {
                            bitmap = (Bitmap) AbstractC6577C.m11691D(interfaceFutureC10167G2);
                        } catch (CancellationException | ExecutionException e3) {
                            AbstractC5622e.m9356c("MediaSessionLegacyStub", "Failed to get bitmap", e3);
                        }
                        arrayList2.add(new C11269O(null, AbstractC11107r.m18347g((C4662M) arrayList.get(i10), bitmap), i10 != -1 ? -1L : i10));
                        i10++;
                    }
                    bitmap = null;
                    arrayList2.add(new C11269O(null, AbstractC11107r.m18347g((C4662M) arrayList.get(i10), bitmap), i10 != -1 ? -1L : i10));
                    i10++;
                }
            case 7:
                ((AtomicReference) this.f12802o).set(((ServiceC11036P0) this.f12801n).f46915w.m18005n((C11114t0) this.f12803p));
                ((C5625h) this.f12804q).m9377g();
                return;
            case 8:
                C11114t0 c11114t0 = (C11114t0) this.f12802o;
                C11008B0 c11008b0 = (C11008B0) this.f12803p;
                InterfaceC11089l interfaceC11089l = (InterfaceC11089l) this.f12804q;
                BinderC11082i1 binderC11082i1 = (BinderC11082i1) this.f12801n;
                binderC11082i1.getClass();
                C0064d0 c0064d0 = binderC11082i1.f47109f;
                try {
                    binderC11082i1.f47110g.remove(c11114t0);
                    if (!c11008b0.m18003k()) {
                        C11070e1 c11070e1 = (C11070e1) c11114t0.f47312e;
                        AbstractC3489c.m6427G(c11070e1);
                        IBinder asBinder = c11070e1.f47070m.asBinder();
                        C11108r0 m18005n = c11008b0.m18005n(c11114t0);
                        if (c0064d0.m228x(c11114t0)) {
                            AbstractC5622e.m9364k("MediaSessionStub", "Controller " + c11114t0 + " has sent connection request multiple times");
                        }
                        c0064d0.m205a(asBinder, c11114t0, m18005n.f47279a, m18005n.f47280b);
                        C4115U0 m223s = c0064d0.m223s(c11114t0);
                        if (m223s == null) {
                            AbstractC5622e.m9364k("MediaSessionStub", "Ignoring connection request from unknown controller info");
                        } else {
                            C11100o1 c11100o1 = c11008b0.f46807t;
                            C11094m1 c11094m1 = c11008b0.f46806s;
                            C4676a0 c4676a0 = m18005n.f47280b;
                            C11094m1 m18230D0 = binderC11082i1.m18230D0(c11094m1);
                            MediaSession.Token token = ((C11266L) c11008b0.f46795h.f46877l.f47926n).f47906c.f47922n;
                            PendingIntent pendingIntent = c11008b0.f46808u;
                            AbstractC8318Q abstractC8318Q = m18005n.f47281c;
                            if (abstractC8318Q == null) {
                                abstractC8318Q = c11008b0.f46785B;
                            }
                            AbstractC8318Q abstractC8318Q2 = m18005n.f47282d;
                            if (abstractC8318Q2 == null) {
                                abstractC8318Q2 = c11008b0.f46786C;
                            }
                            C11083j c11083j = new C11083j(1008001300, 5, binderC11082i1, pendingIntent, abstractC8318Q, abstractC8318Q2, c11008b0.f46805r, m18005n.f47279a, c4676a0, c11100o1.mo6092B(), c11008b0.f46797j.f47383a.mo17990q(), c11008b0.f46787D, m18230D0, token);
                            if (!c11008b0.m18003k()) {
                                try {
                                    int m7318u = m223s.m7318u();
                                    if (interfaceC11089l instanceof BinderC11075g0) {
                                        m18285b = new Bundle();
                                        m18285b.putBinder(C11083j.f47114B, new BinderC11080i(c11083j));
                                    } else {
                                        m18285b = c11083j.m18285b(c11114t0.f47310c);
                                    }
                                    interfaceC11089l.mo18210K0(m7318u, m18285b);
                                } catch (RemoteException unused3) {
                                    i9 = 0;
                                }
                                if (i9 != 0) {
                                    try {
                                        if (!c11008b0.f46784A || !C11008B0.m17993l(c11114t0)) {
                                            c11008b0.f46792e.getClass();
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        i10 = i9;
                                        if (i10 == 0) {
                                            AbstractC11085j1.m18292g(interfaceC11089l);
                                        }
                                        throw th;
                                    }
                                }
                                if (i9 != 0) {
                                    return;
                                }
                            }
                        }
                    }
                    AbstractC11085j1.m18292g(interfaceC11089l);
                    return;
                } catch (Throwable th3) {
                    th = th3;
                }
                break;
            case 9:
                InterfaceC5627j interfaceC5627j = (InterfaceC5627j) this.f12803p;
                InterfaceFutureC10167G interfaceFutureC10167G3 = (InterfaceFutureC10167G) this.f12804q;
                boolean m18003k = ((C11008B0) this.f12801n).m18003k();
                C10173M c10173m = (C10173M) this.f12802o;
                if (m18003k) {
                    c10173m.m16290n(null);
                    return;
                }
                try {
                    interfaceC5627j.accept(interfaceFutureC10167G3);
                    c10173m.m16290n(null);
                    return;
                } catch (Throwable th4) {
                    c10173m.m16291o(th4);
                    return;
                }
            default:
                C11008B0 c11008b02 = (C11008B0) this.f12801n;
                if (c11008b02.m18003k()) {
                    return;
                }
                ((InterfaceC11076g1) this.f12802o).mo18040b(c11008b02.f46807t, (C11114t0) this.f12803p, (List) this.f12804q);
                return;
        }
    }

    public /* synthetic */ RunnableC3522m(C5453t c5453t, InterfaceFutureC10167G interfaceFutureC10167G, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2) {
        this.f12800m = 3;
        this.f12801n = c5453t;
        this.f12802o = interfaceFutureC10167G;
        this.f12804q = interfaceC5122Z;
        this.f12803p = interfaceC5122Z2;
    }

    public /* synthetic */ RunnableC3522m(C7935O1 c7935o1, String str, InterfaceC5122Z interfaceC5122Z, C5132e0 c5132e0) {
        this.f12800m = 2;
        this.f12801n = c7935o1;
        this.f12803p = str;
        this.f12804q = interfaceC5122Z;
        this.f12802o = c5132e0;
    }

    public /* synthetic */ RunnableC3522m(Object obj, Object obj2, Object obj3, Object obj4, int i8) {
        this.f12800m = i8;
        this.f12801n = obj;
        this.f12802o = obj2;
        this.f12803p = obj3;
        this.f12804q = obj4;
    }
}
