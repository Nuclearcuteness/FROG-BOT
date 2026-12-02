package p288h2;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.media.session.MediaController;
import android.media.session.PlaybackState;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.RemoteException;
import android.os.SystemClock;
import android.os.Trace;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.session.HandlerC6042f;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.view.ActionMode;
import android.view.Menu;
import android.view.Surface;
import android.view.ViewGroup;
import com.google.android.datatransport.cct.CctBackendFactory;
import com.google.android.datatransport.runtime.backends.TransportBackendDiscovery;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import org.chromium.net.C10375b;
import p003A2.C0064d0;
import p003A2.C0105y;
import p037E2.InterfaceC0736r;
import p041E6.C0913l;
import p041E6.C0914m;
import p042E7.C0937j;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1149r;
import p072I2.C1726K;
import p072I2.InterfaceC1745q;
import p091K4.C2385c7;
import p101L5.C2967i;
import p129P.AbstractC3488b;
import p134P5.C3540c;
import p159S4.C4115U0;
import p172U1.C4707q;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p199X1.AbstractC5617G;
import p199X1.C5615E;
import p199X1.C5633p;
import p199X1.C5642y;
import p225a2.C5885i;
import p225a2.C5887k;
import p248c5.AbstractC6537b;
import p279g2.C7436g;
import p293h7.C7691l;
import p297i2.RunnableC7759i;
import p301i6.AbstractC8318Q;
import p301i6.C8316O;
import p303j.C8868l;
import p303j.LayoutInflaterFactory2C8877u;
import p320k5.C9165T0;
import p335m2.C10120a;
import p335m2.C10121b;
import p335m2.C10127h;
import p335m2.C10139t;
import p341n.AbstractC10229a;
import p341n.C10233e;
import p349o.MenuC10300B;
import p349o.MenuC10317m;
import p358p.C10463l;
import p361p2.C10571l;
import p361p2.C10574o;
import p361p2.C10577r;
import p361p2.InterfaceC10578s;
import p362p3.C10581B;
import p362p3.C10583D;
import p362p3.C10585F;
import p362p3.InterfaceC10580A;
import p379r2.C10751c;
import p379r2.C10753e;
import p379r2.C10762n;
import p379r2.InterfaceC10758j;
import p381r5.C10795e;
import p384s.C10817H;
import p390s5.InterfaceC10889a;
import p394t1.AbstractC10914J;
import p394t1.AbstractC10974z;
import p394t1.C10920P;
import p395t2.InterfaceC10998u;
import p396t3.C11046V;
import p397t5.C11134a;
import p397t5.InterfaceC11135b;
import p403u3.C11256B;
import p403u3.C11257C;
import p403u3.C11258D;
import p403u3.C11259E;
import p403u3.C11260F;
import p403u3.C11261G;
import p403u3.C11262H;
import p403u3.C11271Q;
import p403u3.C11281a0;
import p403u3.C11285d;
import p403u3.InterfaceC11289h;
import p411v3.C11484U;
import p411v3.C11490a;
import p411v3.C11534z;
import p411v3.InterfaceC11492b;
import p411v3.InterfaceC11494c;
import p411v3.InterfaceC11496d;
import p438y5.C12264a;
import p438y5.C12270g;
import p438y5.C12272i;
import p449z7.C12476J;
import p449z7.InterfaceC12489j;

/* renamed from: h2.b */
/* loaded from: classes3.dex */
public final class C7541b implements InterfaceC12489j, InterfaceC10578s, InterfaceC10580A, InterfaceC10758j, InterfaceC0736r, InterfaceC11492b, InterfaceC11135b {

    /* renamed from: m */
    public final Object f31039m;

    /* renamed from: n */
    public Object f31040n;

    public /* synthetic */ C7541b(Object obj, Object obj2) {
        this.f31039m = obj;
        this.f31040n = obj2;
    }

    @Override // p361p2.InterfaceC10578s
    /* renamed from: D */
    public InterfaceC0736r mo13052D(C10574o c10574o, C10571l c10571l) {
        ((C10463l) this.f31039m).getClass();
        return new C7541b(new C10577r(c10574o, c10571l), (List) this.f31040n);
    }

    @Override // p037E2.InterfaceC0736r
    /* renamed from: X */
    public Object mo1600X(Uri uri, C5887k c5887k) {
        InterfaceC10998u interfaceC10998u = (InterfaceC10998u) ((InterfaceC0736r) this.f31039m).mo1600X(uri, c5887k);
        List list = (List) this.f31040n;
        return (list == null || list.isEmpty()) ? interfaceC10998u : (InterfaceC10998u) interfaceC10998u.mo15049a(list);
    }

    /* renamed from: a */
    public void m13053a(C11262H c11262h, int i8) {
        C11256B c11256b = (C11256B) this.f31039m;
        if ((c11256b.f47879a.getFlags() & 4) == 0) {
            throw new UnsupportedOperationException("This session doesn't support queue management operations");
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION", AbstractC6537b.m11516u(c11262h, MediaDescriptionCompat.CREATOR));
        bundle.putInt("android.support.v4.media.session.command.ARGUMENT_INDEX", i8);
        c11256b.f47879a.sendCommand("android.support.v4.media.session.command.ADD_QUEUE_ITEM_AT", bundle, null);
    }

    @Override // p362p3.InterfaceC10580A
    /* renamed from: c */
    public void mo4584c(C5642y c5642y) {
        C10583D c10583d;
        if (c5642y.m9396B() == 0 && (c5642y.m9396B() & 128) != 0) {
            c5642y.m9409O(6);
            int m9410a = c5642y.m9410a() / 4;
            int i8 = 0;
            while (true) {
                c10583d = (C10583D) this.f31040n;
                if (i8 >= m9410a) {
                    break;
                }
                C1726K c1726k = (C1726K) this.f31039m;
                c5642y.m9418l(c1726k.f6136b, 0, 4);
                c1726k.m3784q(0);
                int m3776i = c1726k.m3776i(16);
                c1726k.m3787t(3);
                if (m3776i == 0) {
                    c1726k.m3787t(13);
                } else {
                    int m3776i2 = c1726k.m3776i(13);
                    if (c10583d.f44958h.get(m3776i2) == null) {
                        SparseArray sparseArray = c10583d.f44958h;
                        C2385c7 c2385c7 = new C2385c7();
                        c2385c7.f8651q = c10583d;
                        c2385c7.f8648n = new C1726K(5, new byte[5]);
                        c2385c7.f8649o = new SparseArray();
                        c2385c7.f8650p = new SparseIntArray();
                        c2385c7.f8647m = m3776i2;
                        sparseArray.put(m3776i2, new C10581B(c2385c7));
                        c10583d.f44964n++;
                    }
                }
                i8++;
            }
            if (c10583d.f44951a != 2) {
                c10583d.f44958h.remove(0);
            }
        }
    }

    /* renamed from: e */
    public boolean m13054e(int i8) {
        return ((C4707q) this.f31039m).f18446a.get(i8);
    }

    @Override // p449z7.InterfaceC12489j
    /* renamed from: f */
    public void mo435f(C0937j c0937j, IOException iOException) {
        AbstractC5444k.m9028h(c0937j, "call");
        C7691l c7691l = (C7691l) this.f31039m;
        if (c7691l.m13314z()) {
            c7691l.mo623k(AbstractC4759u.m7903z(iOException));
        }
    }

    @Override // p379r2.InterfaceC10758j
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public C4115U0 mo7958d(C3540c c3540c) {
        MediaCodec mediaCodec;
        String str = ((C10762n) c3540c.f12843m).f45754a;
        C4115U0 c4115u0 = null;
        try {
            Trace.beginSection("createCodec:" + str);
            mediaCodec = MediaCodec.createByCodecName(str);
            try {
                C4115U0 c4115u02 = new C4115U0(mediaCodec, (HandlerThread) ((C10751c) this.f31039m).get(), new C10753e(mediaCodec, (HandlerThread) ((C10751c) this.f31040n).get()), (C10127h) c3540c.f12848r);
                try {
                    Trace.endSection();
                    Surface surface = (Surface) c3540c.f12846p;
                    C4115U0.m7293c(c4115u02, (MediaFormat) c3540c.f12844n, surface, (MediaCrypto) c3540c.f12847q, (surface == null && ((C10762n) c3540c.f12843m).f45761h && Build.VERSION.SDK_INT >= 35) ? 8 : 0);
                    return c4115u02;
                } catch (Exception e3) {
                    e = e3;
                    c4115u0 = c4115u02;
                    if (c4115u0 != null) {
                        c4115u0.mo7301a();
                    } else if (mediaCodec != null) {
                        mediaCodec.release();
                    }
                    throw e;
                }
            } catch (Exception e8) {
                e = e8;
            }
        } catch (Exception e9) {
            e = e9;
            mediaCodec = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [s5.a] */
    @Override // p033D6.InterfaceC0639a
    public Object get() {
        C2967i c2967i = new C2967i(3);
        C2967i c2967i2 = new C2967i(2);
        C12264a c12264a = C12264a.f51829f;
        Object obj = ((C10795e) this.f31039m).get();
        InterfaceC11135b interfaceC11135b = (C10795e) this.f31040n;
        return new C12270g(c2967i, c2967i2, c12264a, (C12272i) obj, interfaceC11135b instanceof InterfaceC10889a ? (InterfaceC10889a) interfaceC11135b : new C11134a(interfaceC11135b));
    }

    /* renamed from: h */
    public void m13056h(C7436g c7436g) {
        synchronized (c7436g) {
        }
        Handler handler = (Handler) this.f31039m;
        if (handler != null) {
            handler.post(new RunnableC7759i(this, c7436g, 1));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0046  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public CctBackendFactory m13057i(String str) {
        Bundle bundle;
        Map map;
        PackageManager packageManager;
        if (((Map) this.f31040n) == null) {
            Context context = (Context) this.f31039m;
            try {
                packageManager = context.getPackageManager();
            } catch (PackageManager.NameNotFoundException unused) {
                Log.w("BackendRegistry", "Application info not found.");
            }
            if (packageManager == null) {
                Log.w("BackendRegistry", "Context has no PackageManager.");
            } else {
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) TransportBackendDiscovery.class), 128);
                if (serviceInfo == null) {
                    Log.w("BackendRegistry", "TransportBackendDiscovery has no service info.");
                } else {
                    bundle = serviceInfo.metaData;
                    if (bundle != null) {
                        Log.w("BackendRegistry", "Could not retrieve metadata, returning empty list of transport backends.");
                        map = Collections.EMPTY_MAP;
                    } else {
                        HashMap hashMap = new HashMap();
                        for (String str2 : bundle.keySet()) {
                            Object obj = bundle.get(str2);
                            if ((obj instanceof String) && str2.startsWith("backend:")) {
                                for (String str3 : ((String) obj).split(",", -1)) {
                                    String trim = str3.trim();
                                    if (!trim.isEmpty()) {
                                        hashMap.put(trim, str2.substring(8));
                                    }
                                }
                            }
                        }
                        map = hashMap;
                    }
                    this.f31040n = map;
                }
            }
            bundle = null;
            if (bundle != null) {
            }
            this.f31040n = map;
        }
        String str4 = (String) ((Map) this.f31040n).get(str);
        if (str4 == null) {
            return null;
        }
        try {
            return (CctBackendFactory) Class.forName(str4).asSubclass(CctBackendFactory.class).getDeclaredConstructor(null).newInstance(null);
        } catch (ClassNotFoundException e3) {
            Log.w("BackendRegistry", "Class " + str4 + " is not found.", e3);
            return null;
        } catch (IllegalAccessException e8) {
            Log.w("BackendRegistry", "Could not instantiate " + str4 + ".", e8);
            return null;
        } catch (InstantiationException e9) {
            Log.w("BackendRegistry", "Could not instantiate " + str4 + ".", e9);
            return null;
        } catch (NoSuchMethodException e10) {
            Log.w("BackendRegistry", "Could not instantiate ".concat(str4), e10);
            return null;
        } catch (InvocationTargetException e11) {
            Log.w("BackendRegistry", "Could not instantiate ".concat(str4), e11);
            return null;
        }
    }

    /* renamed from: j */
    public C7540a m13058j(int i8) {
        C7540a c7540a = (C7540a) ((SparseArray) this.f31040n).get(i8);
        c7540a.getClass();
        return c7540a;
    }

    /* renamed from: k */
    public C11258D m13059k() {
        MediaController.PlaybackInfo playbackInfo = ((C11256B) this.f31039m).f47879a.getPlaybackInfo();
        if (playbackInfo != null) {
            return new C11258D(playbackInfo.getPlaybackType(), C11285d.m18531a(playbackInfo.getAudioAttributes()), playbackInfo.getVolumeControl(), playbackInfo.getMaxVolume(), playbackInfo.getCurrentVolume());
        }
        return null;
    }

    /* renamed from: l */
    public C11281a0 m13060l() {
        C11256B c11256b = (C11256B) this.f31039m;
        InterfaceC11289h m18492a = c11256b.f47883e.m18492a();
        if (m18492a != null) {
            try {
                return m18492a.mo18482b();
            } catch (RemoteException | SecurityException e3) {
                Log.e("MediaControllerCompat", "Dead object in getPlaybackState.", e3);
            }
        }
        PlaybackState playbackState = c11256b.f47879a.getPlaybackState();
        if (playbackState != null) {
            return C11281a0.m18525a(playbackState);
        }
        return null;
    }

    /* renamed from: m */
    public C10375b m13061m() {
        MediaController.TransportControls transportControls = ((C11256B) this.f31039m).f47879a.getTransportControls();
        int i8 = Build.VERSION.SDK_INT;
        return i8 >= 29 ? new C11261G(22, transportControls) : i8 >= 24 ? new C11260F(22, transportControls) : i8 >= 23 ? new C11259E(22, transportControls) : new C10375b(22, transportControls);
    }

    /* renamed from: n */
    public void m13062n(AbstractC10229a abstractC10229a) {
        C0064d0 c0064d0 = (C0064d0) this.f31039m;
        ((ActionMode.Callback) c0064d0.f163n).onDestroyActionMode(c0064d0.m215k(abstractC10229a));
        LayoutInflaterFactory2C8877u layoutInflaterFactory2C8877u = (LayoutInflaterFactory2C8877u) this.f31040n;
        if (layoutInflaterFactory2C8877u.f37109A != null) {
            layoutInflaterFactory2C8877u.f37149r.getDecorView().removeCallbacks(layoutInflaterFactory2C8877u.f37110B);
        }
        if (layoutInflaterFactory2C8877u.f37157z != null) {
            C10920P c10920p = layoutInflaterFactory2C8877u.f37111C;
            if (c10920p != null) {
                c10920p.m17780b();
            }
            C10920P m17767a = AbstractC10914J.m17767a(layoutInflaterFactory2C8877u.f37157z);
            m17767a.m17779a(0.0f);
            layoutInflaterFactory2C8877u.f37111C = m17767a;
            m17767a.m17782d(new C8868l(2, this));
        }
        layoutInflaterFactory2C8877u.f37156y = null;
        ViewGroup viewGroup = layoutInflaterFactory2C8877u.f37114F;
        WeakHashMap weakHashMap = AbstractC10914J.f46500a;
        AbstractC10974z.m17896c(viewGroup);
        layoutInflaterFactory2C8877u.m14739x();
    }

    /* renamed from: o */
    public boolean m13063o(AbstractC10229a abstractC10229a, MenuC10317m menuC10317m) {
        ViewGroup viewGroup = ((LayoutInflaterFactory2C8877u) this.f31040n).f37114F;
        WeakHashMap weakHashMap = AbstractC10914J.f46500a;
        AbstractC10974z.m17896c(viewGroup);
        C0064d0 c0064d0 = (C0064d0) this.f31039m;
        C10233e m215k = c0064d0.m215k(abstractC10229a);
        C10817H c10817h = (C10817H) c0064d0.f166q;
        Menu menu = (Menu) c10817h.get(menuC10317m);
        if (menu == null) {
            menu = new MenuC10300B((Context) c0064d0.f164o, menuC10317m);
            c10817h.put(menuC10317m, menu);
        }
        return ((ActionMode.Callback) c0064d0.f163n).onPrepareActionMode(m215k, menu);
    }

    @Override // p449z7.InterfaceC12489j
    /* renamed from: p */
    public void mo445p(C0937j c0937j, C12476J c12476j) {
        Object m7903z;
        boolean z8;
        C7691l c7691l;
        Throwable m1988a;
        AbstractC5444k.m9028h(c0937j, "call");
        try {
            try {
                m7903z = ((InterfaceC5042c) this.f31040n).mo350c(c12476j);
            } finally {
                z8 = m7903z instanceof C0913l;
                c7691l = (C7691l) this.f31039m;
                if (!z8) {
                    c7691l.mo623k(m7903z);
                }
                m1988a = C0914m.m1988a(m7903z);
                if (m1988a != null) {
                    c7691l.mo623k(AbstractC4759u.m7903z(m1988a));
                }
                c12476j.close();
            }
            z8 = m7903z instanceof C0913l;
            c7691l = (C7691l) this.f31039m;
            if (!z8 && c7691l.m13314z()) {
                c7691l.mo623k(m7903z);
            }
            m1988a = C0914m.m1988a(m7903z);
            if (m1988a != null && c7691l.m13314z()) {
                c7691l.mo623k(AbstractC4759u.m7903z(m1988a));
            }
            c12476j.close();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC3488b.m6408s(c12476j, th);
            }
        }
    }

    /* renamed from: q */
    public void m13064q(Exception exc, boolean z8) {
        this.f31040n = null;
        HashSet hashSet = (HashSet) this.f31039m;
        AbstractC8318Q m13922p = AbstractC8318Q.m13922p(hashSet);
        hashSet.clear();
        C8316O listIterator = m13922p.listIterator(0);
        while (listIterator.hasNext()) {
            C10121b c10121b = (C10121b) listIterator.next();
            c10121b.getClass();
            c10121b.m16205l(z8 ? 1 : 3, exc);
        }
    }

    /* renamed from: r */
    public void m13065r(C10121b c10121b) {
        ((HashSet) this.f31039m).add(c10121b);
        if (((C10121b) this.f31040n) != null) {
            return;
        }
        this.f31040n = c10121b;
        C10139t mo8965I = c10121b.f43320b.mo8965I();
        c10121b.f43342x = mo8965I;
        HandlerC6042f handlerC6042f = c10121b.f43336r;
        String str = AbstractC5617G.f22445a;
        mo8965I.getClass();
        handlerC6042f.getClass();
        handlerC6042f.obtainMessage(1, new C10120a(C0105y.f406d.getAndIncrement(), true, SystemClock.elapsedRealtime(), mo8965I)).sendToTarget();
    }

    /* renamed from: s */
    public void m13066s(C11262H c11262h) {
        C11256B c11256b = (C11256B) this.f31039m;
        if ((c11256b.f47879a.getFlags() & 4) == 0) {
            throw new UnsupportedOperationException("This session doesn't support queue management operations");
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION", AbstractC6537b.m11516u(c11262h, MediaDescriptionCompat.CREATOR));
        c11256b.f47879a.sendCommand("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM", bundle, null);
    }

    @Override // p411v3.InterfaceC11492b
    /* renamed from: u */
    public InterfaceC11496d mo322u(C11534z c11534z, Looper looper, InterfaceC11494c interfaceC11494c, C11490a c11490a) {
        return new C11484U((Context) this.f31039m, c11534z, interfaceC11494c, (C5885i) this.f31040n, c11490a.f48824b);
    }

    @Override // p361p2.InterfaceC10578s
    /* renamed from: z */
    public InterfaceC0736r mo13067z() {
        ((C10463l) this.f31039m).getClass();
        return new C7541b(new C10577r(), (List) this.f31040n);
    }

    public C7541b(String str, ArrayList arrayList) {
        this.f31039m = str;
        int m2224c0 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(arrayList, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(m2224c0 < 16 ? 16 : m2224c0);
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            linkedHashMap.put(obj, new C9165T0());
        }
        this.f31040n = linkedHashMap;
    }

    public C7541b(Context context) {
        this.f31040n = null;
        this.f31039m = context;
    }

    public C7541b(C4707q c4707q, SparseArray sparseArray) {
        this.f31039m = c4707q;
        SparseBooleanArray sparseBooleanArray = c4707q.f18446a;
        SparseArray sparseArray2 = new SparseArray(sparseBooleanArray.size());
        for (int i8 = 0; i8 < sparseBooleanArray.size(); i8++) {
            int m7799b = c4707q.m7799b(i8);
            C7540a c7540a = (C7540a) sparseArray.get(m7799b);
            c7540a.getClass();
            sparseArray2.append(m7799b, c7540a);
        }
        this.f31040n = sparseArray2;
    }

    public C7541b(Context context, C11271Q c11271q) {
        this.f31040n = Collections.synchronizedSet(new HashSet());
        if (Build.VERSION.SDK_INT >= 29) {
            this.f31039m = new C11257C(context, c11271q);
        } else {
            this.f31039m = new C11256B(context, c11271q);
        }
    }

    public C7541b(C10583D c10583d) {
        this.f31040n = c10583d;
        this.f31039m = new C1726K(4, new byte[4]);
    }

    public C7541b() {
        this.f31039m = new HashSet();
    }

    public C7541b(LayoutInflaterFactory2C8877u layoutInflaterFactory2C8877u, C0064d0 c0064d0) {
        this.f31040n = layoutInflaterFactory2C8877u;
        this.f31039m = c0064d0;
    }

    public C7541b(C11046V c11046v, Looper looper) {
        this.f31040n = c11046v;
        this.f31039m = new Handler(looper, new C5633p(2, this));
    }

    @Override // p362p3.InterfaceC10580A
    /* renamed from: b */
    public void mo4583b(C5615E c5615e, InterfaceC1745q interfaceC1745q, C10585F c10585f) {
    }
}
