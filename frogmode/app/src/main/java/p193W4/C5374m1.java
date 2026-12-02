package p193W4;

import androidx.compose.foundation.AbstractC6065a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p017C.C0404d;
import p041E6.C0900B;
import p050F6.AbstractC1149r;
import p085J7.AbstractC1965l;
import p175U4.C4781f;
import p184V4.AbstractC4912E0;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p188W.C5112U;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;

/* renamed from: W4.m1 */
/* loaded from: classes3.dex */
public final class C5374m1 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ List f21800m;

    /* renamed from: n */
    public final /* synthetic */ String f21801n;

    /* renamed from: o */
    public final /* synthetic */ Map f21802o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5042c f21803p;

    /* renamed from: q */
    public final /* synthetic */ float f21804q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5040a f21805r;

    /* renamed from: s */
    public final /* synthetic */ int f21806s;

    /* renamed from: t */
    public final /* synthetic */ float f21807t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5040a f21808u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5042c f21809v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5122Z f21810w;

    public C5374m1(List list, String str, Map map, InterfaceC5042c interfaceC5042c, float f8, InterfaceC5040a interfaceC5040a, int i8, float f9, InterfaceC5040a interfaceC5040a2, InterfaceC5042c interfaceC5042c2, InterfaceC5122Z interfaceC5122Z) {
        this.f21800m = list;
        this.f21801n = str;
        this.f21802o = map;
        this.f21803p = interfaceC5042c;
        this.f21804q = f8;
        this.f21805r = interfaceC5040a;
        this.f21806s = i8;
        this.f21807t = f9;
        this.f21808u = interfaceC5040a2;
        this.f21809v = interfaceC5042c2;
        this.f21810w = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        C5155q c5155q = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        AbstractC5444k.m9028h((C0404d) obj, "$this$item");
        if ((intValue & 17) == 16 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            c5155q.m8506Y(5004770);
            List list = this.f21800m;
            boolean m8520g = c5155q.m8520g(list);
            Object m8497O = c5155q.m8497O();
            C5112U c5112u = C5145l.f20694a;
            Object obj4 = m8497O;
            if (m8520g || m8497O == c5112u) {
                List list2 = list;
                ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list2, 10));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(AbstractC1965l.m4114h((C5379n2) it.next()));
                }
                c5155q.m8525i0(arrayList);
                obj4 = arrayList;
            }
            List list3 = (List) obj4;
            c5155q.m8536q(false);
            c5155q.m8506Y(-1633490746);
            Map map = this.f21802o;
            boolean m8524i = c5155q.m8524i(map);
            InterfaceC5042c interfaceC5042c = this.f21803p;
            boolean m8520g2 = m8524i | c5155q.m8520g(interfaceC5042c);
            Object m8497O2 = c5155q.m8497O();
            if (m8520g2 || m8497O2 == c5112u) {
                m8497O2 = new C5362j1(map, interfaceC5042c, 1);
                c5155q.m8525i0(m8497O2);
            }
            InterfaceC5042c interfaceC5042c2 = (InterfaceC5042c) m8497O2;
            c5155q.m8536q(false);
            int i8 = AbstractC5343e2.f21676c;
            InterfaceC5122Z interfaceC5122Z = this.f21810w;
            String str = (String) interfaceC5122Z.getValue();
            String str2 = this.f21801n;
            boolean m9023c = AbstractC5444k.m9023c(str, str2);
            c5155q.m8506Y(-1633490746);
            boolean m8520g3 = c5155q.m8520g(str2);
            Object m8497O3 = c5155q.m8497O();
            if (m8520g3 || m8497O3 == c5112u) {
                m8497O3 = new C4781f(str2, interfaceC5122Z, 1);
                c5155q.m8525i0(m8497O3);
            }
            InterfaceC5040a interfaceC5040a = (InterfaceC5040a) m8497O3;
            c5155q.m8536q(false);
            InterfaceC5040a interfaceC5040a2 = AbstractC5444k.m9023c(str2, "Manga Picks") ? this.f21805r : null;
            InterfaceC7738q m10179e = AbstractC6065a.m10179e(C7735n.f31624m, false, null, null, this.f21808u, 7);
            c5155q.m8506Y(5004770);
            boolean m8524i2 = c5155q.m8524i(map);
            Object m8497O4 = c5155q.m8497O();
            if (m8524i2 || m8497O4 == c5112u) {
                m8497O4 = new C5370l1(0, map);
                c5155q.m8525i0(m8497O4);
            }
            InterfaceC5042c interfaceC5042c3 = (InterfaceC5042c) m8497O4;
            c5155q.m8536q(false);
            c5155q.m8506Y(-1633490746);
            boolean m8524i3 = c5155q.m8524i(map);
            InterfaceC5042c interfaceC5042c4 = this.f21809v;
            boolean m8520g4 = m8524i3 | c5155q.m8520g(interfaceC5042c4);
            Object m8497O5 = c5155q.m8497O();
            if (m8520g4 || m8497O5 == c5112u) {
                m8497O5 = new C5362j1(map, interfaceC5042c4, 2);
                c5155q.m8525i0(m8497O5);
            }
            c5155q.m8536q(false);
            AbstractC4912E0.m8175l(this.f21801n, list3, interfaceC5042c2, this.f21804q, m9023c, interfaceC5040a, false, interfaceC5040a2, this.f21806s, this.f21807t, m10179e, true, interfaceC5042c3, (InterfaceC5042c) m8497O5, c5155q, 0, 48, 64);
        }
        return C0900B.f3255a;
    }
}
