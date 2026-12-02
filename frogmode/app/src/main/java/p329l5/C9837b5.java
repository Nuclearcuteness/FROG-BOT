package p329l5;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import p008B.AbstractC0203L;
import p017C.InterfaceC0425y;
import p041E6.C0900B;
import p041E6.C0917p;
import p050F6.AbstractC1148q;
import p150R4.C3869c1;
import p159S4.C4079I;
import p175U4.C4801z;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5147m;
import p188W.C5130d0;
import p188W.InterfaceC5122Z;
import p193W4.C5422z1;
import p195W6.AbstractC5444k;
import p261e0.C6928a;
import p264e5.C6976W;
import p266e7.AbstractC7049p;
import p277g0.C7368u;
import p302i7.C8382d;
import p320k5.C9038E7;
import p320k5.C9180U6;
import p320k5.C9181U7;
import p320k5.C9253c5;
import p320k5.C9402s0;
import p320k5.EnumC9062H4;

/* renamed from: l5.b5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C9837b5 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f41838m = 0;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5122Z f41839n;

    /* renamed from: o */
    public final /* synthetic */ Object f41840o;

    /* renamed from: p */
    public final /* synthetic */ Object f41841p;

    /* renamed from: q */
    public final /* synthetic */ Object f41842q;

    /* renamed from: r */
    public final /* synthetic */ Object f41843r;

    /* renamed from: s */
    public final /* synthetic */ Object f41844s;

    /* renamed from: t */
    public final /* synthetic */ Object f41845t;

    /* renamed from: u */
    public final /* synthetic */ Object f41846u;

    public /* synthetic */ C9837b5(List list, Map map, Map map2, C7368u c7368u, InterfaceC5122Z interfaceC5122Z, InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2, InterfaceC5040a interfaceC5040a3) {
        this.f41840o = list;
        this.f41841p = map;
        this.f41842q = map2;
        this.f41843r = c7368u;
        this.f41839n = interfaceC5122Z;
        this.f41844s = interfaceC5040a;
        this.f41845t = interfaceC5040a2;
        this.f41846u = interfaceC5040a3;
    }

    /* JADX WARN: Type inference failed for: r13v2, types: [java.lang.Object, java.util.Map] */
    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C0900B c0900b = C0900B.f3255a;
        Object obj2 = this.f41846u;
        Object obj3 = this.f41845t;
        Object obj4 = this.f41844s;
        Object obj5 = this.f41843r;
        Object obj6 = this.f41842q;
        Object obj7 = this.f41840o;
        int i8 = 1;
        switch (this.f41838m) {
            case 0:
                InterfaceC0425y interfaceC0425y = (InterfaceC0425y) obj;
                AbstractC5444k.m9028h(interfaceC0425y, "$this$LazyColumn");
                List list = (List) obj7;
                interfaceC0425y.mo988c(list.size(), new C8382d(new C6976W(29), 24, list), new C9647G4(4, list), new C6928a(new C9744R3(list, (Map) this.f41841p, (Map) obj6, (C7368u) obj5, this.f41839n, (InterfaceC5040a) obj4), true, -1091073711));
                AbstractC0203L.m501b(interfaceC0425y, "end", new C6928a(new C5422z1((InterfaceC5040a) obj3, (InterfaceC5040a) obj2, 2), true, -782868450), 2);
                break;
            default:
                InterfaceC0425y interfaceC0425y2 = (InterfaceC0425y) obj;
                AbstractC5444k.m9028h(interfaceC0425y2, "$this$LazyColumn");
                C9181U7 c9181u7 = (C9181U7) obj7;
                C9038E7 c9038e7 = (C9038E7) this.f41841p;
                C9180U6 c9180u6 = (C9180U6) obj6;
                InterfaceC5122Z interfaceC5122Z = this.f41839n;
                AbstractC0203L.m501b(interfaceC0425y2, "person-header", new C6928a(new C3869c1(20, c9181u7, c9038e7, c9180u6, interfaceC5122Z, false), true, 98839370), 2);
                AbstractC0203L.m501b(interfaceC0425y2, "person-photo", new C6928a(new C4079I(c9038e7, interfaceC5122Z, c9180u6, 25), true, 1214289601), 2);
                InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) obj5;
                if (((C9253c5) interfaceC5122Z.getValue()) == null && !((Boolean) interfaceC5122Z2.getValue()).booleanValue()) {
                    AbstractC0203L.m501b(interfaceC0425y2, "person-loading", new C6928a(new C9669J(15, c9180u6), true, -492650523), 2);
                }
                if (((Boolean) interfaceC5122Z2.getValue()).booleanValue()) {
                    AbstractC0203L.m501b(interfaceC0425y2, "person-error", new C6928a(new C9638F4(c9180u6, (C5130d0) obj4, i8), true, -271814500), 2);
                }
                C9253c5 c9253c5 = (C9253c5) interfaceC5122Z.getValue();
                if (c9253c5 != null) {
                    String str = c9253c5.f39005b;
                    if (AbstractC7049p.m12354c1(str)) {
                        str = null;
                    }
                    if (str != null) {
                        AbstractC0203L.m501b(interfaceC0425y2, "person-about", new C6928a(new C9971q1((InterfaceC5122Z) obj3, str), true, 326530602), 2);
                    }
                }
                C9253c5 c9253c52 = (C9253c5) interfaceC5122Z.getValue();
                if (c9253c52 != null) {
                    EnumC9062H4 enumC9062H4 = EnumC9062H4.f37939t;
                    ArrayList arrayList = c9253c52.f39007d;
                    C0917p c0917p = new C0917p("Movies", enumC9062H4, arrayList);
                    EnumC9062H4 enumC9062H42 = EnumC9062H4.f37940u;
                    ArrayList arrayList2 = c9253c52.f39008e;
                    List m2345h0 = AbstractC1148q.m2345h0(c0917p, new C0917p("TV shows", enumC9062H42, arrayList2));
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj8 : m2345h0) {
                        if (!((Collection) ((C0917p) obj8).f3280o).isEmpty()) {
                            arrayList3.add(obj8);
                        }
                    }
                    int size = arrayList3.size();
                    int i9 = 0;
                    while (i9 < size) {
                        Object obj9 = arrayList3.get(i9);
                        i9++;
                        C0917p c0917p2 = (C0917p) obj9;
                        String str2 = (String) c0917p2.f3278m;
                        EnumC9062H4 enumC9062H43 = (EnumC9062H4) c0917p2.f3279n;
                        C9181U7 c9181u72 = c9181u7;
                        c9181u7 = c9181u72;
                        AbstractC0203L.m501b(interfaceC0425y2, AbstractC5147m.m8427F("person-", enumC9062H43.name()), new C6928a(new C4801z(str2, (C9402s0) obj2, enumC9062H43, c9180u6, (List) c0917p2.f3280o, c9181u72, 8), true, 1244318276), 2);
                    }
                    if (arrayList.isEmpty() && arrayList2.isEmpty()) {
                        AbstractC0203L.m501b(interfaceC0425y2, "person-empty", new C6928a(new C9669J(16, c9180u6), true, -770787996), 2);
                        break;
                    }
                }
                break;
        }
        return c0900b;
    }

    public /* synthetic */ C9837b5(C9181U7 c9181u7, C9038E7 c9038e7, C9180U6 c9180u6, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, C5130d0 c5130d0, InterfaceC5122Z interfaceC5122Z3, C9402s0 c9402s0) {
        this.f41840o = c9181u7;
        this.f41841p = c9038e7;
        this.f41842q = c9180u6;
        this.f41839n = interfaceC5122Z;
        this.f41843r = interfaceC5122Z2;
        this.f41844s = c5130d0;
        this.f41845t = interfaceC5122Z3;
        this.f41846u = c9402s0;
    }
}
