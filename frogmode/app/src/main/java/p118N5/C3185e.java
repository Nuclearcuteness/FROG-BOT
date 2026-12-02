package p118N5;

import android.app.ActivityManager;
import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import android.util.SparseIntArray;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.AbstractC6568a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.chromium.net.UrlRequest;
import p008B.AbstractC0203L;
import p020C2.C0445e;
import p026D.C0478A;
import p095L.C2770w;
import p101L5.AbstractC2966h;
import p101L5.C2959a;
import p101L5.C2961c;
import p101L5.C2962d;
import p101L5.C2963e;
import p110M5.AbstractC3087f;
import p110M5.C3086e;
import p110M5.C3094m;
import p110M5.InterfaceC3084c;
import p112N.C3113J;
import p134P5.AbstractC3556s;
import p134P5.C3536D;
import p134P5.C3541d;
import p134P5.C3544g;
import p134P5.C3545h;
import p134P5.C3546i;
import p134P5.C3547j;
import p134P5.C3548k;
import p151R5.C3987b;
import p176U5.AbstractC4802a;
import p188W.AbstractC5147m;
import p220Z5.AbstractC5845c;
import p220Z5.AbstractC5846d;
import p220Z5.HandlerC5847e;
import p222a.AbstractC5852a;
import p229a6.AbstractC6026c;
import p283g6.C7516d;
import p283g6.C7518f;
import p300i5.AbstractC7972S3;
import p304j$.util.concurrent.ConcurrentHashMap;
import p384s.C10821a;
import p384s.C10826f;
import p395t2.AbstractC10980c;
import p403u3.C11272S;
import p442z0.AbstractC12295c;

/* renamed from: N5.e */
/* loaded from: classes3.dex */
public final class C3185e implements Handler.Callback {

    /* renamed from: A */
    public static final Status f11508A = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);

    /* renamed from: B */
    public static final Status f11509B = new Status(4, "The user must be signed in to make this API call.", null, null);

    /* renamed from: C */
    public static final Object f11510C = new Object();

    /* renamed from: D */
    public static C3185e f11511D;

    /* renamed from: m */
    public long f11512m;

    /* renamed from: n */
    public boolean f11513n;

    /* renamed from: o */
    public C3547j f11514o;

    /* renamed from: p */
    public C3987b f11515p;

    /* renamed from: q */
    public final Context f11516q;

    /* renamed from: r */
    public final C2962d f11517r;

    /* renamed from: s */
    public final C2770w f11518s;

    /* renamed from: t */
    public final AtomicInteger f11519t;

    /* renamed from: u */
    public final AtomicInteger f11520u;

    /* renamed from: v */
    public final ConcurrentHashMap f11521v;

    /* renamed from: w */
    public final C10826f f11522w;

    /* renamed from: x */
    public final C10826f f11523x;

    /* renamed from: y */
    public final HandlerC5847e f11524y;

    /* renamed from: z */
    public volatile boolean f11525z;

    public C3185e(Context context, Looper looper) {
        C2962d c2962d = C2962d.f10702d;
        this.f11512m = 10000L;
        this.f11513n = false;
        this.f11519t = new AtomicInteger(1);
        this.f11520u = new AtomicInteger(0);
        this.f11521v = new ConcurrentHashMap(5, 0.75f, 1);
        this.f11522w = new C10826f(0);
        this.f11523x = new C10826f(0);
        this.f11525z = true;
        this.f11516q = context;
        HandlerC5847e handlerC5847e = new HandlerC5847e(looper, this);
        Looper.getMainLooper();
        this.f11524y = handlerC5847e;
        this.f11517r = c2962d;
        this.f11518s = new C2770w(21);
        PackageManager packageManager = context.getPackageManager();
        if (AbstractC5852a.f23076n == null) {
            AbstractC5852a.f23076n = Boolean.valueOf(AbstractC7972S3.m13611z() && packageManager.hasSystemFeature("android.hardware.type.automotive"));
        }
        if (AbstractC5852a.f23076n.booleanValue()) {
            this.f11525z = false;
        }
        handlerC5847e.sendMessage(handlerC5847e.obtainMessage(6));
    }

    /* renamed from: c */
    public static Status m5568c(C3182b c3182b, C2959a c2959a) {
        return new Status(17, AbstractC5147m.m8444o("API: ", (String) c3182b.f11500b.f47927o, " is not available on this device. Connection failed with: ", String.valueOf(c2959a)), c2959a.f10693o, c2959a);
    }

    /* renamed from: f */
    public static C3185e m5569f(Context context) {
        C3185e c3185e;
        synchronized (f11510C) {
            try {
                if (f11511D == null) {
                    Looper looper = C3536D.m6513a().getLooper();
                    Context applicationContext = context.getApplicationContext();
                    Object obj = C2962d.f10701c;
                    f11511D = new C3185e(applicationContext, looper);
                }
                c3185e = f11511D;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c3185e;
    }

    /* renamed from: a */
    public final boolean m5570a() {
        if (this.f11513n) {
            return false;
        }
        C3546i c3546i = (C3546i) C3545h.m6528b().f12882a;
        if (c3546i != null && !c3546i.f12884n) {
            return false;
        }
        int i8 = ((SparseIntArray) this.f11518s.f9798n).get(203400000, -1);
        return i8 == -1 || i8 == 0;
    }

    /* renamed from: b */
    public final boolean m5571b(C2959a c2959a, int i8) {
        boolean booleanValue;
        boolean isInstantApp;
        PendingIntent activity;
        Boolean bool;
        C2962d c2962d = this.f11517r;
        Context context = this.f11516q;
        c2962d.getClass();
        synchronized (AbstractC4802a.class) {
            Context applicationContext = context.getApplicationContext();
            Context context2 = AbstractC4802a.f19046a;
            if (context2 != null && (bool = AbstractC4802a.f19047b) != null && context2 == applicationContext) {
                booleanValue = bool.booleanValue();
            }
            AbstractC4802a.f19047b = null;
            if (AbstractC7972S3.m13611z()) {
                isInstantApp = applicationContext.getPackageManager().isInstantApp();
                AbstractC4802a.f19047b = Boolean.valueOf(isInstantApp);
            } else {
                try {
                    context.getClassLoader().loadClass("com.google.android.instantapps.supervisor.InstantAppsRuntime");
                    AbstractC4802a.f19047b = Boolean.TRUE;
                } catch (ClassNotFoundException unused) {
                    AbstractC4802a.f19047b = Boolean.FALSE;
                }
            }
            AbstractC4802a.f19046a = applicationContext;
            booleanValue = AbstractC4802a.f19047b.booleanValue();
        }
        if (booleanValue) {
            return false;
        }
        int i9 = c2959a.f10692n;
        if (i9 == 0 || (activity = c2959a.f10693o) == null) {
            Intent m5241a = c2962d.m5241a(i9, context, null);
            activity = m5241a != null ? PendingIntent.getActivity(context, 0, m5241a, AbstractC6026c.f24022a | 134217728) : null;
        }
        if (activity == null) {
            return false;
        }
        int i10 = c2959a.f10692n;
        int i11 = GoogleApiActivity.f26690n;
        Intent intent = new Intent(context, (Class<?>) GoogleApiActivity.class);
        intent.putExtra("pending_intent", activity);
        intent.putExtra("failing_client_id", i8);
        intent.putExtra("notify_manager", true);
        c2962d.m5238g(context, i10, PendingIntent.getActivity(context, 0, intent, AbstractC5846d.f23059a | 134217728));
        return true;
    }

    /* renamed from: d */
    public final C3196p m5572d(AbstractC3087f abstractC3087f) {
        ConcurrentHashMap concurrentHashMap = this.f11521v;
        C3182b c3182b = abstractC3087f.f11104e;
        C3196p c3196p = (C3196p) concurrentHashMap.get(c3182b);
        if (c3196p == null) {
            c3196p = new C3196p(this, abstractC3087f);
            concurrentHashMap.put(c3182b, c3196p);
        }
        if (c3196p.f11536f.mo5465H()) {
            this.f11523x.add(c3182b);
        }
        c3196p.m5595k();
        return c3196p;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m5573e(C7516d c7516d, int i8, AbstractC3087f abstractC3087f) {
        C3202v c3202v;
        C3185e c3185e;
        if (i8 == 0) {
            return;
        }
        C3182b c3182b = abstractC3087f.f11104e;
        if (m5570a()) {
            C3546i c3546i = (C3546i) C3545h.m6528b().f12882a;
            boolean z8 = true;
            if (c3546i != null) {
                if (c3546i.f12884n) {
                    C3196p c3196p = (C3196p) this.f11521v.get(c3182b);
                    if (c3196p != null) {
                        InterfaceC3084c interfaceC3084c = c3196p.f11536f;
                        if (interfaceC3084c instanceof AbstractC6568a) {
                            AbstractC6568a abstractC6568a = (AbstractC6568a) interfaceC3084c;
                            if (abstractC6568a.f26721H != null && !abstractC6568a.mo5459A()) {
                                C3541d m5603f = C3202v.m5603f(c3196p, abstractC6568a, i8);
                                if (m5603f != null) {
                                    c3196p.f11546p++;
                                    z8 = m5603f.f12851o;
                                }
                            }
                        }
                    }
                    z8 = c3546i.f12885o;
                }
            }
            c3185e = this;
            c3202v = new C3202v(c3185e, i8, c3182b, z8 ? System.currentTimeMillis() : 0L, z8 ? SystemClock.elapsedRealtime() : 0L);
            if (c3202v == null) {
                C0478A c0478a = c7516d.f30983a;
                HandlerC5847e handlerC5847e = c3185e.f11524y;
                handlerC5847e.getClass();
                ExecutorC3194n executorC3194n = new ExecutorC3194n(0, handlerC5847e);
                c0478a.getClass();
                ((C3113J) c0478a.f1700c).m5488e(new C7518f(executorC3194n, c3202v));
                c0478a.m1217i();
                return;
            }
            return;
        }
        c3202v = null;
        c3185e = this;
        if (c3202v == null) {
        }
    }

    /* renamed from: g */
    public final void m5574g(C2959a c2959a, int i8) {
        if (m5571b(c2959a, i8)) {
            return;
        }
        HandlerC5847e handlerC5847e = this.f11524y;
        handlerC5847e.sendMessage(handlerC5847e.obtainMessage(5, i8, 0, c2959a));
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        C3196p c3196p;
        C2961c[] mo5560b;
        int i8 = 24;
        int i9 = message.what;
        switch (i9) {
            case 1:
                this.f11512m = true == ((Boolean) message.obj).booleanValue() ? 10000L : 300000L;
                this.f11524y.removeMessages(12);
                for (C3182b c3182b : this.f11521v.keySet()) {
                    HandlerC5847e handlerC5847e = this.f11524y;
                    handlerC5847e.sendMessageDelayed(handlerC5847e.obtainMessage(12, c3182b), this.f11512m);
                }
                return true;
            case 2:
                throw AbstractC10980c.m17931m(message.obj);
            case 3:
                for (C3196p c3196p2 : this.f11521v.values()) {
                    AbstractC3556s.m6540a(c3196p2.f11547q.f11524y);
                    c3196p2.f11545o = null;
                    c3196p2.m5595k();
                }
                return true;
            case 4:
            case 8:
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                C3204x c3204x = (C3204x) message.obj;
                C3196p c3196p3 = (C3196p) this.f11521v.get(c3204x.f11570c.f11104e);
                if (c3196p3 == null) {
                    c3196p3 = m5572d(c3204x.f11570c);
                }
                if (!c3196p3.f11536f.mo5465H() || this.f11520u.get() == c3204x.f11569b) {
                    c3196p3.m5596l(c3204x.f11568a);
                    return true;
                }
                c3204x.f11568a.mo5561c(f11508A);
                c3196p3.m5599o();
                return true;
            case 5:
                int i10 = message.arg1;
                C2959a c2959a = (C2959a) message.obj;
                Iterator it = this.f11521v.values().iterator();
                while (true) {
                    if (it.hasNext()) {
                        c3196p = (C3196p) it.next();
                        if (c3196p.f11541k == i10) {
                        }
                    } else {
                        c3196p = null;
                    }
                }
                if (c3196p == null) {
                    Log.wtf("GoogleApiManager", AbstractC0203L.m513n("Could not find API instance ", i10, " while trying to fail enqueued calls."), new Exception());
                    return true;
                }
                int i11 = c2959a.f10692n;
                if (i11 != 13) {
                    c3196p.m5587c(m5568c(c3196p.f11537g, c2959a));
                    return true;
                }
                this.f11517r.getClass();
                int i12 = AbstractC2966h.f10707c;
                c3196p.m5587c(new Status(17, AbstractC5147m.m8444o("Error resolution was canceled by the user, original error message: ", C2959a.m5233b(i11), ": ", c2959a.f10694p), null, null));
                return true;
            case 6:
                if (this.f11516q.getApplicationContext() instanceof Application) {
                    Application application = (Application) this.f11516q.getApplicationContext();
                    ComponentCallbacks2C3183c componentCallbacks2C3183c = ComponentCallbacks2C3183c.f11503q;
                    synchronized (componentCallbacks2C3183c) {
                        try {
                            if (!componentCallbacks2C3183c.f11507p) {
                                application.registerActivityLifecycleCallbacks(componentCallbacks2C3183c);
                                application.registerComponentCallbacks(componentCallbacks2C3183c);
                                componentCallbacks2C3183c.f11507p = true;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    componentCallbacks2C3183c.m5566a(new C3195o(this));
                    AtomicBoolean atomicBoolean = componentCallbacks2C3183c.f11505n;
                    boolean z8 = atomicBoolean.get();
                    AtomicBoolean atomicBoolean2 = componentCallbacks2C3183c.f11504m;
                    if (!z8) {
                        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
                        ActivityManager.getMyMemoryState(runningAppProcessInfo);
                        if (!atomicBoolean.getAndSet(true) && runningAppProcessInfo.importance > 100) {
                            atomicBoolean2.set(true);
                        }
                    }
                    if (!atomicBoolean2.get()) {
                        this.f11512m = 300000L;
                        return true;
                    }
                }
                return true;
            case 7:
                m5572d((AbstractC3087f) message.obj);
                return true;
            case 9:
                if (this.f11521v.containsKey(message.obj)) {
                    C3196p c3196p4 = (C3196p) this.f11521v.get(message.obj);
                    AbstractC3556s.m6540a(c3196p4.f11547q.f11524y);
                    if (c3196p4.f11543m) {
                        c3196p4.m5595k();
                        return true;
                    }
                }
                return true;
            case 10:
                C10826f c10826f = this.f11523x;
                c10826f.getClass();
                C10821a c10821a = new C10821a(c10826f);
                while (c10821a.hasNext()) {
                    C3196p c3196p5 = (C3196p) this.f11521v.remove((C3182b) c10821a.next());
                    if (c3196p5 != null) {
                        c3196p5.m5599o();
                    }
                }
                this.f11523x.clear();
                return true;
            case 11:
                if (this.f11521v.containsKey(message.obj)) {
                    C3196p c3196p6 = (C3196p) this.f11521v.get(message.obj);
                    C3185e c3185e = c3196p6.f11547q;
                    AbstractC3556s.m6540a(c3185e.f11524y);
                    boolean z9 = c3196p6.f11543m;
                    if (z9) {
                        if (z9) {
                            C3185e c3185e2 = c3196p6.f11547q;
                            HandlerC5847e handlerC5847e2 = c3185e2.f11524y;
                            C3182b c3182b2 = c3196p6.f11537g;
                            handlerC5847e2.removeMessages(11, c3182b2);
                            c3185e2.f11524y.removeMessages(9, c3182b2);
                            c3196p6.f11543m = false;
                        }
                        c3196p6.m5587c(c3185e.f11517r.m5242b(c3185e.f11516q, C2963e.f10703a) == 18 ? new Status(21, "Connection timed out waiting for Google Play services update to complete.", null, null) : new Status(22, "API failed to connect while resuming due to an unknown error.", null, null));
                        c3196p6.f11536f.mo5468x("Timing out connection while resuming.");
                        return true;
                    }
                }
                return true;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                if (this.f11521v.containsKey(message.obj)) {
                    C3196p c3196p7 = (C3196p) this.f11521v.get(message.obj);
                    AbstractC3556s.m6540a(c3196p7.f11547q.f11524y);
                    InterfaceC3084c interfaceC3084c = c3196p7.f11536f;
                    if (interfaceC3084c.mo5466v() && c3196p7.f11540j.isEmpty()) {
                        C11272S c11272s = c3196p7.f11538h;
                        if (((Map) c11272s.f47926n).isEmpty() && ((Map) c11272s.f47927o).isEmpty()) {
                            interfaceC3084c.mo5468x("Timing out service connection.");
                            return true;
                        }
                        c3196p7.m5592h();
                    }
                    return true;
                }
                return true;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                throw AbstractC10980c.m17931m(message.obj);
            case AbstractC12295c.f51960e /* 15 */:
                C3197q c3197q = (C3197q) message.obj;
                if (this.f11521v.containsKey(c3197q.f11548a)) {
                    C3196p c3196p8 = (C3196p) this.f11521v.get(c3197q.f11548a);
                    if (c3196p8.f11544n.contains(c3197q) && !c3196p8.f11543m) {
                        if (c3196p8.f11536f.mo5466v()) {
                            c3196p8.m5589e();
                            return true;
                        }
                        c3196p8.m5595k();
                        return true;
                    }
                }
                return true;
            case 16:
                C3197q c3197q2 = (C3197q) message.obj;
                if (this.f11521v.containsKey(c3197q2.f11548a)) {
                    C3196p c3196p9 = (C3196p) this.f11521v.get(c3197q2.f11548a);
                    if (c3196p9.f11544n.remove(c3197q2)) {
                        C3185e c3185e3 = c3196p9.f11547q;
                        c3185e3.f11524y.removeMessages(15, c3197q2);
                        c3185e3.f11524y.removeMessages(16, c3197q2);
                        C2961c c2961c = c3197q2.f11549b;
                        LinkedList<AbstractC3201u> linkedList = c3196p9.f11535e;
                        ArrayList arrayList = new ArrayList(linkedList.size());
                        for (AbstractC3201u abstractC3201u : linkedList) {
                            if (abstractC3201u != null && (mo5560b = abstractC3201u.mo5560b(c3196p9)) != null) {
                                int length = mo5560b.length;
                                int i13 = 0;
                                while (true) {
                                    if (i13 >= length) {
                                        break;
                                    }
                                    if (!AbstractC3556s.m6547h(mo5560b[i13], c2961c)) {
                                        i13++;
                                    } else if (i13 >= 0) {
                                        arrayList.add(abstractC3201u);
                                    }
                                }
                            }
                        }
                        int size = arrayList.size();
                        for (int i14 = 0; i14 < size; i14++) {
                            AbstractC3201u abstractC3201u2 = (AbstractC3201u) arrayList.get(i14);
                            linkedList.remove(abstractC3201u2);
                            abstractC3201u2.mo5562d(new C3094m(c2961c));
                        }
                    }
                }
                return true;
            case 17:
                C3547j c3547j = this.f11514o;
                if (c3547j != null) {
                    if (c3547j.f12888m > 0 || m5570a()) {
                        if (this.f11515p == null) {
                            this.f11515p = new C3987b(this.f11516q, C3987b.f14670j, C3548k.f12890b, C3086e.f11097c);
                        }
                        C3987b c3987b = this.f11515p;
                        c3987b.getClass();
                        C3192l m5577b = C3192l.m5577b();
                        m5577b.f11528a = new C2961c[]{AbstractC5845c.f23057a};
                        m5577b.f11529b = false;
                        m5577b.f11531d = new C0445e(i8, c3547j);
                        c3987b.m5472c(2, m5577b.m5578a());
                    }
                    this.f11514o = null;
                    return true;
                }
                return true;
            case 18:
                C3203w c3203w = (C3203w) message.obj;
                if (c3203w.f11566c == 0) {
                    C3547j c3547j2 = new C3547j(c3203w.f11565b, Arrays.asList(c3203w.f11564a));
                    if (this.f11515p == null) {
                        this.f11515p = new C3987b(this.f11516q, C3987b.f14670j, C3548k.f12890b, C3086e.f11097c);
                    }
                    C3987b c3987b2 = this.f11515p;
                    c3987b2.getClass();
                    C3192l m5577b2 = C3192l.m5577b();
                    m5577b2.f11528a = new C2961c[]{AbstractC5845c.f23057a};
                    m5577b2.f11529b = false;
                    m5577b2.f11531d = new C0445e(i8, c3547j2);
                    c3987b2.m5472c(2, m5577b2.m5578a());
                    return true;
                }
                C3547j c3547j3 = this.f11514o;
                if (c3547j3 != null) {
                    List list = c3547j3.f12889n;
                    if (c3547j3.f12888m != c3203w.f11565b || (list != null && list.size() >= c3203w.f11567d)) {
                        this.f11524y.removeMessages(17);
                        C3547j c3547j4 = this.f11514o;
                        if (c3547j4 != null) {
                            if (c3547j4.f12888m > 0 || m5570a()) {
                                if (this.f11515p == null) {
                                    this.f11515p = new C3987b(this.f11516q, C3987b.f14670j, C3548k.f12890b, C3086e.f11097c);
                                }
                                C3987b c3987b3 = this.f11515p;
                                c3987b3.getClass();
                                C3192l m5577b3 = C3192l.m5577b();
                                m5577b3.f11528a = new C2961c[]{AbstractC5845c.f23057a};
                                m5577b3.f11529b = false;
                                m5577b3.f11531d = new C0445e(i8, c3547j4);
                                c3987b3.m5472c(2, m5577b3.m5578a());
                            }
                            this.f11514o = null;
                        }
                    } else {
                        C3547j c3547j5 = this.f11514o;
                        C3544g c3544g = c3203w.f11564a;
                        if (c3547j5.f12889n == null) {
                            c3547j5.f12889n = new ArrayList();
                        }
                        c3547j5.f12889n.add(c3544g);
                    }
                }
                if (this.f11514o == null) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(c3203w.f11564a);
                    this.f11514o = new C3547j(c3203w.f11565b, arrayList2);
                    HandlerC5847e handlerC5847e3 = this.f11524y;
                    handlerC5847e3.sendMessageDelayed(handlerC5847e3.obtainMessage(17), c3203w.f11566c);
                    return true;
                }
                return true;
            case 19:
                this.f11513n = false;
                return true;
            default:
                Log.w("GoogleApiManager", "Unknown message id: " + i9);
                return false;
        }
    }
}
