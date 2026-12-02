package p436y3;

import android.content.Context;
import android.media.MediaRoute2Info;
import android.media.MediaRouter2;
import android.media.MediaRouter2$RouteCallback;
import android.media.RouteDiscoveryPreference;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.ArraySet;
import android.util.Log;
import com.frogmode.skeleton.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p011B2.C0320d;
import p055G2.AbstractC1202I;
import p055G2.ExecutorC1233r;
import p244c1.AbstractC6456k;
import p394t1.AbstractC10935c0;

/* renamed from: y3.g */
/* loaded from: classes3.dex */
public final class C12095g extends AbstractC12103o {

    /* renamed from: D */
    public static final /* synthetic */ int f51019D = 0;

    /* renamed from: A */
    public final ExecutorC1233r f51020A;

    /* renamed from: B */
    public ArrayList f51021B;

    /* renamed from: C */
    public final ArrayMap f51022C;

    /* renamed from: u */
    public final MediaRouter2 f51023u;

    /* renamed from: v */
    public final C12108t f51024v;

    /* renamed from: w */
    public final ArrayMap f51025w;

    /* renamed from: x */
    public final MediaRouter2$RouteCallback f51026x;

    /* renamed from: y */
    public final C12094f f51027y;

    /* renamed from: z */
    public final C12089a f51028z;

    static {
        Log.isLoggable("MR2Provider", 3);
    }

    public C12095g(Context context, C12108t c12108t) {
        super(context, null);
        MediaRouter2 mediaRouter2;
        this.f51025w = new ArrayMap();
        this.f51027y = new C12094f(this);
        this.f51028z = new C12089a(this);
        this.f51021B = new ArrayList();
        this.f51022C = new ArrayMap();
        mediaRouter2 = MediaRouter2.getInstance(context);
        this.f51023u = mediaRouter2;
        this.f51024v = c12108t;
        this.f51020A = new ExecutorC1233r(1, new Handler(Looper.getMainLooper()));
        if (Build.VERSION.SDK_INT >= 34) {
            this.f51026x = new C12092d(this, 1);
        } else {
            this.f51026x = new C12092d(this, 0);
        }
    }

    @Override // p436y3.AbstractC12103o
    /* renamed from: c */
    public final AbstractC12101m mo19276c(String str) {
        Iterator it = this.f51025w.entrySet().iterator();
        while (it.hasNext()) {
            C12090b c12090b = (C12090b) ((Map.Entry) it.next()).getValue();
            if (TextUtils.equals(str, c12090b.f51003f)) {
                return c12090b;
            }
        }
        return null;
    }

    @Override // p436y3.AbstractC12103o
    /* renamed from: d */
    public final AbstractC12102n mo19277d(String str) {
        return new C12091c((String) this.f51022C.get(str), null);
    }

    @Override // p436y3.AbstractC12103o
    /* renamed from: e */
    public final AbstractC12102n mo19278e(String str, String str2) {
        String str3 = (String) this.f51022C.get(str);
        for (C12090b c12090b : this.f51025w.values()) {
            C12097i c12097i = c12090b.f51012o;
            if (TextUtils.equals(str2, c12097i != null ? c12097i.m19322d() : c12090b.f51004g.getId())) {
                return new C12091c(str3, c12090b);
            }
        }
        Log.w("MR2Provider", "Could not find the matching GroupRouteController. routeId=" + str + ", routeGroupId=" + str2);
        return new C12091c(str3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0049  */
    @Override // p436y3.AbstractC12103o
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo19279f(C12098j c12098j) {
        boolean z8;
        ArrayList m19331c;
        ArrayList<String> arrayList;
        C12104p c12104p;
        RouteDiscoveryPreference build;
        String str;
        MediaRouter2$RouteCallback mediaRouter2$RouteCallback = this.f51026x;
        int i8 = C12068C.f50929c == null ? 0 : C12068C.m19244c().f51074A;
        C12089a c12089a = this.f51028z;
        C12094f c12094f = this.f51027y;
        if (i8 <= 0) {
            this.f51023u.unregisterRouteCallback(mediaRouter2$RouteCallback);
            this.f51023u.unregisterTransferCallback(c12094f);
            this.f51023u.unregisterControllerCallback(c12089a);
            return;
        }
        C12112x m19244c = C12068C.m19244c();
        if (m19244c != null) {
            C12073H c12073h = m19244c.f51096q;
            if (c12073h == null ? false : c12073h.f50936c) {
                z8 = true;
                if (c12098j == null) {
                    c12098j = new C12098j(C12104p.f51059c, false);
                }
                c12098j.m19324a();
                m19331c = c12098j.f51035b.m19331c();
                if (z8) {
                    m19331c.remove("android.media.intent.category.LIVE_AUDIO");
                } else if (!m19331c.contains("android.media.intent.category.LIVE_AUDIO")) {
                    m19331c.add("android.media.intent.category.LIVE_AUDIO");
                }
                if (m19331c.isEmpty()) {
                    int size = m19331c.size();
                    arrayList = null;
                    int i9 = 0;
                    while (i9 < size) {
                        Object obj = m19331c.get(i9);
                        i9++;
                        String str2 = (String) obj;
                        if (str2 == null) {
                            throw new IllegalArgumentException("category must not be null");
                        }
                        if (arrayList == null) {
                            arrayList = new ArrayList<>();
                        }
                        if (!arrayList.contains(str2)) {
                            arrayList.add(str2);
                        }
                    }
                } else {
                    arrayList = null;
                }
                if (arrayList != null) {
                    c12104p = C12104p.f51059c;
                } else {
                    Bundle bundle = new Bundle();
                    bundle.putStringArrayList("controlCategories", arrayList);
                    c12104p = new C12104p(bundle, arrayList);
                }
                boolean m19325b = c12098j.m19325b();
                if (c12104p != null) {
                    throw new IllegalArgumentException("selector must not be null");
                }
                Bundle bundle2 = new Bundle();
                bundle2.putBundle("selector", c12104p.f51060a);
                bundle2.putBoolean("activeScan", m19325b);
                MediaRouter2 mediaRouter2 = this.f51023u;
                c12104p.m19330a();
                if (c12104p.f51061b.contains(null)) {
                    AbstractC1202I.m2469o();
                    build = AbstractC12093e.m19306c(new ArrayList()).build();
                } else {
                    boolean z9 = bundle2.getBoolean("activeScan");
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList m19331c2 = c12104p.m19331c();
                    int size2 = m19331c2.size();
                    int i10 = 0;
                    while (i10 < size2) {
                        Object obj2 = m19331c2.get(i10);
                        i10++;
                        str = (String) obj2;
                        str.getClass();
                        switch (str) {
                            case "android.media.intent.category.REMOTE_PLAYBACK":
                                str = "android.media.route.feature.REMOTE_PLAYBACK";
                                break;
                            case "android.media.intent.category.LIVE_AUDIO":
                                str = "android.media.route.feature.LIVE_AUDIO";
                                break;
                            case "android.media.intent.category.LIVE_VIDEO":
                                str = "android.media.route.feature.LIVE_VIDEO";
                                break;
                        }
                        arrayList2.add(str);
                    }
                    build = AbstractC12093e.m19307d(arrayList2, z9).build();
                }
                ExecutorC1233r executorC1233r = this.f51020A;
                mediaRouter2.registerRouteCallback(executorC1233r, mediaRouter2$RouteCallback, build);
                this.f51023u.registerTransferCallback(executorC1233r, c12094f);
                this.f51023u.registerControllerCallback(executorC1233r, c12089a);
                return;
            }
        }
        z8 = false;
        if (c12098j == null) {
        }
        c12098j.m19324a();
        m19331c = c12098j.f51035b.m19331c();
        if (z8) {
        }
        if (m19331c.isEmpty()) {
        }
        if (arrayList != null) {
        }
        boolean m19325b2 = c12098j.m19325b();
        if (c12104p != null) {
        }
    }

    /* renamed from: i */
    public final MediaRoute2Info m19314i(String str) {
        String id;
        if (str == null) {
            return null;
        }
        ArrayList arrayList = this.f51021B;
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            MediaRoute2Info m17808b = AbstractC10935c0.m17808b(obj);
            id = m17808b.getId();
            if (TextUtils.equals(id, str)) {
                return m17808b;
            }
        }
        return null;
    }

    /* renamed from: j */
    public final void m19315j() {
        List routes;
        Bundle extras;
        String id;
        boolean isSystemRoute;
        ArrayList arrayList = new ArrayList();
        ArraySet arraySet = new ArraySet();
        routes = this.f51023u.getRoutes();
        Iterator it = routes.iterator();
        while (it.hasNext()) {
            MediaRoute2Info m17808b = AbstractC10935c0.m17808b(it.next());
            if (m17808b != null && !arraySet.contains(m17808b)) {
                isSystemRoute = m17808b.isSystemRoute();
                if (!isSystemRoute) {
                    arraySet.add(m17808b);
                    arrayList.add(m17808b);
                }
            }
        }
        if (arrayList.equals(this.f51021B)) {
            return;
        }
        this.f51021B = arrayList;
        ArrayMap arrayMap = this.f51022C;
        arrayMap.clear();
        ArrayList arrayList2 = this.f51021B;
        int size = arrayList2.size();
        int i8 = 0;
        int i9 = 0;
        while (i9 < size) {
            Object obj = arrayList2.get(i9);
            i9++;
            MediaRoute2Info m17808b2 = AbstractC10935c0.m17808b(obj);
            extras = m17808b2.getExtras();
            if (extras == null || extras.getString("androidx.mediarouter.media.KEY_ORIGINAL_ROUTE_ID") == null) {
                Log.w("MR2Provider", "Cannot find the original route Id. route=" + m17808b2);
            } else {
                id = m17808b2.getId();
                arrayMap.put(id, extras.getString("androidx.mediarouter.media.KEY_ORIGINAL_ROUTE_ID"));
            }
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = this.f51021B;
        int size2 = arrayList4.size();
        int i10 = 0;
        while (i10 < size2) {
            Object obj2 = arrayList4.get(i10);
            i10++;
            MediaRoute2Info m17808b3 = AbstractC10935c0.m17808b(obj2);
            C12097i m11114C = AbstractC6456k.m11114C(m17808b3);
            if (m17808b3 != null) {
                arrayList3.add(m11114C);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        if (!arrayList3.isEmpty()) {
            int size3 = arrayList3.size();
            while (i8 < size3) {
                Object obj3 = arrayList3.get(i8);
                i8++;
                C12097i c12097i = (C12097i) obj3;
                if (c12097i == null) {
                    throw new IllegalArgumentException("route must not be null");
                }
                if (arrayList5.contains(c12097i)) {
                    throw new IllegalArgumentException("route descriptor already added");
                }
                arrayList5.add(c12097i);
            }
        }
        m19327g(new C0320d(arrayList5, true));
    }

    /* renamed from: k */
    public final void m19316k(MediaRouter2.RoutingController routingController) {
        List selectedRoutes;
        Bundle controlHints;
        C12096h c12096h;
        int volume;
        int volumeMax;
        int volumeHandling;
        List selectableRoutes;
        List deselectableRoutes;
        String id;
        C12090b c12090b = (C12090b) this.f51025w.get(routingController);
        if (c12090b == null) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: No matching routeController found. routingController=" + routingController);
            return;
        }
        selectedRoutes = routingController.getSelectedRoutes();
        if (selectedRoutes.isEmpty()) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: No selected routes. This may happen when the selected routes become invalid.routingController=" + routingController);
            return;
        }
        ArrayList m11132o = AbstractC6456k.m11132o(selectedRoutes);
        int i8 = 0;
        C12097i m11114C = AbstractC6456k.m11114C(AbstractC10935c0.m17808b(selectedRoutes.get(0)));
        controlHints = routingController.getControlHints();
        String string = this.f51051m.getString(R.string.mr_dialog_default_group_name);
        C12097i c12097i = null;
        if (controlHints != null) {
            try {
                String string2 = controlHints.getString("androidx.mediarouter.media.KEY_SESSION_NAME");
                if (!TextUtils.isEmpty(string2)) {
                    string = string2;
                }
                Bundle bundle = controlHints.getBundle("androidx.mediarouter.media.KEY_GROUP_ROUTE");
                if (bundle != null) {
                    c12097i = new C12097i(bundle);
                }
            } catch (Exception e3) {
                Log.w("MR2Provider", "Exception while unparceling control hints.", e3);
            }
        }
        if (c12097i == null) {
            id = routingController.getId();
            c12096h = new C12096h(id, string);
            Bundle bundle2 = c12096h.f51029a;
            bundle2.putInt("connectionState", 2);
            bundle2.putInt("playbackType", 1);
        } else {
            c12096h = new C12096h(c12097i);
        }
        volume = routingController.getVolume();
        Bundle bundle3 = c12096h.f51029a;
        bundle3.putInt("volume", volume);
        volumeMax = routingController.getVolumeMax();
        bundle3.putInt("volumeMax", volumeMax);
        volumeHandling = routingController.getVolumeHandling();
        bundle3.putInt("volumeHandling", volumeHandling);
        c12096h.f51031c.clear();
        c12096h.m19317a(m11114C.m19320b());
        ArrayList arrayList = c12096h.f51030b;
        arrayList.clear();
        if (!m11132o.isEmpty()) {
            int size = m11132o.size();
            while (i8 < size) {
                Object obj = m11132o.get(i8);
                i8++;
                String str = (String) obj;
                if (TextUtils.isEmpty(str)) {
                    throw new IllegalArgumentException("groupMemberId must not be empty");
                }
                if (!arrayList.contains(str)) {
                    arrayList.add(str);
                }
            }
        }
        C12097i m19318b = c12096h.m19318b();
        selectableRoutes = routingController.getSelectableRoutes();
        ArrayList m11132o2 = AbstractC6456k.m11132o(selectableRoutes);
        deselectableRoutes = routingController.getDeselectableRoutes();
        ArrayList m11132o3 = AbstractC6456k.m11132o(deselectableRoutes);
        C0320d c0320d = this.f51057s;
        if (c0320d == null) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: providerDescriptor is not set.");
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        List<C12097i> list = (List) c0320d.f1023o;
        if (!list.isEmpty()) {
            for (C12097i c12097i2 : list) {
                String m19322d = c12097i2.m19322d();
                arrayList2.add(new C12100l(c12097i2, m11132o.contains(m19322d) ? 3 : 1, m11132o3.contains(m19322d), m11132o2.contains(m19322d), true));
            }
        }
        c12090b.f51012o = m19318b;
        c12090b.m19326l(m19318b, arrayList2);
    }
}
