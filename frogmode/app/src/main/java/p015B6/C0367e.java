package p015B6;

import androidx.lifecycle.AbstractC6195S;
import com.anilili.data.model.DiscoverFilters;
import com.anilili.data.model.WatchedFilter;
import java.util.List;
import java.util.Set;
import org.chromium.net.UrlRequest;
import p041E6.C0900B;
import p050F6.C1157z;
import p057G4.C1263V;
import p066H4.C1447I;
import p066H4.C1453f;
import p066H4.C1458k;
import p066H4.C1466s;
import p100L4.C2834O;
import p100L4.C2880c2;
import p100L4.C2917m;
import p133P4.C3531v;
import p184V4.C4954X0;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5442i;
import p195W6.AbstractC5444k;
import p211Y4.C5774q;
import p211Y4.C5775r;
import p219Z4.C5816U;
import p219Z4.C5841y;
import p228a5.C5945M0;
import p239b5.C6349A0;
import p239b5.C6423y;
import p239b5.C6425z;
import p257d5.C6860F;
import p257d5.C6862H;
import p264e5.C6949C0;
import p264e5.C6961I0;
import p264e5.C7012q;
import p266e7.AbstractC7049p;
import p293h7.AbstractC7635F;
import p293h7.C7636F0;
import p293h7.C7703r;
import p322k7.C9528m0;
import p437y4.C12251v1;
import p442z0.AbstractC12295c;
import p446z4.C12447k;

/* renamed from: B6.e */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0367e extends AbstractC5442i implements InterfaceC5040a {

    /* renamed from: u */
    public final /* synthetic */ int f1256u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0367e(int i8, Object obj, Class cls, String str, String str2, int i9, int i10) {
        super(i8, i9, cls, obj, str, str2);
        this.f1256u = i10;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        C7636F0 c7636f0;
        List list;
        switch (this.f1256u) {
            case 0:
                ((C0368f) this.f22094n).m874D0();
                break;
            case 1:
                ((C12251v1) this.f22094n).getClass();
                break;
            case 2:
                ((C2880c2) this.f22094n).getClass();
                C9528m0 c9528m0 = C2880c2.f10345y0;
                AbstractC5444k.m9028h((C2917m) c9528m0.getValue(), "it");
                C2917m c2917m = new C2917m();
                c9528m0.m15773k(null, c2917m);
                AbstractC7635F.m13243x(C2880c2.f10216b, null, null, new C2834O(c2917m, null), 3);
                break;
            case 3:
                C4954X0 c4954x0 = (C4954X0) this.f22094n;
                c4954x0.m8203f(true);
                c4954x0.m8206i(true);
                break;
            case 4:
                C4954X0 c4954x02 = (C4954X0) this.f22094n;
                c4954x02.m8203f(true);
                c4954x02.m8206i(true);
                break;
            case 5:
                C5775r c5775r = (C5775r) this.f22094n;
                c5775r.getClass();
                AbstractC7635F.m13243x(AbstractC6195S.m10581j(c5775r), null, null, new C5774q(c5775r, false, false, null), 3);
                break;
            case 6:
                C5775r c5775r2 = (C5775r) this.f22094n;
                c5775r2.getClass();
                AbstractC7635F.m13243x(AbstractC6195S.m10581j(c5775r2), null, null, new C5774q(c5775r2, true, true, null), 3);
                break;
            case 7:
                C5775r c5775r3 = (C5775r) this.f22094n;
                c5775r3.getClass();
                AbstractC7635F.m13243x(AbstractC6195S.m10581j(c5775r3), null, null, new C5774q(c5775r3, false, false, null), 3);
                break;
            case 8:
                C7703r c7703r = ((C5841y) this.f22094n).f23040g;
                if (c7703r != null) {
                    c7703r.m13318n0(new C1263V("The sign-in was cancelled"));
                }
                break;
            case 9:
                C7703r c7703r2 = ((C5841y) this.f22094n).f23039f;
                if (c7703r2 != null) {
                    c7703r2.m13344c0(Boolean.TRUE);
                }
                break;
            case 10:
                C7703r c7703r3 = ((C5816U) this.f22094n).f22959g;
                if (c7703r3 != null) {
                    c7703r3.m13344c0(Boolean.TRUE);
                }
                break;
            case 11:
                ((C12447k) this.f22094n).getClass();
                break;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                ((C5945M0) this.f22094n).m9850f(true);
                break;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                ((C5945M0) this.f22094n).m9850f(true);
                break;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                ((C5945M0) this.f22094n).m9850f(true);
                break;
            case AbstractC12295c.f51960e /* 15 */:
                C1466s c1466s = (C1466s) this.f22094n;
                C1458k c1458k = C1458k.f5094a;
                C9528m0 c9528m02 = c1466s.f5117r;
                c9528m02.getClass();
                c9528m02.m15773k(null, c1458k);
                break;
            case 16:
                ((C1447I) this.f22094n).getClass();
                C1453f m3139a = C1447I.m3139a();
                if (m3139a != null && !m3139a.f5083f) {
                    C1447I.m3149l(C1453f.m3151a(m3139a, null, null, null, 95));
                }
                break;
            case 17:
                C6862H c6862h = (C6862H) this.f22094n;
                c6862h.getClass();
                AbstractC7635F.m13243x(AbstractC6195S.m10581j(c6862h), null, null, new C6860F(true, c6862h, null), 3);
                if (!c6862h.f27470n.isEmpty()) {
                    c6862h.m12183f(true, c6862h.f27470n);
                }
                break;
            case 18:
                C6961I0 c6961i0 = (C6961I0) this.f22094n;
                C7636F0 c7636f02 = c6961i0.f27918J;
                if (c7636f02 != null) {
                    c7636f02.mo13203c(null);
                }
                c6961i0.m12249D("");
                C1157z c1157z = C1157z.f3959m;
                C9528m0 c9528m03 = c6961i0.f27911C;
                c9528m03.getClass();
                c9528m03.m15773k(null, c1157z);
                Boolean bool = Boolean.FALSE;
                C9528m0 c9528m04 = c6961i0.f27913E;
                c9528m04.getClass();
                c9528m04.m15773k(null, bool);
                c6961i0.m12254I(new DiscoverFilters(c6961i0.m12260k().getQuery(), (Set) null, (Set) null, (Set) null, (Set) null, (Integer) null, (String) null, (Integer) null, (String) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, (Integer) null, false, (WatchedFilter) null, (String) null, 2097150, (AbstractC5439f) null), 120L);
                break;
            case 19:
                ((C6961I0) this.f22094n).m12257h();
                break;
            case 20:
                C6961I0 c6961i02 = (C6961I0) this.f22094n;
                c6961i02.getClass();
                c6961i02.m12253H(0L, false);
                break;
            case 21:
                ((C6961I0) this.f22094n).m12253H(0L, true);
                break;
            case 22:
                C6961I0 c6961i03 = (C6961I0) this.f22094n;
                C7012q c7012q = (C7012q) c6961i03.f27931k.getValue();
                if (c7012q != null) {
                    if (!c7012q.f28254c) {
                        c7012q = null;
                    }
                    if (c7012q != null) {
                        if (AbstractC5444k.m9023c(c7012q.f28252a, AbstractC7049p.m12333E1(c6961i03.m12260k().getQuery()).toString())) {
                            c6961i03.f27933m = c6961i03.m12260k().getQuery();
                            c6961i03.m12253H(0L, false);
                        }
                    }
                }
                break;
            case 23:
                C6961I0 c6961i04 = (C6961I0) this.f22094n;
                C7012q c7012q2 = (C7012q) c6961i04.f27931k.getValue();
                if (c7012q2 != null) {
                    c6961i04.m12265p(c7012q2.f28253b);
                    c6961i04.m12258i();
                    c6961i04.m12254I(DiscoverFilters.copy$default(c6961i04.m12260k(), c7012q2.f28253b, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, 2097150, null), 0L);
                }
                break;
            case 24:
                C6961I0 c6961i05 = (C6961I0) this.f22094n;
                if (c6961i05.f27920L) {
                    C9528m0 c9528m05 = c6961i05.f27940t;
                    if (!((Boolean) c9528m05.getValue()).booleanValue() && ((c7636f0 = c6961i05.f27917I) == null || !c7636f0.mo13202b())) {
                        Object value = c6961i05.f27934n.getValue();
                        C3531v c3531v = value instanceof C3531v ? (C3531v) value : null;
                        if (c3531v != null && (list = (List) c3531v.f12820a) != null) {
                            DiscoverFilters discoverFilters = c6961i05.f27916H;
                            DiscoverFilters m12260k = c6961i05.m12260k();
                            int i8 = c6961i05.f27921M;
                            int i9 = c6961i05.f27919K + 1;
                            c9528m05.m15773k(null, Boolean.TRUE);
                            c6961i05.f27917I = AbstractC7635F.m13243x(AbstractC6195S.m10581j(c6961i05), null, null, new C6949C0(i8, c6961i05, discoverFilters, i9, m12260k, list, null), 3);
                        }
                    }
                }
                break;
            case 25:
                ((C6961I0) this.f22094n).m12253H(0L, true);
                break;
            case 26:
                C6961I0 c6961i06 = (C6961I0) this.f22094n;
                C7636F0 c7636f03 = c6961i06.f27918J;
                if (c7636f03 != null) {
                    c7636f03.mo13203c(null);
                }
                c6961i06.m12249D("");
                C1157z c1157z2 = C1157z.f3959m;
                C9528m0 c9528m06 = c6961i06.f27911C;
                c9528m06.getClass();
                c9528m06.m15773k(null, c1157z2);
                Boolean bool2 = Boolean.FALSE;
                C9528m0 c9528m07 = c6961i06.f27913E;
                c9528m07.getClass();
                c9528m07.m15773k(null, bool2);
                c6961i06.m12258i();
                c6961i06.m12254I(new DiscoverFilters((String) null, (Set) null, (Set) null, (Set) null, (Set) null, (Integer) null, (String) null, (Integer) null, (String) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, (Integer) null, false, (WatchedFilter) null, (String) null, 2097151, (AbstractC5439f) null), 120L);
                break;
            case 27:
                C1466s c1466s2 = (C1466s) this.f22094n;
                C1458k c1458k2 = C1458k.f5094a;
                C9528m0 c9528m08 = c1466s2.f5117r;
                c9528m08.getClass();
                c9528m08.m15773k(null, c1458k2);
                break;
            case 28:
                ((C6349A0) this.f22094n).getClass();
                C9528m0 c9528m09 = C6349A0.f25653b;
                C6423y c6423y = C6423y.f25922a;
                c9528m09.getClass();
                c9528m09.m15773k(null, c6423y);
                break;
            default:
                ((C6349A0) this.f22094n).getClass();
                C9528m0 c9528m010 = C6349A0.f25653b;
                C6425z c6425z = C6425z.f25928a;
                c9528m010.getClass();
                c9528m010.m15773k(null, c6425z);
                break;
        }
        return C0900B.f3255a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0367e() {
        super(0, 0, C12251v1.class, C12251v1.f51762a, "current", "current()Ljava/lang/String;");
        this.f1256u = 1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0367e(C4954X0 c4954x0) {
        super(0, 0, C4954X0.class, c4954x0, "refresh", "refresh()V");
        this.f1256u = 4;
    }
}
