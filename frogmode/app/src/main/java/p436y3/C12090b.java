package p436y3;

import android.media.MediaRoute2Info;
import android.media.MediaRouter2;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Messenger;
import android.support.v4.media.session.HandlerC6053q;
import android.util.Log;
import android.util.SparseArray;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import p335m2.RunnableC10124e;

/* renamed from: y3.b */
/* loaded from: classes3.dex */
public final class C12090b extends AbstractC12101m {

    /* renamed from: f */
    public final String f51003f;

    /* renamed from: g */
    public final MediaRouter2.RoutingController f51004g;

    /* renamed from: h */
    public final Messenger f51005h;

    /* renamed from: i */
    public final Messenger f51006i;

    /* renamed from: k */
    public final Handler f51008k;

    /* renamed from: o */
    public C12097i f51012o;

    /* renamed from: p */
    public final /* synthetic */ C12095g f51013p;

    /* renamed from: j */
    public final SparseArray f51007j = new SparseArray();

    /* renamed from: l */
    public final AtomicInteger f51009l = new AtomicInteger(1);

    /* renamed from: m */
    public final RunnableC10124e f51010m = new RunnableC10124e(18, this);

    /* renamed from: n */
    public int f51011n = -1;

    public C12090b(C12095g c12095g, MediaRouter2.RoutingController routingController, String str) {
        Bundle controlHints;
        this.f51013p = c12095g;
        this.f51004g = routingController;
        this.f51003f = str;
        int i8 = C12095g.f51019D;
        controlHints = routingController.getControlHints();
        Messenger messenger = controlHints == null ? null : (Messenger) controlHints.getParcelable("androidx.mediarouter.media.KEY_MESSENGER");
        this.f51005h = messenger;
        this.f51006i = messenger != null ? new Messenger(new HandlerC6053q(this)) : null;
        this.f51008k = new Handler(Looper.getMainLooper());
    }

    @Override // p436y3.AbstractC12102n
    /* renamed from: d */
    public final void mo19265d() {
        this.f51004g.release();
    }

    @Override // p436y3.AbstractC12102n
    /* renamed from: f */
    public final void mo19267f(int i8) {
        MediaRouter2.RoutingController routingController = this.f51004g;
        if (routingController == null) {
            return;
        }
        routingController.setVolume(i8);
        this.f51011n = i8;
        Handler handler = this.f51008k;
        RunnableC10124e runnableC10124e = this.f51010m;
        handler.removeCallbacks(runnableC10124e);
        handler.postDelayed(runnableC10124e, 1000L);
    }

    @Override // p436y3.AbstractC12102n
    /* renamed from: i */
    public final void mo19270i(int i8) {
        int volumeMax;
        MediaRouter2.RoutingController routingController = this.f51004g;
        if (routingController == null) {
            return;
        }
        int i9 = this.f51011n;
        if (i9 < 0) {
            i9 = routingController.getVolume();
        }
        int i10 = i9 + i8;
        volumeMax = this.f51004g.getVolumeMax();
        int max = Math.max(0, Math.min(i10, volumeMax));
        this.f51011n = max;
        this.f51004g.setVolume(max);
        Handler handler = this.f51008k;
        RunnableC10124e runnableC10124e = this.f51010m;
        handler.removeCallbacks(runnableC10124e);
        handler.postDelayed(runnableC10124e, 1000L);
    }

    @Override // p436y3.AbstractC12101m
    /* renamed from: m */
    public final void mo19273m(String str) {
        if (str == null || str.isEmpty()) {
            Log.w("MR2Provider", "onAddMemberRoute: Ignoring null or empty routeId.");
            return;
        }
        MediaRoute2Info m19314i = this.f51013p.m19314i(str);
        if (m19314i == null) {
            Log.w("MR2Provider", "onAddMemberRoute: Specified route not found. routeId=".concat(str));
        } else {
            this.f51004g.selectRoute(m19314i);
        }
    }

    @Override // p436y3.AbstractC12101m
    /* renamed from: n */
    public final void mo19274n(String str) {
        if (str == null || str.isEmpty()) {
            Log.w("MR2Provider", "onRemoveMemberRoute: Ignoring null or empty routeId.");
            return;
        }
        MediaRoute2Info m19314i = this.f51013p.m19314i(str);
        if (m19314i == null) {
            Log.w("MR2Provider", "onRemoveMemberRoute: Specified route not found. routeId=".concat(str));
        } else {
            this.f51004g.deselectRoute(m19314i);
        }
    }

    @Override // p436y3.AbstractC12101m
    /* renamed from: o */
    public final void mo19275o(List list) {
        if (list == null || list.isEmpty()) {
            Log.w("MR2Provider", "onUpdateMemberRoutes: Ignoring null or empty routeIds.");
            return;
        }
        String str = (String) list.get(0);
        C12095g c12095g = this.f51013p;
        MediaRoute2Info m19314i = c12095g.m19314i(str);
        if (m19314i != null) {
            c12095g.f51023u.transferTo(m19314i);
            return;
        }
        Log.w("MR2Provider", "onUpdateMemberRoutes: Specified route not found. routeId=" + str);
    }
}
