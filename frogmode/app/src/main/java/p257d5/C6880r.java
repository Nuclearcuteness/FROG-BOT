package p257d5;

import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.FillElement;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p008B.AbstractC0203L;
import p008B.C0253r0;
import p017C.C0396I;
import p017C.InterfaceC0425y;
import p041E6.C0900B;
import p041E6.C0907f;
import p109M4.C3016L;
import p133P4.C3529t;
import p133P4.C3530u;
import p133P4.C3531v;
import p133P4.InterfaceC3532w;
import p150R4.AbstractC3853Z;
import p150R4.C3968w0;
import p184V4.C5021u1;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.C5145l;
import p188W.C5155q;
import p195W6.AbstractC5444k;
import p244c1.C6450e;
import p261e0.C6928a;
import p304j$.time.DayOfWeek;
import p304j$.time.LocalDate;
import p304j$.time.YearMonth;
import p304j$.time.ZoneId;
import p442z0.AbstractC12295c;

/* renamed from: d5.r */
/* loaded from: classes3.dex */
public final class C6880r implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ String f27605A;

    /* renamed from: B */
    public final /* synthetic */ ZoneId f27606B;

    /* renamed from: C */
    public final /* synthetic */ Set f27607C;

    /* renamed from: D */
    public final /* synthetic */ InterfaceC5042c f27608D;

    /* renamed from: E */
    public final /* synthetic */ InterfaceC5042c f27609E;

    /* renamed from: m */
    public final /* synthetic */ float f27610m;

    /* renamed from: n */
    public final /* synthetic */ C0396I f27611n;

    /* renamed from: o */
    public final /* synthetic */ YearMonth f27612o;

    /* renamed from: p */
    public final /* synthetic */ List f27613p;

    /* renamed from: q */
    public final /* synthetic */ LocalDate f27614q;

    /* renamed from: r */
    public final /* synthetic */ LocalDate f27615r;

    /* renamed from: s */
    public final /* synthetic */ Map f27616s;

    /* renamed from: t */
    public final /* synthetic */ boolean f27617t;

    /* renamed from: u */
    public final /* synthetic */ DayOfWeek f27618u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5042c f27619v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5042c f27620w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC3532w f27621x;

    /* renamed from: y */
    public final /* synthetic */ InterfaceC5040a f27622y;

    /* renamed from: z */
    public final /* synthetic */ Map f27623z;

    public C6880r(float f8, C0396I c0396i, YearMonth yearMonth, List list, LocalDate localDate, LocalDate localDate2, Map map, boolean z8, DayOfWeek dayOfWeek, InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2, InterfaceC3532w interfaceC3532w, InterfaceC5040a interfaceC5040a, Map map2, String str, ZoneId zoneId, Set set, InterfaceC5042c interfaceC5042c3, InterfaceC5042c interfaceC5042c4) {
        this.f27610m = f8;
        this.f27611n = c0396i;
        this.f27612o = yearMonth;
        this.f27613p = list;
        this.f27614q = localDate;
        this.f27615r = localDate2;
        this.f27616s = map;
        this.f27617t = z8;
        this.f27618u = dayOfWeek;
        this.f27619v = interfaceC5042c;
        this.f27620w = interfaceC5042c2;
        this.f27621x = interfaceC3532w;
        this.f27622y = interfaceC5040a;
        this.f27623z = map2;
        this.f27605A = str;
        this.f27606B = zoneId;
        this.f27607C = set;
        this.f27608D = interfaceC5042c3;
        this.f27609E = interfaceC5042c4;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        FillElement fillElement;
        C5155q c5155q = (C5155q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            FillElement fillElement2 = AbstractC6079e.f24408c;
            C0253r0 m10192c = AbstractC6075a.m10192c(0.0f, 0.0f, 0.0f, AbstractC3853Z.f14018e + ((C6450e) c5155q.m8530l(AbstractC3853Z.f14016c)).f25985m + this.f27610m, 7);
            c5155q.m8506Y(-1224400529);
            final YearMonth yearMonth = this.f27612o;
            boolean m8524i = c5155q.m8524i(yearMonth) | c5155q.m8524i(this.f27613p);
            final LocalDate localDate = this.f27614q;
            boolean m8524i2 = m8524i | c5155q.m8524i(localDate);
            final LocalDate localDate2 = this.f27615r;
            boolean m8524i3 = m8524i2 | c5155q.m8524i(localDate2) | c5155q.m8524i(this.f27616s) | c5155q.m8522h(this.f27617t) | c5155q.m8516e(this.f27618u.ordinal()) | c5155q.m8520g(this.f27619v) | c5155q.m8520g(this.f27620w) | c5155q.m8524i(this.f27621x) | c5155q.m8520g(this.f27622y) | c5155q.m8524i(this.f27623z) | c5155q.m8520g(this.f27605A) | c5155q.m8524i(this.f27606B) | c5155q.m8524i(this.f27607C) | c5155q.m8520g(this.f27608D) | c5155q.m8520g(this.f27609E);
            Object m8497O = c5155q.m8497O();
            if (m8524i3 || m8497O == C5145l.f20694a) {
                final InterfaceC5042c interfaceC5042c = this.f27619v;
                final InterfaceC5042c interfaceC5042c2 = this.f27620w;
                final InterfaceC3532w interfaceC3532w = this.f27621x;
                final Map map = this.f27623z;
                final ZoneId zoneId = this.f27606B;
                final Set set = this.f27607C;
                final InterfaceC5042c interfaceC5042c3 = this.f27608D;
                final InterfaceC5042c interfaceC5042c4 = this.f27609E;
                fillElement = fillElement2;
                final List list = this.f27613p;
                final Map map2 = this.f27616s;
                final boolean z8 = this.f27617t;
                final DayOfWeek dayOfWeek = this.f27618u;
                final InterfaceC5040a interfaceC5040a = this.f27622y;
                final String str = this.f27605A;
                InterfaceC5042c interfaceC5042c5 = new InterfaceC5042c() { // from class: d5.q
                    @Override // p186V6.InterfaceC5042c
                    /* renamed from: c */
                    public final Object mo350c(Object obj3) {
                        InterfaceC0425y interfaceC0425y = (InterfaceC0425y) obj3;
                        AbstractC5444k.m9028h(interfaceC0425y, "$this$LazyColumn");
                        AbstractC0203L.m501b(interfaceC0425y, "calendar", new C6928a(new C5021u1(yearMonth, list, localDate, localDate2, map2, z8, dayOfWeek, interfaceC5042c, interfaceC5042c2), true, -2141701359), 2);
                        InterfaceC3532w interfaceC3532w2 = InterfaceC3532w.this;
                        if (interfaceC3532w2 instanceof C3530u) {
                            AbstractC0203L.m501b(interfaceC0425y, "loading", AbstractC6866d.f27483a, 2);
                        } else if (interfaceC3532w2 instanceof C3529t) {
                            AbstractC0203L.m501b(interfaceC0425y, "error", new C6928a(new C3016L(interfaceC3532w2, 11, interfaceC5040a), true, -1123569934), 2);
                        } else {
                            if (!(interfaceC3532w2 instanceof C3531v)) {
                                throw new C0907f();
                            }
                            Map map3 = map;
                            if (map3.isEmpty()) {
                                AbstractC0203L.m501b(interfaceC0425y, "empty", new C6928a(new C3968w0(str, 11), true, 589067948), 2);
                            } else {
                                ZoneId zoneId2 = zoneId;
                                AbstractC5444k.m9025e(zoneId2);
                                AbstractC6858D.m12180m(interfaceC0425y, map3, zoneId2, set, interfaceC5042c3, interfaceC5042c4);
                            }
                        }
                        return C0900B.f3255a;
                    }
                };
                c5155q.m8525i0(interfaceC5042c5);
                m8497O = interfaceC5042c5;
            } else {
                fillElement = fillElement2;
            }
            c5155q.m8536q(false);
            FillElement fillElement3 = fillElement;
            AbstractC12295c.m19526c(fillElement3, this.f27611n, m10192c, null, null, null, false, (InterfaceC5042c) m8497O, c5155q, 6, 248);
        }
        return C0900B.f3255a;
    }
}
