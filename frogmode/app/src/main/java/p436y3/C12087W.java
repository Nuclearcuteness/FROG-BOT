package p436y3;

import android.content.ComponentName;
import android.content.Context;
import android.content.IntentFilter;
import android.media.MediaRouter;
import android.os.Bundle;
import android.util.Log;
import android.view.Display;
import com.frogmode.skeleton.R;
import java.util.ArrayList;
import java.util.Locale;
import p011B2.C0320d;
import p159S4.AbstractC4069E1;
import p419w3.C11728C;

/* renamed from: y3.W */
/* loaded from: classes3.dex */
public class C12087W extends AbstractC12088X implements InterfaceC12071F, InterfaceC12069D {

    /* renamed from: E */
    public static final ArrayList f50990E;

    /* renamed from: F */
    public static final ArrayList f50991F;

    /* renamed from: A */
    public boolean f50992A;

    /* renamed from: B */
    public boolean f50993B;

    /* renamed from: C */
    public final ArrayList f50994C;

    /* renamed from: D */
    public final ArrayList f50995D;

    /* renamed from: u */
    public final C12112x f50996u;

    /* renamed from: v */
    public final MediaRouter f50997v;

    /* renamed from: w */
    public final MediaRouter.Callback f50998w;

    /* renamed from: x */
    public final C12070E f50999x;

    /* renamed from: y */
    public final MediaRouter.RouteCategory f51000y;

    /* renamed from: z */
    public int f51001z;

    static {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addCategory("android.media.intent.category.LIVE_AUDIO");
        ArrayList arrayList = new ArrayList();
        f50990E = arrayList;
        arrayList.add(intentFilter);
        IntentFilter intentFilter2 = new IntentFilter();
        intentFilter2.addCategory("android.media.intent.category.LIVE_VIDEO");
        ArrayList arrayList2 = new ArrayList();
        f50991F = arrayList2;
        arrayList2.add(intentFilter2);
    }

    public C12087W(Context context, C12112x c12112x) {
        super(context, new C11728C(3, new ComponentName("android", AbstractC12088X.class.getName())));
        this.f50994C = new ArrayList();
        this.f50995D = new ArrayList();
        this.f50996u = c12112x;
        MediaRouter mediaRouter = (MediaRouter) context.getSystemService("media_router");
        this.f50997v = mediaRouter;
        this.f50998w = new C12072G(this);
        this.f50999x = new C12070E(this);
        this.f51000y = mediaRouter.createRouteCategory((CharSequence) context.getResources().getString(R.string.mr_user_route_category_name), false);
        m19302x();
    }

    /* renamed from: o */
    public static C12086V m19288o(MediaRouter.RouteInfo routeInfo) {
        Object tag = routeInfo.getTag();
        if (tag instanceof C12086V) {
            return (C12086V) tag;
        }
        return null;
    }

    @Override // p436y3.InterfaceC12069D
    /* renamed from: a */
    public final void mo19254a(MediaRouter.RouteInfo routeInfo, int i8) {
        C12086V m19288o = m19288o(routeInfo);
        if (m19288o != null) {
            m19288o.f50988a.m19233j(i8);
        }
    }

    @Override // p436y3.InterfaceC12069D
    /* renamed from: b */
    public final void mo19255b(MediaRouter.RouteInfo routeInfo, int i8) {
        C12086V m19288o = m19288o(routeInfo);
        if (m19288o != null) {
            m19288o.f50988a.m19234k(i8);
        }
    }

    @Override // p436y3.AbstractC12103o
    /* renamed from: d */
    public final AbstractC12102n mo19277d(String str) {
        int m19291k = m19291k(str);
        if (m19291k >= 0) {
            return new C12084T(((C12085U) this.f50994C.get(m19291k)).f50985a);
        }
        return null;
    }

    @Override // p436y3.AbstractC12103o
    /* renamed from: f */
    public final void mo19279f(C12098j c12098j) {
        boolean z8;
        int i8 = 0;
        if (c12098j != null) {
            c12098j.m19324a();
            ArrayList m19331c = c12098j.f51035b.m19331c();
            int size = m19331c.size();
            int i9 = 0;
            while (i8 < size) {
                String str = (String) m19331c.get(i8);
                i9 = str.equals("android.media.intent.category.LIVE_AUDIO") ? i9 | 1 : str.equals("android.media.intent.category.LIVE_VIDEO") ? i9 | 2 : i9 | 8388608;
                i8++;
            }
            z8 = c12098j.m19325b();
            i8 = i9;
        } else {
            z8 = false;
        }
        if (this.f51001z == i8 && this.f50992A == z8) {
            return;
        }
        this.f51001z = i8;
        this.f50992A = z8;
        m19302x();
    }

    /* renamed from: i */
    public final boolean m19289i(MediaRouter.RouteInfo routeInfo) {
        String format;
        String m7231q;
        if (m19288o(routeInfo) != null || m19290j(routeInfo) >= 0) {
            return false;
        }
        Object m19294n = m19294n();
        Context context = this.f51051m;
        if (m19294n == routeInfo) {
            format = "DEFAULT_ROUTE";
        } else {
            Locale locale = Locale.US;
            CharSequence name = routeInfo.getName(context);
            format = String.format(locale, "ROUTE_%08x", Integer.valueOf((name != null ? name.toString() : "").hashCode()));
        }
        String str = format;
        if (m19291k(str) >= 0) {
            int i8 = 2;
            while (true) {
                Locale locale2 = Locale.US;
                m7231q = AbstractC4069E1.m7231q(str, i8, "_");
                if (m19291k(m7231q) < 0) {
                    break;
                }
                i8++;
            }
            str = m7231q;
        }
        C12085U c12085u = new C12085U(routeInfo, str);
        CharSequence name2 = routeInfo.getName(context);
        C12096h c12096h = new C12096h(str, name2 != null ? name2.toString() : "");
        mo19287q(c12085u, c12096h);
        c12085u.f50987c = c12096h.m19318b();
        this.f50994C.add(c12085u);
        return true;
    }

    /* renamed from: j */
    public final int m19290j(MediaRouter.RouteInfo routeInfo) {
        ArrayList arrayList = this.f50994C;
        int size = arrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            if (((C12085U) arrayList.get(i8)).f50985a == routeInfo) {
                return i8;
            }
        }
        return -1;
    }

    /* renamed from: k */
    public final int m19291k(String str) {
        ArrayList arrayList = this.f50994C;
        int size = arrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            if (((C12085U) arrayList.get(i8)).f50986b.equals(str)) {
                return i8;
            }
        }
        return -1;
    }

    /* renamed from: l */
    public final int m19292l(C12066A c12066a) {
        ArrayList arrayList = this.f50995D;
        int size = arrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            if (((C12086V) arrayList.get(i8)).f50988a == c12066a) {
                return i8;
            }
        }
        return -1;
    }

    /* renamed from: m */
    public MediaRouter.RouteInfo m19293m() {
        return this.f50997v.getDefaultRoute();
    }

    /* renamed from: n */
    public /* bridge */ Object m19294n() {
        return m19293m();
    }

    /* renamed from: p */
    public boolean m19295p(C12085U c12085u) {
        return c12085u.f50985a.isConnecting();
    }

    /* renamed from: q */
    public void mo19287q(C12085U c12085u, C12096h c12096h) {
        Display display;
        int supportedTypes = c12085u.f50985a.getSupportedTypes();
        if ((supportedTypes & 1) != 0) {
            c12096h.m19317a(f50990E);
        }
        if ((supportedTypes & 2) != 0) {
            c12096h.m19317a(f50991F);
        }
        MediaRouter.RouteInfo routeInfo = c12085u.f50985a;
        c12096h.f51029a.putInt("playbackType", routeInfo.getPlaybackType());
        int playbackStream = routeInfo.getPlaybackStream();
        Bundle bundle = c12096h.f51029a;
        bundle.putInt("playbackStream", playbackStream);
        bundle.putInt("volume", routeInfo.getVolume());
        bundle.putInt("volumeMax", routeInfo.getVolumeMax());
        bundle.putInt("volumeHandling", routeInfo.getVolumeHandling());
        MediaRouter.RouteInfo routeInfo2 = c12085u.f50985a;
        boolean isEnabled = routeInfo2.isEnabled();
        Bundle bundle2 = c12096h.f51029a;
        if (!isEnabled) {
            bundle2.putBoolean("enabled", false);
        }
        if (m19295p(c12085u)) {
            bundle2.putInt("connectionState", 1);
        }
        try {
            display = routeInfo2.getPresentationDisplay();
        } catch (NoSuchMethodError e3) {
            Log.w("MediaRouterJellybeanMr1", "Cannot get presentation display for the route.", e3);
            display = null;
        }
        if (display != null) {
            bundle2.putInt("presentationDisplayId", display.getDisplayId());
        }
        CharSequence description = c12085u.f50985a.getDescription();
        if (description != null) {
            c12096h.f51029a.putString("status", description.toString());
        }
    }

    /* renamed from: r */
    public final void m19296r(C12066A c12066a) {
        AbstractC12103o m19226c = c12066a.m19226c();
        MediaRouter mediaRouter = this.f50997v;
        if (m19226c == this) {
            int m19290j = m19290j(mediaRouter.getSelectedRoute(8388611));
            if (m19290j < 0 || !((C12085U) this.f50994C.get(m19290j)).f50986b.equals(c12066a.f50908b)) {
                return;
            }
            c12066a.m19235l();
            return;
        }
        MediaRouter.UserRouteInfo createUserRoute = mediaRouter.createUserRoute(this.f51000y);
        C12086V c12086v = new C12086V(c12066a, createUserRoute);
        createUserRoute.setTag(c12086v);
        createUserRoute.setVolumeCallback(this.f50999x);
        m19303y(c12086v);
        this.f50995D.add(c12086v);
        mediaRouter.addUserRoute(createUserRoute);
    }

    /* renamed from: s */
    public final void m19297s(C12066A c12066a) {
        int m19292l;
        if (c12066a.m19226c() == this || (m19292l = m19292l(c12066a)) < 0) {
            return;
        }
        C12086V c12086v = (C12086V) this.f50995D.remove(m19292l);
        c12086v.f50989b.setTag(null);
        MediaRouter.UserRouteInfo userRouteInfo = c12086v.f50989b;
        userRouteInfo.setVolumeCallback(null);
        try {
            this.f50997v.removeUserRoute(userRouteInfo);
        } catch (IllegalArgumentException e3) {
            Log.w("MediaRouterJellybean", "Failed to remove user route", e3);
        }
    }

    /* renamed from: t */
    public final void m19298t(C12066A c12066a) {
        if (c12066a.m19230g()) {
            if (c12066a.m19226c() != this) {
                int m19292l = m19292l(c12066a);
                if (m19292l >= 0) {
                    m19300v(((C12086V) this.f50995D.get(m19292l)).f50989b);
                    return;
                }
                return;
            }
            int m19291k = m19291k(c12066a.f50908b);
            if (m19291k >= 0) {
                m19300v(((C12085U) this.f50994C.get(m19291k)).f50985a);
            }
        }
    }

    /* renamed from: u */
    public final void m19299u() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.f50994C;
        int size = arrayList2.size();
        for (int i8 = 0; i8 < size; i8++) {
            C12097i c12097i = ((C12085U) arrayList2.get(i8)).f50987c;
            if (c12097i == null) {
                throw new IllegalArgumentException("route must not be null");
            }
            if (arrayList.contains(c12097i)) {
                throw new IllegalArgumentException("route descriptor already added");
            }
            arrayList.add(c12097i);
        }
        m19327g(new C0320d(arrayList, false));
    }

    /* renamed from: v */
    public void m19300v(MediaRouter.RouteInfo routeInfo) {
        this.f50997v.selectRoute(8388611, routeInfo);
    }

    /* renamed from: w */
    public void m19301w() {
        boolean z8 = this.f50993B;
        MediaRouter.Callback callback = this.f50998w;
        MediaRouter mediaRouter = this.f50997v;
        if (z8) {
            mediaRouter.removeCallback(callback);
        }
        this.f50993B = true;
        mediaRouter.addCallback(this.f51001z, callback, (this.f50992A ? 1 : 0) | 2);
    }

    /* renamed from: x */
    public final void m19302x() {
        m19301w();
        MediaRouter mediaRouter = this.f50997v;
        int routeCount = mediaRouter.getRouteCount();
        ArrayList arrayList = new ArrayList(routeCount);
        boolean z8 = false;
        for (int i8 = 0; i8 < routeCount; i8++) {
            arrayList.add(mediaRouter.getRouteAt(i8));
        }
        int size = arrayList.size();
        int i9 = 0;
        while (i9 < size) {
            Object obj = arrayList.get(i9);
            i9++;
            z8 |= m19289i((MediaRouter.RouteInfo) obj);
        }
        if (z8) {
            m19299u();
        }
    }

    /* renamed from: y */
    public void m19303y(C12086V c12086v) {
        MediaRouter.UserRouteInfo userRouteInfo = c12086v.f50989b;
        C12066A c12066a = c12086v.f50988a;
        userRouteInfo.setName(c12066a.f50910d);
        int i8 = c12066a.f50917k;
        MediaRouter.UserRouteInfo userRouteInfo2 = c12086v.f50989b;
        userRouteInfo2.setPlaybackType(i8);
        userRouteInfo2.setPlaybackStream(c12066a.f50918l);
        userRouteInfo2.setVolume(c12066a.f50921o);
        userRouteInfo2.setVolumeMax(c12066a.f50922p);
        userRouteInfo2.setVolumeHandling((!c12066a.m19228e() || C12068C.m19249h()) ? c12066a.f50920n : 0);
        c12086v.f50989b.setDescription(c12086v.f50988a.f50911e);
    }
}
