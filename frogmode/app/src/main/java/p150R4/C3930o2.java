package p150R4;

import android.content.Context;
import android.text.format.Formatter;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.C6077c;
import androidx.compose.p231ui.draw.AbstractC6092a;
import com.anilili.data.model.Media;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p008B.AbstractC0240l;
import p008B.AbstractC0254s;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p008B.C0183B;
import p008B.InterfaceC0251q0;
import p017C.C0404d;
import p041E6.C0900B;
import p041E6.C0907f;
import p041E6.C0911j;
import p044F0.InterfaceC0997J;
import p044F0.InterfaceC1031j;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1149r;
import p050F6.C1119A;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p069I.AbstractC1523g;
import p141Q4.AbstractC3673N;
import p141Q4.AbstractC3682f;
import p141Q4.AbstractC3692p;
import p141Q4.C3679c;
import p141Q4.C3693q;
import p159S4.AbstractC4167m0;
import p159S4.C4066D1;
import p159S4.C4148g;
import p162T.AbstractC4233E;
import p162T.AbstractC4237E3;
import p162T.AbstractC4277M3;
import p162T.AbstractC4358f3;
import p162T.AbstractC4362g2;
import p162T.AbstractC4380k0;
import p162T.AbstractC4389m;
import p162T.C4228D;
import p162T.C4272L3;
import p162T.C4370i0;
import p167T4.AbstractC4554b0;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5157r;
import p188W.C5130d0;
import p188W.C5136g0;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p193W4.C5354h1;
import p195W6.AbstractC5442i;
import p195W6.AbstractC5444k;
import p228a5.C5946N;
import p244c1.AbstractC6463r;
import p244c1.C6446a;
import p257d5.AbstractC6858D;
import p257d5.C6871i;
import p260e.C6922j;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p273f5.AbstractC7277l1;
import p273f5.C7318z0;
import p290h4.C7583n;
import p290h4.C7590u;
import p290h4.C7595z;
import p293h7.InterfaceC7631D;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7725d;
import p295i0.InterfaceC7738q;
import p304j$.time.ZoneId;
import p320k5.C9132P2;
import p320k5.C9162S6;
import p320k5.C9181U7;
import p320k5.C9321j3;
import p320k5.EnumC9062H4;
import p322k7.C9528m0;
import p329l5.AbstractC9778V1;
import p329l5.C9935m1;
import p349o.AbstractC10303E;
import p359p0.C10548x;
import p389s4.InterfaceC10887i;
import p399u.InterfaceC11202y;

/* renamed from: R4.o2 */
/* loaded from: classes3.dex */
public final class C3930o2 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f14371m;

    /* renamed from: n */
    public final /* synthetic */ Object f14372n;

    /* renamed from: o */
    public final /* synthetic */ Object f14373o;

    /* renamed from: p */
    public final /* synthetic */ Object f14374p;

    /* renamed from: q */
    public final /* synthetic */ Object f14375q;

    /* renamed from: r */
    public final /* synthetic */ Object f14376r;

    public C3930o2(InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, C9181U7 c9181u7, InterfaceC5122Z interfaceC5122Z3, String str) {
        this.f14371m = 7;
        this.f14374p = interfaceC5122Z;
        this.f14375q = interfaceC5122Z2;
        this.f14372n = c9181u7;
        this.f14376r = interfaceC5122Z3;
        this.f14373o = str;
    }

    /* renamed from: f */
    public static final C9162S6 m7115f(C9321j3 c9321j3) {
        Map m16471y;
        if (AbstractC7049p.m12354c1(c9321j3.f39275f)) {
            String str = c9321j3.f39277h;
            m16471y = !AbstractC7049p.m12354c1(str) ? AbstractC10303E.m16471y("Referer", str) : C1119A.f3913m;
        } else {
            m16471y = AbstractC1125G.m2225d0(new C0911j("X-Frog-Library", c9321j3.f39275f));
        }
        Map map = m16471y;
        String str2 = c9321j3.f39276g;
        if (str2 != null) {
            return new C9162S6("audio", str2, "audio/*", map, 0L, (Long) null, (String) null, c9321j3.f39270a, 0L, c9321j3.f39271b, c9321j3.f39274e, 368);
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    /* JADX WARN: Code restructure failed: missing block: B:127:0x0391, code lost:
    
        if (r1 == null) goto L138;
     */
    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        C7735n c7735n;
        int i8;
        boolean z8;
        boolean m8524i;
        Object m8497O;
        String str;
        C5155q c5155q;
        C7735n c7735n2 = C7735n.f31624m;
        int i9 = 2;
        Object obj4 = C5145l.f20694a;
        C0900B c0900b = C0900B.f3255a;
        Object obj5 = this.f14376r;
        Object obj6 = this.f14374p;
        Object obj7 = this.f14375q;
        Object obj8 = this.f14372n;
        Object obj9 = this.f14373o;
        switch (this.f14371m) {
            case 0:
                C5155q c5155q2 = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0183B) obj, "$this$MidnightDialogHost");
                if ((intValue & 17) == 16 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    C7735n c7735n3 = C7735n.f31624m;
                    float f8 = 4;
                    AbstractC3673N.m6832a((String) obj9, (InterfaceC5042c) obj8, (String) obj6, AbstractC6075a.m10201l(c7735n3, 0.0f, 12, 0.0f, f8, 5), null, 3, (InterfaceC5040a) obj5, null, null, null, null, false, false, null, 0.0f, null, c5155q2, 199680, 0, 65424);
                    C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.m577h(6), C7723b.f31611y, c5155q2, 6);
                    int i10 = c5155q2.f20740P;
                    InterfaceC5142j0 m8533n = c5155q2.m8533n();
                    InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, c7735n3);
                    InterfaceC1392l.f4899d.getClass();
                    InterfaceC5040a interfaceC5040a = C1390k.f4891b;
                    c5155q2.m8513c0();
                    if (c5155q2.f20739O) {
                        c5155q2.m8532m(interfaceC5040a);
                    } else {
                        c5155q2.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m591a);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n);
                    C1386i c1386i = C1390k.f4896g;
                    if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i10))) {
                        AbstractC10303E.m16437A(i10, c5155q2, i10, c1386i);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
                    c5155q2.m8506Y(697579601);
                    String str2 = (String) obj7;
                    if (str2 != null) {
                        c7735n = c7735n3;
                        AbstractC4237E3.m7395b(str2, AbstractC6075a.m10201l(c7735n, f8, f8, 0.0f, 0.0f, 12), ((C4370i0) c5155q2.m8530l(AbstractC4380k0.f16860a)).f16786s, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q2.m8530l(AbstractC4277M3.f16205a)).f16153n, c5155q2, 48, 0, 65528);
                    } else {
                        c7735n = c7735n3;
                    }
                    c5155q2.m8536q(false);
                    c5155q2.m8506Y(697590775);
                    if (((String) obj9).length() > 0) {
                        C3693q m6858c = AbstractC3692p.m6858c(c5155q2);
                        C4228D m6860b = m6858c.m6860b(AbstractC4233E.m7393h(c5155q2));
                        InterfaceC7738q m6856a = AbstractC3692p.m6856a(c7735n, m6858c, AbstractC1523g.m3266b(24), 0.0f, c5155q2, 6, 4);
                        c5155q2.m8506Y(5004770);
                        InterfaceC5042c interfaceC5042c = (InterfaceC5042c) obj8;
                        boolean m8520g = c5155q2.m8520g(interfaceC5042c);
                        Object m8497O2 = c5155q2.m8497O();
                        if (m8520g || m8497O2 == obj4) {
                            i8 = 1;
                            m8497O2 = new C3974x1(interfaceC5042c, 1);
                            c5155q2.m8525i0(m8497O2);
                        } else {
                            i8 = 1;
                        }
                        c5155q2.m8536q(false);
                        AbstractC4362g2.m7470e((InterfaceC5040a) m8497O2, m6856a, false, null, m6860b, null, AbstractC6929b.m12224b(285345366, new C3795K0(i8), c5155q2), c5155q2, 805306368, 492);
                    }
                    c5155q2.m8536q(false);
                    c5155q2.m8536q(true);
                }
                return c0900b;
            case 1:
                C5155q c5155q3 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue2 & 17) == 16 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    String str3 = ((C4148g) obj6).f15390k;
                    c5155q3.m8506Y(5004770);
                    InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) obj7;
                    boolean m8520g2 = c5155q3.m8520g(interfaceC5122Z);
                    Object m8497O3 = c5155q3.m8497O();
                    if (m8520g2 || m8497O3 == obj4) {
                        m8497O3 = new C3880e2(4, interfaceC5122Z);
                        c5155q3.m8525i0(m8497O3);
                    }
                    c5155q3.m8536q(false);
                    AbstractC4167m0.m7348e((Media) obj9, str3, (InterfaceC5042c) obj8, (InterfaceC5040a) m8497O3, ((InterfaceC0251q0) obj5).mo566c(), null, c5155q3, Media.$stable, 32);
                }
                return c0900b;
            case 2:
                C5155q c5155q4 = (C5155q) obj2;
                int intValue3 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue3 & 17) == 16 && c5155q4.m8487E()) {
                    c5155q4.m8500S();
                } else {
                    C3679c c3679c = (C3679c) c5155q4.m8530l(AbstractC3682f.f13371a);
                    long j8 = ((C4370i0) c5155q4.m8530l(AbstractC4380k0.f16860a)).f16745A;
                    InterfaceC7738q m10214e = AbstractC6079e.m10214e(c7735n2, 1.0f);
                    c5155q4.m8506Y(-1633490746);
                    boolean m8520g3 = c5155q4.m8520g(c3679c) | c5155q4.m8518f(j8);
                    Object m8497O4 = c5155q4.m8497O();
                    if (m8520g3 || m8497O4 == obj4) {
                        m8497O4 = new C3792J1(c3679c, j8, i9);
                        c5155q4.m8525i0(m8497O4);
                    }
                    c5155q4.m8536q(false);
                    InterfaceC7738q m10252a = AbstractC6092a.m10252a(m10214e, (InterfaceC5042c) m8497O4);
                    InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
                    int i11 = c5155q4.f20740P;
                    InterfaceC5142j0 m8533n2 = c5155q4.m8533n();
                    InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q4, m10252a);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j = C1390k.f4891b;
                    c5155q4.m8513c0();
                    if (c5155q4.f20739O) {
                        c5155q4.m8532m(c1388j);
                    } else {
                        c5155q4.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q4, m587e);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q4, m8533n2);
                    C1386i c1386i2 = C1390k.f4896g;
                    if (c5155q4.f20739O || !AbstractC5444k.m9023c(c5155q4.m8497O(), Integer.valueOf(i11))) {
                        AbstractC10303E.m16437A(i11, c5155q4, i11, c1386i2);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q4, m13360c2);
                    C6871i c6871i = (C6871i) obj9;
                    AbstractC6858D.m12172e(c6871i, (ZoneId) obj6, ((Set) obj7).contains(c6871i.f27510a), (InterfaceC5042c) obj8, (InterfaceC5042c) obj5, c5155q4, 0);
                    c5155q4.m8536q(true);
                }
                return c0900b;
            case 3:
                C5155q c5155q5 = (C5155q) obj2;
                ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC11202y) obj, "$this$AnimatedVisibility");
                AbstractC4358f3.m7462a(AbstractC6075a.m10201l(AbstractC6079e.m10214e(c7735n2, 1.0f), 0.0f, 6, 0.0f, 0.0f, 13), AbstractC1523g.m3266b(10), C10548x.m17061c(0.55f, ((C4370i0) c5155q5.m8530l(AbstractC4380k0.f16860a)).f16785r), 0L, 2, 0.0f, null, AbstractC6929b.m12224b(1852295934, new C5354h1((List) obj9, (List) obj6, (InterfaceC5042c) obj8, (InterfaceC5042c) obj7, (InterfaceC5042c) obj5), c5155q5), c5155q5, 12607494, 104);
                return c0900b;
            case 4:
                C5155q c5155q6 = (C5155q) obj2;
                int intValue4 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue4 & 17) == 16 && c5155q6.m8487E()) {
                    c5155q6.m8500S();
                } else {
                    List list = AbstractC7277l1.f29576a;
                    C5136g0 c5136g0 = (C5136g0) obj7;
                    Long l8 = (Long) c5136g0.getValue();
                    Context context = (Context) obj6;
                    String formatShortFileSize = l8 != null ? Formatter.formatShortFileSize(context, l8.longValue()) : null;
                    C5136g0 c5136g02 = (C5136g0) obj8;
                    if (!((Boolean) c5136g02.getValue()).booleanValue()) {
                        Long l9 = (Long) c5136g0.getValue();
                        if ((l9 != null ? l9.longValue() : 0L) > 0) {
                            z8 = true;
                            boolean booleanValue = ((Boolean) c5136g02.getValue()).booleanValue();
                            c5155q6.m8506Y(-1224400529);
                            m8524i = c5155q6.m8524i((InterfaceC7631D) obj9) | c5155q6.m8524i(context);
                            m8497O = c5155q6.m8497O();
                            if (!m8524i || m8497O == obj4) {
                                m8497O = new C7318z0((InterfaceC7631D) obj9, (C5136g0) obj8, context, (C5136g0) obj5, (C5136g0) obj7);
                                c5155q6.m8525i0(m8497O);
                            }
                            c5155q6.m8536q(false);
                            AbstractC4554b0.m7596b("Clear cache", null, "Streamed video and images kept on storage", formatShortFileSize, (InterfaceC5040a) ((AbstractC5442i) m8497O), z8, false, booleanValue, false, null, null, null, c5155q6, 390, 0, 8002);
                        }
                    }
                    z8 = false;
                    boolean booleanValue2 = ((Boolean) c5136g02.getValue()).booleanValue();
                    c5155q6.m8506Y(-1224400529);
                    m8524i = c5155q6.m8524i((InterfaceC7631D) obj9) | c5155q6.m8524i(context);
                    m8497O = c5155q6.m8497O();
                    if (!m8524i) {
                    }
                    m8497O = new C7318z0((InterfaceC7631D) obj9, (C5136g0) obj8, context, (C5136g0) obj5, (C5136g0) obj7);
                    c5155q6.m8525i0(m8497O);
                    c5155q6.m8536q(false);
                    AbstractC4554b0.m7596b("Clear cache", null, "Streamed video and images kept on storage", formatShortFileSize, (InterfaceC5040a) ((AbstractC5442i) m8497O), z8, false, booleanValue2, false, null, null, null, c5155q6, 390, 0, 8002);
                }
                return c0900b;
            case 5:
                C0404d c0404d = (C0404d) obj;
                C5155q c5155q7 = (C5155q) obj2;
                int intValue5 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h(c0404d, "$this$item");
                if ((6 & intValue5) == 0) {
                    intValue5 |= c5155q7.m8520g(c0404d) ? 4 : 2;
                }
                if ((intValue5 & 19) == 18 && c5155q7.m8487E()) {
                    c5155q7.m8500S();
                } else {
                    List list2 = AbstractC7277l1.f29576a;
                    C5136g0 c5136g03 = (C5136g0) obj6;
                    String str4 = ((Boolean) c5136g03.getValue()).booleanValue() ? "Cancel import" : "Import MyAnimeList XML";
                    C5946N c5946n = (C5946N) ((C5136g0) obj7).getValue();
                    if (c5946n != null) {
                        int ordinal = c5946n.f23525a.ordinal();
                        if (ordinal == 0) {
                            str = "Reading file";
                            break;
                        } else if (ordinal == 1) {
                            str = "Parsing list";
                            break;
                        } else if (ordinal == 2) {
                            int i12 = c5946n.f23527c;
                            if (i12 <= 0) {
                                str = "Matching titles";
                                break;
                            } else {
                                str = "Matching titles " + c5946n.f23526b + "/" + i12;
                                break;
                            }
                        } else {
                            if (ordinal != 3) {
                                throw new C0907f();
                            }
                            str = "Saving watchlist";
                            break;
                        }
                    }
                    str = "Add a MAL export to your list";
                    String str5 = str;
                    boolean booleanValue3 = ((Boolean) c5136g03.getValue()).booleanValue();
                    boolean z9 = !((Boolean) c5136g03.getValue()).booleanValue();
                    c5155q7.m8506Y(-1224400529);
                    boolean m8524i2 = ((intValue5 & 14) == 4) | c5155q7.m8524i((C6922j) obj9);
                    Object m8497O5 = c5155q7.m8497O();
                    if (m8524i2 || m8497O5 == obj4) {
                        c5155q = c5155q7;
                        Object c4066d1 = new C4066D1(c0404d, (C5136g0) obj6, (C5136g0) obj8, (C6922j) obj9, (C5136g0) obj5);
                        c5155q.m8525i0(c4066d1);
                        m8497O5 = c4066d1;
                    } else {
                        c5155q = c5155q7;
                    }
                    c5155q.m8536q(false);
                    AbstractC4554b0.m7596b(str4, null, str5, null, (InterfaceC5040a) m8497O5, false, false, booleanValue3, z9, null, null, null, c5155q, 0, 0, 7786);
                }
                return c0900b;
            case 6:
                C6077c c6077c = (C6077c) obj;
                C5155q c5155q8 = (C5155q) obj2;
                int intValue6 = ((Number) obj3).intValue();
                if ((intValue6 & 14) == 0) {
                    intValue6 |= c5155q8.m8520g(c6077c) ? 4 : 2;
                }
                if ((intValue6 & 91) == 18 && c5155q8.m8487E()) {
                    c5155q8.m8500S();
                } else {
                    C6446a c6446a = new C6446a(c6077c.f24405b);
                    C9528m0 c9528m0 = ((C7590u) ((InterfaceC10887i) obj9)).f31334m;
                    c9528m0.getClass();
                    c9528m0.m15773k(null, c6446a);
                    ((C6928a) obj6).mo360e(new C7595z(c6077c, (C7583n) obj7, (InterfaceC7725d) obj8, (InterfaceC1031j) obj5), c5155q8, 0);
                }
                return c0900b;
            case 7:
                C5155q c5155q9 = (C5155q) obj2;
                int intValue7 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue7 & 17) == 16 && c5155q9.m8487E()) {
                    c5155q9.m8500S();
                } else {
                    InterfaceC0997J m587e2 = AbstractC0254s.m587e(C7723b.f31599m, false);
                    int i13 = c5155q9.f20740P;
                    InterfaceC5142j0 m8533n3 = c5155q9.m8533n();
                    InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q9, c7735n2);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j2 = C1390k.f4891b;
                    c5155q9.m8513c0();
                    if (c5155q9.f20739O) {
                        c5155q9.m8532m(c1388j2);
                    } else {
                        c5155q9.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q9, m587e2);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q9, m8533n3);
                    C1386i c1386i3 = C1390k.f4896g;
                    if (c5155q9.f20739O || !AbstractC5444k.m9023c(c5155q9.m8497O(), Integer.valueOf(i13))) {
                        AbstractC10303E.m16437A(i13, c5155q9, i13, c1386i3);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q9, m13360c3);
                    InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) obj6;
                    long longValue = ((Number) interfaceC5122Z2.getValue()).longValue();
                    String str6 = longValue == -1 ? "End of chapter" : longValue == 0 ? "Sleep timer" : "Sleep timer on";
                    boolean z10 = ((Number) interfaceC5122Z2.getValue()).longValue() != 0;
                    c5155q9.m8506Y(5004770);
                    Object m8497O6 = c5155q9.m8497O();
                    InterfaceC5122Z interfaceC5122Z3 = (InterfaceC5122Z) obj7;
                    if (m8497O6 == obj4) {
                        m8497O6 = new C9935m1(1, interfaceC5122Z3);
                        c5155q9.m8525i0(m8497O6);
                    }
                    c5155q9.m8536q(false);
                    AbstractC9778V1.m15941c(str6, z10, (InterfaceC5040a) m8497O6, null, 0, c5155q9, 384, 24);
                    boolean booleanValue4 = ((Boolean) interfaceC5122Z3.getValue()).booleanValue();
                    c5155q9.m8506Y(5004770);
                    Object m8497O7 = c5155q9.m8497O();
                    if (m8497O7 == obj4) {
                        m8497O7 = new C9935m1(2, interfaceC5122Z3);
                        c5155q9.m8525i0(m8497O7);
                    }
                    c5155q9.m8536q(false);
                    AbstractC4389m.m7494a(booleanValue4, (InterfaceC5040a) m8497O7, null, 0L, null, null, null, 0L, 0.0f, 0.0f, AbstractC6929b.m12224b(-24258758, new C3869c1(obj8, interfaceC5122Z3, (InterfaceC5122Z) obj5, obj9, 18), c5155q9), c5155q9, 48, 2044);
                    c5155q9.m8536q(true);
                }
                return c0900b;
            default:
                C5155q c5155q10 = (C5155q) obj2;
                int intValue8 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue8 & 17) == 16 && c5155q10.m8487E()) {
                    c5155q10.m8500S();
                } else {
                    InterfaceC7738q m10199j = AbstractC6075a.m10199j(c7735n2, 18, 0.0f, 2);
                    C0181A m591a2 = AbstractC0266y.m591a(AbstractC0240l.m577h(8), C7723b.f31611y, c5155q10, 6);
                    int i14 = c5155q10.f20740P;
                    InterfaceC5142j0 m8533n4 = c5155q10.m8533n();
                    InterfaceC7738q m13360c4 = AbstractC7739r.m13360c(c5155q10, m10199j);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j3 = C1390k.f4891b;
                    c5155q10.m8513c0();
                    if (c5155q10.f20739O) {
                        c5155q10.m8532m(c1388j3);
                    } else {
                        c5155q10.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q10, m591a2);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q10, m8533n4);
                    C1386i c1386i4 = C1390k.f4896g;
                    if (c5155q10.f20739O || !AbstractC5444k.m9023c(c5155q10.m8497O(), Integer.valueOf(i14))) {
                        AbstractC10303E.m16437A(i14, c5155q10, i14, c1386i4);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q10, m13360c4);
                    C9321j3 c9321j3 = (C9321j3) obj7;
                    C9132P2 c9132p2 = (C9132P2) obj6;
                    C9181U7 c9181u7 = (C9181U7) obj9;
                    AbstractC6463r.m11191k(c9181u7, c9132p2, ((C5130d0) obj5).m8389f() + 1, c9321j3.f39270a, AbstractC4759u.m7871M(m7115f(c9321j3)), 0L, null, c5155q10, 0, 96);
                    c5155q10.m8506Y(-1770192613);
                    if (c9181u7.f38639a == EnumC9062H4.f37944y) {
                        List list3 = (List) obj8;
                        if (list3.size() > 1) {
                            List list4 = list3;
                            if (!(list4 instanceof Collection) || !list4.isEmpty()) {
                                Iterator it = list4.iterator();
                                while (it.hasNext()) {
                                    String str7 = ((C9321j3) it.next()).f39276g;
                                    if (str7 != null && AbstractC7056w.m12391I0(str7, "https://", false)) {
                                    }
                                }
                            }
                            c5155q10.m8506Y(5004770);
                            boolean m8520g4 = c5155q10.m8520g(list3);
                            Object m8497O8 = c5155q10.m8497O();
                            Object obj10 = m8497O8;
                            if (m8520g4 || m8497O8 == obj4) {
                                ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list4, 10));
                                Iterator it2 = list4.iterator();
                                while (it2.hasNext()) {
                                    arrayList.add(m7115f((C9321j3) it2.next()));
                                }
                                c5155q10.m8525i0(arrayList);
                                obj10 = arrayList;
                            }
                            c5155q10.m8536q(false);
                            AbstractC6463r.m11191k(c9181u7, c9132p2, 0, "Complete audiobook", (List) obj10, 0L, "Download whole book", c5155q10, 1576320, 32);
                        }
                    }
                    c5155q10.m8536q(false);
                    c5155q10.m8536q(true);
                }
                return c0900b;
        }
    }

    public /* synthetic */ C3930o2(Object obj, Object obj2, InterfaceC5042c interfaceC5042c, Object obj3, Object obj4, int i8) {
        this.f14371m = i8;
        this.f14373o = obj;
        this.f14374p = obj2;
        this.f14372n = interfaceC5042c;
        this.f14375q = obj3;
        this.f14376r = obj4;
    }

    public /* synthetic */ C3930o2(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i8) {
        this.f14371m = i8;
        this.f14373o = obj;
        this.f14374p = obj2;
        this.f14375q = obj3;
        this.f14372n = obj4;
        this.f14376r = obj5;
    }

    public C3930o2(String str, InterfaceC5042c interfaceC5042c, String str2, InterfaceC5040a interfaceC5040a, String str3) {
        this.f14371m = 0;
        this.f14373o = str;
        this.f14372n = interfaceC5042c;
        this.f14374p = str2;
        this.f14376r = interfaceC5040a;
        this.f14375q = str3;
    }
}
