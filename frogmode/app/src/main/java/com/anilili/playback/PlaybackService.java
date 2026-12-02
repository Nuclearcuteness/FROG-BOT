package com.anilili.playback;

import android.app.ActivityManager;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.anilili.MainActivity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import p003A2.C0061c;
import p003A2.C0070g0;
import p003A2.C0087p;
import p003A2.C0097u;
import p005A4.AbstractC0165m;
import p015B6.C0374l;
import p019C1.C0431a;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0913l;
import p041E6.C0914m;
import p041E6.C0916o;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1148q;
import p050F6.C1157z;
import p055G2.AbstractC1225j;
import p055G2.RunnableC1218c;
import p068H7.C1497g;
import p070I0.AbstractC1573U;
import p091K4.AbstractC2554o8;
import p091K4.C2438g4;
import p091K4.C2466i4;
import p100L4.C2880c2;
import p100L4.EnumC2953y;
import p109M4.C3057n0;
import p112N.C3113J;
import p125O4.AbstractC3258C;
import p125O4.AbstractC3265D2;
import p125O4.AbstractC3313P2;
import p125O4.AbstractC3378f;
import p125O4.AbstractC3441r2;
import p125O4.C3260C1;
import p125O4.C3317Q2;
import p125O4.C3335V1;
import p125O4.C3340W2;
import p125O4.C3353a;
import p125O4.C3359b0;
import p125O4.C3367c3;
import p125O4.C3376e2;
import p125O4.C3386g2;
import p125O4.C3391h2;
import p125O4.C3396i2;
import p125O4.C3406k2;
import p125O4.C3411l2;
import p125O4.C3426o2;
import p125O4.C3431p2;
import p125O4.C3436q2;
import p125O4.C3467y0;
import p129P.AbstractC3487a;
import p164T1.C4481k;
import p172U1.C4656H;
import p172U1.C4661L;
import p172U1.C4662M;
import p172U1.C4679c;
import p172U1.InterfaceC4684e0;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p199X1.AbstractC5617G;
import p213Y6.AbstractC5779a;
import p225a2.C5891o;
import p236b2.C6319e;
import p236b2.C6336v;
import p241b7.C6433e;
import p244c1.AbstractC6463r;
import p246c3.C6483m;
import p247c4.C6491A;
import p247c4.C6494c;
import p247c4.C6496e;
import p270f2.RunnableC7125f0;
import p279g2.C7402D;
import p279g2.C7456q;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p301i6.AbstractC8318Q;
import p307j1.C8899k;
import p320k5.C9235a7;
import p322k7.C9497U;
import p322k7.C9528m0;
import p340m7.AbstractC10217o;
import p340m7.C10207e;
import p349o.AbstractC10303E;
import p396t3.AbstractServiceC11034O0;
import p396t3.C11056a;
import p396t3.C11059b;
import p396t3.C11099o0;
import p396t3.C11114t0;
import p396t3.C11120v0;
import p403u3.C11272S;
import p449z7.C12469C;
import p449z7.C12470D;
import p449z7.C12472F;
import p449z7.C12476J;

/* loaded from: classes.dex */
public final class PlaybackService extends AbstractServiceC11034O0 {

    /* renamed from: N */
    public static volatile C3367c3 f26557N;

    /* renamed from: O */
    public static volatile C6491A f26558O;

    /* renamed from: P */
    public static volatile boolean f26559P;

    /* renamed from: Q */
    public static volatile boolean f26560Q;

    /* renamed from: R */
    public static volatile boolean f26561R;

    /* renamed from: S */
    public static volatile boolean f26562S;

    /* renamed from: U */
    public static volatile String f26564U;

    /* renamed from: V */
    public static volatile String f26565V;

    /* renamed from: W */
    public static volatile InterfaceC4684e0 f26566W;

    /* renamed from: X */
    public static volatile InterfaceC5042c f26567X;

    /* renamed from: Y */
    public static volatile boolean f26568Y;

    /* renamed from: A */
    public C0374l f26570A;

    /* renamed from: B */
    public C3367c3 f26571B;

    /* renamed from: C */
    public ArrayList f26572C;

    /* renamed from: D */
    public long f26573D;

    /* renamed from: E */
    public boolean f26574E;

    /* renamed from: G */
    public boolean f26576G;

    /* renamed from: H */
    public volatile C12470D f26577H;

    /* renamed from: J */
    public boolean f26579J;

    /* renamed from: s */
    public C7402D f26582s;

    /* renamed from: t */
    public C3359b0 f26583t;

    /* renamed from: u */
    public C3260C1 f26584u;

    /* renamed from: v */
    public C11120v0 f26585v;

    /* renamed from: z */
    public boolean f26589z;

    /* renamed from: M */
    public static final C0431a f26556M = new C0431a();

    /* renamed from: T */
    public static volatile String f26563T = "Mozilla/5.0 (Linux; Android 14) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/137.0.0.0 Mobile Safari/537.36";

    /* renamed from: Z */
    public static final AtomicBoolean f26569Z = new AtomicBoolean(false);

    /* renamed from: w */
    public final C10207e f26586w = AbstractC7635F.m13221b(AbstractC4759u.m7874R(AbstractC7635F.m13223d(), AbstractC7655P.f31476b));

    /* renamed from: x */
    public final C10207e f26587x = AbstractC7635F.m13221b(AbstractC4759u.m7874R(AbstractC7635F.m13223d(), AbstractC10217o.f43607a.f36049r));

    /* renamed from: y */
    public final Object f26588y = new Object();

    /* renamed from: F */
    public boolean f26575F = true;

    /* renamed from: I */
    public final Handler f26578I = new Handler(Looper.getMainLooper());

    /* renamed from: K */
    public final RunnableC1218c f26580K = new RunnableC1218c(8, this);

    /* renamed from: L */
    public final String f26581L = "Playing on this device to keep the selected audio language.";

    /* JADX WARN: Code restructure failed: missing block: B:22:0x005a, code lost:
    
        p109M4.C3057n0.f11008a.m5415e("PlaybackService cast address refused for a receiver status=" + r7.f52603p + " cors=" + r0 + " host=" + ((p449z7.C12505z) r8.f5254b).f52735d);
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009f  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Boolean m11588h(PlaybackService playbackService, String str, boolean z8) {
        Object m7903z;
        Throwable m1988a;
        C12476J m2010f;
        String m19737c;
        boolean z9;
        boolean z10;
        C12470D c12470d = playbackService.f26577H;
        Object obj = null;
        if (c12470d == null) {
            return null;
        }
        try {
            C12472F c12472f = new C12472F();
            c12472f.m19719i(str);
            c12472f.m19715e("Origin", "https://www.gstatic.com");
            c12472f.m19715e("Range", "bytes=0-1023");
            c12472f.m19714d();
            C1497g m19712b = c12472f.m19712b();
            m2010f = c12470d.m19710b(m19712b).m2010f();
            try {
                m19737c = C12476J.m19737c("Access-Control-Allow-Origin", m2010f);
                z9 = true;
            } finally {
            }
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (m19737c == null || (!m19737c.equals("*") && !m19737c.equals("https://www.gstatic.com"))) {
            z10 = false;
            if (m2010f.m19739e() || (!z10 && z8)) {
                z9 = false;
            }
            m2010f.close();
            m7903z = Boolean.valueOf(z9);
            m1988a = C0914m.m1988a(m7903z);
            if (m1988a != null) {
                obj = m7903z;
            } else {
                C3057n0.f11008a.m5419t("PlaybackService cast address probe failed", m1988a);
            }
            return (Boolean) obj;
        }
        z10 = true;
        if (m2010f.m19739e()) {
        }
        z9 = false;
        m2010f.close();
        m7903z = Boolean.valueOf(z9);
        m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
        }
        return (Boolean) obj;
    }

    @Override // p396t3.AbstractServiceC11034O0
    /* renamed from: e */
    public final C11120v0 mo11589e(C11114t0 c11114t0) {
        C11120v0 c11120v0 = this.f26585v;
        if (c11120v0 != null) {
            return c11120v0;
        }
        AbstractC5444k.m9032l("session");
        throw null;
    }

    /* renamed from: i */
    public final void m11590i(String str, String str2) {
        String str3;
        C3057n0 c3057n0 = C3057n0.f11008a;
        C3260C1 c3260c1 = this.f26584u;
        if (c3260c1 == null || (str3 = c3260c1.m5767c()) == null) {
            str3 = "none";
        }
        AbstractC0165m.m381D("PlaybackService cast declined ", str, " receiver=", str3, c3057n0);
        AbstractC3258C.m5764a(str2);
        C3260C1 c3260c12 = this.f26584u;
        if (c3260c12 != null) {
            c3260c12.m5765a();
        }
    }

    /* renamed from: j */
    public final void m11591j() {
        C3260C1 c3260c1 = this.f26584u;
        if (c3260c1 == null) {
            return;
        }
        C4481k m5766b = c3260c1.m5766b();
        boolean m5799b0 = AbstractC3265D2.m5799b0(m5766b.mo5700b(), f26566W == m5766b, m5766b.mo5653D());
        RunnableC1218c runnableC1218c = this.f26580K;
        Handler handler = this.f26578I;
        if (m5799b0) {
            if (this.f26579J) {
                return;
            }
            this.f26579J = true;
            handler.postDelayed(runnableC1218c, 15000L);
            return;
        }
        if (this.f26579J) {
            this.f26579J = false;
            handler.removeCallbacks(runnableC1218c);
        }
    }

    /* renamed from: k */
    public final PendingIntent m11592k(String str) {
        Intent intent = new Intent(this, (Class<?>) MainActivity.class);
        intent.setFlags(603979776);
        if (str != null) {
            intent.putExtra("com.miruronative.extra.ROUTE", str);
        }
        PendingIntent activity = PendingIntent.getActivity(this, str != null ? str.hashCode() : 0, intent, 201326592);
        AbstractC5444k.m9027g(activity, "getActivity(...)");
        return activity;
    }

    /* JADX WARN: Code restructure failed: missing block: B:180:0x00cc, code lost:
    
        if (r0 != null) goto L35;
     */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m11593l(InterfaceC4684e0 interfaceC4684e0, InterfaceC4684e0 interfaceC4684e02, InterfaceC4684e0 interfaceC4684e03) {
        ArrayList arrayList;
        Object m7903z;
        int i8;
        Uri uri;
        String uri2;
        String str;
        int i9;
        AbstractC8318Q abstractC8318Q;
        int i10 = 1;
        if (f26566W == interfaceC4684e02) {
            return;
        }
        int mo5688U0 = interfaceC4684e0.mo5688U0();
        ArrayList arrayList2 = new ArrayList(mo5688U0);
        for (int i11 = 0; i11 < mo5688U0; i11++) {
            arrayList2.add(interfaceC4684e0.mo5678P0(i11));
        }
        C3260C1 c3260c1 = this.f26584u;
        boolean z8 = interfaceC4684e02 == (c3260c1 != null ? c3260c1.m5766b() : null);
        if (z8 && !arrayList2.isEmpty()) {
            int size = arrayList2.size();
            int i12 = 0;
            while (i12 < size) {
                Object obj = arrayList2.get(i12);
                i12++;
                C4662M c4662m = (C4662M) obj;
                C3359b0 c3359b0 = this.f26583t;
                if (c3359b0 == null) {
                    AbstractC5444k.m9032l("audioSelector");
                    throw null;
                }
                AbstractC5444k.m9025e(c4662m);
                if (!c3359b0.m5996j(c4662m)) {
                    m11590i("receiver cannot guarantee the selected audio", this.f26581L);
                    return;
                }
            }
        }
        long j8 = 0;
        if (z8) {
            this.f26572C = arrayList2;
            long mo5670L0 = interfaceC4684e0.mo5670L0();
            if (mo5670L0 < 0) {
                mo5670L0 = 0;
            }
            this.f26573D = mo5670L0;
            this.f26574E = false;
            arrayList = AbstractC3265D2.m5810h(arrayList2, f26565V, this.f26575F);
        } else {
            arrayList = this.f26572C;
            this.f26572C = null;
            if (arrayList != null) {
                if (arrayList.size() != arrayList2.size()) {
                    arrayList = null;
                }
                if (arrayList != null) {
                    Iterable m2343f0 = AbstractC1148q.m2343f0(arrayList);
                    if (!(m2343f0 instanceof Collection) || !((Collection) m2343f0).isEmpty()) {
                        C6433e it = m2343f0.iterator();
                        while (true) {
                            if (!it.f25940o) {
                                break;
                            }
                            int mo2221a = it.mo2221a();
                            if (!AbstractC5444k.m9023c(((C4662M) arrayList.get(mo2221a)).f18120a, ((C4662M) arrayList2.get(mo2221a)).f18120a)) {
                                arrayList = null;
                                break;
                            }
                        }
                    }
                }
            }
            arrayList = AbstractC3265D2.m5778I(arrayList2);
        }
        ArrayList arrayList3 = arrayList;
        int mo5699a0 = interfaceC4684e0.mo5699a0();
        int size2 = arrayList3.size() - 1;
        if (size2 < 0) {
            size2 = 0;
        }
        int m6301E = AbstractC3487a.m6301E(mo5699a0, 0, size2);
        if (z8 || this.f26574E) {
            long mo5670L02 = interfaceC4684e0.mo5670L0();
            if (mo5670L02 >= 0) {
                j8 = mo5670L02;
            }
        } else {
            j8 = this.f26573D;
        }
        boolean mo5653D = interfaceC4684e0.mo5653D();
        try {
            if (!arrayList3.isEmpty()) {
                interfaceC4684e02.mo5722m(arrayList3, m6301E, j8);
                interfaceC4684e02.mo5702c();
                interfaceC4684e02.mo5728p(mo5653D);
            }
            m7903z = C0900B.f3255a;
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        Object obj2 = m7903z;
        if (obj2 instanceof C0913l) {
            try {
                interfaceC4684e02.stop();
                interfaceC4684e02.mo5655E();
            } catch (Throwable th2) {
                AbstractC4759u.m7903z(th2);
            }
            C3057n0 c3057n0 = C3057n0.f11008a;
            C3260C1 c3260c12 = this.f26584u;
            String concat = "PlaybackService route transfer failed target=".concat(interfaceC4684e02 == (c3260c12 != null ? c3260c12.m5766b() : null) ? "remote" : "local");
            Throwable m1988a = C0914m.m1988a(obj2);
            if (m1988a == null) {
                throw new IllegalStateException("Required value was null.");
            }
            c3057n0.m5419t(concat, m1988a);
            return;
        }
        f26566W = interfaceC4684e02;
        C11120v0 c11120v0 = this.f26585v;
        if (c11120v0 == null) {
            AbstractC5444k.m9032l("session");
            throw null;
        }
        c11120v0.m18381i(interfaceC4684e03);
        interfaceC4684e0.stop();
        interfaceC4684e0.mo5655E();
        C3057n0 c3057n02 = C3057n0.f11008a;
        String str2 = z8 ? "remote" : "local";
        int size3 = arrayList3.size();
        if (arrayList3.isEmpty()) {
            i8 = 0;
        } else {
            int size4 = arrayList3.size();
            i8 = 0;
            int i13 = 0;
            while (i13 < size4) {
                Object obj3 = arrayList3.get(i13);
                i13++;
                C4656H c4656h = ((C4662M) obj3).f18121b;
                if (c4656h != null && (uri = c4656h.f18070a) != null && (uri2 = uri.toString()) != null && AbstractC3313P2.m5886c(uri2) && (i8 = i8 + 1) < 0) {
                    AbstractC1148q.m2352o0();
                    throw null;
                }
            }
        }
        StringBuilder m8450u = AbstractC5147m.m8450u("PlaybackService switched route=", size3, str2, " items=", " positionMs=");
        m8450u.append(j8);
        m8450u.append(" play=");
        m8450u.append(mo5653D);
        m8450u.append(" proxied=");
        m8450u.append(i8);
        c3057n02.m5415e(m8450u.toString());
        if (z8) {
            C3057n0 c3057n03 = C3057n0.f11008a;
            C3260C1 c3260c13 = this.f26584u;
            if (c3260c13 == null || (str = c3260c13.m5767c()) == null) {
                str = "none";
            }
            boolean z9 = f26565V != null;
            boolean z10 = this.f26575F;
            int size5 = arrayList3.size();
            int i14 = 0;
            int i15 = 0;
            while (i15 < size5) {
                Object obj4 = arrayList3.get(i15);
                i15++;
                C4656H c4656h2 = ((C4662M) obj4).f18121b;
                i14 += (c4656h2 == null || (abstractC8318Q = c4656h2.f18076g) == null) ? 0 : abstractC8318Q.size();
            }
            int size6 = arrayList3.size();
            int i16 = 0;
            int i17 = 0;
            while (i17 < size6) {
                Object obj5 = arrayList3.get(i17);
                i17 += i10;
                C4656H c4656h3 = ((C4662M) obj5).f18121b;
                Iterable iterable = c4656h3 != null ? c4656h3.f18076g : null;
                if (iterable == null) {
                    iterable = C1157z.f3959m;
                }
                Iterable<C4661L> iterable2 = iterable;
                if ((iterable2 instanceof Collection) && ((Collection) iterable2).isEmpty()) {
                    i9 = 0;
                } else {
                    i9 = 0;
                    for (C4661L c4661l : iterable2) {
                        List list = AbstractC3313P2.f11919a;
                        String uri3 = c4661l.f18106a.toString();
                        AbstractC5444k.m9027g(uri3, "toString(...)");
                        if (AbstractC3313P2.m5886c(uri3) && (i9 = i9 + 1) < 0) {
                            AbstractC1148q.m2352o0();
                            throw null;
                        }
                    }
                }
                i16 += i9;
                i10 = 1;
            }
            StringBuilder sb = new StringBuilder("PlaybackService cast handover receiver=");
            sb.append(str);
            sb.append(" gated=");
            sb.append(z9);
            sb.append(" proxyServing=");
            sb.append(z10);
            sb.append(" subtitleTracks=");
            sb.append(i14);
            sb.append(" proxiedSubtitles=");
            AbstractC10303E.m16441E(sb, i16, c3057n03);
        }
        m11591j();
    }

    @Override // p396t3.AbstractServiceC11034O0, android.app.Service
    public final void onCreate() {
        C3376e2 m5786Q;
        int i8 = 3;
        int i9 = 1;
        super.onCreate();
        C3057n0 c3057n0 = C3057n0.f11008a;
        c3057n0.m5415e("PlaybackService.onCreate");
        f26563T = "Mozilla/5.0 (Linux; Android 14) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/137.0.0.0 Mobile Safari/537.36";
        int i10 = 0;
        C5891o c5891o = new C5891o(0);
        c5891o.m9761g();
        C0916o c0916o = AbstractC2554o8.f9208a;
        C12469C c12469c = new C12469C();
        C9235a7 c9235a7 = C9235a7.f38924a;
        c12469c.f52518d.add(C9235a7.m15388e());
        C12469C m4783b = AbstractC2554o8.m4783b(c12469c);
        m4783b.m19707c(C2466i4.f8928b);
        m4783b.f52517c.add(C2438g4.f8837a);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        m4783b.m19706b(20L, timeUnit);
        m4783b.m19708d(30L, timeUnit);
        m4783b.f52520f = true;
        C12470D c12470d = new C12470D(m4783b);
        C6491A c6491a = new C6491A(c12470d, 16);
        ((C6494c) c6491a.f26214n).m11313a(AbstractC10303E.m16471y("User-Agent", "Mozilla/5.0 (Linux; Android 14) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/137.0.0.0 Mobile Safari/537.36"));
        C12469C m19709a = c12470d.m19709a();
        m19709a.m19705a(4000L, TimeUnit.MILLISECONDS);
        this.f26577H = new C12470D(m19709a);
        C3367c3 c3367c3 = new C3367c3(c5891o);
        this.f26571B = c3367c3;
        c3367c3.mo6016i(AbstractC1125G.m2225d0(new C0911j("User-Agent", "Mozilla/5.0 (Linux; Android 14) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/137.0.0.0 Mobile Safari/537.36")));
        c3057n0.m5415e("PlaybackService HTTP transport=DefaultHttpDataSource; Cronet pending");
        C3367c3 c3367c32 = this.f26571B;
        if (c3367c32 == null) {
            AbstractC5444k.m9032l("httpFactory");
            throw null;
        }
        f26557N = c3367c32;
        f26558O = c6491a;
        AbstractC7635F.m13243x(this.f26586w, null, null, new C3426o2(this, null), 3);
        C6496e c6496e = new C6496e(new C0087p(c6491a, i8, this), 8, new C0061c(17));
        C6319e c6319e = new C6319e();
        c6319e.f25517m = C3335V1.f11987a.m5909b(this);
        c6319e.f25519o = c6496e;
        c6319e.f25520p = 2;
        C0087p c0087p = new C0087p(c6496e, 4, c6319e);
        C3467y0 c3467y0 = C3467y0.f12539a;
        C0070g0 c0070g0 = new C0070g0(i8, new C11272S(this, c3467y0.m6276t(this, c0087p)));
        boolean m9564E = AbstractC5779a.m9564E(this);
        Object systemService = getSystemService("activity");
        AbstractC5444k.m9026f(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        ActivityManager activityManager = (ActivityManager) systemService;
        C3353a c3353a = new C3353a(new C3391h2(m9564E, activityManager, i10));
        C9497U c9497u = C2880c2.f10176T0;
        m5786Q = AbstractC3265D2.m5786Q((EnumC2953y) ((C9528m0) c9497u.f40064m).getValue(), m9564E, activityManager.isLowRamDevice(), activityManager.getMemoryClass(), false, false);
        String str = ((EnumC2953y) ((C9528m0) c9497u.f40064m).getValue()).f10673m;
        boolean isLowRamDevice = activityManager.isLowRamDevice();
        int memoryClass = activityManager.getMemoryClass();
        int m6067a = m5786Q.m6067a();
        Integer m6068b = m5786Q.m6068b();
        c3057n0.m5415e("PlaybackService buffer policy size=" + str + " tv=" + m9564E + " lowRam=" + isLowRamDevice + " memoryClassMb=" + memoryClass + " maxMs=" + m6067a + " bytes=" + (m6068b != null ? m6068b.intValue() : -1));
        this.f26583t = new C3359b0(this);
        C0097u c0097u = new C0097u(c0070g0);
        c0097u.m336d(new C3317Q2());
        C6319e c6319e2 = new C6319e();
        c3467y0.m6273p(this);
        C6336v c6336v = C3467y0.f12560v;
        if (c6336v == null) {
            AbstractC5444k.m9032l("downloadCache");
            throw null;
        }
        c6319e2.f25517m = c6336v;
        c6319e2.f25519o = null;
        c6319e2.f25518n = true;
        C3431p2 c3431p2 = new C3431p2(c0097u, new C0097u(new C11272S(this, c6319e2)));
        C7456q c7456q = new C7456q(this);
        C3359b0 c3359b0 = this.f26583t;
        if (c3359b0 == null) {
            AbstractC5444k.m9032l("audioSelector");
            throw null;
        }
        c7456q.m12969g(c3359b0);
        c7456q.m12965c(c3431p2);
        c7456q.m12966d(new C3340W2(this));
        c7456q.m12964b(c3353a);
        c7456q.m12967e();
        c7456q.m12968f();
        C7402D m12963a = c7456q.m12963a();
        C4679c c4679c = new C4679c();
        c4679c.m7759b();
        m12963a.mo5695Y(c4679c.m7758a(), true);
        m12963a.m12809v1();
        this.f26582s = m12963a;
        this.f26584u = AbstractC3265D2.m5816k(this);
        C7402D c7402d = this.f26582s;
        if (c7402d == null) {
            AbstractC5444k.m9032l("player");
            throw null;
        }
        f26566W = c7402d;
        C7402D c7402d2 = this.f26582s;
        if (c7402d2 == null) {
            AbstractC5444k.m9032l("player");
            throw null;
        }
        AbstractC3265D2.m5808g(c7402d2);
        C9528m0 c9528m0 = AbstractC3378f.f12200a;
        C7402D c7402d3 = this.f26582s;
        if (c7402d3 == null) {
            AbstractC5444k.m9032l("player");
            throw null;
        }
        AbstractC3378f.m6069a(c7402d3);
        C7402D c7402d4 = this.f26582s;
        if (c7402d4 == null) {
            AbstractC5444k.m9032l("player");
            throw null;
        }
        c7402d4.mo5656E0(new C3436q2(c7402d4, this));
        C3260C1 c3260c1 = this.f26584u;
        if (c3260c1 != null) {
            c3260c1.m5766b().mo5656E0(new C3436q2(c3260c1.m5766b(), this));
        }
        C10207e c10207e = this.f26587x;
        AbstractC7635F.m13243x(c10207e, null, null, new C3396i2(this, null), 3);
        AbstractC7635F.m13243x(c10207e, null, null, new C3406k2(), 3);
        C7402D c7402d5 = this.f26582s;
        if (c7402d5 == null) {
            AbstractC5444k.m9032l("player");
            throw null;
        }
        C3411l2 c3411l2 = new C3411l2(c7402d5);
        C6483m m5486a = new C3113J(this).m5486a();
        m5486a.m11241f();
        AbstractC5617G.m9285b0(this.f46906n, new RunnableC7125f0(this, 29, m5486a));
        C11099o0 c11099o0 = new C11099o0(this, c3411l2);
        c11099o0.m18328b(AbstractC3265D2.m5820m(this));
        c11099o0.m18330d(m11592k(null));
        c11099o0.m18329c(new C11272S(this, 14, c3411l2));
        C11120v0 m18327a = c11099o0.m18327a();
        this.f26585v = m18327a;
        C11056a c11056a = new C11056a(57376);
        c11056a.m18172b("Rewind 10 seconds");
        c11056a.m18174d(11);
        C11059b m18171a = c11056a.m18171a();
        C11056a c11056a2 = new C11056a(57375);
        c11056a2.m18172b("Forward 10 seconds");
        c11056a2.m18174d(12);
        m18327a.m18380h(AbstractC1148q.m2345h0(m18171a, c11056a2.m18171a()));
        C3260C1 c3260c12 = this.f26584u;
        if (c3260c12 != null) {
            C4481k m5766b = c3260c12.m5766b();
            c3260c12.m5768d(new C3386g2(this, m5766b, new C3411l2(m5766b), i9), new C3386g2(this, m5766b, c3411l2, 0));
        }
    }

    @Override // p396t3.AbstractServiceC11034O0, android.app.Service
    public final void onDestroy() {
        C0374l c0374l;
        C3057n0.f11008a.m5415e("PlaybackService.onDestroy");
        synchronized (this.f26588y) {
            this.f26589z = true;
            c0374l = this.f26570A;
            this.f26570A = null;
        }
        AbstractC7635F.m13228i(this.f26586w, null);
        AbstractC7635F.m13228i(this.f26587x, null);
        if (c0374l != null) {
            try {
                c0374l.mo15a();
            } catch (Throwable th) {
                AbstractC4759u.m7903z(th);
            }
        }
        f26556M.f1533a.getAndSet(false);
        this.f26578I.removeCallbacks(this.f26580K);
        this.f26579J = false;
        f26557N = null;
        f26566W = null;
        f26567X = null;
        C9528m0 c9528m0 = AbstractC3441r2.f12432a;
        Boolean bool = Boolean.FALSE;
        C9528m0 c9528m02 = AbstractC3441r2.f12432a;
        c9528m02.getClass();
        c9528m02.m15773k(null, bool);
        C11120v0 c11120v0 = this.f26585v;
        if (c11120v0 != null) {
            c11120v0.m18379g();
        }
        C3260C1 c3260c1 = this.f26584u;
        if (c3260c1 != null) {
            c3260c1.m5769e();
        }
        C7402D c7402d = this.f26582s;
        if (c7402d != null) {
            AbstractC3378f.m6070b(c7402d);
            C7402D c7402d2 = this.f26582s;
            if (c7402d2 == null) {
                AbstractC5444k.m9032l("player");
                throw null;
            }
            c7402d2.m12804q1();
        }
        super.onDestroy();
    }

    @Override // p396t3.AbstractServiceC11034O0, android.app.Service
    public final int onStartCommand(Intent intent, int i8, int i9) {
        String str;
        Object m7903z;
        Object systemService;
        super.onStartCommand(intent, i8, i9);
        InterfaceC4684e0 interfaceC4684e0 = f26566W;
        if ((interfaceC4684e0 != null ? interfaceC4684e0.mo5688U0() : 0) != 0) {
            return 1;
        }
        C3057n0 c3057n0 = C3057n0.f11008a;
        if (intent == null || (str = intent.getAction()) == null) {
            str = "none";
        }
        c3057n0.m5415e("PlaybackService foreground start with nothing queued; standing down action=".concat(str));
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                systemService = getSystemService(NotificationManager.class);
                NotificationManager notificationManager = (NotificationManager) systemService;
                if ((notificationManager != null ? notificationManager.getNotificationChannel("playback_handover") : null) == null && notificationManager != null) {
                    AbstractC1573U.m3464l();
                    notificationManager.createNotificationChannel(AbstractC1225j.m2532c());
                }
            }
            C8899k c8899k = new C8899k(this, "playback_handover");
            c8899k.m14806r();
            c8899k.m14803o(-2);
            c8899k.m14805q();
            Notification m14791b = c8899k.m14791b();
            AbstractC5444k.m9027g(m14791b, "build(...)");
            startForeground(4711, m14791b);
            AbstractC6463r.m11173G(this);
            m7903z = C0900B.f3255a;
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
            C3057n0.f11008a.m5415e("PlaybackService stand-down notification refused: ".concat(m1988a.getClass().getSimpleName()));
        }
        stopSelf();
        return 1;
    }

    @Override // p396t3.AbstractServiceC11034O0, android.app.Service
    public final void onTaskRemoved(Intent intent) {
        InterfaceC4684e0 interfaceC4684e0 = f26566W;
        C3057n0 c3057n0 = C3057n0.f11008a;
        boolean z8 = false;
        if (interfaceC4684e0 != null && interfaceC4684e0.mo5653D()) {
            z8 = true;
        }
        c3057n0.m5415e("PlaybackService.onTaskRemoved playing=" + z8);
        if (interfaceC4684e0 == null || !interfaceC4684e0.mo5653D() || interfaceC4684e0.mo5688U0() == 0) {
            stopSelf();
        }
    }
}
