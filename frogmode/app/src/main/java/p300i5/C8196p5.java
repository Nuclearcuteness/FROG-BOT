package p300i5;

import android.content.Context;
import com.anilili.data.model.StreamItem;
import p008B.AbstractC0203L;
import p015B6.C0374l;
import p041E6.C0900B;
import p091K4.C2221Q3;
import p091K4.C2657w;
import p091K4.C2689y3;
import p109M4.C3036d;
import p133P4.C3531v;
import p141Q4.C3679c;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5157r;
import p188W.C5130d0;
import p188W.C5136g0;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5442i;
import p195W6.InterfaceC5441h;
import p248c5.C6554s;
import p273f5.C7200F0;
import p273f5.C7290q;
import p342n0.C10257p;
import p349o.AbstractC10303E;

/* renamed from: i5.p5 */
/* loaded from: classes3.dex */
public final class C8196p5 implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ Object f35016A;

    /* renamed from: m */
    public final /* synthetic */ int f35017m = 1;

    /* renamed from: n */
    public final /* synthetic */ boolean f35018n;

    /* renamed from: o */
    public final /* synthetic */ boolean f35019o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5122Z f35020p;

    /* renamed from: q */
    public final /* synthetic */ C3679c f35021q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5122Z f35022r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f35023s;

    /* renamed from: t */
    public final /* synthetic */ Object f35024t;

    /* renamed from: u */
    public final /* synthetic */ Object f35025u;

    /* renamed from: v */
    public final /* synthetic */ Object f35026v;

    /* renamed from: w */
    public final /* synthetic */ Object f35027w;

    /* renamed from: x */
    public final /* synthetic */ Object f35028x;

    /* renamed from: y */
    public final /* synthetic */ Object f35029y;

    /* renamed from: z */
    public final /* synthetic */ InterfaceC5122Z f35030z;

    public C8196p5(boolean z8, C7893J8 c7893j8, C7851F6 c7851f6, boolean z9, C3531v c3531v, InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2, InterfaceC5122Z interfaceC5122Z, C3679c c3679c, InterfaceC5122Z interfaceC5122Z2, Context context, InterfaceC5122Z interfaceC5122Z3, InterfaceC5122Z interfaceC5122Z4, InterfaceC5122Z interfaceC5122Z5) {
        this.f35018n = z8;
        this.f35024t = c7893j8;
        this.f35025u = c7851f6;
        this.f35019o = z9;
        this.f35026v = c3531v;
        this.f35027w = interfaceC5040a;
        this.f35028x = interfaceC5040a2;
        this.f35020p = interfaceC5122Z;
        this.f35021q = c3679c;
        this.f35022r = interfaceC5122Z2;
        this.f35029y = context;
        this.f35023s = interfaceC5122Z3;
        this.f35030z = interfaceC5122Z4;
        this.f35016A = interfaceC5122Z5;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        Object obj3;
        Object obj4;
        InterfaceC5042c interfaceC5042c;
        C0900B c0900b = C0900B.f3255a;
        Object obj5 = this.f35025u;
        Object obj6 = this.f35016A;
        InterfaceC5122Z interfaceC5122Z = this.f35030z;
        Object obj7 = C5145l.f20694a;
        boolean z8 = this.f35018n;
        Object obj8 = this.f35027w;
        Object obj9 = this.f35028x;
        Object obj10 = this.f35029y;
        Object obj11 = this.f35024t;
        Object obj12 = this.f35026v;
        switch (this.f35017m) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q.m8487E()) {
                    Boolean valueOf = Boolean.valueOf(z8);
                    boolean z9 = this.f35019o;
                    Boolean valueOf2 = Boolean.valueOf(z9);
                    String url = ((StreamItem) ((C5136g0) obj5).getValue()).getUrl();
                    c5155q.m8506Y(-1224400529);
                    boolean m8520g = c5155q.m8520g(this.f35021q) | c5155q.m8522h(z8) | c5155q.m8522h(z9);
                    Object m8497O = c5155q.m8497O();
                    if (m8520g || m8497O == obj7) {
                        obj3 = obj12;
                        m8497O = new C8176n5(this.f35021q, this.f35018n, this.f35019o, (C5136g0) obj3, null);
                        c5155q.m8525i0(m8497O);
                    } else {
                        obj3 = obj12;
                    }
                    c5155q.m8536q(false);
                    AbstractC5157r.m8588i(valueOf, valueOf2, url, (InterfaceC5044e) m8497O, c5155q);
                    Boolean valueOf3 = Boolean.valueOf(AbstractC8276x5.m13827e((C5136g0) obj3));
                    Integer valueOf4 = Integer.valueOf(((C5130d0) interfaceC5122Z).m8389f());
                    Boolean valueOf5 = Boolean.valueOf(z9);
                    Boolean valueOf6 = Boolean.valueOf(z8);
                    Boolean valueOf7 = Boolean.valueOf(AbstractC8276x5.m13833h((C5136g0) obj8));
                    Boolean valueOf8 = Boolean.valueOf(AbstractC8276x5.m13835i((C5136g0) obj9));
                    Boolean valueOf9 = Boolean.valueOf(AbstractC8276x5.m13837j((C5136g0) obj10));
                    InterfaceC5122Z interfaceC5122Z2 = this.f35020p;
                    Object[] objArr = {valueOf3, valueOf4, valueOf5, valueOf6, valueOf7, valueOf8, valueOf9, Boolean.valueOf(AbstractC8276x5.m13831g(interfaceC5122Z2))};
                    c5155q.m8506Y(-1224400529);
                    boolean m8520g2 = c5155q.m8520g(interfaceC5122Z2) | c5155q.m8522h(z9) | c5155q.m8522h(z8) | c5155q.m8520g((C5136g0) obj11);
                    Object m8497O2 = c5155q.m8497O();
                    if (m8520g2 || m8497O2 == obj7) {
                        m8497O2 = new C8186o5(this.f35019o, this.f35018n, (C5136g0) obj3, (C5136g0) obj8, (C5136g0) obj9, (C5136g0) obj10, this.f35020p, (C5136g0) obj11, this.f35022r, this.f35023s, (C10257p) obj6, null);
                        c5155q.m8525i0(m8497O2);
                    }
                    c5155q.m8536q(false);
                    AbstractC5157r.m8590j(objArr, (InterfaceC5044e) m8497O2, c5155q);
                    break;
                } else {
                    c5155q.m8500S();
                    break;
                }
            default:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q2.m8487E()) {
                    InterfaceC5122Z interfaceC5122Z3 = this.f35022r;
                    boolean z10 = ((Boolean) interfaceC5122Z3.getValue()).booleanValue() || z8;
                    c5155q2.m8506Y(5004770);
                    Object obj13 = (C7893J8) obj11;
                    boolean m8524i = c5155q2.m8524i(obj13);
                    Object m8497O3 = c5155q2.m8497O();
                    if (m8524i || m8497O3 == obj7) {
                        m8497O3 = new C7290q(0, obj13, C7893J8.class, "prev", "prev()V", 0, 3);
                        c5155q2.m8525i0(m8497O3);
                    }
                    InterfaceC5441h interfaceC5441h = (AbstractC5442i) m8497O3;
                    c5155q2.m8536q(false);
                    c5155q2.m8506Y(5004770);
                    boolean m8524i2 = c5155q2.m8524i(obj13);
                    Object m8497O4 = c5155q2.m8497O();
                    if (m8524i2 || m8497O4 == obj7) {
                        m8497O4 = new C7290q(0, obj13, C7893J8.class, "next", "next()V", 0, 6);
                        c5155q2.m8525i0(m8497O4);
                    }
                    InterfaceC5441h interfaceC5441h2 = (AbstractC5442i) m8497O4;
                    c5155q2.m8536q(false);
                    c5155q2.m8506Y(5004770);
                    boolean m8524i3 = c5155q2.m8524i(obj13);
                    Object m8497O5 = c5155q2.m8497O();
                    if (m8524i3 || m8497O5 == obj7) {
                        m8497O5 = new C7290q(0, obj13, C7893J8.class, "autoAdvance", "autoAdvance()V", 0, 7);
                        c5155q2.m8525i0(m8497O5);
                    }
                    InterfaceC5441h interfaceC5441h3 = (AbstractC5442i) m8497O5;
                    c5155q2.m8536q(false);
                    c5155q2.m8506Y(5004770);
                    boolean m8524i4 = c5155q2.m8524i(obj13);
                    Object m8497O6 = c5155q2.m8497O();
                    if (m8524i4 || m8497O6 == obj7) {
                        m8497O6 = new C7290q(0, obj13, C7893J8.class, "skipFiller", "skipFiller()V", 0, 8);
                        c5155q2.m8525i0(m8497O6);
                    }
                    InterfaceC5441h interfaceC5441h4 = (AbstractC5442i) m8497O6;
                    c5155q2.m8536q(false);
                    c5155q2.m8506Y(5004770);
                    boolean m8524i5 = c5155q2.m8524i(obj13);
                    Object m8497O7 = c5155q2.m8497O();
                    if (m8524i5 || m8497O7 == obj7) {
                        m8497O7 = new C2221Q3(2, obj13, C7893J8.class, "changeSource", "changeSource(Ljava/lang/String;Ljava/lang/String;)V", 0, 6);
                        c5155q2.m8525i0(m8497O7);
                    }
                    InterfaceC5441h interfaceC5441h5 = (AbstractC5442i) m8497O7;
                    c5155q2.m8536q(false);
                    c5155q2.m8506Y(5004770);
                    boolean m8524i6 = c5155q2.m8524i(obj13);
                    Object m8497O8 = c5155q2.m8497O();
                    if (m8524i6 || m8497O8 == obj7) {
                        m8497O8 = new C7200F0(1, obj13, C7893J8.class, "changeCategory", "changeCategory(Ljava/lang/String;)V", 0, 14);
                        c5155q2.m8525i0(m8497O8);
                    }
                    InterfaceC5441h interfaceC5441h6 = (AbstractC5442i) m8497O8;
                    c5155q2.m8536q(false);
                    c5155q2.m8506Y(5004770);
                    boolean m8524i7 = c5155q2.m8524i(obj13);
                    Object m8497O9 = c5155q2.m8497O();
                    if (m8524i7 || m8497O9 == obj7) {
                        m8497O9 = new C7290q(0, obj13, C7893J8.class, "validateRemainingSources", "validateRemainingSources()V", 0, 9);
                        c5155q2.m8525i0(m8497O9);
                    }
                    InterfaceC5441h interfaceC5441h7 = (AbstractC5442i) m8497O9;
                    c5155q2.m8536q(false);
                    c5155q2.m8506Y(5004770);
                    boolean m8524i8 = c5155q2.m8524i(obj13);
                    Object m8497O10 = c5155q2.m8497O();
                    if (m8524i8 || m8497O10 == obj7) {
                        m8497O10 = new C7290q(0, obj13, C7893J8.class, "retryMiruroServers", "retryMiruroServers()V", 0, 10);
                        c5155q2.m8525i0(m8497O10);
                    }
                    InterfaceC5441h interfaceC5441h8 = (AbstractC5442i) m8497O10;
                    c5155q2.m8536q(false);
                    c5155q2.m8506Y(5004770);
                    boolean m8524i9 = c5155q2.m8524i(obj13);
                    Object m8497O11 = c5155q2.m8497O();
                    if (m8524i9 || m8497O11 == obj7) {
                        m8497O11 = new C2689y3(3, obj13, C7893J8.class, "onProgress", "onProgress(Ljava/lang/String;JJ)V", 0, 3);
                        c5155q2.m8525i0(m8497O11);
                    }
                    InterfaceC5441h interfaceC5441h9 = (AbstractC5442i) m8497O11;
                    c5155q2.m8536q(false);
                    c5155q2.m8506Y(5004770);
                    boolean m8524i10 = c5155q2.m8524i(obj13);
                    Object m8497O12 = c5155q2.m8497O();
                    if (m8524i10 || m8497O12 == obj7) {
                        m8497O12 = new C2689y3(3, obj13, C7893J8.class, "onPlaybackError", "onPlaybackError(Lcom/anilili/errors/AnililiFailure;Ljava/lang/String;J)V", 0, 2);
                        c5155q2.m8525i0(m8497O12);
                    }
                    InterfaceC5441h interfaceC5441h10 = (AbstractC5442i) m8497O12;
                    c5155q2.m8536q(false);
                    c5155q2.m8506Y(5004770);
                    boolean m8524i11 = c5155q2.m8524i(obj13);
                    Object m8497O13 = c5155q2.m8497O();
                    if (m8524i11 || m8497O13 == obj7) {
                        m8497O13 = new C2221Q3(2, obj13, C7893J8.class, "onPlaybackStalled", "onPlaybackStalled(Ljava/lang/String;J)V", 0, 5);
                        c5155q2.m8525i0(m8497O13);
                    }
                    InterfaceC5441h interfaceC5441h11 = (AbstractC5442i) m8497O13;
                    c5155q2.m8536q(false);
                    InterfaceC5122Z interfaceC5122Z4 = this.f35023s;
                    boolean booleanValue = ((Boolean) interfaceC5122Z4.getValue()).booleanValue();
                    c5155q2.m8506Y(5004770);
                    boolean m8524i12 = c5155q2.m8524i(obj13);
                    Object m8497O14 = c5155q2.m8497O();
                    if (m8524i12 || m8497O14 == obj7) {
                        m8497O14 = new C7290q(0, obj13, C7893J8.class, "commitPlaybackPosition", "commitPlaybackPosition()V", 0, 4);
                        c5155q2.m8525i0(m8497O14);
                    }
                    InterfaceC5441h interfaceC5441h12 = (AbstractC5442i) m8497O14;
                    c5155q2.m8536q(false);
                    c5155q2.m8506Y(5004770);
                    boolean m8524i13 = c5155q2.m8524i(obj13);
                    Object m8497O15 = c5155q2.m8497O();
                    if (m8524i13 || m8497O15 == obj7) {
                        m8497O15 = new C7290q(0, obj13, C7893J8.class, "reportSkipTiming", "reportSkipTiming()V", 0, 5);
                        c5155q2.m8525i0(m8497O15);
                    }
                    InterfaceC5441h interfaceC5441h13 = (AbstractC5442i) m8497O15;
                    c5155q2.m8536q(false);
                    c5155q2.m8506Y(5004770);
                    Object obj14 = (C3531v) obj12;
                    boolean m8524i14 = c5155q2.m8524i(obj14);
                    Object m8497O16 = c5155q2.m8497O();
                    if (m8524i14 || m8497O16 == obj7) {
                        obj4 = obj5;
                        m8497O16 = new C0374l(21, obj14);
                        c5155q2.m8525i0(m8497O16);
                    } else {
                        obj4 = obj5;
                    }
                    InterfaceC5040a interfaceC5040a = (InterfaceC5040a) m8497O16;
                    c5155q2.m8536q(false);
                    InterfaceC5040a interfaceC5040a2 = (InterfaceC5040a) interfaceC5441h;
                    InterfaceC5040a interfaceC5040a3 = (InterfaceC5040a) interfaceC5441h2;
                    InterfaceC5040a interfaceC5040a4 = (InterfaceC5040a) interfaceC5441h3;
                    InterfaceC5040a interfaceC5040a5 = (InterfaceC5040a) interfaceC5441h4;
                    InterfaceC5044e interfaceC5044e = (InterfaceC5044e) interfaceC5441h5;
                    InterfaceC5042c interfaceC5042c2 = (InterfaceC5042c) interfaceC5441h6;
                    InterfaceC5040a interfaceC5040a6 = (InterfaceC5040a) interfaceC5441h7;
                    InterfaceC5040a interfaceC5040a7 = (InterfaceC5040a) interfaceC5441h8;
                    c5155q2.m8506Y(-1224400529);
                    Object obj15 = this.f35020p;
                    boolean m8520g3 = c5155q2.m8520g(obj15);
                    Object obj16 = this.f35021q;
                    boolean m8520g4 = m8520g3 | c5155q2.m8520g(obj16) | c5155q2.m8520g(interfaceC5122Z3) | c5155q2.m8524i(obj13);
                    Object m8497O17 = c5155q2.m8497O();
                    if (m8520g4 || m8497O17 == obj7) {
                        m8497O17 = new C2657w(obj16, obj13, obj15, interfaceC5122Z3, 16);
                        c5155q2.m8525i0(m8497O17);
                    }
                    InterfaceC5042c interfaceC5042c3 = (InterfaceC5042c) m8497O17;
                    Object m507h = AbstractC0203L.m507h(5004770, c5155q2, false);
                    if (m507h == obj7) {
                        m507h = new C7829D4(14, interfaceC5122Z);
                        c5155q2.m8525i0(m507h);
                    }
                    InterfaceC5040a interfaceC5040a8 = (InterfaceC5040a) m507h;
                    c5155q2.m8536q(false);
                    c5155q2.m8506Y(-1633490746);
                    boolean m8520g5 = c5155q2.m8520g(interfaceC5122Z3) | c5155q2.m8522h(false);
                    Object m8497O18 = c5155q2.m8497O();
                    if (m8520g5 || m8497O18 == obj7) {
                        m8497O18 = new C7829D4(15, interfaceC5122Z3);
                        c5155q2.m8525i0(m8497O18);
                    }
                    InterfaceC5040a interfaceC5040a9 = (InterfaceC5040a) m8497O18;
                    boolean m16445I = AbstractC10303E.m16445I(c5155q2, false, -1633490746, interfaceC5122Z3) | c5155q2.m8522h(false);
                    Object m8497O19 = c5155q2.m8497O();
                    if (m16445I || m8497O19 == obj7) {
                        m8497O19 = new C7993U6(13, interfaceC5122Z3);
                        c5155q2.m8525i0(m8497O19);
                    }
                    InterfaceC5042c interfaceC5042c4 = (InterfaceC5042c) m8497O19;
                    c5155q2.m8536q(false);
                    InterfaceC5045f interfaceC5045f = (InterfaceC5045f) interfaceC5441h9;
                    InterfaceC5045f interfaceC5045f2 = (InterfaceC5045f) interfaceC5441h10;
                    InterfaceC5044e interfaceC5044e2 = (InterfaceC5044e) interfaceC5441h11;
                    c5155q2.m8506Y(5004770);
                    Object m8497O20 = c5155q2.m8497O();
                    if (m8497O20 == obj7) {
                        interfaceC5042c = interfaceC5042c4;
                        m8497O20 = new C7993U6(14, (InterfaceC5122Z) obj6);
                        c5155q2.m8525i0(m8497O20);
                    } else {
                        interfaceC5042c = interfaceC5042c4;
                    }
                    InterfaceC5042c interfaceC5042c5 = (InterfaceC5042c) m8497O20;
                    Object m507h2 = AbstractC0203L.m507h(5004770, c5155q2, false);
                    if (m507h2 == obj7) {
                        m507h2 = new C7993U6(15, interfaceC5122Z4);
                        c5155q2.m8525i0(m507h2);
                    }
                    InterfaceC5042c interfaceC5042c6 = (InterfaceC5042c) m507h2;
                    c5155q2.m8536q(false);
                    InterfaceC5040a interfaceC5040a10 = (InterfaceC5040a) interfaceC5441h12;
                    InterfaceC5040a interfaceC5040a11 = (InterfaceC5040a) interfaceC5441h13;
                    c5155q2.m8506Y(-1746271574);
                    Object obj17 = (Context) obj10;
                    boolean m8524i15 = c5155q2.m8524i(obj17) | c5155q2.m8524i(obj14) | c5155q2.m8524i(obj13);
                    Object m8497O21 = c5155q2.m8497O();
                    if (m8524i15 || m8497O21 == obj7) {
                        m8497O21 = new C3036d(obj17, obj14, obj13, 28);
                        c5155q2.m8525i0(m8497O21);
                    }
                    InterfaceC5044e interfaceC5044e3 = (InterfaceC5044e) m8497O21;
                    c5155q2.m8536q(false);
                    c5155q2.m8506Y(-1633490746);
                    C7851F6 c7851f6 = (C7851F6) obj4;
                    boolean m8524i16 = c5155q2.m8524i(obj13) | c5155q2.m8524i(c7851f6);
                    Object m8497O22 = c5155q2.m8497O();
                    if (m8524i16 || m8497O22 == obj7) {
                        m8497O22 = new C6554s(obj13, 16, c7851f6);
                        c5155q2.m8525i0(m8497O22);
                    }
                    c5155q2.m8536q(false);
                    AbstractC7985T7.m13660n(c7851f6, z10, this.f35019o, interfaceC5040a, (InterfaceC5040a) obj8, (InterfaceC5040a) obj9, interfaceC5040a2, interfaceC5040a3, interfaceC5040a4, interfaceC5040a5, interfaceC5044e, interfaceC5042c2, interfaceC5040a6, interfaceC5040a7, interfaceC5042c3, interfaceC5040a8, interfaceC5040a9, interfaceC5042c, interfaceC5045f, interfaceC5045f2, interfaceC5044e2, interfaceC5042c5, booleanValue, interfaceC5042c6, interfaceC5040a10, interfaceC5040a11, interfaceC5044e3, (InterfaceC5042c) m8497O22, c5155q2, 196608);
                    break;
                } else {
                    c5155q2.m8500S();
                    break;
                }
                break;
        }
        return c0900b;
    }

    public C8196p5(boolean z8, boolean z9, C3679c c3679c, InterfaceC5122Z interfaceC5122Z, C5136g0 c5136g0, C5136g0 c5136g02, C5136g0 c5136g03, C5130d0 c5130d0, C5136g0 c5136g04, C5136g0 c5136g05, C5136g0 c5136g06, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, C10257p c10257p) {
        this.f35018n = z8;
        this.f35019o = z9;
        this.f35021q = c3679c;
        this.f35020p = interfaceC5122Z;
        this.f35024t = c5136g0;
        this.f35025u = c5136g02;
        this.f35026v = c5136g03;
        this.f35030z = c5130d0;
        this.f35027w = c5136g04;
        this.f35028x = c5136g05;
        this.f35029y = c5136g06;
        this.f35022r = interfaceC5122Z2;
        this.f35023s = interfaceC5122Z3;
        this.f35016A = c10257p;
    }
}
