package p264e5;

import android.content.Context;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import com.anilili.data.model.DiscoverFilters;
import com.anilili.data.model.StreamItem;
import com.anilili.data.model.SubtitleItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p005A4.AbstractC0165m;
import p008B.AbstractC0203L;
import p008B.AbstractC0220b;
import p008B.AbstractC0240l;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p008B.C0183B;
import p017C.C0404d;
import p041E6.C0900B;
import p043F.C0966e;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p137Q0.C3617M;
import p150R4.C3850Y0;
import p150R4.C3958u0;
import p162T.AbstractC4237E3;
import p162T.AbstractC4352e2;
import p162T.AbstractC4448x3;
import p167T4.AbstractC4554b0;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5130d0;
import p188W.C5136g0;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p193W4.C5273I1;
import p193W4.C5278K0;
import p195W6.AbstractC5442i;
import p195W6.AbstractC5444k;
import p244c1.AbstractC6463r;
import p260e.C6922j;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p273f5.AbstractC7277l1;
import p273f5.C7188B0;
import p293h7.InterfaceC7631D;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p320k5.C9132P2;
import p320k5.C9144Q5;
import p320k5.C9153R6;
import p320k5.C9162S6;
import p320k5.C9180U6;
import p320k5.C9181U7;
import p329l5.AbstractC9778V1;
import p329l5.AbstractC9820Z7;
import p340m7.C10207e;
import p349o.AbstractC10303E;
import p359p0.C10548x;
import p442z0.AbstractC12295c;

/* renamed from: e5.I */
/* loaded from: classes3.dex */
public final class C6960I implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f27890m;

    /* renamed from: n */
    public final /* synthetic */ Object f27891n;

    /* renamed from: o */
    public final /* synthetic */ Object f27892o;

    /* renamed from: p */
    public final /* synthetic */ Object f27893p;

    /* renamed from: q */
    public final /* synthetic */ Object f27894q;

    /* renamed from: r */
    public final /* synthetic */ Object f27895r;

    /* renamed from: s */
    public final /* synthetic */ Object f27896s;

    /* renamed from: t */
    public final /* synthetic */ Object f27897t;

    public C6960I(C6928a c6928a, C0966e c0966e, C6928a c6928a2, List list, DiscoverFilters discoverFilters, C10207e c10207e, C6928a c6928a3) {
        this.f27890m = 0;
        this.f27891n = c6928a;
        this.f27894q = c0966e;
        this.f27892o = c6928a2;
        this.f27895r = list;
        this.f27896s = discoverFilters;
        this.f27897t = c10207e;
        this.f27893p = c6928a3;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        switch (this.f27890m) {
            case 0:
                C5155q c5155q = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0183B) obj, "$this$ModalBottomSheet");
                if ((intValue & 17) == 16 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    C7735n c7735n = C7735n.f31624m;
                    float f8 = 18;
                    InterfaceC7738q m10201l = AbstractC6075a.m10201l(AbstractC0220b.m549k(AbstractC6079e.m10212c(AbstractC6079e.m10214e(c7735n, 1.0f), 0.86f)), f8, 0.0f, f8, 12, 2);
                    C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q, 0);
                    int i8 = c5155q.f20740P;
                    InterfaceC5142j0 m8533n = c5155q.m8533n();
                    InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10201l);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j = C1390k.f4891b;
                    c5155q.m8513c0();
                    if (c5155q.f20739O) {
                        c5155q.m8532m(c1388j);
                    } else {
                        c5155q.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m591a);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
                    C1386i c1386i = C1390k.f4896g;
                    if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i8))) {
                        AbstractC10303E.m16437A(i8, c5155q, i8, c1386i);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
                    ((C6928a) this.f27891n).mo3i(c5155q, 6);
                    C0966e c0966e = (C0966e) this.f27894q;
                    long j8 = C10548x.f44720h;
                    InterfaceC7738q m10201l2 = AbstractC6075a.m10201l(c7735n, 0.0f, 8, 0.0f, 0.0f, 13);
                    C6928a c6928a = AbstractC6990f.f28160v;
                    DiscoverFilters discoverFilters = (DiscoverFilters) this.f27896s;
                    C10207e c10207e = (C10207e) this.f27897t;
                    List list = (List) this.f27895r;
                    AbstractC4448x3.m7518a(c0966e.m2050j(), m10201l2, j8, 0L, 0, null, c6928a, AbstractC6929b.m12224b(-2068370448, new C3850Y0(list, discoverFilters, c0966e, c10207e, 6), c5155q), c5155q, 14180784);
                    AbstractC12295c.m19525b(c0966e, AbstractC6079e.m10214e(AbstractC0165m.m388K(c7735n), 1.0f), null, null, 0, f8, C7723b.f31608v, null, false, false, null, null, null, AbstractC6929b.m12224b(-2024344594, new C3958u0((C6928a) this.f27893p, 3, list), c5155q), c5155q, 1769472, 3072, 8092);
                    ((C6928a) this.f27892o).mo3i(c5155q, 6);
                    c5155q.m8536q(true);
                }
                break;
            case 1:
                C5155q c5155q2 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue2 & 17) == 16 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    C5136g0 c5136g0 = (C5136g0) this.f27894q;
                    boolean z8 = !AbstractC7277l1.m12597s(c5136g0);
                    boolean booleanValue = ((Boolean) c5136g0.getValue()).booleanValue();
                    boolean z9 = !((Boolean) c5136g0.getValue()).booleanValue();
                    c5155q2.m8506Y(-1224400529);
                    boolean m8524i = c5155q2.m8524i((C6922j) this.f27891n);
                    Context context = (Context) this.f27892o;
                    boolean m8524i2 = m8524i | c5155q2.m8524i(context) | c5155q2.m8524i((InterfaceC7631D) this.f27893p);
                    Object m8497O = c5155q2.m8497O();
                    if (m8524i2 || m8497O == C5145l.f20694a) {
                        C7188B0 c7188b0 = new C7188B0(context, (InterfaceC7631D) this.f27893p, (C5136g0) this.f27894q, (C5136g0) this.f27895r, (C5136g0) this.f27896s, (C6922j) this.f27891n, (C5136g0) this.f27897t);
                        c5155q2.m8525i0(c7188b0);
                        m8497O = c7188b0;
                    }
                    c5155q2.m8536q(false);
                    AbstractC4554b0.m7596b("Restore from a backup", null, "Replaces settings; adds saved anime and history to this device", null, (InterfaceC5040a) ((AbstractC5442i) m8497O), z8, false, booleanValue, z9, null, null, null, c5155q2, 390, 0, 7754);
                }
                break;
            case 2:
                InterfaceC7738q interfaceC7738q = (InterfaceC7738q) obj;
                C5155q c5155q3 = (C5155q) obj2;
                int intValue3 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h(interfaceC7738q, "pane");
                if ((intValue3 & 6) == 0) {
                    intValue3 |= c5155q3.m8520g(interfaceC7738q) ? 4 : 2;
                }
                if ((intValue3 & 19) == 18 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    InterfaceC7738q m10197h = AbstractC6075a.m10197h(interfaceC7738q, 18);
                    C0181A m591a2 = AbstractC0266y.m591a(AbstractC0240l.m577h(12), C7723b.f31611y, c5155q3, 6);
                    int i9 = c5155q3.f20740P;
                    InterfaceC5142j0 m8533n2 = c5155q3.m8533n();
                    InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q3, m10197h);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j2 = C1390k.f4891b;
                    c5155q3.m8513c0();
                    if (c5155q3.f20739O) {
                        c5155q3.m8532m(c1388j2);
                    } else {
                        c5155q3.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q3, m591a2);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q3, m8533n2);
                    C1386i c1386i2 = C1390k.f4896g;
                    if (c5155q3.f20739O || !AbstractC5444k.m9023c(c5155q3.m8497O(), Integer.valueOf(i9))) {
                        AbstractC10303E.m16437A(i9, c5155q3, i9, c1386i2);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q3, m13360c2);
                    C9132P2 c9132p2 = (C9132P2) this.f27891n;
                    String str = c9132p2.f38352c;
                    C3617M c3617m = AbstractC9820Z7.f41705d;
                    C9180U6 c9180u6 = (C9180U6) this.f27892o;
                    AbstractC4237E3.m7395b(str, null, c9180u6.f38630k, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m, c5155q3, 0, 1572864, 65530);
                    C5155q c5155q4 = c5155q3;
                    c5155q4.m8506Y(-144338881);
                    if (((String) this.f27893p) != null) {
                        AbstractC4237E3.m7395b("Personal library", null, c9180u6.f38631l, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41706e, c5155q4, 6, 1572864, 65530);
                        c5155q4 = c5155q4;
                    }
                    c5155q4.m8536q(false);
                    C9144Q5 c9144q5 = (C9144Q5) ((InterfaceC5122Z) this.f27894q).getValue();
                    if (c9144q5 == null || !((Boolean) ((InterfaceC5122Z) this.f27895r).getValue()).booleanValue() || ((String) ((InterfaceC5122Z) this.f27896s).getValue()) != null) {
                        c9144q5 = null;
                    }
                    c5155q4.m8506Y(-144333725);
                    if (c9144q5 != null) {
                        C9153R6 c9153r6 = C9162S6.Companion;
                        StreamItem m15279c = c9144q5.m15279c();
                        c9153r6.getClass();
                        List m7871M = AbstractC4759u.m7871M(C9153R6.m15288c(m15279c));
                        List list2 = c9144q5.f38434c;
                        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list2, 10));
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            arrayList.add(C9153R6.m15287b((SubtitleItem) it.next()));
                        }
                        AbstractC6463r.m11191k((C9181U7) this.f27897t, c9132p2, 1, "Video", AbstractC1147p.m2317c1(m7871M, arrayList), 0L, null, c5155q4, 3456, 96);
                    }
                    c5155q4.m8536q(false);
                    c5155q4.m8536q(true);
                }
                break;
            default:
                C5155q c5155q5 = (C5155q) obj2;
                int intValue4 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue4 & 17) == 16 && c5155q5.m8487E()) {
                    c5155q5.m8500S();
                } else {
                    boolean booleanValue2 = ((Boolean) ((InterfaceC5122Z) this.f27894q).getValue()).booleanValue();
                    C5112U c5112u = C5145l.f20694a;
                    C7735n c7735n2 = C7735n.f31624m;
                    if (booleanValue2) {
                        Object m506g = AbstractC0203L.m506g(1126400721, 5004770, c5155q5);
                        if (m506g == c5112u) {
                            m506g = new C5273I1((C5130d0) this.f27895r, 24);
                            c5155q5.m8525i0(m506g);
                        }
                        c5155q5.m8536q(false);
                        AbstractC9778V1.m15952n("Retry library", null, (InterfaceC5040a) m506g, AbstractC6075a.m10199j(c7735n2, 16, 0.0f, 2), false, false, c5155q5, 28086, 32);
                        c5155q5.m8536q(false);
                    } else {
                        boolean booleanValue3 = ((Boolean) ((InterfaceC5122Z) this.f27896s).getValue()).booleanValue();
                        C9180U6 c9180u62 = (C9180U6) this.f27891n;
                        if (booleanValue3) {
                            c5155q5.m8506Y(1126404904);
                            AbstractC4352e2.m7459d(0.0f, 0, 6, 28, c9180u62.f38620a, 0L, c5155q5, AbstractC6075a.m10199j(AbstractC6079e.m10214e(c7735n2, 1.0f), 16, 0.0f, 2));
                            c5155q5.m8536q(false);
                        } else {
                            InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) this.f27893p;
                            if (((Integer) interfaceC5122Z.getValue()) != null) {
                                c5155q5.m8506Y(1126409053);
                                c5155q5.m8506Y(-1633490746);
                                C5130d0 c5130d0 = (C5130d0) this.f27892o;
                                boolean m8520g = c5155q5.m8520g(c5130d0) | c5155q5.m8520g(interfaceC5122Z);
                                Object m8497O2 = c5155q5.m8497O();
                                if (m8520g || m8497O2 == c5112u) {
                                    m8497O2 = new C5278K0(interfaceC5122Z, c5130d0, 4);
                                    c5155q5.m8525i0(m8497O2);
                                }
                                c5155q5.m8536q(false);
                                AbstractC9778V1.m15952n("Load more", null, (InterfaceC5040a) m8497O2, AbstractC6075a.m10199j(c7735n2, 16, 0.0f, 2), false, false, c5155q5, 27702, 32);
                                c5155q5.m8536q(false);
                            } else if (((List) ((InterfaceC5122Z) this.f27897t).getValue()).isEmpty()) {
                                c5155q5.m8506Y(559090519);
                                AbstractC4237E3.m7395b("No items found.", AbstractC6075a.m10197h(c7735n2, 16), c9180u62.f38631l, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41706e, c5155q5, 54, 1572864, 65528);
                                c5155q5.m8536q(false);
                            } else {
                                c5155q5.m8506Y(559197624);
                                c5155q5.m8536q(false);
                            }
                        }
                    }
                }
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C6960I(Object obj, Object obj2, Object obj3, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, Object obj4, int i8) {
        this.f27890m = i8;
        this.f27891n = obj;
        this.f27892o = obj2;
        this.f27893p = obj3;
        this.f27894q = interfaceC5122Z;
        this.f27895r = interfaceC5122Z2;
        this.f27896s = interfaceC5122Z3;
        this.f27897t = obj4;
    }
}
