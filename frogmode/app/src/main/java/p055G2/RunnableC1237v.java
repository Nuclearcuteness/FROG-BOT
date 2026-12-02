package p055G2;

import android.graphics.Bitmap;
import android.media.metrics.EditingEndedEvent;
import android.media.metrics.EditingSession;
import android.util.Pair;
import android.view.AttachedSurfaceControl;
import android.view.KeyEvent;
import android.view.SurfaceView;
import android.webkit.WebView;
import android.window.SurfaceSyncGroup;
import com.google.android.gms.internal.cast.AbstractC6577C;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;
import org.chromium.net.C10375b;
import org.chromium.net.UrlRequest;
import p003A2.C0039H;
import p003A2.C0044M;
import p041E6.C0911j;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.AbstractC1125G;
import p091K4.C2531n;
import p091K4.C2691y5;
import p091K4.RunnableC2383c5;
import p109M4.C3057n0;
import p129P.AbstractC3489c;
import p133P4.C3516g;
import p134P5.C3540c;
import p172U1.C4679c;
import p172U1.C4700m0;
import p172U1.C4711s;
import p172U1.C4726z0;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p188W.C5089I;
import p188W.C5136g0;
import p195W6.AbstractC5445l;
import p195W6.C5453t;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p199X1.C5637t;
import p266e7.AbstractC7050q;
import p270f2.RunnableC7125f0;
import p279g2.C7402D;
import p279g2.C7419V;
import p279g2.C7429c0;
import p279g2.C7438h;
import p287h1.C7534h;
import p288h2.C7541b;
import p288h2.C7547h;
import p293h7.C7703r;
import p297i2.AbstractC7770t;
import p297i2.InterfaceC7760j;
import p300i5.AbstractC8276x5;
import p300i5.RunnableC8295z4;
import p301i6.AbstractC8318Q;
import p301i6.C8315N;
import p301i6.C8354n0;
import p320k5.C9091K6;
import p335m2.C10127h;
import p335m2.C10132m;
import p339m6.C10173M;
import p339m6.C10176a;
import p339m6.InterfaceC10195t;
import p339m6.InterfaceFutureC10167G;
import p355o5.C10351b;
import p362p3.C10592f;
import p373q5.C10711h;
import p373q5.C10712i;
import p379r2.AbstractC10749a;
import p379r2.AbstractC10767s;
import p381r5.InterfaceC10797g;
import p395t2.AbstractC10980c;
import p396t3.AbstractC11085j1;
import p396t3.C11008B0;
import p396t3.C11012D0;
import p396t3.C11028L0;
import p396t3.C11049W0;
import p396t3.C11053Y0;
import p396t3.C11100o1;
import p396t3.C11114t0;
import p396t3.C11117u0;
import p396t3.C11122w;
import p396t3.C11124w1;
import p396t3.HandlerC11129y0;
import p402u2.C11227F;
import p402u2.C11233e;
import p402u2.C11243o;
import p402u2.C11245q;
import p402u2.InterfaceC11232d;
import p403u3.C11272S;
import p403u3.C11274U;
import p411v3.C11467C;
import p411v3.C11468D;
import p411v3.C11478N;
import p411v3.C11480P;
import p411v3.C11484U;
import p411v3.C11487X;
import p411v3.C11507i0;
import p411v3.C11512l;
import p411v3.C11515m0;
import p419w3.C11728C;
import p421w5.C11832a;
import p438y5.C12270g;
import p442z0.AbstractC12295c;

/* renamed from: G2.v */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC1237v implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f4287m;

    /* renamed from: n */
    public final /* synthetic */ Object f4288n;

    /* renamed from: o */
    public final /* synthetic */ Object f4289o;

    /* renamed from: p */
    public final /* synthetic */ Object f4290p;

    public /* synthetic */ RunnableC1237v(C5453t c5453t, C5089I c5089i, InterfaceFutureC10167G interfaceFutureC10167G, C5136g0 c5136g0) {
        this.f4287m = 13;
        this.f4288n = c5453t;
        this.f4289o = interfaceFutureC10167G;
        this.f4290p = c5136g0;
    }

    /* JADX WARN: Type inference failed for: r0v25, types: [V6.a, W6.l] */
    /* JADX WARN: Type inference failed for: r3v35, types: [java.lang.Object, m2.n] */
    @Override // java.lang.Runnable
    public final void run() {
        Object m7903z;
        EditingEndedEvent.Builder errorCode;
        EditingEndedEvent build;
        EditingSession editingSession;
        int i8;
        AttachedSurfaceControl rootSurfaceControl;
        boolean add;
        int i9 = 3;
        int i10 = 1;
        switch (this.f4287m) {
            case 0:
                C1238w c1238w = (C1238w) this.f4288n;
                c1238w.getClass();
                C4711s c4711s = c1238w.f4293o;
                AbstractC3489c.m6427G(c4711s);
                ((InterfaceC1212T) this.f4289o).mo1081u(new C1214V((C4726z0) this.f4290p, c4711s));
                break;
            case 1:
                C11272S c11272s = (C11272S) this.f4288n;
                c11272s.getClass();
                String str = AbstractC5617G.f22445a;
                ((InterfaceC1211S) c11272s.f47927o).mo2495y((C4711s) this.f4289o, (C7438h) this.f4290p);
                break;
            case 2:
                ((WebView) this.f4288n).evaluateJavascript((String) this.f4289o, new C2691y5((C7703r) this.f4290p, i10));
                break;
            case 3:
                ((WebView) this.f4288n).loadUrl((String) this.f4289o, AbstractC1125G.m2225d0(new C0911j("Referer", (String) this.f4290p)));
                break;
            case 4:
                ((WebView) this.f4288n).evaluateJavascript(AbstractC7050q.m12378t0((String) ((InterfaceC5040a) this.f4289o).mo15a()), new C2691y5((C7703r) this.f4290p, i9));
                break;
            case 5:
                ((C3516g) this.f4288n).f12782b.mo350c(new C2531n((String) this.f4289o, (String) this.f4290p));
                break;
            case 6:
                C7534h c7534h = (C7534h) this.f4289o;
                InterfaceC5040a interfaceC5040a = (InterfaceC5040a) this.f4290p;
                if (!((AtomicBoolean) this.f4288n).get()) {
                    try {
                        c7534h.m13049a(interfaceC5040a.mo15a());
                        break;
                    } catch (Throwable th) {
                        c7534h.m13050b(th);
                        return;
                    }
                }
                break;
            case 7:
                C7534h c7534h2 = (C7534h) this.f4289o;
                ?? r02 = (AbstractC5445l) this.f4290p;
                if (!((AtomicBoolean) this.f4288n).get()) {
                    try {
                        c7534h2.m13049a(r02.mo15a());
                        break;
                    } catch (Throwable th2) {
                        c7534h2.m13050b(th2);
                        return;
                    }
                }
                break;
            case 8:
                InterfaceFutureC10167G interfaceFutureC10167G = (InterfaceFutureC10167G) this.f4288n;
                C10173M c10173m = (C10173M) this.f4289o;
                try {
                    try {
                        c10173m.m16292p(((InterfaceC10195t) this.f4290p).apply(AbstractC6577C.m11691D(interfaceFutureC10167G)));
                        break;
                    } catch (Throwable th3) {
                        c10173m.m16291o(th3);
                        return;
                    }
                } catch (Error e3) {
                    e = e3;
                    c10173m.m16291o(e);
                    return;
                } catch (CancellationException unused) {
                    c10173m.cancel(false);
                    return;
                } catch (RuntimeException e8) {
                    e = e8;
                    c10173m.m16291o(e);
                    return;
                } catch (ExecutionException e9) {
                    e = e9;
                    Throwable cause = e.getCause();
                    if (cause != null) {
                        e = cause;
                    }
                    c10173m.m16291o(e);
                    return;
                }
            case 9:
                C10173M c10173m2 = (C10173M) this.f4288n;
                RunnableC7125f0 runnableC7125f0 = (RunnableC7125f0) this.f4289o;
                C11124w1 c11124w1 = (C11124w1) this.f4290p;
                try {
                    if (c10173m2.f43547m instanceof C10176a) {
                        break;
                    } else {
                        runnableC7125f0.run();
                        c10173m2.m16290n(c11124w1);
                        break;
                    }
                } catch (Throwable th4) {
                    c10173m2.m16291o(th4);
                    return;
                }
            case 10:
                C7419V c7419v = (C7419V) this.f4288n;
                c7419v.getClass();
                C8354n0 m13918i = ((C8315N) this.f4289o).m13918i();
                C7547h c7547h = c7419v.f30516c;
                C7402D c7402d = c7547h.f31058s;
                c7402d.getClass();
                C3540c c3540c = c7547h.f31055p;
                c3540c.getClass();
                c3540c.f12844n = AbstractC8318Q.m13922p(m13918i);
                if (!m13918i.isEmpty()) {
                    c3540c.f12847q = (C0039H) m13918i.get(0);
                    C0039H c0039h = (C0039H) this.f4290p;
                    c0039h.getClass();
                    c3540c.f12848r = c0039h;
                }
                if (((C0039H) c3540c.f12846p) == null) {
                    c3540c.f12846p = C3540c.m6518f(c7402d, (AbstractC8318Q) c3540c.f12844n, (C0039H) c3540c.f12847q, (C4700m0) c3540c.f12843m);
                }
                c3540c.m6527l(c7402d.mo5733r0());
                break;
            case 11:
                C7547h c7547h2 = ((C7429c0) this.f4288n).f30558n.f30602h;
                Pair pair = (Pair) this.f4289o;
                c7547h2.mo268M(((Integer) pair.first).intValue(), (C0039H) pair.second, (Exception) this.f4290p);
                break;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                C7541b c7541b = (C7541b) this.f4288n;
                c7541b.getClass();
                String str2 = AbstractC5617G.f22445a;
                ((InterfaceC7760j) c7541b.f31040n).mo8994r((C4711s) this.f4289o, (C7438h) this.f4290p);
                break;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                InterfaceFutureC10167G interfaceFutureC10167G2 = (InterfaceFutureC10167G) this.f4289o;
                if (((C5453t) this.f4288n).f22109m) {
                    try {
                        m7903z = (C11122w) interfaceFutureC10167G2.get();
                    } catch (Throwable th5) {
                        m7903z = AbstractC4759u.m7903z(th5);
                    }
                    if (!(m7903z instanceof C0913l)) {
                        C3057n0.f11008a.m5415e("PlayerSurface MediaController connected");
                        List list = AbstractC8276x5.f35673a;
                        ((C5136g0) this.f4290p).setValue((C11122w) m7903z);
                    }
                    Throwable m1988a = C0914m.m1988a(m7903z);
                    if (m1988a != null) {
                        C3057n0.f11008a.m5419t("PlayerSurface MediaController connection failed", m1988a);
                        break;
                    }
                }
                break;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                C10132m c10132m = (C10132m) this.f4288n;
                this.f4289o.mo268M(c10132m.f43383a, c10132m.f43384b, (Exception) this.f4290p);
                break;
            case AbstractC12295c.f51960e /* 15 */:
                HandlerC11129y0 handlerC11129y0 = (HandlerC11129y0) this.f4288n;
                C11008B0 c11008b0 = (C11008B0) handlerC11129y0.f47380c;
                C11114t0 c11114t0 = (C11114t0) this.f4289o;
                if (c11008b0.m18002j(c11114t0)) {
                    c11008b0.m17994b((KeyEvent) this.f4290p, false, false);
                } else {
                    C11274U c11274u = c11114t0.f47308a;
                    c11274u.getClass();
                    C11028L0 c11028l0 = c11008b0.f46795h;
                    c11028l0.getClass();
                    c11028l0.m18023V(1, new C11012D0(c11028l0, i10), c11274u, true);
                }
                handlerC11129y0.f47379b = null;
                break;
            case 16:
                C11008B0 c11008b02 = (C11008B0) this.f4288n;
                if (!c11008b02.m18003k()) {
                    C11100o1 c11100o1 = c11008b02.f46807t;
                    C11049W0 c11049w0 = (C11049W0) this.f4289o;
                    C11117u0 c11117u0 = (C11117u0) this.f4290p;
                    c11049w0.getClass();
                    AbstractC11085j1.m18297l(c11100o1, c11117u0);
                    break;
                }
                break;
            case 17:
                C11053Y0 c11053y0 = ((C11233e) this.f4288n).f47736o;
                String str3 = (String) this.f4289o;
                C11243o c11243o = (C11243o) c11053y0.f46982n;
                c11243o.f47807c = str3;
                InterfaceC11232d interfaceC11232d = (InterfaceC11232d) this.f4290p;
                C11227F mo18440I = interfaceC11232d.mo18440I();
                C11245q c11245q = c11243o.f47808d;
                if (mo18440I != null) {
                    c11245q.f47826p.f47796u.f47861o.put(Integer.valueOf(interfaceC11232d.mo18442n()), mo18440I);
                    c11245q.f47822H = true;
                }
                c11245q.m18459k();
                break;
            case 18:
                ((C11484U) ((C10375b) this.f4288n).f44270n).m18738b((Bitmap) this.f4289o, (C4711s) this.f4290p);
                break;
            case 19:
                C11515m0 c11515m0 = (C11515m0) this.f4288n;
                c11515m0.getClass();
                C8354n0 m13918i2 = ((C8315N) this.f4289o).m13918i();
                C10127h c10127h = c11515m0.f48985d;
                String str4 = (String) c10127h.f43375o;
                String str5 = (String) c10127h.f43376p;
                C10375b c10375b = c11515m0.f48986e;
                c10375b.getClass();
                C11478N c11478n = (C11478N) this.f4290p;
                int i11 = c11478n.f48753m;
                C11507i0 c11507i0 = (C11507i0) c10375b.f44270n;
                if (i11 != 7003 || ((i8 = c11507i0.f48944x) != 5 && i8 != 6 && i8 != 1 && i8 != 2 && i8 != 3 && i8 != 4)) {
                    ((C8315N) c11507i0.f48938r.f45045n).m13908e(m13918i2);
                    C10592f c10592f = c11507i0.f48938r;
                    if (str4 != null) {
                        c10592f.f45037f = str4;
                    }
                    if (str5 != null) {
                        c10592f.f45043l = str5;
                    }
                    c10592f.f45048q = c11478n;
                    c11507i0.m18768e();
                    C11480P m17113b = c10592f.m17113b();
                    C0044M c0044m = new C0044M(c11507i0, m17113b, c11478n, 8);
                    C5637t c5637t = c11507i0.f48927g;
                    c5637t.m9384c(-1, c0044m);
                    c5637t.m9383b();
                    if (c11507i0.m18765b()) {
                        C4679c c4679c = new C4679c();
                        int i12 = c11507i0.m18767d(c4679c) == 2 ? c4679c.f18300a : -1;
                        C11468D c11468d = c11507i0.f48945y;
                        c11468d.getClass();
                        errorCode = c11468d.m18696a(3).setErrorCode(C11468D.f48701d.get(i11, 1));
                        if (i12 != -1) {
                            errorCode.setFinalProgressPercent(i12);
                        }
                        ArrayList m18694c = C11468D.m18694c(m17113b.f48775q);
                        for (int i13 = 0; i13 < m18694c.size(); i13++) {
                            errorCode.addInputMediaItemInfo(AbstractC10749a.m17225i(m18694c.get(i13)));
                        }
                        errorCode.setOutputMediaItemInfo(C11468D.m18695d(m17113b));
                        build = errorCode.build();
                        C11467C c11467c = c11468d.f48707c;
                        if (!c11467c.f48700n && (editingSession = c11467c.f48699m) != null) {
                            editingSession.reportEditingEndedEvent(build);
                            c11467c.f48700n = true;
                        }
                        try {
                            AbstractC10980c.m17937s(c11467c);
                        } catch (Exception e10) {
                            AbstractC5622e.m9358e("EditingMetricsCollector", "error while closing the metrics reporter", e10);
                        }
                    }
                    c11507i0.f48944x = 0;
                    c11507i0.f48940t = null;
                    break;
                } else {
                    c11507i0.f48941u = null;
                    c11507i0.f48940t = null;
                    C10592f c10592f2 = c11507i0.f48938r;
                    c10592f2.m17115h();
                    c10592f2.f45044m = 6;
                    c11507i0.f48944x = 0;
                    C11512l c11512l = c11507i0.f48942v;
                    c11512l.getClass();
                    String str6 = c11507i0.f48943w;
                    str6.getClass();
                    c11507i0.m18770g(c11512l, new C11487X(str6, c11507i0.f48932l, c11507i0.f48937q, 0, null, false), c11507i0.f48937q, 0L);
                    break;
                }
                break;
            case 20:
                C11728C c11728c = (C11728C) this.f4288n;
                c11728c.getClass();
                rootSurfaceControl = ((SurfaceView) this.f4289o).getRootSurfaceControl();
                if (rootSurfaceControl != null) {
                    SurfaceSyncGroup m13388b = AbstractC7770t.m13388b();
                    c11728c.f49597n = m13388b;
                    add = m13388b.add(rootSurfaceControl, new RunnableC2383c5(1));
                    AbstractC3489c.m6426F(add);
                    ((RunnableC8295z4) this.f4290p).run();
                    rootSurfaceControl.applyTransactionOnDraw(AbstractC10767s.m17304d());
                    break;
                }
                break;
            default:
                C10712i c10712i = (C10712i) this.f4289o;
                String str7 = c10712i.f45627a;
                C10711h c10711h = (C10711h) this.f4290p;
                C11832a c11832a = (C11832a) this.f4288n;
                c11832a.getClass();
                Logger logger = C11832a.f50104f;
                try {
                    InterfaceC10797g m17341a = c11832a.f50107c.m17341a(str7);
                    if (m17341a == null) {
                        String str8 = "Transport backend '" + str7 + "' is not registered";
                        logger.warning(str8);
                        new IllegalArgumentException(str8);
                    } else {
                        ((C12270g) c11832a.f50109e).m19491l(new C0044M(c11832a, c10712i, ((C10351b) m17341a).m16579a(c10711h), 9));
                    }
                    break;
                } catch (Exception e11) {
                    logger.warning("Error scheduling event " + e11.getMessage());
                    return;
                }
        }
    }

    public /* synthetic */ RunnableC1237v(Object obj, Object obj2, Object obj3, int i8) {
        this.f4287m = i8;
        this.f4288n = obj;
        this.f4289o = obj2;
        this.f4290p = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ RunnableC1237v(AtomicBoolean atomicBoolean, C7534h c7534h, InterfaceC5040a interfaceC5040a) {
        this.f4287m = 7;
        this.f4288n = atomicBoolean;
        this.f4289o = c7534h;
        this.f4290p = (AbstractC5445l) interfaceC5040a;
    }

    public /* synthetic */ RunnableC1237v(C11832a c11832a, C10712i c10712i, C9091K6 c9091k6, C10711h c10711h) {
        this.f4287m = 21;
        this.f4288n = c11832a;
        this.f4289o = c10712i;
        this.f4290p = c10711h;
    }
}
