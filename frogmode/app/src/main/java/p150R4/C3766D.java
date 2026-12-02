package p150R4;

import java.util.Iterator;
import java.util.List;
import p008B.C0183B;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p109M4.C3057n0;
import p167T4.AbstractC4537L;
import p167T4.AbstractC4582z;
import p167T4.EnumC4526A;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p293h7.AbstractC7635F;
import p340m7.C10207e;
import p408v0.C11428g;
import p446z4.EnumC12436d;

/* renamed from: R4.D */
/* loaded from: classes3.dex */
public final class C3766D implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ EnumC12436d f13625m;

    /* renamed from: n */
    public final /* synthetic */ String f13626n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5122Z f13627o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5122Z f13628p;

    /* renamed from: q */
    public final /* synthetic */ int f13629q;

    /* renamed from: r */
    public final /* synthetic */ C10207e f13630r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5042c f13631s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5040a f13632t;

    public C3766D(EnumC12436d enumC12436d, String str, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, int i8, C10207e c10207e, InterfaceC5042c interfaceC5042c, InterfaceC5040a interfaceC5040a) {
        this.f13625m = enumC12436d;
        this.f13626n = str;
        this.f13627o = interfaceC5122Z;
        this.f13628p = interfaceC5122Z2;
        this.f13629q = i8;
        this.f13630r = c10207e;
        this.f13631s = interfaceC5042c;
        this.f13632t = interfaceC5040a;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        Object obj4;
        C5155q c5155q = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        AbstractC5444k.m9028h((C0183B) obj, "$this$MidnightDialogHost");
        if ((intValue & 17) == 16 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            c5155q.m8506Y(-893232856);
            EnumC12436d enumC12436d = this.f13625m;
            boolean z8 = false;
            if (enumC12436d == null) {
                AbstractC4582z.m7610i("Sign in to AniList or MyAnimeList from Settings to keep a list.", null, null, c5155q, 6, 6);
                c5155q.m8536q(false);
            } else {
                c5155q.m8536q(false);
                Object obj5 = null;
                AbstractC4537L.m7584b(0, 2, c5155q, null, "Syncing with ".concat(enumC12436d.f52431m));
                String str = this.f13626n;
                if (str == null) {
                    str = ((C3778G) AbstractC1147p.m2299K0(AbstractC3774F.f13662a)).f13674a;
                }
                c5155q.m8506Y(-893214767);
                for (final C3778G c3778g : AbstractC3774F.f13662a) {
                    String str2 = c3778g.f13675b;
                    Object obj6 = c3778g.f13674a;
                    final String str3 = this.f13626n;
                    boolean equals = obj6.equals(str3);
                    final InterfaceC5122Z interfaceC5122Z = this.f13627o;
                    boolean equals2 = obj6.equals((String) interfaceC5122Z.getValue());
                    boolean z9 = ((String) interfaceC5122Z.getValue()) == null;
                    boolean equals3 = obj6.equals("DROPPED");
                    boolean equals4 = obj6.equals(str);
                    Iterator it = AbstractC3838V0.f13944a.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            obj4 = null;
                            break;
                        }
                        obj4 = it.next();
                        if (((C3831T1) obj4).f13916a.equals(obj6)) {
                            break;
                        }
                    }
                    C3831T1 c3831t1 = (C3831T1) obj4;
                    C11428g c11428g = c3831t1 != null ? c3831t1.f13918c : null;
                    c5155q.m8506Y(-1224400529);
                    final EnumC12436d enumC12436d2 = this.f13625m;
                    boolean m8516e = c5155q.m8516e(enumC12436d2 == null ? -1 : enumC12436d2.ordinal()) | c5155q.m8520g(interfaceC5122Z) | c5155q.m8520g(str3);
                    final InterfaceC5122Z interfaceC5122Z2 = this.f13628p;
                    boolean m8520g = m8516e | c5155q.m8520g(interfaceC5122Z2);
                    String str4 = str;
                    final int i8 = this.f13629q;
                    boolean m8516e2 = m8520g | c5155q.m8516e(i8);
                    final C10207e c10207e = this.f13630r;
                    boolean m8524i = m8516e2 | c5155q.m8524i(c10207e);
                    final InterfaceC5042c interfaceC5042c = this.f13631s;
                    boolean m8520g2 = m8524i | c5155q.m8520g(interfaceC5042c);
                    final InterfaceC5040a interfaceC5040a = this.f13632t;
                    boolean m8520g3 = m8520g2 | c5155q.m8520g(interfaceC5040a) | c5155q.m8520g(c3778g);
                    Object m8497O = c5155q.m8497O();
                    if (m8520g3 || m8497O == C5145l.f20694a) {
                        m8497O = new InterfaceC5040a() { // from class: R4.C
                            @Override // p186V6.InterfaceC5040a
                            /* renamed from: a */
                            public final Object mo15a() {
                                String str5 = C3778G.this.f13674a;
                                List list = AbstractC3774F.f13662a;
                                EnumC12436d enumC12436d3 = enumC12436d2;
                                if (enumC12436d3 != null) {
                                    InterfaceC5122Z interfaceC5122Z3 = interfaceC5122Z;
                                    if (((String) interfaceC5122Z3.getValue()) == null && !str5.equals(str3)) {
                                        interfaceC5122Z3.setValue(str5);
                                        InterfaceC5122Z interfaceC5122Z4 = interfaceC5122Z2;
                                        interfaceC5122Z4.setValue(null);
                                        C3057n0 c3057n0 = C3057n0.f11008a;
                                        StringBuilder sb = new StringBuilder("Player list status requested service=");
                                        sb.append(enumC12436d3.f52431m);
                                        sb.append(" id=");
                                        int i9 = i8;
                                        sb.append(i9);
                                        sb.append(" status=");
                                        sb.append(str5);
                                        c3057n0.m5415e(sb.toString());
                                        AbstractC7635F.m13243x(c10207e, null, null, new C3770E(i9, str5, enumC12436d3, interfaceC5042c, interfaceC5040a, interfaceC5122Z4, interfaceC5122Z3, null), 3);
                                    }
                                }
                                return C0900B.f3255a;
                            }
                        };
                        c5155q.m8525i0(m8497O);
                    }
                    z8 = false;
                    c5155q.m8536q(false);
                    C5155q c5155q2 = c5155q;
                    AbstractC4537L.m7588f(str2, equals, (InterfaceC5040a) m8497O, null, null, z9, equals2, equals3, equals4, c11428g, c5155q2, 0, 24);
                    obj5 = null;
                    c5155q = c5155q2;
                    str = str4;
                }
                c5155q.m8536q(z8);
                String str5 = (String) this.f13628p.getValue();
                if (str5 != null) {
                    AbstractC4582z.m7610i(str5, null, EnumC4526A.f17482o, c5155q, 384, 2);
                }
            }
        }
        return C0900B.f3255a;
    }
}
