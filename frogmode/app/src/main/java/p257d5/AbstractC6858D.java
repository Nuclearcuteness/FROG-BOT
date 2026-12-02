package p257d5;

import android.content.Context;
import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.AbstractC6070f;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.p231ui.draw.AbstractC6092a;
import androidx.compose.p231ui.focus.AbstractC6093a;
import androidx.compose.p231ui.focus.FocusTargetNode$FocusTargetElement;
import androidx.compose.p231ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.AbstractC6201Y;
import androidx.lifecycle.InterfaceC6210d0;
import androidx.lifecycle.InterfaceC6217j;
import com.anilili.data.model.AiringSchedule;
import com.anilili.data.model.Media;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import p008B.AbstractC0203L;
import p008B.AbstractC0240l;
import p008B.AbstractC0254s;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p008B.C0230g;
import p008B.C0253r0;
import p015B6.C0367e;
import p015B6.C0374l;
import p017C.AbstractC0400M;
import p017C.C0396I;
import p017C.InterfaceC0425y;
import p041E6.C0900B;
import p041E6.C0907f;
import p044F0.InterfaceC0997J;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p050F6.C1157z;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p069I.AbstractC1523g;
import p071I1.C1670H;
import p082J4.AbstractC1925s;
import p100L4.C2880c2;
import p106M1.C2996a;
import p109M4.C3016L;
import p109M4.C3036d;
import p114N1.AbstractC3166b;
import p129P.AbstractC3487a;
import p129P.AbstractC3488b;
import p133P4.C3510a;
import p133P4.C3529t;
import p133P4.C3530u;
import p133P4.C3531v;
import p133P4.InterfaceC3532w;
import p137Q0.C3617M;
import p141Q4.AbstractC3682f;
import p141Q4.C3679c;
import p150R4.AbstractC3836U2;
import p150R4.AbstractC3980y2;
import p150R4.C3797K2;
import p150R4.C3870c2;
import p150R4.C3930o2;
import p150R4.C3953t0;
import p162T.AbstractC4237E3;
import p162T.AbstractC4277M3;
import p162T.AbstractC4358f3;
import p162T.AbstractC4380k0;
import p162T.AbstractC4397n2;
import p162T.C4272L3;
import p162T.C4370i0;
import p174U3.AbstractC4759u;
import p180V0.C4871t;
import p184V4.AbstractC4925I1;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p188W.AbstractC5148m0;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5115V0;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p193W4.C5271I;
import p193W4.C5330b1;
import p193W4.C5370l1;
import p195W6.AbstractC5442i;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5458y;
import p228a5.C5957T;
import p239b5.C6371W;
import p241b7.C6433e;
import p241b7.C6434f;
import p260e.C6922j;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p266e7.AbstractC7056w;
import p282g5.AbstractC7501g;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p304j$.time.DayOfWeek;
import p304j$.time.Instant;
import p304j$.time.LocalDate;
import p304j$.time.YearMonth;
import p304j$.time.ZoneId;
import p304j$.time.format.DateTimeFormatter;
import p304j$.time.temporal.ChronoUnit;
import p304j$.time.temporal.WeekFields;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;
import p350o0.C10336f;
import p359p0.AbstractC10513V;
import p377r0.InterfaceC10742d;
import p415w.C11643M;
import p442z0.AbstractC12295c;

/* renamed from: d5.D */
/* loaded from: classes3.dex */
public abstract class AbstractC6858D {

    /* renamed from: a */
    public static final DateTimeFormatter f27440a = DateTimeFormatter.ofPattern("EEEE, MMM d");

    /* renamed from: b */
    public static final DateTimeFormatter f27441b = DateTimeFormatter.ofPattern("EEE");

    /* renamed from: c */
    public static final DateTimeFormatter f27442c = DateTimeFormatter.ofPattern("MMM d");

    /* renamed from: d */
    public static final float f27443d = 220;

    /* renamed from: e */
    public static final float f27444e = 56;

    /* JADX WARN: Code restructure failed: missing block: B:82:0x0177, code lost:
    
        if (r1 == p188W.C5145l.f20694a) goto L94;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m12168a(final LocalDate localDate, final YearMonth yearMonth, final InterfaceC5042c interfaceC5042c, final InterfaceC5042c interfaceC5042c2, final InterfaceC5040a interfaceC5040a, final InterfaceC5040a interfaceC5040a2, final InterfaceC3532w interfaceC3532w, final boolean z8, final LocalDate localDate2, final List list, final DayOfWeek dayOfWeek, final Map map, final boolean z9, final Set set, final InterfaceC5042c interfaceC5042c3, final InterfaceC5042c interfaceC5042c4, final C0396I c0396i, final float f8, final String str, C5155q c5155q, final int i8) {
        c5155q.m8509a0(-965406741);
        int i9 = i8 | (c5155q.m8524i(localDate) ? 4 : 2) | (c5155q.m8524i(yearMonth) ? 32 : 16) | (c5155q.m8524i(interfaceC5042c) ? 256 : 128) | (c5155q.m8524i(interfaceC5042c2) ? 2048 : 1024) | (c5155q.m8524i(interfaceC5040a) ? 16384 : 8192) | (c5155q.m8524i(interfaceC5040a2) ? 131072 : 65536) | (c5155q.m8520g(interfaceC3532w) ? 1048576 : 524288) | (c5155q.m8522h(z8) ? 8388608 : 4194304) | (c5155q.m8524i(localDate2) ? 67108864 : 33554432) | (c5155q.m8524i(list) ? 536870912 : 268435456);
        int i10 = (c5155q.m8516e(dayOfWeek.ordinal()) ? (char) 4 : (char) 2) | (c5155q.m8524i(map) ? ' ' : (char) 16) | (c5155q.m8522h(z9) ? (char) 256 : (char) 128) | (c5155q.m8524i(set) ? (char) 2048 : (char) 1024) | (c5155q.m8524i(interfaceC5042c3) ? (char) 16384 : (char) 8192) | (c5155q.m8524i(interfaceC5042c4) ? (char) 0 : (char) 0) | (c5155q.m8520g(c0396i) ? (char) 0 : (char) 0) | (c5155q.m8514d(f8) ? (char) 0 : (char) 0) | (c5155q.m8520g(str) ? (char) 0 : (char) 0);
        if ((i9 & 306783379) == 306783378 && (i10 & 38347923) == 38347922 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            ZoneId systemDefault = ZoneId.systemDefault();
            C3531v c3531v = interfaceC3532w instanceof C3531v ? (C3531v) interfaceC3532w : null;
            List list2 = c3531v != null ? (List) c3531v.f12820a : null;
            if (list2 == null) {
                list2 = C1157z.f3959m;
            }
            c5155q.m8506Y(5004770);
            boolean m8520g = c5155q.m8520g(list2);
            Object m8497O = c5155q.m8497O();
            List list3 = !m8520g ? list2 : list2;
            m8497O = m12181n(list3);
            c5155q.m8525i0(m8497O);
            c5155q.m8536q(false);
            AbstractC3980y2.m7129a(z8, interfaceC5040a, AbstractC6079e.f24408c, 0.0f, 0.0f, null, AbstractC6929b.m12224b(-573764576, new C6881s(f8, c0396i, yearMonth, list, localDate, localDate2, map, z9, dayOfWeek, interfaceC5042c2, interfaceC5042c, interfaceC3532w, interfaceC5040a2, (Map) m8497O, str, systemDefault, set, interfaceC5042c3, interfaceC5042c4), c5155q), c5155q, ((i9 >> 21) & 14) | 1573248 | ((i9 >> 9) & 112), 56);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new InterfaceC5044e(yearMonth, interfaceC5042c, interfaceC5042c2, interfaceC5040a, interfaceC5040a2, interfaceC3532w, z8, localDate2, list, dayOfWeek, map, z9, set, interfaceC5042c3, interfaceC5042c4, c0396i, f8, str, i8) { // from class: d5.l

                /* renamed from: A */
                public final /* synthetic */ InterfaceC5042c f27550A;

                /* renamed from: B */
                public final /* synthetic */ InterfaceC5042c f27551B;

                /* renamed from: C */
                public final /* synthetic */ C0396I f27552C;

                /* renamed from: D */
                public final /* synthetic */ float f27553D;

                /* renamed from: E */
                public final /* synthetic */ String f27554E;

                /* renamed from: n */
                public final /* synthetic */ YearMonth f27556n;

                /* renamed from: o */
                public final /* synthetic */ InterfaceC5042c f27557o;

                /* renamed from: p */
                public final /* synthetic */ InterfaceC5042c f27558p;

                /* renamed from: q */
                public final /* synthetic */ InterfaceC5040a f27559q;

                /* renamed from: r */
                public final /* synthetic */ InterfaceC5040a f27560r;

                /* renamed from: s */
                public final /* synthetic */ InterfaceC3532w f27561s;

                /* renamed from: t */
                public final /* synthetic */ boolean f27562t;

                /* renamed from: u */
                public final /* synthetic */ LocalDate f27563u;

                /* renamed from: v */
                public final /* synthetic */ List f27564v;

                /* renamed from: w */
                public final /* synthetic */ DayOfWeek f27565w;

                /* renamed from: x */
                public final /* synthetic */ Map f27566x;

                /* renamed from: y */
                public final /* synthetic */ boolean f27567y;

                /* renamed from: z */
                public final /* synthetic */ Set f27568z;

                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int m8587h0 = AbstractC5157r.m8587h0(1);
                    LocalDate localDate3 = LocalDate.this;
                    YearMonth yearMonth2 = this.f27556n;
                    LocalDate localDate4 = this.f27563u;
                    float f9 = this.f27553D;
                    String str2 = this.f27554E;
                    AbstractC6858D.m12168a(localDate3, yearMonth2, this.f27557o, this.f27558p, this.f27559q, this.f27560r, this.f27561s, this.f27562t, localDate4, this.f27564v, this.f27565w, this.f27566x, this.f27567y, this.f27568z, this.f27550A, this.f27551B, this.f27552C, f9, str2, (C5155q) obj, m8587h0);
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* renamed from: b */
    public static final void m12169b(final LocalDate localDate, final LocalDate localDate2, final boolean z8, final boolean z9, final InterfaceC5042c interfaceC5042c, final InterfaceC7738q interfaceC7738q, C5155q c5155q, final int i8) {
        c5155q.m8509a0(-387385914);
        int i9 = i8 | (c5155q.m8524i(localDate) ? 4 : 2) | (c5155q.m8524i(localDate2) ? 32 : 16) | (c5155q.m8522h(z8) ? 256 : 128) | (c5155q.m8522h(z9) ? 2048 : 1024) | (c5155q.m8524i(interfaceC5042c) ? 16384 : 8192) | (c5155q.m8520g(interfaceC7738q) ? 131072 : 65536);
        if ((74899 & i9) == 74898 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C4370i0 c4370i0 = (C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a);
            AbstractC4358f3.m7462a(interfaceC7738q, AbstractC1523g.m3266b(28), c4370i0.f16770c, c4370i0.f16771d, 0, 6, null, AbstractC6929b.m12224b(-62681759, new C6882t(interfaceC5042c, localDate, z8, localDate.equals(localDate2), localDate2, z9, c4370i0), c5155q), c5155q, ((i9 >> 15) & 14) | 12804096, 64);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new InterfaceC5044e(localDate2, z8, z9, interfaceC5042c, interfaceC7738q, i8) { // from class: d5.p

                /* renamed from: n */
                public final /* synthetic */ LocalDate f27583n;

                /* renamed from: o */
                public final /* synthetic */ boolean f27584o;

                /* renamed from: p */
                public final /* synthetic */ boolean f27585p;

                /* renamed from: q */
                public final /* synthetic */ InterfaceC5042c f27586q;

                /* renamed from: r */
                public final /* synthetic */ InterfaceC7738q f27587r;

                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int m8587h0 = AbstractC5157r.m8587h0(1);
                    LocalDate localDate3 = LocalDate.this;
                    LocalDate localDate4 = this.f27583n;
                    InterfaceC5042c interfaceC5042c2 = this.f27586q;
                    InterfaceC7738q interfaceC7738q2 = this.f27587r;
                    AbstractC6858D.m12169b(localDate3, localDate4, this.f27584o, this.f27585p, interfaceC5042c2, interfaceC7738q2, (C5155q) obj, m8587h0);
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* renamed from: c */
    public static final void m12170c(LocalDate localDate, LocalDate localDate2, InterfaceC5042c interfaceC5042c, C5155q c5155q, int i8) {
        c5155q.m8509a0(1841398848);
        int i9 = i8 | (c5155q.m8524i(localDate) ? 4 : 2) | (c5155q.m8524i(localDate2) ? 32 : 16) | (c5155q.m8524i(interfaceC5042c) ? 256 : 128);
        if ((i9 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C3679c c3679c = (C3679c) c5155q.m8530l(AbstractC3682f.f13371a);
            C0396I m974a = AbstractC0400M.m974a(0, 3, c5155q);
            int between = (int) (ChronoUnit.DAYS.between(localDate, localDate2) - (-2));
            Integer valueOf = Integer.valueOf(between);
            c5155q.m8506Y(-1633490746);
            boolean m8516e = c5155q.m8516e(between) | c5155q.m8520g(m974a);
            Object m8497O = c5155q.m8497O();
            Object obj = C5145l.f20694a;
            if (m8516e || m8497O == obj) {
                m8497O = new C6884v(between, m974a, null);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8584g((InterfaceC5044e) m8497O, c5155q, valueOf);
            InterfaceC7738q mo483j = AbstractC6093a.m10256a(AbstractC6070f.f24351a, C11643M.f49339o).mo483j(FocusTargetNode$FocusTargetElement.f24512m);
            float m6840b = c3679c.m6840b();
            float f8 = 6;
            C0253r0 c0253r0 = new C0253r0(m6840b, f8, m6840b, f8);
            C0230g m577h = AbstractC0240l.m577h(8);
            c5155q.m8506Y(-1746271574);
            boolean m8524i = ((i9 & 896) == 256) | c5155q.m8524i(localDate) | c5155q.m8524i(localDate2);
            Object m8497O2 = c5155q.m8497O();
            if (m8524i || m8497O2 == obj) {
                m8497O2 = new C3510a(localDate, localDate2, interfaceC5042c, 20);
                c5155q.m8525i0(m8497O2);
            }
            c5155q.m8536q(false);
            AbstractC12295c.m19527d(mo483j, m974a, c0253r0, false, m577h, null, null, false, (InterfaceC5042c) m8497O2, c5155q, 24582, 232);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3036d(localDate, localDate2, interfaceC5042c, i8, 18);
        }
    }

    /* renamed from: d */
    public static final void m12171d(String str, C5155q c5155q, int i8) {
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(-1764339);
        int i9 = i8 | (c5155q2.m8520g(str) ? 4 : 2);
        if ((i9 & 3) == 2 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            InterfaceC7738q m10216g = AbstractC6079e.m10216g(AbstractC6079e.m10214e(C7735n.f31624m, 1.0f), f27443d);
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31603q, false);
            int i10 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m10216g);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m587e);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i10))) {
                AbstractC10303E.m16437A(i10, c5155q2, i10, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
            AbstractC4237E3.m7395b(str, null, ((C4370i0) c5155q2.m8530l(AbstractC4380k0.f16860a)).f16786s, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q, i9 & 14, 0, 131066);
            c5155q2 = c5155q;
            c5155q2.m8536q(true);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3870c2(i8, 5, str);
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    /* renamed from: e */
    public static final void m12172e(p257d5.C6871i r43, p304j$.time.ZoneId r44, boolean r45, p186V6.InterfaceC5042c r46, p186V6.InterfaceC5042c r47, p188W.C5155q r48, int r49) {
        /*
            Method dump skipped, instructions count: 1654
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p257d5.AbstractC6858D.m12172e(d5.i, j$.time.ZoneId, boolean, V6.c, V6.c, W.q, int):void");
    }

    /* renamed from: f */
    public static final void m12173f(final List list, final Set set, final InterfaceC5042c interfaceC5042c, final InterfaceC5042c interfaceC5042c2, final float f8, final String str, C5155q c5155q, final int i8) {
        C5155q c5155q2;
        c5155q.m8509a0(1325792705);
        int i9 = i8 | (c5155q.m8524i(list) ? 4 : 2) | (c5155q.m8524i(set) ? 32 : 16) | (c5155q.m8524i(interfaceC5042c) ? 256 : 128) | (c5155q.m8524i(interfaceC5042c2) ? 2048 : 1024) | (c5155q.m8514d(f8) ? 16384 : 8192) | (c5155q.m8520g(str) ? 131072 : 65536);
        if ((74899 & i9) == 74898 && c5155q.m8487E()) {
            c5155q.m8500S();
            c5155q2 = c5155q;
        } else {
            c5155q.m8506Y(-1518489484);
            if (list.isEmpty()) {
                FillElement fillElement = AbstractC6079e.f24408c;
                InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31603q, false);
                int i10 = c5155q.f20740P;
                InterfaceC5142j0 m8533n = c5155q.m8533n();
                InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, fillElement);
                InterfaceC1392l.f4899d.getClass();
                C1388j c1388j = C1390k.f4891b;
                c5155q.m8513c0();
                if (c5155q.f20739O) {
                    c5155q.m8532m(c1388j);
                } else {
                    c5155q.m8531l0();
                }
                AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m587e);
                AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
                C1386i c1386i = C1390k.f4896g;
                if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i10))) {
                    AbstractC10303E.m16437A(i10, c5155q, i10, c1386i);
                }
                AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
                AbstractC4237E3.m7395b(str, null, ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16786s, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q, (i9 >> 15) & 14, 0, 131066);
                c5155q.m8536q(true);
                c5155q.m8536q(false);
                C5154p0 m8541v = c5155q.m8541v();
                if (m8541v != null) {
                    final int i11 = 0;
                    m8541v.f20721d = new InterfaceC5044e(list, set, interfaceC5042c, interfaceC5042c2, f8, str, i8, i11) { // from class: d5.k

                        /* renamed from: m */
                        public final /* synthetic */ int f27543m;

                        /* renamed from: n */
                        public final /* synthetic */ List f27544n;

                        /* renamed from: o */
                        public final /* synthetic */ Set f27545o;

                        /* renamed from: p */
                        public final /* synthetic */ InterfaceC5042c f27546p;

                        /* renamed from: q */
                        public final /* synthetic */ InterfaceC5042c f27547q;

                        /* renamed from: r */
                        public final /* synthetic */ float f27548r;

                        /* renamed from: s */
                        public final /* synthetic */ String f27549s;

                        {
                            this.f27543m = i11;
                        }

                        @Override // p186V6.InterfaceC5044e
                        /* renamed from: i */
                        public final Object mo3i(Object obj, Object obj2) {
                            switch (this.f27543m) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int m8587h0 = AbstractC5157r.m8587h0(1);
                                    float f9 = this.f27548r;
                                    String str2 = this.f27549s;
                                    AbstractC6858D.m12173f(this.f27544n, this.f27545o, this.f27546p, this.f27547q, f9, str2, (C5155q) obj, m8587h0);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int m8587h02 = AbstractC5157r.m8587h0(1);
                                    float f10 = this.f27548r;
                                    String str3 = this.f27549s;
                                    AbstractC6858D.m12173f(this.f27544n, this.f27545o, this.f27546p, this.f27547q, f10, str3, (C5155q) obj, m8587h02);
                                    break;
                            }
                            return C0900B.f3255a;
                        }
                    };
                    return;
                }
                return;
            }
            c5155q2 = c5155q;
            c5155q2.m8536q(false);
            ZoneId systemDefault = ZoneId.systemDefault();
            c5155q2.m8506Y(5004770);
            boolean m8520g = c5155q2.m8520g(list);
            Object m8497O = c5155q2.m8497O();
            if (m8520g || m8497O == C5145l.f20694a) {
                m8497O = m12181n(list);
                c5155q2.m8525i0(m8497O);
            }
            c5155q2.m8536q(false);
            AbstractC4925I1.m8181a(0.0f, AbstractC6929b.m12224b(-1697983932, new C6885w(f8, (Map) m8497O, systemDefault, set, interfaceC5042c, interfaceC5042c2), c5155q2), c5155q2, 48, 1);
        }
        C5154p0 m8541v2 = c5155q2.m8541v();
        if (m8541v2 != null) {
            final int i12 = 1;
            m8541v2.f20721d = new InterfaceC5044e(list, set, interfaceC5042c, interfaceC5042c2, f8, str, i8, i12) { // from class: d5.k

                /* renamed from: m */
                public final /* synthetic */ int f27543m;

                /* renamed from: n */
                public final /* synthetic */ List f27544n;

                /* renamed from: o */
                public final /* synthetic */ Set f27545o;

                /* renamed from: p */
                public final /* synthetic */ InterfaceC5042c f27546p;

                /* renamed from: q */
                public final /* synthetic */ InterfaceC5042c f27547q;

                /* renamed from: r */
                public final /* synthetic */ float f27548r;

                /* renamed from: s */
                public final /* synthetic */ String f27549s;

                {
                    this.f27543m = i12;
                }

                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj, Object obj2) {
                    switch (this.f27543m) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int m8587h0 = AbstractC5157r.m8587h0(1);
                            float f9 = this.f27548r;
                            String str2 = this.f27549s;
                            AbstractC6858D.m12173f(this.f27544n, this.f27545o, this.f27546p, this.f27547q, f9, str2, (C5155q) obj, m8587h0);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int m8587h02 = AbstractC5157r.m8587h0(1);
                            float f10 = this.f27548r;
                            String str3 = this.f27549s;
                            AbstractC6858D.m12173f(this.f27544n, this.f27545o, this.f27546p, this.f27547q, f10, str3, (C5155q) obj, m8587h02);
                            break;
                    }
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* renamed from: g */
    public static final void m12174g(InterfaceC5042c interfaceC5042c, C7735n c7735n, C6862H c6862h, C5155q c5155q, int i8) {
        int i9;
        C6862H c6862h2;
        C7735n c7735n2;
        int i10;
        InterfaceC5122Z interfaceC5122Z;
        C6871i c6871i;
        YearMonth yearMonth;
        boolean z8;
        Object obj;
        C6862H c6862h3;
        C7735n c7735n3;
        C6862H c6862h4;
        AbstractC5444k.m9028h(interfaceC5042c, "onAnimeClick");
        c5155q.m8509a0(-512274837);
        int i11 = i8 | (c5155q.m8524i(interfaceC5042c) ? 4 : 2) | 176;
        if ((i11 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
            c7735n3 = c7735n;
            c6862h4 = c6862h;
        } else {
            c5155q.m8502U();
            if ((i8 & 1) == 0 || c5155q.m8485C()) {
                C7735n c7735n4 = C7735n.f31624m;
                c5155q.m8507Z(1729797275);
                InterfaceC6210d0 m5542a = AbstractC3166b.m5542a(c5155q);
                if (m5542a == null) {
                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                }
                AbstractC6201Y m7883a0 = AbstractC4759u.m7883a0(AbstractC5458y.m9035a(C6862H.class), m5542a, null, null, m5542a instanceof InterfaceC6217j ? ((InterfaceC6217j) m5542a).mo3694e() : C2996a.f10825b, c5155q);
                c5155q.m8536q(false);
                i9 = i11 & (-897);
                c6862h2 = (C6862H) m7883a0;
                c7735n2 = c7735n4;
            } else {
                c5155q.m8500S();
                i9 = i11 & (-897);
                c7735n2 = c7735n;
                c6862h2 = c6862h;
            }
            c5155q.m8537r();
            InterfaceC5122Z m8606z = AbstractC5157r.m8606z(c6862h2.f27460d, c5155q);
            InterfaceC5122Z m8606z2 = AbstractC5157r.m8606z(c6862h2.f27462f, c5155q);
            InterfaceC5122Z m8606z3 = AbstractC5157r.m8606z(AbstractC1925s.f6958e, c5155q);
            InterfaceC5122Z m8606z4 = AbstractC5157r.m8606z(C2880c2.f10116H0, c5155q);
            InterfaceC5122Z m8606z5 = AbstractC5157r.m8606z(c6862h2.f27466j, c5155q);
            InterfaceC5122Z m8606z6 = AbstractC5157r.m8606z(c6862h2.f27468l, c5155q);
            Context context = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
            c5155q.m8506Y(1849434622);
            Object m8497O = c5155q.m8497O();
            Object obj2 = C5145l.f20694a;
            if (m8497O == obj2) {
                m8497O = AbstractC5157r.m8564S(null, C5112U.f20651r);
                c5155q.m8525i0(m8497O);
            }
            InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) m8497O;
            c5155q.m8536q(false);
            C1670H c1670h = new C1670H(false);
            c5155q.m8506Y(5004770);
            Object m8497O2 = c5155q.m8497O();
            if (m8497O2 == obj2) {
                m8497O2 = new C6371W(3, interfaceC5122Z2);
                c5155q.m8525i0(m8497O2);
            }
            c5155q.m8536q(false);
            C6922j m6382Y = AbstractC3488b.m6382Y(c1670h, (InterfaceC5042c) m8497O2, c5155q, 48);
            c5155q.m8506Y(-1746271574);
            boolean m8524i = c5155q.m8524i(context) | c5155q.m8524i(m6382Y);
            Object m8497O3 = c5155q.m8497O();
            if (m8524i || m8497O3 == obj2) {
                m8497O3 = new C5957T(context, m6382Y, interfaceC5122Z2, 1);
                c5155q.m8525i0(m8497O3);
            }
            InterfaceC5042c interfaceC5042c2 = (InterfaceC5042c) m8497O3;
            c5155q.m8536q(false);
            InterfaceC3532w interfaceC3532w = (InterfaceC3532w) m8606z.getValue();
            C3531v c3531v = interfaceC3532w instanceof C3531v ? (C3531v) interfaceC3532w : null;
            List list = c3531v != null ? (List) c3531v.f12820a : null;
            if (list == null) {
                list = C1157z.f3959m;
            }
            Object obj3 = (InterfaceC3532w) m8606z.getValue();
            c5155q.m8506Y(5004770);
            boolean m8520g = c5155q.m8520g(obj3);
            Object m8497O4 = c5155q.m8497O();
            if (m8520g || m8497O4 == obj2) {
                Object obj4 = (InterfaceC3532w) m8606z.getValue();
                Object obj5 = C3530u.f12819a;
                if (AbstractC5444k.m9023c(obj4, obj5)) {
                    i10 = i9;
                    interfaceC5122Z = m8606z2;
                    m8497O4 = obj5;
                } else if (obj4 instanceof C3529t) {
                    i10 = i9;
                    m8497O4 = obj4;
                    interfaceC5122Z = m8606z2;
                } else {
                    if (!(obj4 instanceof C3531v)) {
                        throw new C0907f();
                    }
                    Iterable iterable = (Iterable) ((C3531v) obj4).f12820a;
                    ArrayList arrayList = new ArrayList();
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        AiringSchedule airingSchedule = (AiringSchedule) it.next();
                        int i12 = i9;
                        Iterator it2 = it;
                        InterfaceC5122Z interfaceC5122Z3 = m8606z2;
                        long currentTimeMillis = System.currentTimeMillis() / 1000;
                        AbstractC5444k.m9028h(airingSchedule, "<this>");
                        Media media = airingSchedule.getMedia();
                        if (media == null) {
                            c6871i = null;
                        } else {
                            boolean z9 = airingSchedule.getAiringAt() > currentTimeMillis;
                            String m3965b = AbstractC1925s.m3965b(airingSchedule);
                            String preferred = media.getTitle().getPreferred();
                            String best = media.getCoverImage().getBest();
                            if (best == null) {
                                best = "";
                            }
                            String str = best;
                            String m16467u = AbstractC10303E.m16467u(airingSchedule.getEpisode(), "Episode ");
                            String format = media.getFormat();
                            String m12389G0 = format != null ? AbstractC7056w.m12389G0(format, '_', ' ') : null;
                            Integer seasonYear = media.getSeasonYear();
                            c6871i = new C6871i(m3965b, preferred, str, m16467u, AbstractC1145n.m2276j0(new String[]{m12389G0, seasonYear != null ? seasonYear.toString() : null}), z9, z9 ? "UPCOMING" : "AIRED", Long.valueOf(airingSchedule.getAiringAt()), "Time TBA", "AniList", AbstractC10303E.m16467u(media.getId(), "https://anilist.co/anime/"), "");
                        }
                        if (c6871i != null) {
                            arrayList.add(c6871i);
                        }
                        m8606z2 = interfaceC5122Z3;
                        i9 = i12;
                        it = it2;
                    }
                    i10 = i9;
                    interfaceC5122Z = m8606z2;
                    m8497O4 = new C3531v(arrayList);
                }
                c5155q.m8525i0(m8497O4);
            } else {
                i10 = i9;
                interfaceC5122Z = m8606z2;
            }
            InterfaceC3532w interfaceC3532w2 = (InterfaceC3532w) m8497O4;
            c5155q.m8536q(false);
            boolean booleanValue = ((Boolean) interfaceC5122Z.getValue()).booleanValue();
            boolean booleanValue2 = ((Boolean) m8606z4.getValue()).booleanValue();
            LocalDate m12182e = c6862h2.m12182e();
            AbstractC5444k.m9027g(m12182e, "<get-selectedDate>(...)");
            YearMonth yearMonth2 = (YearMonth) c6862h2.f27464h.getValue();
            AbstractC5444k.m9027g(yearMonth2, "<get-visibleMonth>(...)");
            Map map = (Map) m8606z5.getValue();
            boolean booleanValue3 = ((Boolean) m8606z6.getValue()).booleanValue();
            Set set = (Set) m8606z3.getValue();
            Object obj6 = C2880c2.f10210a;
            c5155q.m8506Y(5004770);
            boolean m8524i2 = c5155q.m8524i(obj6);
            Object m8497O5 = c5155q.m8497O();
            if (m8524i2 || m8497O5 == obj2) {
                m8497O5 = new C5271I(1, obj6, C2880c2.class, "setScheduleCalendarView", "setScheduleCalendarView(Z)V", 0, 16);
                c5155q.m8525i0(m8497O5);
            }
            c5155q.m8536q(false);
            InterfaceC5042c interfaceC5042c3 = (InterfaceC5042c) ((AbstractC5442i) m8497O5);
            c5155q.m8506Y(5004770);
            boolean m8524i3 = c5155q.m8524i(c6862h2);
            Object m8497O6 = c5155q.m8497O();
            if (m8524i3 || m8497O6 == obj2) {
                yearMonth = yearMonth2;
                z8 = booleanValue2;
                obj = obj2;
                Object c5271i = new C5271I(1, c6862h2, C6862H.class, "selectDate", "selectDate(Ljava/time/LocalDate;)V", 0, 17);
                c5155q.m8525i0(c5271i);
                m8497O6 = c5271i;
            } else {
                z8 = booleanValue2;
                yearMonth = yearMonth2;
                obj = obj2;
            }
            c5155q.m8536q(false);
            InterfaceC5042c interfaceC5042c4 = (InterfaceC5042c) ((AbstractC5442i) m8497O6);
            c5155q.m8506Y(5004770);
            boolean m8524i4 = c5155q.m8524i(c6862h2);
            Object m8497O7 = c5155q.m8497O();
            if (m8524i4 || m8497O7 == obj) {
                Object c5271i2 = new C5271I(1, c6862h2, C6862H.class, "stepMonth", "stepMonth(J)V", 0, 18);
                c5155q.m8525i0(c5271i2);
                m8497O7 = c5271i2;
            }
            c5155q.m8536q(false);
            InterfaceC5042c interfaceC5042c5 = (InterfaceC5042c) ((AbstractC5442i) m8497O7);
            c5155q.m8506Y(5004770);
            boolean m8524i5 = c5155q.m8524i(c6862h2);
            Object m8497O8 = c5155q.m8497O();
            if (m8524i5 || m8497O8 == obj) {
                m8497O8 = new C5370l1(5, c6862h2);
                c5155q.m8525i0(m8497O8);
            }
            InterfaceC5042c interfaceC5042c6 = (InterfaceC5042c) m8497O8;
            c5155q.m8536q(false);
            c5155q.m8506Y(5004770);
            boolean m8524i6 = c5155q.m8524i(c6862h2);
            Object m8497O9 = c5155q.m8497O();
            if (m8524i6 || m8497O9 == obj) {
                m8497O9 = new C0374l(16, c6862h2);
                c5155q.m8525i0(m8497O9);
            }
            InterfaceC5040a interfaceC5040a = (InterfaceC5040a) m8497O9;
            c5155q.m8536q(false);
            c5155q.m8506Y(5004770);
            boolean m8524i7 = c5155q.m8524i(c6862h2);
            Object m8497O10 = c5155q.m8497O();
            if (m8524i7 || m8497O10 == obj) {
                Object c0367e = new C0367e(0, c6862h2, C6862H.class, "refresh", "refresh()V", 0, 17);
                c6862h3 = c6862h2;
                c5155q.m8525i0(c0367e);
                m8497O10 = c0367e;
            } else {
                c6862h3 = c6862h2;
            }
            c5155q.m8536q(false);
            InterfaceC5040a interfaceC5040a2 = (InterfaceC5040a) ((AbstractC5442i) m8497O10);
            c5155q.m8506Y(-1633490746);
            boolean m8524i8 = c5155q.m8524i(list) | ((i10 & 14) == 4);
            Object m8497O11 = c5155q.m8497O();
            if (m8524i8 || m8497O11 == obj) {
                m8497O11 = new C5330b1(1, interfaceC5042c, list);
                c5155q.m8525i0(m8497O11);
            }
            InterfaceC5042c interfaceC5042c7 = (InterfaceC5042c) m8497O11;
            c5155q.m8536q(false);
            c5155q.m8506Y(-1633490746);
            boolean m8524i9 = c5155q.m8524i(list) | c5155q.m8520g(interfaceC5042c2);
            Object m8497O12 = c5155q.m8497O();
            if (m8524i9 || m8497O12 == obj) {
                m8497O12 = new C5330b1(2, interfaceC5042c2, list);
                c5155q.m8525i0(m8497O12);
            }
            c5155q.m8536q(false);
            m12178k(interfaceC3532w2, booleanValue, z8, m12182e, yearMonth, map, booleanValue3, set, interfaceC5042c3, interfaceC5042c4, interfaceC5042c5, interfaceC5042c6, interfaceC5040a, interfaceC5040a2, interfaceC5042c7, (InterfaceC5042c) m8497O12, c7735n2, null, c5155q, 0, 1572864, 131072);
            c7735n3 = c7735n2;
            c6862h4 = c6862h3;
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3036d(interfaceC5042c, c7735n3, c6862h4, i8, 19);
        }
    }

    /* renamed from: h */
    public static final void m12175h(C6871i c6871i, ZoneId zoneId, boolean z8, C5155q c5155q, int i8) {
        final long j8;
        c5155q.m8509a0(1281683029);
        if (((i8 | (c5155q.m8524i(c6871i) ? 4 : 2) | (c5155q.m8524i(zoneId) ? 32 : 16) | (c5155q.m8522h(z8) ? 256 : 128)) & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            final C3679c c3679c = (C3679c) c5155q.m8530l(AbstractC3682f.f13371a);
            AbstractC5148m0 abstractC5148m0 = AbstractC4380k0.f16860a;
            final long j9 = ((C4370i0) c5155q.m8530l(abstractC5148m0)).f16745A;
            final long j10 = ((C4370i0) c5155q.m8530l(abstractC5148m0)).f16781n;
            if (z8) {
                c5155q.m8506Y(360162556);
                j8 = ((C4370i0) c5155q.m8530l(abstractC5148m0)).f16768a;
                c5155q.m8536q(false);
            } else {
                c5155q.m8506Y(360217395);
                j8 = ((C4370i0) c5155q.m8530l(abstractC5148m0)).f16786s;
                c5155q.m8536q(false);
            }
            C7735n c7735n = C7735n.f31624m;
            InterfaceC7738q m10214e = AbstractC6079e.m10214e(c7735n, 1.0f);
            c5155q.m8506Y(-1224400529);
            boolean m8520g = c5155q.m8520g(c3679c) | c5155q.m8518f(j9) | c5155q.m8518f(j8) | c5155q.m8518f(j10);
            Object m8497O = c5155q.m8497O();
            if (m8520g || m8497O == C5145l.f20694a) {
                Object obj = new InterfaceC5042c() { // from class: d5.m
                    @Override // p186V6.InterfaceC5042c
                    /* renamed from: c */
                    public final Object mo350c(Object obj2) {
                        InterfaceC10742d interfaceC10742d = (InterfaceC10742d) obj2;
                        AbstractC5444k.m9028h(interfaceC10742d, "$this$drawBehind");
                        float mo627y = interfaceC10742d.mo627y(C3679c.this.m6840b()) + interfaceC10742d.mo627y(8);
                        interfaceC10742d.mo2897Q(j9, AbstractC10102f.m16042I(mo627y, 0.0f), AbstractC10102f.m16042I(mo627y, C10336f.m16552b(interfaceC10742d.mo2902c())), interfaceC10742d.mo627y(1), (r19 & 16) != 0 ? 0 : 0);
                        float f8 = 20;
                        AbstractC10303E.m16451e(interfaceC10742d, j8, interfaceC10742d.mo627y(5), AbstractC10102f.m16042I(mo627y, interfaceC10742d.mo627y(f8)), null, 120);
                        AbstractC10303E.m16451e(interfaceC10742d, j10, interfaceC10742d.mo627y(2), AbstractC10102f.m16042I(mo627y, interfaceC10742d.mo627y(f8)), null, 120);
                        return C0900B.f3255a;
                    }
                };
                c5155q.m8525i0(obj);
                m8497O = obj;
            }
            c5155q.m8536q(false);
            InterfaceC7738q m10252a = AbstractC6092a.m10252a(m10214e, (InterfaceC5042c) m8497O);
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q, 0);
            int i9 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10252a);
            InterfaceC1392l.f4899d.getClass();
            InterfaceC5040a interfaceC5040a = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(interfaceC5040a);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m591a);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i9))) {
                AbstractC10303E.m16437A(i9, c5155q, i9, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
            Long l8 = c6871i.f27517h;
            c5155q.m8506Y(-13441599);
            String format = l8 == null ? null : Instant.ofEpochSecond(l8.longValue()).atZone(zoneId).format((DateTimeFormatter) c5155q.m8530l(AbstractC3836U2.f13939c));
            c5155q.m8536q(false);
            if (format == null) {
                format = c6871i.f27518i;
            }
            AbstractC4237E3.m7395b(format, AbstractC6075a.m10201l(c7735n, c3679c.m6840b() + 28, 10, 0.0f, 4, 4), 0L, 0L, C4871t.f19475v, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q.m8530l(AbstractC4277M3.f16205a)).f16147h, c5155q, 196608, 0, 65500);
            c5155q.m8536q(true);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3953t0(c6871i, zoneId, z8, i8, 3);
        }
    }

    /* renamed from: i */
    public static final void m12176i(String str, C5155q c5155q, int i8) {
        c5155q.m8509a0(-375466259);
        int i9 = i8 | (c5155q.m8520g(str) ? 4 : 2);
        if ((i9 & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C3617M c3617m = ((C4272L3) c5155q.m8530l(AbstractC4277M3.f16205a)).f16154o;
            C5115V0 c5115v0 = AbstractC4380k0.f16860a;
            AbstractC4237E3.m7395b(str, AbstractC6075a.m10198i(AbstractC6065a.m10176b(AbstractC10102f.m16047N(C7735n.f31624m, AbstractC1523g.m3266b(6)), ((C4370i0) c5155q.m8530l(c5115v0)).f16785r, AbstractC10513V.f44630a), 7, 3), ((C4370i0) c5155q.m8530l(c5115v0)).f16786s, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, null, c3617m, c5155q, i9 & 14, 3120, 55288);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3870c2(i8, 6, str);
        }
    }

    /* renamed from: j */
    public static final void m12177j(LocalDate localDate, C5155q c5155q, int i8) {
        c5155q.m8509a0(-668802281);
        if (((i8 | (c5155q.m8524i(localDate) ? 4 : 2)) & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C3679c c3679c = (C3679c) c5155q.m8530l(AbstractC3682f.f13371a);
            String format = localDate.format(f27440a);
            AbstractC5444k.m9027g(format, "format(...)");
            AbstractC4237E3.m7395b(format, AbstractC6075a.m10201l(C7735n.f31624m, c3679c.m6840b(), 8, 0.0f, 4, 4), ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16786s, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q.m8530l(AbstractC4277M3.f16205a)).f16152m, c5155q, 0, 0, 65528);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3797K2(localDate, i8, 6);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* renamed from: k */
    public static final void m12178k(final InterfaceC3532w interfaceC3532w, final boolean z8, final boolean z9, final LocalDate localDate, final YearMonth yearMonth, final Map map, final boolean z10, final Set set, final InterfaceC5042c interfaceC5042c, final InterfaceC5042c interfaceC5042c2, final InterfaceC5042c interfaceC5042c3, final InterfaceC5042c interfaceC5042c4, final InterfaceC5040a interfaceC5040a, final InterfaceC5040a interfaceC5040a2, final InterfaceC5042c interfaceC5042c5, final InterfaceC5042c interfaceC5042c6, C7735n c7735n, String str, C5155q c5155q, final int i8, final int i9, final int i10) {
        int i11;
        int i12;
        LocalDate localDate2;
        List list;
        ?? r10;
        boolean z11;
        boolean z12;
        C5155q c5155q2;
        final C7735n c7735n2;
        final String str2;
        AbstractC5444k.m9028h(interfaceC3532w, "state");
        AbstractC5444k.m9028h(map, "dayCounts");
        AbstractC5444k.m9028h(set, "scheduled");
        AbstractC5444k.m9028h(interfaceC5042c, "onCalendarView");
        AbstractC5444k.m9028h(interfaceC5042c2, "onSelectDate");
        AbstractC5444k.m9028h(interfaceC5042c3, "onStepMonth");
        AbstractC5444k.m9028h(interfaceC5042c4, "onLoadCounts");
        AbstractC5444k.m9028h(interfaceC5040a, "onRetry");
        AbstractC5444k.m9028h(interfaceC5040a2, "onRefresh");
        AbstractC5444k.m9028h(interfaceC5042c5, "onOpen");
        AbstractC5444k.m9028h(interfaceC5042c6, "onToggleReminder");
        c5155q.m8509a0(-1239301102);
        int i13 = i8 | (c5155q.m8520g(interfaceC3532w) ? 4 : 2) | (c5155q.m8522h(z8) ? 32 : 16) | (c5155q.m8522h(z9) ? 256 : 128) | (c5155q.m8524i(localDate) ? 2048 : 1024) | (c5155q.m8524i(yearMonth) ? 16384 : 8192) | (c5155q.m8524i(map) ? 131072 : 65536);
        if ((i8 & 1572864) == 0) {
            i13 |= c5155q.m8522h(z10) ? 1048576 : 524288;
        }
        int i14 = i13 | (c5155q.m8524i(set) ? 8388608 : 4194304) | (c5155q.m8524i(interfaceC5042c) ? 67108864 : 33554432) | (c5155q.m8524i(interfaceC5042c2) ? 536870912 : 268435456);
        if ((i9 & 6) == 0) {
            i11 = i9 | (c5155q.m8524i(interfaceC5042c3) ? 4 : 2);
        } else {
            i11 = i9;
        }
        if ((i9 & 48) == 0) {
            i11 |= c5155q.m8524i(interfaceC5042c4) ? 32 : 16;
        }
        if ((i9 & 384) == 0) {
            i11 |= c5155q.m8524i(interfaceC5040a) ? 256 : 128;
        }
        if ((i9 & 3072) == 0) {
            i11 |= c5155q.m8524i(interfaceC5040a2) ? 2048 : 1024;
        }
        if ((i9 & 24576) == 0) {
            i11 |= c5155q.m8524i(interfaceC5042c5) ? 16384 : 8192;
        }
        if ((196608 & i9) == 0) {
            i11 |= c5155q.m8524i(interfaceC5042c6) ? 131072 : 65536;
        }
        int i15 = i10 & 65536;
        if (i15 != 0) {
            i11 |= 1572864;
        } else if ((i9 & 1572864) == 0) {
            i11 |= c5155q.m8520g(c7735n) ? 1048576 : 524288;
        }
        int i16 = i10 & 131072;
        if (i16 != 0) {
            i11 |= 12582912;
        } else if ((i9 & 12582912) == 0) {
            i11 |= c5155q.m8520g(str) ? 8388608 : 4194304;
        }
        int i17 = i11;
        if ((i14 & 306783379) == 306783378 && (i17 & 4793491) == 4793490 && c5155q.m8487E()) {
            c5155q.m8500S();
            c7735n2 = c7735n;
            str2 = str;
        } else {
            C7735n c7735n3 = i15 != 0 ? C7735n.f31624m : c7735n;
            String str3 = i16 != 0 ? "Nothing scheduled" : str;
            LocalDate now = LocalDate.now(ZoneId.systemDefault());
            c5155q.m8506Y(1849434622);
            Object m8497O = c5155q.m8497O();
            Object obj = C5145l.f20694a;
            if (m8497O == obj) {
                m8497O = WeekFields.m14347of(Locale.getDefault()).getFirstDayOfWeek();
                c5155q.m8525i0(m8497O);
            }
            DayOfWeek dayOfWeek = (DayOfWeek) m8497O;
            c5155q.m8536q(false);
            c5155q.m8506Y(-1633490746);
            boolean m8520g = c5155q.m8520g(yearMonth);
            Object m8497O2 = c5155q.m8497O();
            Object obj2 = m8497O2;
            if (m8520g || m8497O2 == obj) {
                AbstractC5444k.m9025e(dayOfWeek);
                DateTimeFormatter dateTimeFormatter = AbstractC6870h.f27509a;
                LocalDate atDay = yearMonth.atDay(1);
                int value = ((atDay.getDayOfWeek().getValue() - dayOfWeek.getValue()) + 7) % 7;
                int lengthOfMonth = (((yearMonth.lengthOfMonth() + value) + 6) / 7) * 7;
                LocalDate minusDays = atDay.minusDays(value);
                C6434f m6345m0 = AbstractC3487a.m6345m0(0, lengthOfMonth);
                ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(m6345m0, 10));
                C6433e it = m6345m0.iterator();
                while (it.f25940o) {
                    arrayList.add(minusDays.plusDays(it.mo2221a()));
                }
                c5155q.m8525i0(arrayList);
                obj2 = arrayList;
            }
            List list2 = (List) obj2;
            c5155q.m8536q(false);
            Boolean valueOf = Boolean.valueOf(z9);
            c5155q.m8506Y(-1746271574);
            int i18 = i14 & 896;
            boolean m8524i = (i18 == 256) | ((i17 & 112) == 32) | c5155q.m8524i(list2);
            Object m8497O3 = c5155q.m8497O();
            if (m8524i || m8497O3 == obj) {
                m8497O3 = new C6886x(z9, interfaceC5042c4, list2, null);
                c5155q.m8525i0(m8497O3);
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8586h(valueOf, list2, (InterfaceC5044e) m8497O3, c5155q);
            LocalDate plusDays = now.plusDays(-2L);
            LocalDate plusDays2 = now.plusDays(6L);
            Boolean valueOf2 = Boolean.valueOf(z9);
            c5155q.m8506Y(-1224400529);
            boolean m8524i2 = (i18 == 256) | ((i14 & 1879048192) == 536870912) | c5155q.m8524i(localDate) | c5155q.m8524i(plusDays) | c5155q.m8524i(plusDays2);
            Object m8497O4 = c5155q.m8497O();
            if (m8524i2 || m8497O4 == obj) {
                i12 = i18;
                localDate2 = now;
                list = list2;
                r10 = 0;
                z11 = true;
                C5155q c5155q3 = c5155q;
                z12 = z9;
                Object c6887y = new C6887y(z12, interfaceC5042c2, localDate, plusDays, plusDays2, null);
                c5155q3.m8525i0(c6887y);
                m8497O4 = c6887y;
                c5155q2 = c5155q3;
            } else {
                i12 = i18;
                localDate2 = now;
                list = list2;
                r10 = 0;
                z11 = true;
                c5155q2 = c5155q;
                z12 = z9;
            }
            c5155q2.m8536q(r10);
            AbstractC5157r.m8584g((InterfaceC5044e) m8497O4, c5155q2, valueOf2);
            C3679c c3679c = (C3679c) c5155q2.m8530l(AbstractC3682f.f13371a);
            boolean m6847i = c3679c.m6847i();
            boolean z13 = !m6847i;
            float f8 = !m6847i ? f27444e + 12 : (float) r10;
            c5155q2.m8506Y(5004770);
            boolean z14 = i12 == 256;
            Object m8497O5 = c5155q2.m8497O();
            if (z14 || m8497O5 == obj) {
                m8497O5 = new C0396I(r10, r10);
                c5155q2.m8525i0(m8497O5);
            }
            C0396I c0396i = (C0396I) m8497O5;
            Object m507h = AbstractC0203L.m507h(1849434622, c5155q2, r10);
            if (m507h == obj) {
                m507h = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                c5155q2.m8525i0(m507h);
            }
            InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m507h;
            c5155q2.m8536q(r10);
            Boolean bool = (Boolean) interfaceC5122Z.getValue();
            bool.getClass();
            c5155q2.m8506Y(-1746271574);
            if ((i14 & 14) != 4) {
                z11 = false;
            }
            boolean m8520g2 = z11 | c5155q2.m8520g(c0396i);
            Object m8497O6 = c5155q2.m8497O();
            if (m8520g2 || m8497O6 == obj) {
                m8497O6 = new C6888z(interfaceC3532w, c0396i, interfaceC5122Z, null);
                c5155q2.m8525i0(m8497O6);
            }
            c5155q2.m8536q(false);
            AbstractC5157r.m8586h(bool, interfaceC3532w, (InterfaceC5044e) m8497O6, c5155q2);
            C7735n c7735n4 = c7735n3;
            AbstractC4397n2.m7496a(c7735n4, AbstractC6929b.m12224b(1311227086, new C6855A(interfaceC5042c, z12, 2), c5155q2), null, null, null, 0, AbstractC7501g.m13016e(c5155q2), 0L, null, AbstractC6929b.m12224b(-1790409437, new C6856B(z13, localDate, localDate2, z12, plusDays, plusDays2, c0396i, interfaceC5042c2, c3679c, yearMonth, interfaceC5042c3, interfaceC5040a2, interfaceC5040a, interfaceC3532w, z8, list, dayOfWeek, map, z10, set, interfaceC5042c5, interfaceC5042c6, f8, str3, interfaceC5122Z), c5155q), c5155q, ((i17 >> 18) & 14) | 805306416, 444);
            c7735n2 = c7735n4;
            str2 = str3;
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new InterfaceC5044e() { // from class: d5.j
                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    int m8587h0 = AbstractC5157r.m8587h0(i8 | 1);
                    int m8587h02 = AbstractC5157r.m8587h0(i9);
                    LocalDate localDate3 = localDate;
                    YearMonth yearMonth2 = yearMonth;
                    String str4 = str2;
                    int i19 = i10;
                    AbstractC6858D.m12178k(InterfaceC3532w.this, z8, z9, localDate3, yearMonth2, map, z10, set, interfaceC5042c, interfaceC5042c2, interfaceC5042c3, interfaceC5042c4, interfaceC5040a, interfaceC5040a2, interfaceC5042c5, interfaceC5042c6, c7735n2, str4, (C5155q) obj3, m8587h0, m8587h02, i19);
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* renamed from: l */
    public static final String m12179l(LocalDate localDate, LocalDate localDate2) {
        long between = ChronoUnit.DAYS.between(localDate2, localDate);
        if (between == 0) {
            return "Today";
        }
        if (between == 1) {
            return "Tomorrow";
        }
        if (between == -1) {
            return "Yesterday";
        }
        return null;
    }

    /* renamed from: m */
    public static final void m12180m(InterfaceC0425y interfaceC0425y, Map map, ZoneId zoneId, Set set, InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2) {
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            List<C6871i> list = (List) entry.getValue();
            interfaceC0425y.mo986a(AbstractC5147m.m8427F("slot:", str), "schedule-time", new C6928a(new C3016L(list, 12, zoneId), true, 1360614798));
            for (C6871i c6871i : list) {
                interfaceC0425y.mo986a(AbstractC5147m.m8427F("entry:", c6871i.f27510a), "schedule-card", new C6928a(new C3930o2(c6871i, zoneId, set, interfaceC5042c, interfaceC5042c2, 2), true, -166385718));
            }
        }
    }

    /* renamed from: n */
    public static final LinkedHashMap m12181n(List list) {
        String str;
        List m2324j1 = AbstractC1147p.m2324j1(list, new C6857C());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : m2324j1) {
            C6871i c6871i = (C6871i) obj;
            Long l8 = c6871i.f27517h;
            if (l8 == null || (str = l8.toString()) == null) {
                str = c6871i.f27518i;
            }
            Object obj2 = linkedHashMap.get(str);
            if (obj2 == null) {
                obj2 = AbstractC5147m.m8453x(str, linkedHashMap);
            }
            ((List) obj2).add(obj);
        }
        return linkedHashMap;
    }
}
