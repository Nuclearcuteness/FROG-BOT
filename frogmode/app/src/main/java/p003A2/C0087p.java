package p003A2;

import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.support.v4.media.session.C6062z;
import android.text.TextUtils;
import com.anilili.playback.PlaybackService;
import com.google.android.gms.internal.cast.AbstractC6577C;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.chromium.net.UrlRequest;
import p041E6.C0900B;
import p055G2.RunnableC1237v;
import p072I2.InterfaceC1743o;
import p072I2.InterfaceC1746r;
import p091K4.C2268T9;
import p091K4.C2466i4;
import p091K4.C2494k4;
import p091K4.EnumC2302W4;
import p125O4.C3335V1;
import p125O4.C3382f3;
import p125O4.C3460w1;
import p129P.AbstractC3489c;
import p134P5.C3540c;
import p166T3.EnumC4510k;
import p166T3.RunnableC4514o;
import p172U1.AbstractC4686f0;
import p172U1.AbstractC4706p0;
import p172U1.C4657H0;
import p172U1.C4662M;
import p172U1.C4665P;
import p172U1.C4673Y;
import p172U1.C4676a0;
import p172U1.C4704o0;
import p172U1.C4707q;
import p172U1.C4708q0;
import p172U1.C4710r0;
import p172U1.C4711s;
import p172U1.C4716u0;
import p172U1.C4718v0;
import p172U1.InterfaceC4680c0;
import p186V6.InterfaceC5040a;
import p194W5.C5429g;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p199X1.InterfaceC5627j;
import p199X1.InterfaceC5634q;
import p199X1.InterfaceC5635r;
import p225a2.InterfaceC5883g;
import p225a2.InterfaceC5884h;
import p236b2.C6319e;
import p247c4.C6491A;
import p247c4.C6496e;
import p254d2.C6823b;
import p271f3.C7164h;
import p279g2.C7402D;
import p279g2.C7436g;
import p279g2.C7438h;
import p287h1.C7534h;
import p287h1.C7539m;
import p287h1.InterfaceC7535i;
import p288h2.C7540a;
import p288h2.C7541b;
import p288h2.C7547h;
import p288h2.InterfaceC7542c;
import p297i2.C7761k;
import p301i6.AbstractC8303B0;
import p301i6.AbstractC8321U;
import p301i6.AbstractC8367u;
import p301i6.C8354n0;
import p304j$.util.Objects;
import p339m6.InterfaceFutureC10167G;
import p396t3.BinderC11082i1;
import p396t3.C11008B0;
import p396t3.C11028L0;
import p396t3.C11046V;
import p396t3.C11049W0;
import p396t3.C11088k1;
import p396t3.C11094m1;
import p396t3.C11100o1;
import p396t3.C11112s1;
import p396t3.C11114t0;
import p396t3.C11115t1;
import p396t3.C11122w;
import p396t3.C11124w1;
import p396t3.C11128y;
import p396t3.InterfaceC11026K0;
import p396t3.InterfaceC11037Q;
import p396t3.InterfaceC11072f0;
import p396t3.InterfaceC11076g1;
import p396t3.InterfaceC11079h1;
import p396t3.InterfaceC11095n;
import p403u3.C11262H;
import p411v3.C11490a;
import p411v3.C11534z;
import p411v3.InterfaceC11492b;
import p411v3.InterfaceC11494c;
import p411v3.InterfaceC11496d;
import p442z0.AbstractC12295c;

/* renamed from: A2.p */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0087p implements InterfaceC1746r, InterfaceC5627j, InterfaceC5883g, InterfaceC7535i, InterfaceC5635r, InterfaceC5634q, InterfaceC11492b, InterfaceC11037Q, InterfaceC11072f0, InterfaceC11026K0, InterfaceC11079h1 {

    /* renamed from: m */
    public final /* synthetic */ int f328m;

    /* renamed from: n */
    public final /* synthetic */ Object f329n;

    /* renamed from: o */
    public final /* synthetic */ Object f330o;

    public /* synthetic */ C0087p(C7540a c7540a, C4711s c4711s, C7438h c7438h) {
        this.f328m = 10;
        this.f329n = c7540a;
        this.f330o = c4711s;
    }

    @Override // p396t3.InterfaceC11026K0
    /* renamed from: a */
    public void mo88a(C11114t0 c11114t0) {
        switch (this.f328m) {
            case 22:
                C11008B0 c11008b0 = ((C11028L0) this.f329n).f46873h;
                C4662M m18333b1 = c11008b0.f46807t.m18333b1();
                if (m18333b1 != null) {
                    AbstractC4686f0 abstractC4686f0 = (AbstractC4686f0) this.f330o;
                    c11008b0.f46792e.mo16775x(c11008b0.f46798k, c11008b0.m18012u(c11114t0), m18333b1.f18120a, abstractC4686f0);
                    break;
                }
                break;
            default:
                C11028L0 c11028l0 = (C11028L0) this.f329n;
                c11028l0.getClass();
                String str = ((C11262H) this.f330o).f47889m;
                if (TextUtils.isEmpty(str)) {
                    AbstractC5622e.m9364k("MediaSessionLegacyStub", "onRemoveQueueItem(): Media ID shouldn't be null");
                    break;
                } else {
                    C11100o1 c11100o1 = c11028l0.f46873h.f46807t;
                    if (c11100o1.mo5680Q0(17)) {
                        AbstractC4706p0 mo5733r0 = c11100o1.mo5733r0();
                        C4704o0 c4704o0 = new C4704o0();
                        for (int i8 = 0; i8 < mo5733r0.mo42o(); i8++) {
                            if (TextUtils.equals(mo5733r0.mo40m(i8, c4704o0, 0L).f18428c.f18120a, str)) {
                                c11100o1.mo5739u0(i8);
                                break;
                            }
                        }
                        break;
                    } else {
                        AbstractC5622e.m9364k("MediaSessionLegacyStub", "Can't remove item by ID without COMMAND_GET_TIMELINE being available");
                        break;
                    }
                }
        }
    }

    @Override // p199X1.InterfaceC5627j
    public void accept(Object obj) {
        switch (this.f328m) {
            case 1:
                C0047P c0047p = (C0047P) this.f329n;
                ((InterfaceC0048Q) obj).mo129J(c0047p.f105n, (C0039H) c0047p.f106o, (C0034D) this.f330o);
                break;
            case 24:
                C11100o1 c11100o1 = (C11100o1) obj;
                BinderC11082i1 binderC11082i1 = (BinderC11082i1) this.f329n;
                binderC11082i1.getClass();
                C4718v0 c4718v0 = (C4718v0) this.f330o;
                AbstractC8321U abstractC8321U = c4718v0.f18660D;
                if (!abstractC8321U.isEmpty()) {
                    C4716u0 mo1392c = c4718v0.mo1404a().mo1392c();
                    AbstractC8303B0 it = abstractC8321U.values().iterator();
                    while (it.hasNext()) {
                        C4710r0 c4710r0 = (C4710r0) it.next();
                        C4708q0 c4708q0 = (C4708q0) binderC11082i1.f47111h.f35973t.get(c4710r0.f18496a.f18450b);
                        if (c4708q0 == null || c4710r0.f18496a.f18449a != c4708q0.f18449a) {
                            mo1392c.mo1390a(c4710r0);
                        } else {
                            mo1392c.mo1390a(new C4710r0(c4708q0, c4710r0.f18497b));
                        }
                    }
                    c4718v0 = mo1392c.mo1391b();
                }
                c11100o1.mo5729p0(c4718v0);
                break;
            default:
                C11008B0 c11008b0 = (C11008B0) ((BinderC11082i1) this.f329n).f47108e.get();
                if (c11008b0 != null && !c11008b0.m18003k()) {
                    c11008b0.m18000h((C11114t0) this.f330o, false);
                    break;
                }
                break;
        }
    }

    @Override // p072I2.InterfaceC1746r
    /* renamed from: b */
    public InterfaceC1746r mo182b() {
        return this;
    }

    @Override // p199X1.InterfaceC5634q
    /* renamed from: c */
    public void mo87c(Object obj) {
        switch (this.f328m) {
            case 7:
                ((InterfaceC7542c) obj).mo6042b((C7540a) this.f329n, (C0034D) this.f330o);
                break;
            case 8:
                ((InterfaceC7542c) obj).mo6046g((C7540a) this.f329n, (C7436g) this.f330o);
                break;
            case 9:
                C7540a c7540a = (C7540a) this.f329n;
                C4657H0 c4657h0 = (C4657H0) this.f330o;
                ((InterfaceC7542c) obj).mo6048i(c7540a, c4657h0);
                int i8 = c4657h0.f18082a;
                break;
            case 10:
                ((InterfaceC7542c) obj).mo6050m((C7540a) this.f329n, (C4711s) this.f330o);
                break;
            case 11:
                ((InterfaceC7542c) obj).mo6052p((C7540a) this.f329n, (C7761k) this.f330o);
                break;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
            case AbstractC12295c.f51960e /* 15 */:
            case 16:
            default:
                ((InterfaceC4680c0) obj).mo6222u(((Integer) this.f330o).intValue(), ((C11094m1) ((C3540c) this.f329n).f12843m).m18317s());
                break;
            case 17:
                ((InterfaceC4680c0) obj).mo6222u(((Integer) this.f330o).intValue(), (C4662M) this.f329n);
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x005b, code lost:
    
        if (r2.f9015h.containsKey(r2.f9011d.mo15a()) != false) goto L26;
     */
    @Override // p225a2.InterfaceC5883g
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InterfaceC5884h mo254d() {
        int i8 = 2;
        switch (this.f328m) {
            case 2:
                C6823b mo254d = ((C6491A) this.f329n).mo254d();
                String str = (String) this.f330o;
                return new C3382f3(new C3460w1(mo254d, new C2268T9(str, i8)), new C2268T9(str, i8));
            case 3:
                InterfaceC5883g interfaceC5883g = (C6491A) this.f329n;
                PlaybackService playbackService = (PlaybackService) this.f330o;
                if (!PlaybackService.f26559P) {
                    C2466i4 c2466i4 = C2466i4.f8928b;
                    if (C2466i4.f8931e == null) {
                        if (C2466i4.f8933g == EnumC2302W4.f8337s) {
                            C2494k4 c2494k4 = (C2494k4) C2466i4.f8936j.getValue();
                            break;
                        }
                        interfaceC5883g = playbackService.f26571B;
                        if (interfaceC5883g == null) {
                            AbstractC5444k.m9032l("httpFactory");
                            throw null;
                        }
                    }
                }
                return interfaceC5883g.mo254d();
            default:
                C6496e c6496e = (C6496e) this.f329n;
                C6319e c6319e = (C6319e) this.f330o;
                boolean z8 = PlaybackService.f26562S;
                boolean z9 = PlaybackService.f26556M.f1533a.get();
                C3335V1 c3335v1 = C3335V1.f11987a;
                return (z8 || z9 || !C3335V1.m5906d()) ? c6496e.mo254d() : c6319e.mo254d();
        }
    }

    @Override // p072I2.InterfaceC1746r
    /* renamed from: e */
    public InterfaceC1746r mo185e(C5429g c5429g) {
        return this;
    }

    @Override // p396t3.InterfaceC11079h1
    /* renamed from: f */
    public Object mo319f(C11008B0 c11008b0, C11114t0 c11114t0, int i8) {
        switch (this.f328m) {
            case 25:
                return c11008b0.m18006o(c11114t0, (C11112s1) this.f329n, (Bundle) this.f330o);
            case 26:
            default:
                return c11008b0.m18003k() ? AbstractC6577C.m11693F(new C11124w1(-100)) : AbstractC5617G.m9305l0((InterfaceFutureC10167G) ((InterfaceC11079h1) this.f329n).mo319f(c11008b0, c11114t0, i8), new C0044M(c11008b0, c11114t0, (InterfaceC11076g1) this.f330o, 7));
            case 27:
                return c11008b0.f46792e.mo16775x(c11008b0.f46798k, c11008b0.m18012u(c11114t0), (String) this.f329n, (AbstractC4686f0) this.f330o);
            case 28:
                return c11008b0.m18003k() ? AbstractC6577C.m11693F(new C11124w1(-100)) : AbstractC5617G.m9305l0((InterfaceFutureC10167G) ((InterfaceC11079h1) this.f329n).mo319f(c11008b0, c11114t0, i8), new C0044M(c11008b0, c11114t0, (C11049W0) this.f330o, 6));
        }
    }

    @Override // p396t3.InterfaceC11037Q
    /* renamed from: g */
    public void mo320g(InterfaceC11095n interfaceC11095n, int i8) {
        switch (this.f328m) {
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                C11046V c11046v = (C11046V) this.f329n;
                c11046v.getClass();
                interfaceC11095n.mo18255Z0(c11046v.f46947c, i8, ((C4662M) this.f330o).m7715c(true), true);
                break;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                C11046V c11046v2 = (C11046V) this.f329n;
                c11046v2.getClass();
                interfaceC11095n.mo18264l0(c11046v2.f46947c, i8, ((C11112s1) this.f330o).m18368b(), Bundle.EMPTY);
                break;
            case AbstractC12295c.f51960e /* 15 */:
                C11046V c11046v3 = (C11046V) this.f329n;
                c11046v3.getClass();
                C4673Y c4673y = (C4673Y) this.f330o;
                Bundle bundle = new Bundle();
                bundle.putFloat(C4673Y.f18256e, c4673y.f18258a);
                bundle.putFloat(C4673Y.f18257f, c4673y.f18259b);
                interfaceC11095n.mo18238N0(c11046v3.f46947c, i8, bundle);
                break;
            case 16:
                C11046V c11046v4 = (C11046V) this.f329n;
                c11046v4.getClass();
                interfaceC11095n.mo18270p0(c11046v4.f46947c, i8, ((C4665P) this.f330o).m7723c());
                break;
            default:
                interfaceC11095n.mo18267n0(((C11046V) this.f329n).f46947c, i8, ((C4718v0) this.f330o).mo1405c());
                break;
        }
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [V6.a, W6.l] */
    @Override // p287h1.InterfaceC7535i
    /* renamed from: h */
    public Object mo91h(C7534h c7534h) {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        RunnableC4514o runnableC4514o = new RunnableC4514o(atomicBoolean, 1);
        EnumC4510k enumC4510k = EnumC4510k.f17455m;
        C7539m c7539m = c7534h.f31022c;
        if (c7539m != null) {
            c7539m.mo11832c(runnableC4514o, enumC4510k);
        }
        ((ExecutorService) this.f329n).execute(new RunnableC1237v(atomicBoolean, c7534h, (AbstractC5445l) this.f330o));
        return C0900B.f3255a;
    }

    @Override // p396t3.InterfaceC11072f0
    /* renamed from: j */
    public void mo259j(C11046V c11046v) {
        boolean z8;
        boolean z9;
        boolean z10;
        switch (this.f328m) {
            case 20:
                c11046v.m18140o1((C11094m1) this.f329n, (C11088k1) this.f330o);
                break;
            default:
                if (c11046v.mo18156v()) {
                    C4676a0 c4676a0 = c11046v.f46967w;
                    C4676a0 c4676a02 = (C4676a0) this.f330o;
                    boolean equals = Objects.equals(c4676a0, c4676a02);
                    C11115t1 c11115t1 = c11046v.f46966v;
                    C11115t1 c11115t12 = (C11115t1) this.f329n;
                    boolean equals2 = Objects.equals(c11115t1, c11115t12);
                    if (!equals || !equals2) {
                        c11046v.f46966v = c11115t12;
                        if (equals) {
                            z8 = false;
                        } else {
                            c11046v.f46967w = c4676a02;
                            C4676a0 c4676a03 = c11046v.f46969y;
                            C4676a0 m18041X0 = C11046V.m18041X0(c4676a02, c11046v.f46968x);
                            c11046v.f46969y = m18041X0;
                            z8 = !m18041X0.equals(c4676a03);
                        }
                        if (!equals2 || z8) {
                            C8354n0 c8354n0 = c11046v.f46964t;
                            C8354n0 c8354n02 = c11046v.f46965u;
                            C8354n0 m18050t1 = C11046V.m18050t1(c11046v.f46963s, c11046v.f46962r, c11115t12, c11046v.f46969y, c11046v.f46944I);
                            c11046v.f46964t = m18050t1;
                            c11046v.f46965u = C11046V.m18049s1(m18050t1, c11046v.f46962r, c11046v.f46944I, c11115t12, c11046v.f46969y);
                            C8354n0 c8354n03 = c11046v.f46964t;
                            c8354n03.getClass();
                            z9 = !AbstractC8367u.m13983l(c8354n03, c8354n0);
                            C8354n0 c8354n04 = c11046v.f46965u;
                            c8354n04.getClass();
                            z10 = !AbstractC8367u.m13983l(c8354n04, c8354n02);
                        } else {
                            z9 = false;
                            z10 = false;
                        }
                        if (z8) {
                            c11046v.f46953i.m9387f(13, new C11128y(c11046v, 18));
                        }
                        C11122w c11122w = c11046v.f46945a;
                        if (!equals2) {
                            c11122w.getClass();
                            AbstractC3489c.m6426F(Looper.myLooper() == c11122w.f47355q.getLooper());
                            c11122w.f47354p.mo16764J();
                        }
                        if (z10) {
                            c11122w.getClass();
                            AbstractC3489c.m6426F(Looper.myLooper() == c11122w.f47355q.getLooper());
                            c11122w.f47354p.getClass();
                        }
                        if (z9) {
                            c11122w.getClass();
                            AbstractC3489c.m6426F(Looper.myLooper() == c11122w.f47355q.getLooper());
                            c11122w.f47354p.mo16762E();
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // p072I2.InterfaceC1746r
    /* renamed from: k */
    public InterfaceC1746r mo191k(boolean z8) {
        return this;
    }

    @Override // p199X1.InterfaceC5635r
    /* renamed from: l */
    public void mo321l(Object obj, C4707q c4707q) {
        ((InterfaceC7542c) obj).mo6041a((C7402D) this.f330o, new C7541b(c4707q, ((C7547h) this.f329n).f31056q));
    }

    @Override // p072I2.InterfaceC1746r
    /* renamed from: m */
    public InterfaceC1743o[] mo192m(Uri uri, Map map) {
        C0097u c0097u = (C0097u) this.f329n;
        C5429g c5429g = c0097u.f363c;
        C4711s c4711s = (C4711s) this.f330o;
        return new InterfaceC1743o[]{c5429g.mo8988j(c4711s) ? new C7164h(c0097u.f363c.mo8969O(c4711s), null) : new C0095t(c4711s)};
    }

    @Override // p411v3.InterfaceC11492b
    /* renamed from: u */
    public InterfaceC11496d mo322u(C11534z c11534z, Looper looper, InterfaceC11494c interfaceC11494c, C11490a c11490a) {
        return ((C3540c) this.f329n).mo322u(c11534z, looper, new C6062z(interfaceC11494c, (AtomicReference) this.f330o), c11490a);
    }

    public /* synthetic */ C0087p(Object obj, int i8, Object obj2) {
        this.f328m = i8;
        this.f329n = obj;
        this.f330o = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C0087p(ExecutorService executorService, InterfaceC5040a interfaceC5040a) {
        this.f328m = 5;
        this.f329n = executorService;
        this.f330o = (AbstractC5445l) interfaceC5040a;
    }

    public /* synthetic */ C0087p(C11046V c11046v, C11112s1 c11112s1) {
        this.f328m = 14;
        Bundle bundle = Bundle.EMPTY;
        this.f329n = c11046v;
        this.f330o = c11112s1;
    }
}
