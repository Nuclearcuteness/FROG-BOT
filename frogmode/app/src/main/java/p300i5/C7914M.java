package p300i5;

import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.FillElement;
import com.anilili.data.model.EpisodeItem;
import com.anilili.data.model.PipeModelsKt;
import com.anilili.data.model.SkipTimes;
import com.anilili.data.model.StreamItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p008B.AbstractC0203L;
import p039E4.C0798A;
import p039E4.C0799B;
import p039E4.C0812O;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.AbstractC1149r;
import p125O4.AbstractC3305N2;
import p125O4.C3356a2;
import p125O4.C3389h0;
import p125O4.C3440r1;
import p141Q4.C3679c;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5147m;
import p188W.C5130d0;
import p188W.C5132e0;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p193W4.C5330b1;
import p195W6.AbstractC5444k;
import p202X4.C5664j;
import p213Y6.AbstractC5779a;
import p239b5.C6371W;
import p261e0.AbstractC6929b;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7055v;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p349o.AbstractC10303E;

/* renamed from: i5.M */
/* loaded from: classes3.dex */
public final class C7914M implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ InterfaceC5122Z f32796A;

    /* renamed from: B */
    public final /* synthetic */ InterfaceC5122Z f32797B;

    /* renamed from: C */
    public final /* synthetic */ InterfaceC5040a f32798C;

    /* renamed from: D */
    public final /* synthetic */ InterfaceC5122Z f32799D;

    /* renamed from: E */
    public final /* synthetic */ boolean f32800E;

    /* renamed from: F */
    public final /* synthetic */ InterfaceC5122Z f32801F;

    /* renamed from: G */
    public final /* synthetic */ InterfaceC5122Z f32802G;

    /* renamed from: H */
    public final /* synthetic */ InterfaceC7631D f32803H;

    /* renamed from: I */
    public final /* synthetic */ InterfaceC5122Z f32804I;

    /* renamed from: J */
    public final /* synthetic */ Set f32805J;

    /* renamed from: K */
    public final /* synthetic */ InterfaceC5122Z f32806K;

    /* renamed from: L */
    public final /* synthetic */ InterfaceC5122Z f32807L;

    /* renamed from: M */
    public final /* synthetic */ C0799B f32808M;

    /* renamed from: N */
    public final /* synthetic */ InterfaceC5122Z f32809N;

    /* renamed from: O */
    public final /* synthetic */ InterfaceC5122Z f32810O;

    /* renamed from: P */
    public final /* synthetic */ C5130d0 f32811P;

    /* renamed from: Q */
    public final /* synthetic */ C5132e0 f32812Q;

    /* renamed from: R */
    public final /* synthetic */ InterfaceC5122Z f32813R;

    /* renamed from: m */
    public final /* synthetic */ int f32814m;

    /* renamed from: n */
    public final /* synthetic */ C7827D2 f32815n;

    /* renamed from: o */
    public final /* synthetic */ C3389h0 f32816o;

    /* renamed from: p */
    public final /* synthetic */ C3356a2 f32817p;

    /* renamed from: q */
    public final /* synthetic */ C3356a2 f32818q;

    /* renamed from: r */
    public final /* synthetic */ C3679c f32819r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5040a f32820s;

    /* renamed from: t */
    public final /* synthetic */ List f32821t;

    /* renamed from: u */
    public final /* synthetic */ int f32822u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5042c f32823v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5122Z f32824w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5042c f32825x;

    /* renamed from: y */
    public final /* synthetic */ InterfaceC5122Z f32826y;

    /* renamed from: z */
    public final /* synthetic */ long f32827z;

    public /* synthetic */ C7914M(C7827D2 c7827d2, C3389h0 c3389h0, C3356a2 c3356a2, C3356a2 c3356a22, C3679c c3679c, InterfaceC5040a interfaceC5040a, List list, int i8, InterfaceC5042c interfaceC5042c, InterfaceC5122Z interfaceC5122Z, InterfaceC5042c interfaceC5042c2, InterfaceC5122Z interfaceC5122Z2, long j8, InterfaceC5122Z interfaceC5122Z3, InterfaceC5122Z interfaceC5122Z4, InterfaceC5040a interfaceC5040a2, InterfaceC5122Z interfaceC5122Z5, boolean z8, InterfaceC5122Z interfaceC5122Z6, InterfaceC5122Z interfaceC5122Z7, InterfaceC7631D interfaceC7631D, InterfaceC5122Z interfaceC5122Z8, Set set, InterfaceC5122Z interfaceC5122Z9, InterfaceC5122Z interfaceC5122Z10, C0799B c0799b, InterfaceC5122Z interfaceC5122Z11, InterfaceC5122Z interfaceC5122Z12, C5130d0 c5130d0, C5132e0 c5132e0, InterfaceC5122Z interfaceC5122Z13, int i9) {
        this.f32814m = i9;
        this.f32815n = c7827d2;
        this.f32816o = c3389h0;
        this.f32817p = c3356a2;
        this.f32818q = c3356a22;
        this.f32819r = c3679c;
        this.f32820s = interfaceC5040a;
        this.f32821t = list;
        this.f32822u = i8;
        this.f32823v = interfaceC5042c;
        this.f32824w = interfaceC5122Z;
        this.f32825x = interfaceC5042c2;
        this.f32826y = interfaceC5122Z2;
        this.f32827z = j8;
        this.f32796A = interfaceC5122Z3;
        this.f32797B = interfaceC5122Z4;
        this.f32798C = interfaceC5040a2;
        this.f32799D = interfaceC5122Z5;
        this.f32800E = z8;
        this.f32801F = interfaceC5122Z6;
        this.f32802G = interfaceC5122Z7;
        this.f32803H = interfaceC7631D;
        this.f32804I = interfaceC5122Z8;
        this.f32805J = set;
        this.f32806K = interfaceC5122Z9;
        this.f32807L = interfaceC5122Z10;
        this.f32808M = c0799b;
        this.f32809N = interfaceC5122Z11;
        this.f32810O = interfaceC5122Z12;
        this.f32811P = c5130d0;
        this.f32812Q = c5132e0;
        this.f32813R = interfaceC5122Z13;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0133, code lost:
    
        if (r3 == null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x014d, code lost:
    
        if (r3 == null) goto L45;
     */
    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo3i(Object obj, Object obj2) {
        InterfaceC5042c interfaceC5042c;
        boolean z8;
        boolean z9;
        Object obj3;
        boolean z10;
        Object obj4;
        boolean z11;
        Object obj5;
        InterfaceC5122Z interfaceC5122Z;
        InterfaceC5122Z interfaceC5122Z2;
        C0900B c0900b = C0900B.f3255a;
        switch (this.f32814m) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q.m8487E()) {
                    C7827D2 c7827d2 = this.f32815n;
                    StreamItem streamItem = c7827d2.f32076a;
                    final C3389h0 c3389h0 = this.f32816o;
                    String str = c3389h0.f12234c;
                    Double m12381w0 = AbstractC7055v.m12381w0(AbstractC7049p.m12333E1(str).toString());
                    c5155q.m8506Y(-1869413983);
                    Object obj6 = C5145l.f20694a;
                    final InterfaceC5122Z interfaceC5122Z3 = this.f32807L;
                    InterfaceC5042c interfaceC5042c2 = null;
                    if (m12381w0 == null) {
                        interfaceC5042c = null;
                    } else {
                        final double doubleValue = m12381w0.doubleValue();
                        c5155q.m8506Y(-1224400529);
                        final C3356a2 c3356a2 = this.f32817p;
                        boolean m8524i = c5155q.m8524i(c3356a2) | c5155q.m8524i(c3389h0) | c5155q.m8512c(doubleValue) | c5155q.m8520g(interfaceC5122Z3);
                        Object m8497O = c5155q.m8497O();
                        if (m8524i || m8497O == obj6) {
                            Object obj7 = new InterfaceC5042c() { // from class: i5.F
                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // p186V6.InterfaceC5042c
                                /* renamed from: c */
                                public final Object mo350c(Object obj8) {
                                    C3389h0 c3389h02;
                                    Double d8;
                                    String str2;
                                    String obj9;
                                    long longValue = ((Long) obj8).longValue();
                                    C3356a2 c3356a22 = C3356a2.this;
                                    if (c3356a22 != null) {
                                        c3389h02 = c3356a22.m5990b();
                                        d8 = null;
                                    } else {
                                        c3389h02 = null;
                                        d8 = null;
                                    }
                                    return new C3440r1(c3389h0.f12232a, doubleValue, longValue, (Integer) interfaceC5122Z3.getValue(), (c3389h02 == null || (str2 = c3389h02.f12234c) == null || (obj9 = AbstractC7049p.m12333E1(str2).toString()) == null) ? d8 : AbstractC7055v.m12381w0(obj9), c3389h02 != null ? c3389h02.f12235d : d8);
                                }
                            };
                            c5155q.m8525i0(obj7);
                            m8497O = obj7;
                        }
                        c5155q.m8536q(false);
                        interfaceC5042c = (InterfaceC5042c) m8497O;
                    }
                    c5155q.m8536q(false);
                    SkipTimes skipTimes = c3389h0.f12252u;
                    InterfaceC5122Z interfaceC5122Z4 = this.f32804I;
                    if (skipTimes != null) {
                        if (!PipeModelsKt.hasUsableWindow(skipTimes)) {
                            skipTimes = null;
                            break;
                        }
                    }
                    skipTimes = (SkipTimes) interfaceC5122Z4.getValue();
                    SkipTimes skipTimes2 = skipTimes;
                    String str2 = c3389h0.f12235d;
                    if (str2 != null) {
                        if (AbstractC7049p.m12354c1(str2)) {
                            str2 = null;
                            break;
                        }
                    }
                    str2 = AbstractC5147m.m8427F("Episode ", str);
                    String str3 = str2;
                    boolean z12 = this.f32800E;
                    String str4 = !z12 ? c3389h0.f12237f : null;
                    boolean booleanValue = ((Boolean) this.f32809N.getValue()).booleanValue();
                    FillElement fillElement = AbstractC6079e.f24408c;
                    final C3356a2 c3356a22 = this.f32817p;
                    boolean z13 = c3356a22 != null;
                    final C3356a2 c3356a23 = this.f32818q;
                    boolean z14 = c3356a23 != null;
                    InterfaceC5040a interfaceC5040a = this.f32819r.m6847i() ? null : this.f32820s;
                    Set set = C5664j.f22576a;
                    final InterfaceC5122Z interfaceC5122Z5 = this.f32802G;
                    String m9466b = C5664j.m9466b((String) interfaceC5122Z5.getValue());
                    List list = this.f32821t;
                    List list2 = list;
                    ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list2, 10));
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        arrayList.add((EpisodeItem) ((C0911j) it.next()).f3269n);
                    }
                    int i8 = this.f32822u;
                    int i9 = i8 < 0 ? 0 : i8;
                    c5155q.m8506Y(-1869318487);
                    final InterfaceC5042c interfaceC5042c3 = this.f32823v;
                    if (i8 >= 0) {
                        c5155q.m8506Y(-1633490746);
                        boolean m8524i2 = c5155q.m8524i(list) | c5155q.m8520g(interfaceC5042c3);
                        Object m8497O2 = c5155q.m8497O();
                        Object obj8 = m8497O2;
                        if (m8524i2 || m8497O2 == obj6) {
                            Object c5330b1 = new C5330b1(4, interfaceC5042c3, list);
                            c5155q.m8525i0(c5330b1);
                            obj8 = c5330b1;
                        }
                        interfaceC5042c2 = (InterfaceC5042c) obj8;
                        z8 = false;
                        c5155q.m8536q(false);
                    } else {
                        z8 = false;
                    }
                    InterfaceC5042c interfaceC5042c4 = interfaceC5042c2;
                    c5155q.m8536q(z8);
                    c5155q.m8506Y(-1746271574);
                    InterfaceC5122Z interfaceC5122Z6 = this.f32824w;
                    boolean m8520g = c5155q.m8520g(interfaceC5122Z6) | c5155q.m8524i(c3356a22);
                    final InterfaceC5042c interfaceC5042c5 = this.f32825x;
                    boolean m8520g2 = m8520g | c5155q.m8520g(interfaceC5042c5);
                    Object m8497O3 = c5155q.m8497O();
                    if (m8520g2 || m8497O3 == obj6) {
                        z9 = false;
                        Object c7854g = new C7854G(c3356a22, interfaceC5042c5, interfaceC5122Z6, 0);
                        c5155q.m8525i0(c7854g);
                        obj3 = c7854g;
                    } else {
                        z9 = false;
                        obj3 = m8497O3;
                    }
                    InterfaceC5040a interfaceC5040a2 = (InterfaceC5040a) obj3;
                    c5155q.m8536q(z9);
                    c5155q.m8506Y(-1633490746);
                    boolean m8524i3 = c5155q.m8524i(c3356a22) | c5155q.m8520g(interfaceC5042c3);
                    Object m8497O4 = c5155q.m8497O();
                    if (m8524i3 || m8497O4 == obj6) {
                        z10 = false;
                        final boolean z15 = false ? 1 : 0;
                        Object obj9 = new InterfaceC5040a() { // from class: i5.H
                            @Override // p186V6.InterfaceC5040a
                            /* renamed from: a */
                            public final Object mo15a() {
                                C3356a2 c3356a24;
                                switch (z15) {
                                    case 0:
                                        C3356a2 c3356a25 = c3356a22;
                                        if (c3356a25 != null) {
                                            interfaceC5042c3.mo350c(c3356a25);
                                        }
                                        break;
                                    case 1:
                                        if (!AbstractC3305N2.m5861b() && (c3356a24 = c3356a22) != null) {
                                            interfaceC5042c3.mo350c(c3356a24);
                                        }
                                        break;
                                    default:
                                        C3356a2 c3356a26 = c3356a22;
                                        if (c3356a26 != null) {
                                            interfaceC5042c3.mo350c(c3356a26);
                                        }
                                        break;
                                }
                                return C0900B.f3255a;
                            }
                        };
                        c5155q.m8525i0(obj9);
                        obj4 = obj9;
                    } else {
                        z10 = false;
                        obj4 = m8497O4;
                    }
                    InterfaceC5040a interfaceC5040a3 = (InterfaceC5040a) obj4;
                    c5155q.m8536q(z10);
                    int i10 = -1633490746;
                    c5155q.m8506Y(-1633490746);
                    boolean m8524i4 = c5155q.m8524i(c3356a22) | c5155q.m8520g(interfaceC5042c5);
                    Object m8497O5 = c5155q.m8497O();
                    Object obj10 = m8497O5;
                    if (m8524i4 || m8497O5 == obj6) {
                        final int i11 = 1;
                        Object obj11 = new InterfaceC5040a() { // from class: i5.H
                            @Override // p186V6.InterfaceC5040a
                            /* renamed from: a */
                            public final Object mo15a() {
                                C3356a2 c3356a24;
                                switch (i11) {
                                    case 0:
                                        C3356a2 c3356a25 = c3356a22;
                                        if (c3356a25 != null) {
                                            interfaceC5042c5.mo350c(c3356a25);
                                        }
                                        break;
                                    case 1:
                                        if (!AbstractC3305N2.m5861b() && (c3356a24 = c3356a22) != null) {
                                            interfaceC5042c5.mo350c(c3356a24);
                                        }
                                        break;
                                    default:
                                        C3356a2 c3356a26 = c3356a22;
                                        if (c3356a26 != null) {
                                            interfaceC5042c5.mo350c(c3356a26);
                                        }
                                        break;
                                }
                                return C0900B.f3255a;
                            }
                        };
                        c5155q.m8525i0(obj11);
                        obj10 = obj11;
                    }
                    InterfaceC5040a interfaceC5040a4 = (InterfaceC5040a) obj10;
                    c5155q.m8536q(false);
                    c5155q.m8506Y(5004770);
                    InterfaceC5122Z interfaceC5122Z7 = this.f32826y;
                    boolean m8520g3 = c5155q.m8520g(interfaceC5122Z7);
                    Object m8497O6 = c5155q.m8497O();
                    if (m8520g3 || m8497O6 == obj6) {
                        z11 = false;
                        Object c7874i = new C7874I(0, interfaceC5122Z7);
                        c5155q.m8525i0(c7874i);
                        obj5 = c7874i;
                    } else {
                        z11 = false;
                        obj5 = m8497O6;
                    }
                    InterfaceC5045f interfaceC5045f = (InterfaceC5045f) obj5;
                    c5155q.m8536q(z11);
                    c5155q.m8506Y(-1224400529);
                    final InterfaceC5122Z interfaceC5122Z8 = this.f32796A;
                    boolean m8520g4 = c5155q.m8520g(interfaceC5122Z8) | c5155q.m8520g(this.f32797B) | c5155q.m8520g(this.f32798C);
                    final InterfaceC5122Z interfaceC5122Z9 = this.f32799D;
                    boolean m8522h = c5155q.m8522h(z12) | m8520g4 | c5155q.m8520g(interfaceC5122Z9) | c5155q.m8520g(this.f32801F) | c5155q.m8520g(interfaceC5122Z5) | c5155q.m8524i(this.f32803H) | c5155q.m8520g(interfaceC5122Z4) | c5155q.m8524i(this.f32805J);
                    final InterfaceC5122Z interfaceC5122Z10 = this.f32806K;
                    boolean m8520g5 = m8522h | c5155q.m8520g(interfaceC5122Z10) | c5155q.m8520g(interfaceC5122Z3);
                    Object m8497O7 = c5155q.m8497O();
                    if (m8520g5 || m8497O7 == obj6) {
                        final InterfaceC5122Z interfaceC5122Z11 = this.f32804I;
                        final InterfaceC5040a interfaceC5040a5 = this.f32798C;
                        final boolean z16 = this.f32800E;
                        final InterfaceC7631D interfaceC7631D = this.f32803H;
                        final Set set2 = this.f32805J;
                        final InterfaceC5122Z interfaceC5122Z12 = this.f32810O;
                        final C5130d0 c5130d0 = this.f32811P;
                        final InterfaceC5122Z interfaceC5122Z13 = this.f32797B;
                        final InterfaceC5122Z interfaceC5122Z14 = this.f32801F;
                        final C5132e0 c5132e0 = this.f32812Q;
                        i10 = -1633490746;
                        Object obj12 = new InterfaceC5045f() { // from class: i5.J
                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Removed duplicated region for block: B:57:0x0131  */
                            /* JADX WARN: Removed duplicated region for block: B:66:0x0162  */
                            /* JADX WARN: Removed duplicated region for block: B:77:0x0167  */
                            /* JADX WARN: Removed duplicated region for block: B:79:0x0136  */
                            /* JADX WARN: Removed duplicated region for block: B:82:0x01a8  */
                            @Override // p186V6.InterfaceC5045f
                            /* renamed from: e */
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public final Object mo360e(Object obj13, Object obj14, Object obj15) {
                                C3389h0 c3389h02;
                                long currentTimeMillis;
                                C5132e0 c5132e02;
                                Integer num;
                                int i12;
                                int i13;
                                String str5;
                                String obj16;
                                SkipTimes skipTimes3;
                                String str6;
                                String obj17;
                                String str7 = (String) obj13;
                                long longValue = ((Long) obj14).longValue();
                                long longValue2 = ((Long) obj15).longValue();
                                AbstractC5444k.m9028h(str7, "streamUrl");
                                String str8 = (String) interfaceC5122Z8.getValue();
                                boolean z17 = str8 != null && str8.equals(str7);
                                InterfaceC5122Z interfaceC5122Z15 = interfaceC5122Z12;
                                C5130d0 c5130d02 = c5130d0;
                                if (z17) {
                                    if (!AbstractC5444k.m9023c((String) interfaceC5122Z15.getValue(), str7)) {
                                        interfaceC5122Z15.setValue(str7);
                                        c5130d02.m8390g(0);
                                    }
                                    c5130d02.m8390g(c5130d02.m8389f() + 1);
                                    if (c5130d02.m8389f() > 1) {
                                        InterfaceC5122Z interfaceC5122Z16 = interfaceC5122Z13;
                                        if (!((Boolean) interfaceC5122Z16.getValue()).booleanValue()) {
                                            interfaceC5122Z16.setValue(Boolean.TRUE);
                                            InterfaceC5040a.this.mo15a();
                                        }
                                    }
                                    C3389h0 c3389h03 = (C3389h0) interfaceC5122Z9.getValue();
                                    Double m12381w02 = (c3389h03 == null || (str6 = c3389h03.f12234c) == null || (obj17 = AbstractC7049p.m12333E1(str6).toString()) == null) ? null : AbstractC7055v.m12381w0(obj17);
                                    if (!z16 && c3389h03 != null && m12381w02 != null) {
                                        InterfaceC5122Z interfaceC5122Z17 = interfaceC5122Z14;
                                        if (!((Boolean) interfaceC5122Z17.getValue()).booleanValue() && (((skipTimes3 = c3389h03.f12252u) == null || !PipeModelsKt.hasUsableWindow(skipTimes3)) && m12381w02.doubleValue() % 1.0d == 0.0d && longValue2 >= 60000)) {
                                            interfaceC5122Z17.setValue(Boolean.TRUE);
                                            InterfaceC5122Z interfaceC5122Z18 = interfaceC5122Z5;
                                            String str9 = (String) interfaceC5122Z18.getValue();
                                            int m9569L = AbstractC5779a.m9569L(longValue2 / 1000.0d);
                                            if (m9569L < 1) {
                                                m9569L = 1;
                                            }
                                            C7904L c7904l = new C7904L(c3389h03, str9, m12381w02, m9569L, interfaceC5122Z18, interfaceC5122Z11, null);
                                            c3389h02 = null;
                                            AbstractC7635F.m13243x(interfaceC7631D, null, null, c7904l, 3);
                                            if (c3389h03 != null && m12381w02 != null) {
                                                if (c5130d02.m8389f() > 1 && AbstractC7913L8.m13543o(m12381w02.doubleValue(), longValue, longValue2) && set2.add(m12381w02)) {
                                                    C3356a2 c3356a24 = (C3356a2) interfaceC5122Z10.getValue();
                                                    C3389h0 m5990b = c3356a24 == null ? c3356a24.m5990b() : c3389h02;
                                                    num = (Integer) interfaceC5122Z3.getValue();
                                                    C0812O c0812o = C0812O.f2913a;
                                                    C0812O.m1857m(c3389h03.f12232a, m12381w02.doubleValue(), (m5990b != null || (str5 = m5990b.f12234c) == null || (obj16 = AbstractC7049p.m12333E1(str5).toString()) == null) ? c3389h02 : AbstractC7055v.m12381w0(obj16), m5990b == null ? m5990b.f12235d : c3389h02, num == null && ((int) m12381w02.doubleValue()) >= num.intValue(), num);
                                                    double doubleValue2 = m12381w02.doubleValue();
                                                    i12 = c3389h03.f12232a;
                                                    if (C0812O.m1847c(i12) && (i13 = (int) doubleValue2) >= 1) {
                                                        C0812O.m1851g(i12, i13, num);
                                                    }
                                                }
                                                currentTimeMillis = System.currentTimeMillis();
                                                c5132e02 = c5132e0;
                                                if (currentTimeMillis - c5132e02.m8391f() >= 8000) {
                                                    c5132e02.m8392g(currentTimeMillis);
                                                    C0812O c0812o2 = C0812O.f2913a;
                                                    C0812O.m1865v(c3389h03.f12232a, m12381w02.doubleValue(), longValue, longValue2);
                                                }
                                            }
                                        }
                                    }
                                    c3389h02 = null;
                                    if (c3389h03 != null) {
                                        if (c5130d02.m8389f() > 1) {
                                            C3356a2 c3356a242 = (C3356a2) interfaceC5122Z10.getValue();
                                            if (c3356a242 == null) {
                                            }
                                            num = (Integer) interfaceC5122Z3.getValue();
                                            C0812O c0812o3 = C0812O.f2913a;
                                            C0812O.m1857m(c3389h03.f12232a, m12381w02.doubleValue(), (m5990b != null || (str5 = m5990b.f12234c) == null || (obj16 = AbstractC7049p.m12333E1(str5).toString()) == null) ? c3389h02 : AbstractC7055v.m12381w0(obj16), m5990b == null ? m5990b.f12235d : c3389h02, num == null && ((int) m12381w02.doubleValue()) >= num.intValue(), num);
                                            double doubleValue22 = m12381w02.doubleValue();
                                            i12 = c3389h03.f12232a;
                                            if (C0812O.m1847c(i12)) {
                                                C0812O.m1851g(i12, i13, num);
                                            }
                                        }
                                        currentTimeMillis = System.currentTimeMillis();
                                        c5132e02 = c5132e0;
                                        if (currentTimeMillis - c5132e02.m8391f() >= 8000) {
                                        }
                                    }
                                } else if (!AbstractC5444k.m9023c((String) interfaceC5122Z15.getValue(), str7)) {
                                    interfaceC5122Z15.setValue(str7);
                                    c5130d02.m8390g(0);
                                }
                                return C0900B.f3255a;
                            }
                        };
                        interfaceC5122Z = interfaceC5122Z8;
                        interfaceC5122Z2 = interfaceC5122Z9;
                        c5155q.m8525i0(obj12);
                        m8497O7 = obj12;
                    } else {
                        interfaceC5122Z = interfaceC5122Z8;
                        interfaceC5122Z2 = interfaceC5122Z9;
                    }
                    InterfaceC5045f interfaceC5045f2 = (InterfaceC5045f) m8497O7;
                    boolean m16445I = AbstractC10303E.m16445I(c5155q, false, i10, interfaceC5122Z2) | c5155q.m8520g(interfaceC5122Z);
                    Object m8497O8 = c5155q.m8497O();
                    Object obj13 = m8497O8;
                    if (m16445I || m8497O8 == obj6) {
                        Object c7894k = new C7894K(interfaceC5122Z2, 0, interfaceC5122Z);
                        c5155q.m8525i0(c7894k);
                        obj13 = c7894k;
                    }
                    InterfaceC5045f interfaceC5045f3 = (InterfaceC5045f) obj13;
                    Object m507h = AbstractC0203L.m507h(5004770, c5155q, false);
                    Object obj14 = m507h;
                    if (m507h == obj6) {
                        Object c6371w = new C6371W(24, this.f32813R);
                        c5155q.m8525i0(c6371w);
                        obj14 = c6371w;
                    }
                    InterfaceC5042c interfaceC5042c6 = (InterfaceC5042c) obj14;
                    c5155q.m8536q(false);
                    c5155q.m8506Y(i10);
                    boolean m8524i5 = c5155q.m8524i(c3356a23) | c5155q.m8520g(interfaceC5042c3);
                    Object m8497O9 = c5155q.m8497O();
                    Object obj15 = m8497O9;
                    if (m8524i5 || m8497O9 == obj6) {
                        final int i12 = 2;
                        Object obj16 = new InterfaceC5040a() { // from class: i5.H
                            @Override // p186V6.InterfaceC5040a
                            /* renamed from: a */
                            public final Object mo15a() {
                                C3356a2 c3356a24;
                                switch (i12) {
                                    case 0:
                                        C3356a2 c3356a25 = c3356a23;
                                        if (c3356a25 != null) {
                                            interfaceC5042c3.mo350c(c3356a25);
                                        }
                                        break;
                                    case 1:
                                        if (!AbstractC3305N2.m5861b() && (c3356a24 = c3356a23) != null) {
                                            interfaceC5042c3.mo350c(c3356a24);
                                        }
                                        break;
                                    default:
                                        C3356a2 c3356a26 = c3356a23;
                                        if (c3356a26 != null) {
                                            interfaceC5042c3.mo350c(c3356a26);
                                        }
                                        break;
                                }
                                return C0900B.f3255a;
                            }
                        };
                        c5155q.m8525i0(obj16);
                        obj15 = obj16;
                    }
                    c5155q.m8536q(false);
                    int i13 = StreamItem.$stable | 48;
                    C0798A c0798a = C0799B.Companion;
                    AbstractC8276x5.m13819a(streamItem, true, null, null, null, c7827d2.f32077b, skipTimes2, null, null, null, c3389h0.f12233b, str3, null, str4, c3389h0.f12232a, c3389h0.f12238g, c3389h0.f12239h, false, c3389h0.f12234c, booleanValue, interfaceC5040a2, interfaceC5040a3, interfaceC5040a4, interfaceC5045f, null, fillElement, interfaceC5040a, this.f32827z, interfaceC5045f2, interfaceC5042c, interfaceC5045f3, interfaceC5042c6, null, (InterfaceC5040a) obj15, z13, null, z14, true, true, 0L, m9466b, arrayList, i9, this.f32808M, interfaceC5042c4, null, false, false, false, null, false, null, null, null, null, null, c5155q, i13, 0, 196608, 113246256, 1576960, 0, 16913308, 33505554);
                    break;
                } else {
                    c5155q.m8500S();
                    break;
                }
                break;
            default:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q2.m8487E()) {
                    AbstractC8164m3.m13775a(AbstractC6929b.m12224b(-1306971776, new C7914M(this.f32815n, this.f32816o, this.f32817p, this.f32818q, this.f32819r, this.f32820s, this.f32821t, this.f32822u, this.f32823v, this.f32824w, this.f32825x, this.f32826y, this.f32827z, this.f32796A, this.f32797B, this.f32798C, this.f32799D, this.f32800E, this.f32801F, this.f32802G, this.f32803H, this.f32804I, this.f32805J, this.f32806K, this.f32807L, this.f32808M, this.f32809N, this.f32810O, this.f32811P, this.f32812Q, this.f32813R, 0), c5155q2), c5155q2, 6);
                    break;
                } else {
                    c5155q2.m8500S();
                    break;
                }
                break;
        }
        return c0900b;
    }
}
