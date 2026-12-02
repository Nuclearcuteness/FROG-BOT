package p300i5;

import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import androidx.compose.p231ui.platform.AndroidCompositionLocals_androidKt;
import java.util.LinkedHashSet;
import java.util.List;
import p041E6.C0900B;
import p150R4.C3889g1;
import p150R4.C3954t1;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p261e0.AbstractC6929b;
import p278g1.InterfaceC7389p;

/* renamed from: i5.j7 */
/* loaded from: classes3.dex */
public final class C8138j7 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f34665m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5040a f34666n;

    /* renamed from: o */
    public final /* synthetic */ C7851F6 f34667o;

    /* renamed from: p */
    public final /* synthetic */ List f34668p;

    /* renamed from: q */
    public final /* synthetic */ LinkedHashSet f34669q;

    /* renamed from: r */
    public final /* synthetic */ List f34670r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f34671s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f34672t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5044e f34673u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5040a f34674v;

    public /* synthetic */ C8138j7(InterfaceC5040a interfaceC5040a, C7851F6 c7851f6, List list, LinkedHashSet linkedHashSet, List list2, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5044e interfaceC5044e, InterfaceC5040a interfaceC5040a2, int i8) {
        this.f34665m = i8;
        this.f34666n = interfaceC5040a;
        this.f34667o = c7851f6;
        this.f34668p = list;
        this.f34669q = linkedHashSet;
        this.f34670r = list2;
        this.f34671s = interfaceC5122Z;
        this.f34672t = interfaceC5122Z2;
        this.f34673u = interfaceC5044e;
        this.f34674v = interfaceC5040a2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        Window mo7451a;
        switch (this.f34665m) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    c5155q.m8506Y(5004770);
                    InterfaceC5040a interfaceC5040a = this.f34666n;
                    boolean m8520g = c5155q.m8520g(interfaceC5040a);
                    Object m8497O = c5155q.m8497O();
                    if (m8520g || m8497O == C5145l.f20694a) {
                        m8497O = new C3954t1(12, interfaceC5040a);
                        c5155q.m8525i0(m8497O);
                    }
                    c5155q.m8536q(false);
                    AbstractC7937O3.m13557g("Servers", "Server for this episode", "Close servers", (InterfaceC5040a) m8497O, true, AbstractC6929b.m12224b(-1029695392, new C3889g1(this.f34667o, this.f34668p, this.f34669q, this.f34670r, this.f34671s, this.f34672t, this.f34666n, this.f34673u, this.f34674v), c5155q), c5155q, 221622);
                }
                break;
            default:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    ViewParent parent = ((View) c5155q2.m8530l(AndroidCompositionLocals_androidKt.f24552f)).getParent();
                    InterfaceC7389p interfaceC7389p = parent instanceof InterfaceC7389p ? (InterfaceC7389p) parent : null;
                    if (interfaceC7389p != null && (mo7451a = interfaceC7389p.mo7451a()) != null) {
                        mo7451a.setDimAmount(0.0f);
                    }
                    AbstractC8164m3.m13776b(AbstractC6929b.m12224b(-1902581788, new C8138j7(this.f34666n, this.f34667o, this.f34668p, this.f34669q, this.f34670r, this.f34671s, this.f34672t, this.f34673u, this.f34674v, 0), c5155q2), c5155q2, 6);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
