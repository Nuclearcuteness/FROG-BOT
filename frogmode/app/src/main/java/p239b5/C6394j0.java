package p239b5;

import android.os.Bundle;
import p041E6.C0900B;
import p041E6.InterfaceC0906e;
import p141Q4.AbstractC3682f;
import p141Q4.C3679c;
import p150R4.C3797K2;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p186V6.InterfaceC5046g;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5130d0;
import p188W.C5145l;
import p188W.C5155q;
import p195W6.AbstractC5444k;
import p261e0.C6928a;
import p290h4.C7575f;
import p290h4.C7595z;
import p300i5.AbstractC7985T7;
import p399u.C11187j;
import p420w4.C11772E;
import p420w4.C11811j;
import p445z3.C12363D;
import p445z3.C12391m;

/* renamed from: b5.j0 */
/* loaded from: classes3.dex */
public final class C6394j0 implements InterfaceC5046g {

    /* renamed from: m */
    public final /* synthetic */ int f25816m = 1;

    /* renamed from: n */
    public final /* synthetic */ boolean f25817n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC0906e f25818o;

    /* renamed from: p */
    public final /* synthetic */ Object f25819p;

    public C6394j0(boolean z8, InterfaceC5042c interfaceC5042c, C12363D c12363d) {
        this.f25817n = z8;
        this.f25818o = interfaceC5042c;
        this.f25819p = c12363d;
    }

    @Override // p186V6.InterfaceC5046g
    /* renamed from: l */
    public final Object mo358l(Object obj, Object obj2, Object obj3, Object obj4) {
        Object c11772e;
        Object[] objArr;
        String str;
        C0900B c0900b = C0900B.f3255a;
        InterfaceC0906e interfaceC0906e = this.f25818o;
        Object obj5 = this.f25819p;
        switch (this.f25816m) {
            case 0:
                C5155q c5155q = (C5155q) obj3;
                int intValue = ((Number) obj4).intValue();
                AbstractC5444k.m9028h((C7595z) obj, "$this$SubcomposeAsyncImage");
                AbstractC5444k.m9028h((C7575f) obj2, "it");
                if ((intValue & 129) != 128 || !c5155q.m8487E()) {
                    if (((C5130d0) obj5).m8389f() < 2 || !this.f25817n) {
                        c5155q.m8506Y(1297240049);
                        AbstractC6393j.f25815b.mo3i(c5155q, 6);
                    } else {
                        c5155q.m8506Y(1297240653);
                        ((C6928a) interfaceC0906e).mo3i(c5155q, 6);
                    }
                    c5155q.m8536q(false);
                    break;
                } else {
                    c5155q.m8500S();
                    break;
                }
                break;
            default:
                C12391m c12391m = (C12391m) obj2;
                C5155q c5155q2 = (C5155q) obj3;
                ((Number) obj4).intValue();
                AbstractC5444k.m9028h((C11187j) obj, "$this$composable");
                AbstractC5444k.m9028h(c12391m, "entry");
                Bundle m19630c = c12391m.m19630c();
                if (m19630c != null) {
                    int i8 = m19630c.getInt("id");
                    String string = m19630c.getString("provider");
                    String str2 = string == null ? "" : string;
                    String string2 = m19630c.getString("category");
                    String str3 = string2 == null ? "" : string2;
                    String string3 = m19630c.getString("episode");
                    String str4 = string3 == null ? "" : string3;
                    boolean z8 = m19630c.getBoolean("showEpisodes");
                    Object[] objArr2 = {Integer.valueOf(i8), str2, str3, str4};
                    c5155q2.m8506Y(-1224400529);
                    boolean m8516e = c5155q2.m8516e(i8) | c5155q2.m8520g(str2) | c5155q2.m8520g(str3) | c5155q2.m8520g(str4);
                    Object m8497O = c5155q2.m8497O();
                    C5112U c5112u = C5145l.f20694a;
                    if (m8516e || m8497O == c5112u) {
                        objArr = objArr2;
                        str = str4;
                        c11772e = new C11772E(i8, null, str2, str3, str);
                        c5155q2.m8525i0(c11772e);
                    } else {
                        c11772e = m8497O;
                        objArr = objArr2;
                        str = str4;
                    }
                    c5155q2.m8536q(false);
                    AbstractC5157r.m8590j(objArr, (InterfaceC5044e) c11772e, c5155q2);
                    C3679c c3679c = (C3679c) c5155q2.m8530l(AbstractC3682f.f13371a);
                    boolean z9 = m19630c.getBoolean("autoAdvanced");
                    boolean z10 = m19630c.getBoolean("fullscreen");
                    long j8 = m19630c.getLong("startMs");
                    Long valueOf = Long.valueOf(j8);
                    if (j8 <= 0) {
                        valueOf = null;
                    }
                    Long l8 = valueOf;
                    c5155q2.m8506Y(-1224400529);
                    C12363D c12363d = (C12363D) obj5;
                    boolean m8524i = c5155q2.m8524i(c12363d) | c5155q2.m8520g(c3679c) | c5155q2.m8516e(i8) | c5155q2.m8520g(str);
                    Object m8497O2 = c5155q2.m8497O();
                    if (m8524i || m8497O2 == c5112u) {
                        m8497O2 = new C6366Q(c12363d, c3679c, i8, str);
                        c5155q2.m8525i0(m8497O2);
                    }
                    InterfaceC5040a interfaceC5040a = (InterfaceC5040a) m8497O2;
                    c5155q2.m8536q(false);
                    c5155q2.m8506Y(-1633490746);
                    boolean m8524i2 = c5155q2.m8524i(c12363d) | c5155q2.m8516e(i8);
                    Object m8497O3 = c5155q2.m8497O();
                    if (m8524i2 || m8497O3 == c5112u) {
                        m8497O3 = new C11811j(c12363d, i8, 1);
                        c5155q2.m8525i0(m8497O3);
                    }
                    InterfaceC5040a interfaceC5040a2 = (InterfaceC5040a) m8497O3;
                    c5155q2.m8536q(false);
                    c5155q2.m8506Y(5004770);
                    boolean m8524i3 = c5155q2.m8524i(c12363d);
                    Object m8497O4 = c5155q2.m8497O();
                    if (m8524i3 || m8497O4 == c5112u) {
                        m8497O4 = new C3797K2(14, c12363d);
                        c5155q2.m8525i0(m8497O4);
                    }
                    c5155q2.m8536q(false);
                    AbstractC7985T7.m13663q(i8, str2, str3, str, z8, this.f25817n, (InterfaceC5042c) interfaceC0906e, interfaceC5040a, interfaceC5040a2, z9, z10, (InterfaceC5044e) m8497O4, l8, null, c5155q2, 0, 0, 18432);
                    break;
                }
                break;
        }
        return c0900b;
    }

    public C6394j0(boolean z8, C6928a c6928a, C5130d0 c5130d0) {
        C6928a c6928a2 = AbstractC6393j.f25814a;
        this.f25817n = z8;
        this.f25818o = c6928a;
        this.f25819p = c5130d0;
    }
}
