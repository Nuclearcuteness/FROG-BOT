package p150R4;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import com.anilili.data.model.EpisodeItem;
import p004A3.C0114F;
import p041E6.C0900B;
import p159S4.C4148g;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5046g;
import p188W.C5089I;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;

/* renamed from: R4.S2 */
/* loaded from: classes.dex */
public final /* synthetic */ class C3828S2 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f13903m;

    /* renamed from: n */
    public final /* synthetic */ Object f13904n;

    /* renamed from: o */
    public final /* synthetic */ Object f13905o;

    public /* synthetic */ C3828S2(Object obj, int i8, Object obj2) {
        this.f13903m = i8;
        this.f13904n = obj;
        this.f13905o = obj2;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f13903m) {
            case 0:
                AbstractC5444k.m9028h((C5089I) obj, "$this$DisposableEffect");
                Handler handler = new Handler(Looper.getMainLooper());
                InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) this.f13905o;
                Context context = (Context) this.f13904n;
                C3832T2 c3832t2 = new C3832T2(context, interfaceC5122Z, handler);
                context.getContentResolver().registerContentObserver(Settings.System.getUriFor("time_12_24"), false, c3832t2);
                return new C0114F(context, 5, c3832t2);
            default:
                EpisodeItem episodeItem = (EpisodeItem) obj;
                AbstractC5444k.m9028h(episodeItem, "episode");
                C4148g c4148g = (C4148g) this.f13905o;
                ((InterfaceC5046g) this.f13904n).mo358l(Integer.valueOf(c4148g.f15387h), "auto", c4148g.f15382c.getApi(), episodeItem.getDisplayNumber());
                return C0900B.f3255a;
        }
    }
}
