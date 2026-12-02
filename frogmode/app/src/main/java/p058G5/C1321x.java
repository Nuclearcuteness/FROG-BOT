package p058G5;

import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.util.ArrayDeque;
import p083J5.C1930b;
import p110M5.InterfaceC3092k;
import p110M5.InterfaceC3093l;
import p220Z5.HandlerC5847e;
import p349o.AbstractC10303E;

/* renamed from: G5.x */
/* loaded from: classes3.dex */
public final /* synthetic */ class C1321x implements InterfaceC3093l {

    /* renamed from: a */
    public final /* synthetic */ int f4555a;

    /* renamed from: b */
    public final /* synthetic */ C1300c f4556b;

    public /* synthetic */ C1321x(C1300c c1300c, int i8) {
        this.f4555a = i8;
        this.f4556b = c1300c;
    }

    @Override // p110M5.InterfaceC3093l
    /* renamed from: a */
    public final void mo2782a(InterfaceC3092k interfaceC3092k) {
        C1315r c1315r = (C1315r) interfaceC3092k;
        switch (this.f4555a) {
            case 0:
                C1300c c1300c = this.f4556b;
                c1300c.getClass();
                Status mo2778a = c1315r.mo2778a();
                int i8 = mo2778a.f26697m;
                if (i8 != 0) {
                    StringBuilder m16470x = AbstractC10303E.m16470x("Error fetching queue item ids, statusCode=", i8, ", statusMessage=");
                    m16470x.append(mo2778a.f26698n);
                    C1930b c1930b = (C1930b) c1300c.f4445b;
                    Log.w(c1930b.f6967a, c1930b.m3979d(m16470x.toString(), new Object[0]));
                }
                c1300c.f4455l = null;
                if (!((ArrayDeque) c1300c.f4451h).isEmpty()) {
                    HandlerC5847e handlerC5847e = (HandlerC5847e) c1300c.f4452i;
                    C1318u c1318u = (C1318u) c1300c.f4453j;
                    handlerC5847e.removeCallbacks(c1318u);
                    handlerC5847e.postDelayed(c1318u, 500L);
                    break;
                }
                break;
            default:
                C1300c c1300c2 = this.f4556b;
                c1300c2.getClass();
                Status mo2778a2 = c1315r.mo2778a();
                int i9 = mo2778a2.f26697m;
                if (i9 != 0) {
                    StringBuilder m16470x2 = AbstractC10303E.m16470x("Error fetching queue items, statusCode=", i9, ", statusMessage=");
                    m16470x2.append(mo2778a2.f26698n);
                    C1930b c1930b2 = (C1930b) c1300c2.f4445b;
                    Log.w(c1930b2.f6967a, c1930b2.m3979d(m16470x2.toString(), new Object[0]));
                }
                c1300c2.f4454k = null;
                if (!((ArrayDeque) c1300c2.f4451h).isEmpty()) {
                    HandlerC5847e handlerC5847e2 = (HandlerC5847e) c1300c2.f4452i;
                    C1318u c1318u2 = (C1318u) c1300c2.f4453j;
                    handlerC5847e2.removeCallbacks(c1318u2);
                    handlerC5847e2.postDelayed(c1318u2, 500L);
                    break;
                }
                break;
        }
    }
}
