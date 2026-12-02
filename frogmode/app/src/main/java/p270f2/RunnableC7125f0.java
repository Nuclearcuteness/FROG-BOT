package p270f2;

import android.content.ComponentName;
import android.content.Intent;
import android.graphics.Typeface;
import android.media.metrics.NetworkEvent;
import android.media.metrics.PlaybackErrorEvent;
import android.media.metrics.PlaybackMetrics;
import android.media.metrics.PlaybackStateEvent;
import android.media.metrics.TrackChangeEvent;
import android.media.session.MediaController;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.support.v4.media.session.C6041e;
import android.util.Log;
import android.util.LongSparseArray;
import com.anilili.data.model.StreamItem;
import com.anilili.playback.PlaybackService;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import org.chromium.net.UrlRequest;
import p003A2.C0039H;
import p008B.AbstractC0203L;
import p029D2.C0585z;
import p038E3.C0767b;
import p038E3.C0790s;
import p041E6.C0914m;
import p050F6.AbstractC1147p;
import p064H2.C1426f;
import p100L4.EnumC2935s;
import p109M4.C3057n0;
import p125O4.C3389h0;
import p125O4.C3467y0;
import p129P.AbstractC3489c;
import p134P5.C3540c;
import p172U1.AbstractC4706p0;
import p172U1.C4700m0;
import p172U1.C4711s;
import p172U1.C4726z0;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p188W.InterfaceC5122Z;
import p189W0.C5179E;
import p195W6.AbstractC5444k;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p246c3.C6483m;
import p273f5.C7264h0;
import p279g2.C7401C;
import p279g2.C7402D;
import p279g2.C7410L;
import p279g2.C7451n0;
import p279g2.C7452o;
import p279g2.C7457q0;
import p279g2.C7459r0;
import p288h2.C7541b;
import p288h2.C7552m;
import p297i2.C7746B;
import p297i2.C7761k;
import p297i2.InterfaceC7760j;
import p297i2.RunnableC7758h;
import p300i5.AbstractC7979T1;
import p300i5.C7995V;
import p301i6.AbstractC8313L;
import p301i6.AbstractC8318Q;
import p315k0.C8966b;
import p315k0.ViewOnAttachStateChangeListenerC8968d;
import p335m2.C10125f;
import p335m2.C10126g;
import p339m6.C10173M;
import p339m6.C10197v;
import p339m6.InterfaceFutureC10167G;
import p344n2.C10280j;
import p344n2.C10281k;
import p344n2.C10287q;
import p349o.AbstractC10303E;
import p361p2.C10561b;
import p395t2.AbstractServiceC10996s;
import p395t2.C10982e;
import p395t2.C10983f;
import p395t2.C10995r;
import p396t3.C11008B0;
import p396t3.C11046V;
import p396t3.C11057a0;
import p396t3.C11060b0;
import p396t3.C11100o1;
import p396t3.C11114t0;
import p396t3.C11122w;
import p396t3.C11124w1;
import p396t3.InterfaceC11072f0;
import p396t3.InterfaceC11116u;
import p403u3.BinderC11255A;
import p403u3.C11256B;
import p403u3.C11271Q;
import p403u3.C11274U;
import p403u3.InterfaceC11289h;
import p442z0.AbstractC12295c;

/* renamed from: f2.f0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC7125f0 implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f28667m;

    /* renamed from: n */
    public final /* synthetic */ Object f28668n;

    /* renamed from: o */
    public final /* synthetic */ Object f28669o;

    public /* synthetic */ RunnableC7125f0(Object obj, int i8, Object obj2) {
        this.f28667m = i8;
        this.f28668n = obj;
        this.f28669o = obj2;
    }

    /* renamed from: a */
    private final void m12460a() {
        C11060b0 c11060b0 = (C11060b0) this.f28668n;
        C7541b c7541b = new C7541b(c11060b0.f47030a, (C11271Q) this.f28669o);
        c11060b0.f47038i = c7541b;
        C11057a0 c11057a0 = c11060b0.f47034e;
        Handler handler = c11060b0.f47031b.f47355q;
        if (!((Set) c7541b.f31040n).add(c11057a0)) {
            Log.w("MediaControllerCompat", "the callback has already been registered");
            return;
        }
        if (handler == null) {
            handler = new Handler();
        }
        c11057a0.m18184j(handler);
        C11256B c11256b = (C11256B) c7541b.f31039m;
        MediaController mediaController = c11256b.f47879a;
        C6041e c6041e = c11057a0.f47001a;
        c6041e.getClass();
        mediaController.registerCallback(c6041e, handler);
        synchronized (c11256b.f47880b) {
            InterfaceC11289h m18492a = c11256b.f47883e.m18492a();
            if (m18492a != null) {
                BinderC11255A binderC11255A = new BinderC11255A(c11057a0);
                c11256b.f47882d.put(c11057a0, binderC11255A);
                c11057a0.f47003c = binderC11255A;
                try {
                    m18492a.mo18486p1(binderC11255A);
                    c11057a0.m18183i(13, null, null);
                } catch (RemoteException | SecurityException e3) {
                    Log.e("MediaControllerCompat", "Dead object in registerCallback.", e3);
                }
            } else {
                c11057a0.f47003c = null;
                c11256b.f47881c.add(c11057a0);
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j8;
        boolean z8;
        String m2306R0;
        C11124w1 c11124w1;
        boolean z9 = true;
        z9 = true;
        switch (this.f28667m) {
            case 0:
                ((C7127g0) ((C0767b) this.f28668n).f2694o).f28675d.mo2433a((C4726z0) this.f28669o);
                return;
            case 1:
                InterfaceC7145p0 interfaceC7145p0 = (InterfaceC7145p0) this.f28669o;
                C7147q0 c7147q0 = (C7147q0) this.f28668n;
                c7147q0.getClass();
                try {
                    interfaceC7145p0.run();
                    return;
                } catch (Exception e3) {
                    c7147q0.m12476b(e3);
                    return;
                }
            case 2:
                C7402D c7402d = (C7402D) this.f28668n;
                C0790s c0790s = (C0790s) this.f28669o;
                int i8 = c7402d.f30351U - c0790s.f2830c;
                c7402d.f30351U = i8;
                if (c0790s.f2831d) {
                    c7402d.f30352V = c0790s.f2832e;
                    c7402d.f30353W = true;
                }
                if (i8 == 0) {
                    AbstractC4706p0 abstractC4706p0 = ((C7451n0) c0790s.f2833f).f30683a;
                    if (!c7402d.f30392y0.f30683a.m7797p() && abstractC4706p0.m7797p()) {
                        c7402d.f30394z0 = -1;
                        c7402d.f30331A0 = 0L;
                    }
                    if (!abstractC4706p0.m7797p()) {
                        List asList = Arrays.asList(((C7459r0) abstractC4706p0).f30752k);
                        AbstractC3489c.m6426F(asList.size() == c7402d.f30333C.size());
                        for (int i9 = 0; i9 < asList.size(); i9++) {
                            ((C7401C) c7402d.f30333C.get(i9)).f30329c = (AbstractC4706p0) asList.get(i9);
                        }
                    }
                    long j9 = -9223372036854775807L;
                    if (c7402d.f30353W) {
                        if (((C7451n0) c0790s.f2833f).f30684b.equals(c7402d.f30392y0.f30684b) && ((C7451n0) c0790s.f2833f).f30686d == c7402d.f30392y0.f30701s) {
                            z9 = false;
                        }
                        if (z9) {
                            if (abstractC4706p0.m7797p() || ((C7451n0) c0790s.f2833f).f30684b.m85b()) {
                                j9 = ((C7451n0) c0790s.f2833f).f30686d;
                            } else {
                                C7451n0 c7451n0 = (C7451n0) c0790s.f2833f;
                                C0039H c0039h = c7451n0.f30684b;
                                long j10 = c7451n0.f30686d;
                                Object obj = c0039h.f77a;
                                C4700m0 c4700m0 = c7402d.f30332B;
                                abstractC4706p0.mo7793g(obj, c4700m0);
                                j9 = j10 + c4700m0.f18399e;
                            }
                        }
                        j8 = j9;
                        z8 = z9;
                    } else {
                        j8 = -9223372036854775807L;
                        z8 = false;
                    }
                    c7402d.f30353W = false;
                    c7402d.m12786D1((C7451n0) c0790s.f2833f, 1, z8, c7402d.f30352V, j8, -1, false);
                    return;
                }
                return;
            case 3:
                C7457q0 c7457q0 = (C7457q0) this.f28669o;
                ((C7410L) this.f28668n).getClass();
                try {
                    synchronized (c7457q0) {
                    }
                    try {
                        c7457q0.f30738a.mo2614s(c7457q0.f30740c, c7457q0.f30741d);
                        return;
                    } finally {
                        c7457q0.m12970a(true);
                    }
                } catch (C7452o e8) {
                    AbstractC5622e.m9358e("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e8);
                    throw new RuntimeException(e8);
                }
            case 4:
                ((C7552m) this.f28668n).f31082d.reportTrackChangeEvent((TrackChangeEvent) this.f28669o);
                return;
            case 5:
                ((C7552m) this.f28668n).f31082d.reportNetworkEvent((NetworkEvent) this.f28669o);
                return;
            case 6:
                ((C7552m) this.f28668n).f31082d.reportPlaybackErrorEvent((PlaybackErrorEvent) this.f28669o);
                return;
            case 7:
                ((C7552m) this.f28668n).f31082d.reportPlaybackMetrics((PlaybackMetrics) this.f28669o);
                return;
            case 8:
                ((C7552m) this.f28668n).f31082d.reportPlaybackStateEvent((PlaybackStateEvent) this.f28669o);
                return;
            case 9:
                C7541b c7541b = (C7541b) this.f28668n;
                c7541b.getClass();
                String str = AbstractC5617G.f22445a;
                ((InterfaceC7760j) c7541b.f31040n).mo8970P((String) this.f28669o);
                return;
            case 10:
                C7761k c7761k = (C7761k) this.f28669o;
                C7541b c7541b2 = ((C7746B) ((C5179E) this.f28668n).f20878n).f31655U0;
                Handler handler = (Handler) c7541b2.f31039m;
                if (handler != null) {
                    handler.post(new RunnableC7758h(c7541b2, c7761k, z9 ? 1 : 0));
                    return;
                }
                return;
            case 11:
                Set set = AbstractC7979T1.f33363a;
                InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) this.f28669o;
                C7995V c7995v = (C7995V) interfaceC5122Z.getValue();
                C7995V c7995v2 = (C7995V) this.f28668n;
                if (!AbstractC5444k.m9023c(c7995v2, c7995v)) {
                    C3057n0 c3057n0 = C3057n0.f11008a;
                    String str2 = "none";
                    String str3 = c7995v2 != null ? c7995v2.f33525a : "none";
                    if (c7995v2 != null && (m2306R0 = AbstractC1147p.m2306R0(c7995v2.f33528d, "/", null, null, 0, null, new C7264h0(28), 30)) != null) {
                        str2 = m2306R0;
                    }
                    AbstractC10303E.m16441E(AbstractC0203L.m519t("EmbedWebView page quality engine=", str3, " levels=", str2, " current="), c7995v2 != null ? c7995v2.f33527c : -1, c3057n0);
                }
                interfaceC5122Z.setValue(c7995v2);
                return;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                C8966b.m14989a((ViewOnAttachStateChangeListenerC8968d) this.f28668n, (LongSparseArray) this.f28669o);
                return;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                ((C1426f) this.f28668n).m3122o((Typeface) this.f28669o);
                return;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                C10125f c10125f = (C10125f) this.f28668n;
                C10126g c10126g = c10125f.f43349p;
                if (c10126g.f43350A == 0 || c10125f.f43348o) {
                    return;
                }
                Looper looper = c10126g.f43354E;
                looper.getClass();
                c10125f.f43347n = c10126g.m16214b(looper, c10125f.f43346m, (C4711s) this.f28669o, false);
                c10126g.f43371y.add(c10125f);
                return;
            case AbstractC12295c.f51960e /* 15 */:
                ((C10197v) this.f28668n).m16294r((AbstractC8313L) this.f28669o);
                return;
            case 16:
                ((C10561b) ((C10281k) ((C10287q) this.f28668n).f43912o.f20878n).f43834n.f44753p.get(((C10280j) this.f28669o).f43821y)).m17078c(true);
                return;
            case 17:
                C10561b c10561b = (C10561b) this.f28668n;
                c10561b.f44745u = false;
                c10561b.m17079d((Uri) this.f28669o);
                return;
            case 18:
                C10983f c10983f = (C10983f) this.f28668n;
                c10983f.getClass();
                ((C0585z) this.f28669o).m1440g(c10983f);
                return;
            case 19:
                C10983f c10983f2 = (C10983f) this.f28668n;
                C0585z c0585z = c10983f2.f46666j;
                c0585z.getClass();
                IOException iOException = (IOException) this.f28669o;
                AbstractC5444k.m9028h(iOException, "e");
                C10982e c10982e = c10983f2.f46667k;
                if (c10982e != null && !c10982e.f46655w) {
                    c10982e.f46655w = true;
                    c10982e.f46651s.sendEmptyMessage(4);
                }
                c10983f2.f46660d.mo1378f();
                c10983f2.f46661e.mo8656a();
                final InterfaceC5042c interfaceC5042c = (InterfaceC5042c) c0585z.f2097c;
                String str4 = (String) c0585z.f2096b;
                int i10 = c0585z.f2095a;
                if (i10 >= 2) {
                    C3467y0 c3467y0 = C3467y0.f12539a;
                    C3467y0.m6263n(str4);
                    C3057n0.f11008a.m5419t("Episode download prepare failed id=" + str4, iOException);
                    interfaceC5042c.mo350c(new C0914m(AbstractC4759u.m7903z(new IOException("The source did not return a valid HLS playlist. Try another provider.", iOException))));
                    return;
                }
                C3057n0.f11008a.m5419t("Episode download prepare retry id=" + str4 + " attempt=" + i10, iOException);
                Handler handler2 = new Handler(Looper.getMainLooper());
                final C3389h0 c3389h0 = (C3389h0) c0585z.f2098d;
                final StreamItem streamItem = (StreamItem) c0585z.f2100f;
                final EnumC2935s enumC2935s = (EnumC2935s) c0585z.f2099e;
                final String str5 = (String) c0585z.f2096b;
                final int i11 = c0585z.f2095a;
                handler2.post(new Runnable() { // from class: O4.u0
                    @Override // java.lang.Runnable
                    public final void run() {
                        C3467y0 c3467y02 = C3467y0.f12539a;
                        int i12 = i11 + 1;
                        C3389h0 c3389h02 = c3389h0;
                        StreamItem streamItem2 = streamItem;
                        C3467y0.m6265s(i12, enumC2935s, c3389h02, interfaceC5042c, streamItem2, str5);
                    }
                });
                return;
            case 20:
                AbstractServiceC10996s.m17976a((AbstractServiceC10996s) this.f28669o, ((C10995r) this.f28668n).f46730b.f46711m);
                return;
            case 21:
                m12460a();
                return;
            case 22:
                C11060b0 c11060b0 = (C11060b0) this.f28668n;
                c11060b0.getClass();
                C3540c c3540c = (C3540c) this.f28669o;
                C11122w c11122w = c11060b0.f47031b;
                c11122w.getClass();
                AbstractC3489c.m6426F(Looper.myLooper() == c11122w.f47355q.getLooper());
                InterfaceC11116u interfaceC11116u = c11122w.f47354p;
                interfaceC11116u.mo16774w(c11122w, (AbstractC8318Q) c3540c.f12846p);
                interfaceC11116u.mo16762E();
                return;
            case 23:
                C11046V c11046v = (C11046V) this.f28668n;
                if (c11046v.f46959o) {
                    return;
                }
                ((InterfaceC11072f0) this.f28669o).mo259j(c11046v);
                return;
            case 24:
                ((C11008B0) this.f28668n).getClass();
                ((Runnable) this.f28669o).run();
                return;
            case 25:
                ((C10173M) this.f28669o).m16290n(Boolean.valueOf(((C11008B0) this.f28668n).m18008q()));
                return;
            case 26:
                ((C11008B0) this.f28668n).m18014w(null, (C11100o1) this.f28669o);
                return;
            case 27:
                try {
                    c11124w1 = (C11124w1) ((InterfaceFutureC10167G) this.f28668n).get();
                    AbstractC3489c.m6424D(c11124w1, "SessionResult must not be null");
                } catch (InterruptedException e9) {
                    e = e9;
                    AbstractC5622e.m9365l("MediaSessionLegacyStub", "Custom command failed", e);
                    c11124w1 = new C11124w1(-1);
                } catch (CancellationException e10) {
                    AbstractC5622e.m9365l("MediaSessionLegacyStub", "Custom command cancelled", e10);
                    c11124w1 = new C11124w1(1);
                } catch (ExecutionException e11) {
                    e = e11;
                    AbstractC5622e.m9365l("MediaSessionLegacyStub", "Custom command failed", e);
                    c11124w1 = new C11124w1(-1);
                }
                ((ResultReceiver) this.f28669o).send(c11124w1.f47365a, c11124w1.f47366b);
                return;
            case 28:
                C11008B0 c11008b0 = (C11008B0) this.f28668n;
                C11114t0 m17998f = c11008b0.m17998f();
                Intent intent = (Intent) this.f28669o;
                if (m17998f == null) {
                    ComponentName component = intent.getComponent();
                    m17998f = new C11114t0(new C11274U(-1, -1, component != null ? component.getPackageName() : "androidx.media3.session.MediaSessionService"), 1008001300, 7, false, null, Bundle.EMPTY);
                }
                if (c11008b0.m18007p(m17998f, intent)) {
                    return;
                }
                AbstractC5622e.m9355b("MSessionService", "Ignored unrecognized media button intent.");
                return;
            default:
                PlaybackService playbackService = (PlaybackService) this.f28668n;
                C6483m c6483m = (C6483m) this.f28669o;
                playbackService.m18034b(c6483m).f47239t = c6483m;
                return;
        }
    }

    public /* synthetic */ RunnableC7125f0(C11008B0 c11008b0, C11114t0 c11114t0, Runnable runnable) {
        this.f28667m = 24;
        this.f28668n = c11008b0;
        this.f28669o = runnable;
    }
}
