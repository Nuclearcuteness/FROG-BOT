package p150R4;

import java.util.List;
import p008B.C0183B;
import p039E4.AbstractC0802E;
import p039E4.C0854p0;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p058G5.AbstractC1302e;
import p109M4.C3019O;
import p129P.AbstractC3488b;
import p153R7.AbstractC4002a;
import p167T4.AbstractC4537L;
import p167T4.AbstractC4582z;
import p167T4.EnumC4526A;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5147m;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p340m7.C10207e;
import p408v0.C11428g;
import p446z4.EnumC12436d;

/* renamed from: R4.v */
/* loaded from: classes3.dex */
public final class C3962v implements InterfaceC5045f {

    /* renamed from: A */
    public final /* synthetic */ InterfaceC5122Z f14555A;

    /* renamed from: B */
    public final /* synthetic */ String f14556B;

    /* renamed from: C */
    public final /* synthetic */ C10207e f14557C;

    /* renamed from: D */
    public final /* synthetic */ boolean f14558D;

    /* renamed from: E */
    public final /* synthetic */ Integer f14559E;

    /* renamed from: F */
    public final /* synthetic */ C0854p0 f14560F;

    /* renamed from: G */
    public final /* synthetic */ InterfaceC5040a f14561G;

    /* renamed from: H */
    public final /* synthetic */ InterfaceC5040a f14562H;

    /* renamed from: I */
    public final /* synthetic */ InterfaceC5122Z f14563I;

    /* renamed from: m */
    public final /* synthetic */ EnumC12436d f14564m;

    /* renamed from: n */
    public final /* synthetic */ boolean f14565n;

    /* renamed from: o */
    public final /* synthetic */ boolean f14566o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5040a f14567p;

    /* renamed from: q */
    public final /* synthetic */ int f14568q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5042c f14569r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f14570s;

    /* renamed from: t */
    public final /* synthetic */ String f14571t;

    /* renamed from: u */
    public final /* synthetic */ Double f14572u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f14573v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5122Z f14574w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5122Z f14575x;

    /* renamed from: y */
    public final /* synthetic */ InterfaceC5122Z f14576y;

    /* renamed from: z */
    public final /* synthetic */ InterfaceC5122Z f14577z;

    public C3962v(EnumC12436d enumC12436d, boolean z8, boolean z9, InterfaceC5040a interfaceC5040a, int i8, InterfaceC5042c interfaceC5042c, InterfaceC5122Z interfaceC5122Z, String str, Double d8, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC5122Z interfaceC5122Z4, InterfaceC5122Z interfaceC5122Z5, InterfaceC5122Z interfaceC5122Z6, InterfaceC5122Z interfaceC5122Z7, String str2, C10207e c10207e, boolean z10, Integer num, C0854p0 c0854p0, InterfaceC5040a interfaceC5040a2, InterfaceC5040a interfaceC5040a3, InterfaceC5122Z interfaceC5122Z8) {
        this.f14564m = enumC12436d;
        this.f14565n = z8;
        this.f14566o = z9;
        this.f14567p = interfaceC5040a;
        this.f14568q = i8;
        this.f14569r = interfaceC5042c;
        this.f14570s = interfaceC5122Z;
        this.f14571t = str;
        this.f14572u = d8;
        this.f14573v = interfaceC5122Z2;
        this.f14574w = interfaceC5122Z3;
        this.f14575x = interfaceC5122Z4;
        this.f14576y = interfaceC5122Z5;
        this.f14577z = interfaceC5122Z6;
        this.f14555A = interfaceC5122Z7;
        this.f14556B = str2;
        this.f14557C = c10207e;
        this.f14558D = z10;
        this.f14559E = num;
        this.f14560F = c0854p0;
        this.f14561G = interfaceC5040a2;
        this.f14562H = interfaceC5040a3;
        this.f14563I = interfaceC5122Z8;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        String str;
        String str2;
        String str3;
        String m1839e;
        final EnumC12436d enumC12436d;
        int ordinal;
        C5155q c5155q = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        AbstractC5444k.m9028h((C0183B) obj, "$this$MidnightDialogHost");
        if ((intValue & 17) == 16 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            c5155q.m8506Y(1813497304);
            Object obj4 = C5145l.f20694a;
            InterfaceC5122Z interfaceC5122Z = this.f14570s;
            InterfaceC5122Z interfaceC5122Z2 = this.f14576y;
            boolean z8 = this.f14565n;
            EnumC12436d enumC12436d2 = this.f14564m;
            if (enumC12436d2 == null) {
                AbstractC4582z.m7610i("Watched and your own lists are kept on this device — no account needed. Sign in to AniList or MyAnimeList for Watching, Paused and the rest; anything marked here goes with you.", null, null, c5155q, 0, 6);
                boolean z9 = !z8;
                c5155q.m8506Y(5004770);
                InterfaceC5040a interfaceC5040a = this.f14567p;
                boolean m8520g = c5155q.m8520g(interfaceC5040a);
                Object m8497O = c5155q.m8497O();
                if (m8520g || m8497O == obj4) {
                    m8497O = new C3952t(0, interfaceC5040a);
                    c5155q.m8525i0(m8497O);
                }
                c5155q.m8536q(false);
                AbstractC4537L.m7587e("Watched", this.f14566o, (InterfaceC5042c) m8497O, null, "Finished it — Browse can hide it from now on", null, z9, true, c5155q, 12607494, 40);
                List list = (List) interfaceC5122Z2.getValue();
                c5155q.m8506Y(5004770);
                boolean m8520g2 = c5155q.m8520g(interfaceC5122Z);
                Object m8497O2 = c5155q.m8497O();
                if (m8520g2 || m8497O2 == obj4) {
                    m8497O2 = new C3019O(10, interfaceC5122Z);
                    c5155q.m8525i0(m8497O2);
                }
                c5155q.m8536q(false);
                AbstractC3780G1.m7038r(list, this.f14568q, this.f14569r, (InterfaceC5040a) m8497O2, c5155q, 0);
                c5155q.m8536q(false);
            } else {
                c5155q.m8536q(false);
                StringBuilder sb = new StringBuilder("Move on ");
                String str4 = enumC12436d2.f52431m;
                AbstractC4537L.m7584b(0, 2, c5155q, null, AbstractC5147m.m8448s(sb, str4, " to"));
                String str5 = this.f14571t;
                String str6 = str5 == null ? ((C3831T1) AbstractC1147p.m2299K0(AbstractC3838V0.f13944a)).f13916a : str5;
                c5155q.m8506Y(1813547129);
                for (final C3831T1 c3831t1 : AbstractC3838V0.f13944a) {
                    String str7 = str4;
                    String str8 = c3831t1.f13917b;
                    String str9 = c3831t1.f13916a;
                    final String str10 = this.f14571t;
                    String str11 = str5;
                    boolean equals = str9.equals(str10);
                    final InterfaceC5122Z interfaceC5122Z3 = this.f14577z;
                    boolean equals2 = str9.equals((String) interfaceC5122Z3.getValue());
                    final boolean z10 = this.f14565n;
                    boolean z11 = !z10;
                    boolean equals3 = str9.equals("DROPPED");
                    boolean equals4 = str9.equals(str6);
                    c5155q.m8506Y(-1224400529);
                    EnumC12436d enumC12436d3 = this.f14564m;
                    if (enumC12436d3 == null) {
                        enumC12436d = enumC12436d3;
                        ordinal = -1;
                    } else {
                        enumC12436d = enumC12436d3;
                        ordinal = enumC12436d3.ordinal();
                    }
                    boolean m8516e = c5155q.m8516e(ordinal) | c5155q.m8522h(z10) | c5155q.m8520g(str10) | c5155q.m8520g(interfaceC5122Z3);
                    final InterfaceC5122Z interfaceC5122Z4 = this.f14555A;
                    boolean m8520g3 = m8516e | c5155q.m8520g(interfaceC5122Z4);
                    final String str12 = this.f14556B;
                    boolean m8520g4 = m8520g3 | c5155q.m8520g(str12);
                    final int i8 = this.f14568q;
                    boolean m8516e2 = m8520g4 | c5155q.m8516e(i8);
                    final C10207e c10207e = this.f14557C;
                    boolean m8524i = m8516e2 | c5155q.m8524i(c10207e);
                    final boolean z12 = this.f14558D;
                    boolean m8522h = m8524i | c5155q.m8522h(z12);
                    final Integer num = this.f14559E;
                    boolean m8520g5 = m8522h | c5155q.m8520g(num);
                    final C0854p0 c0854p0 = this.f14560F;
                    boolean m8520g6 = m8520g5 | c5155q.m8520g(c0854p0);
                    final InterfaceC5040a interfaceC5040a2 = this.f14561G;
                    boolean m8520g7 = m8520g6 | c5155q.m8520g(interfaceC5040a2);
                    final InterfaceC5040a interfaceC5040a3 = this.f14562H;
                    boolean m8520g8 = m8520g7 | c5155q.m8520g(interfaceC5040a3) | c5155q.m8520g(c3831t1);
                    Object m8497O3 = c5155q.m8497O();
                    if (m8520g8 || m8497O3 == obj4) {
                        m8497O3 = new InterfaceC5040a() { // from class: R4.u
                            @Override // p186V6.InterfaceC5040a
                            /* renamed from: a */
                            public final Object mo15a() {
                                String str13 = C3831T1.this.f13916a;
                                AbstractC3780G1.m7007W(enumC12436d, z10, str10, str12, i8, c10207e, interfaceC5122Z3, interfaceC5122Z4, z12, num, c0854p0, interfaceC5040a2, interfaceC5040a3, str13);
                                return C0900B.f3255a;
                            }
                        };
                        c5155q.m8525i0(m8497O3);
                    }
                    c5155q.m8536q(false);
                    AbstractC4537L.m7588f(str8, equals, (InterfaceC5040a) m8497O3, null, c3831t1.f13919d, z11, equals2, equals3, equals4, c3831t1.f13918c, c5155q, 0, 8);
                    z8 = z8;
                    interfaceC5122Z = interfaceC5122Z;
                    str6 = str6;
                    str5 = str11;
                    str4 = str7;
                }
                String str13 = str4;
                String str14 = str5;
                boolean z13 = z8;
                InterfaceC5122Z interfaceC5122Z5 = interfaceC5122Z;
                c5155q.m8536q(false);
                c5155q.m8506Y(1813579404);
                if (str14 != null) {
                    AbstractC4537L.m7586d(6, 2, c5155q, null, "Your score");
                    Double d8 = this.f14572u;
                    if (d8 == null || (str2 = AbstractC5147m.m8442m(AbstractC0802E.m1837c(d8.doubleValue()), " / 10")) == null) {
                        str2 = "Rate this season";
                    }
                    if (d8 == null) {
                        str3 = str13;
                        m1839e = AbstractC5147m.m8443n("Sent to your ", str3, " list");
                    } else {
                        str3 = str13;
                        m1839e = AbstractC0802E.m1839e((int) d8.doubleValue());
                        if (d8.doubleValue() % 1.0d != 0.0d) {
                            m1839e = null;
                        }
                    }
                    boolean z14 = !z13;
                    C11428g m6369J = d8 != null ? AbstractC3488b.m6369J() : AbstractC1302e.m2699G();
                    c5155q.m8506Y(5004770);
                    InterfaceC5122Z interfaceC5122Z6 = this.f14573v;
                    boolean m8520g9 = c5155q.m8520g(interfaceC5122Z6);
                    Object m8497O4 = c5155q.m8497O();
                    if (m8520g9 || m8497O4 == obj4) {
                        m8497O4 = new C3019O(11, interfaceC5122Z6);
                        c5155q.m8525i0(m8497O4);
                    }
                    c5155q.m8536q(false);
                    str = str3;
                    AbstractC4537L.m7588f(str2, false, (InterfaceC5040a) m8497O4, null, m1839e, z14, false, false, false, m6369J, c5155q, 100663344, 200);
                    String m8443n = AbstractC5147m.m8443n("Change the count on ", str, ", up or down");
                    C11428g m7179u = AbstractC4002a.m7179u();
                    c5155q.m8506Y(5004770);
                    InterfaceC5122Z interfaceC5122Z7 = this.f14574w;
                    boolean m8520g10 = c5155q.m8520g(interfaceC5122Z7);
                    Object m8497O5 = c5155q.m8497O();
                    if (m8520g10 || m8497O5 == obj4) {
                        m8497O5 = new C3019O(12, interfaceC5122Z7);
                        c5155q.m8525i0(m8497O5);
                    }
                    c5155q.m8536q(false);
                    AbstractC4537L.m7588f("Episodes watched", false, (InterfaceC5040a) m8497O5, null, m8443n, z14, false, false, false, m7179u, c5155q, 100663350, 200);
                } else {
                    str = str13;
                }
                c5155q.m8536q(false);
                c5155q.m8506Y(1813614764);
                if (str14 != null) {
                    AbstractC4537L.m7586d(6, 2, c5155q, null, "Remove entirely");
                    String concat = "Delete from ".concat(str);
                    boolean booleanValue = ((Boolean) this.f14563I.getValue()).booleanValue();
                    boolean z15 = !z13;
                    c5155q.m8506Y(5004770);
                    InterfaceC5122Z interfaceC5122Z8 = this.f14575x;
                    boolean m8520g11 = c5155q.m8520g(interfaceC5122Z8);
                    Object m8497O6 = c5155q.m8497O();
                    if (m8520g11 || m8497O6 == obj4) {
                        m8497O6 = new C3019O(13, interfaceC5122Z8);
                        c5155q.m8525i0(m8497O6);
                    }
                    c5155q.m8536q(false);
                    AbstractC4537L.m7588f(concat, false, (InterfaceC5040a) m8497O6, null, null, z15, booleanValue, true, false, null, c5155q, 12582960, 792);
                }
                c5155q.m8536q(false);
                List list2 = (List) interfaceC5122Z2.getValue();
                c5155q.m8506Y(5004770);
                boolean m8520g12 = c5155q.m8520g(interfaceC5122Z5);
                Object m8497O7 = c5155q.m8497O();
                if (m8520g12 || m8497O7 == obj4) {
                    m8497O7 = new C3019O(14, interfaceC5122Z5);
                    c5155q.m8525i0(m8497O7);
                }
                c5155q.m8536q(false);
                AbstractC3780G1.m7038r(list2, this.f14568q, this.f14569r, (InterfaceC5040a) m8497O7, c5155q, 0);
                String str15 = (String) this.f14555A.getValue();
                if (str15 != null) {
                    AbstractC4582z.m7610i(str15, null, EnumC4526A.f17482o, c5155q, 384, 2);
                }
            }
        }
        return C0900B.f3255a;
    }
}
