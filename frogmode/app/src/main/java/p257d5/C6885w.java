package p257d5;

import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.FillElement;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import p008B.C0253r0;
import p041E6.C0900B;
import p150R4.AbstractC3853Z;
import p184V4.C4986j;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.C5145l;
import p188W.C5155q;
import p244c1.C6450e;
import p304j$.time.ZoneId;
import p442z0.AbstractC12295c;

/* renamed from: d5.w */
/* loaded from: classes3.dex */
public final class C6885w implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ float f27654m;

    /* renamed from: n */
    public final /* synthetic */ Map f27655n;

    /* renamed from: o */
    public final /* synthetic */ ZoneId f27656o;

    /* renamed from: p */
    public final /* synthetic */ Set f27657p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5042c f27658q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5042c f27659r;

    public C6885w(float f8, Map map, ZoneId zoneId, Set set, InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2) {
        this.f27654m = f8;
        this.f27655n = map;
        this.f27656o = zoneId;
        this.f27657p = set;
        this.f27658q = interfaceC5042c;
        this.f27659r = interfaceC5042c2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C5155q c5155q = (C5155q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            FillElement fillElement = AbstractC6079e.f24408c;
            C0253r0 m10192c = AbstractC6075a.m10192c(0.0f, 0.0f, 0.0f, AbstractC3853Z.f14018e + ((C6450e) c5155q.m8530l(AbstractC3853Z.f14016c)).f25985m + this.f27654m, 7);
            c5155q.m8506Y(-1224400529);
            boolean m8524i = c5155q.m8524i(this.f27655n) | c5155q.m8524i(this.f27656o) | c5155q.m8524i(this.f27657p) | c5155q.m8520g(this.f27658q) | c5155q.m8520g(this.f27659r);
            Object m8497O = c5155q.m8497O();
            if (m8524i || m8497O == C5145l.f20694a) {
                C4986j c4986j = new C4986j((Object) this.f27655n, (Object) this.f27656o, (Collection) this.f27657p, this.f27658q, (Object) this.f27659r, 5);
                c5155q.m8525i0(c4986j);
                m8497O = c4986j;
            }
            c5155q.m8536q(false);
            AbstractC12295c.m19526c(fillElement, null, m10192c, null, null, null, false, (InterfaceC5042c) m8497O, c5155q, 6, 250);
        }
        return C0900B.f3255a;
    }
}
