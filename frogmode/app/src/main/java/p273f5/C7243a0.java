package p273f5;

import android.content.Context;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.p231ui.input.nestedscroll.AbstractC6098a;
import java.util.List;
import java.util.Map;
import p041E6.C0900B;
import p043F.C0966e;
import p150R4.C3906j3;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.C5112U;
import p188W.C5136g0;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5442i;
import p260e.C6922j;
import p261e0.AbstractC6929b;
import p277g0.C7368u;
import p293h7.InterfaceC7631D;
import p295i0.InterfaceC7738q;
import p320k5.EnumC8999A4;
import p329l5.C10047y5;
import p329l5.C9957o5;
import p340m7.C10207e;
import p442z0.AbstractC12295c;

/* renamed from: f5.a0 */
/* loaded from: classes3.dex */
public final class C7243a0 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f29436m = 0;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5122Z f29437n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5122Z f29438o;

    /* renamed from: p */
    public final /* synthetic */ Object f29439p;

    /* renamed from: q */
    public final /* synthetic */ Object f29440q;

    /* renamed from: r */
    public final /* synthetic */ Object f29441r;

    /* renamed from: s */
    public final /* synthetic */ Object f29442s;

    /* renamed from: t */
    public final /* synthetic */ Object f29443t;

    /* renamed from: u */
    public final /* synthetic */ Object f29444u;

    /* renamed from: v */
    public final /* synthetic */ Object f29445v;

    /* renamed from: w */
    public final /* synthetic */ Object f29446w;

    /* renamed from: x */
    public final /* synthetic */ Object f29447x;

    /* renamed from: y */
    public final /* synthetic */ Object f29448y;

    /* renamed from: z */
    public final /* synthetic */ Object f29449z;

    public C7243a0(InterfaceC7631D interfaceC7631D, C6922j c6922j, Context context, C5136g0 c5136g0, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, C5136g0 c5136g02, C5136g0 c5136g03, C5136g0 c5136g04, C5136g0 c5136g05, C5136g0 c5136g06, C5136g0 c5136g07) {
        this.f29439p = interfaceC7631D;
        this.f29440q = c6922j;
        this.f29441r = context;
        this.f29442s = c5136g0;
        this.f29437n = interfaceC5122Z;
        this.f29438o = interfaceC5122Z2;
        this.f29449z = interfaceC5122Z3;
        this.f29443t = c5136g02;
        this.f29444u = c5136g03;
        this.f29445v = c5136g04;
        this.f29446w = c5136g05;
        this.f29447x = c5136g06;
        this.f29448y = c5136g07;
    }

    /* JADX WARN: Type inference failed for: r2v19, types: [java.lang.Object, java.util.Map] */
    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f29436m) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    C5136g0 c5136g0 = (C5136g0) this.f29442s;
                    if (((Boolean) c5136g0.getValue()).booleanValue()) {
                        boolean z8 = ((String) this.f29437n.getValue()) != null;
                        boolean booleanValue = ((Boolean) this.f29438o.getValue()).booleanValue();
                        boolean booleanValue2 = ((Boolean) ((InterfaceC5122Z) this.f29449z).getValue()).booleanValue();
                        c5155q.m8506Y(5004770);
                        Object m8497O = c5155q.m8497O();
                        C5112U c5112u = C5145l.f20694a;
                        if (m8497O == c5112u) {
                            m8497O = new C7317z(c5136g0, 6);
                            c5155q.m8525i0(m8497O);
                        }
                        InterfaceC5040a interfaceC5040a = (InterfaceC5040a) m8497O;
                        c5155q.m8536q(false);
                        c5155q.m8506Y(-1224400529);
                        boolean m8524i = c5155q.m8524i((InterfaceC7631D) this.f29439p) | c5155q.m8524i((C6922j) this.f29440q);
                        Context context = (Context) this.f29441r;
                        boolean m8524i2 = m8524i | c5155q.m8524i(context);
                        Object m8497O2 = c5155q.m8497O();
                        if (m8524i2 || m8497O2 == c5112u) {
                            m8497O2 = new C7240Z((C5136g0) this.f29442s, (C5136g0) this.f29443t, (InterfaceC7631D) this.f29439p, (C5136g0) this.f29444u, (C5136g0) this.f29445v, (C5136g0) this.f29446w, (C5136g0) this.f29447x, (C6922j) this.f29440q, context, (C5136g0) this.f29448y);
                            c5155q.m8525i0(m8497O2);
                        }
                        c5155q.m8536q(false);
                        AbstractC7277l1.m12568c(z8, booleanValue, booleanValue2, interfaceC5040a, (InterfaceC5044e) ((AbstractC5442i) m8497O2), c5155q, 3072);
                    }
                }
                break;
            default:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    boolean z9 = ((EnumC8999A4) this.f29439p) == EnumC8999A4.f37678p;
                    InterfaceC7738q m10270a = AbstractC6098a.m10270a(AbstractC6079e.f24408c, (C10047y5) this.f29440q, null);
                    c5155q2.m8506Y(1849434622);
                    Object m8497O3 = c5155q2.m8497O();
                    if (m8497O3 == C5145l.f20694a) {
                        m8497O3 = new C3906j3(12);
                        c5155q2.m8525i0(m8497O3);
                    }
                    c5155q2.m8536q(false);
                    AbstractC12295c.m19525b((C0966e) this.f29441r, m10270a, null, null, 1, 0.0f, null, null, false, z9, (InterfaceC5042c) m8497O3, null, null, AbstractC6929b.m12224b(-784117259, new C9957o5((List) this.f29442s, (InterfaceC5040a) this.f29443t, (InterfaceC5040a) this.f29444u, (InterfaceC5040a) this.f29445v, (EnumC8999A4) this.f29439p, (C0966e) this.f29441r, this.f29437n, (C10207e) this.f29446w, (Map) this.f29447x, this.f29448y, (C7368u) this.f29449z, this.f29438o), c5155q2), c5155q2, 24576, 3078, 6636);
                }
                break;
        }
        return C0900B.f3255a;
    }

    public C7243a0(EnumC8999A4 enumC8999A4, C10047y5 c10047y5, C0966e c0966e, List list, InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2, InterfaceC5040a interfaceC5040a3, InterfaceC5122Z interfaceC5122Z, C10207e c10207e, Map map, Map map2, C7368u c7368u, InterfaceC5122Z interfaceC5122Z2) {
        this.f29439p = enumC8999A4;
        this.f29440q = c10047y5;
        this.f29441r = c0966e;
        this.f29442s = list;
        this.f29443t = interfaceC5040a;
        this.f29444u = interfaceC5040a2;
        this.f29445v = interfaceC5040a3;
        this.f29437n = interfaceC5122Z;
        this.f29446w = c10207e;
        this.f29447x = map;
        this.f29448y = map2;
        this.f29449z = c7368u;
        this.f29438o = interfaceC5122Z2;
    }
}
