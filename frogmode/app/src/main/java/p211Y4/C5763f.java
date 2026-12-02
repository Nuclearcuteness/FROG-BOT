package p211Y4;

import com.anilili.data.model.AppNotification;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p008B.AbstractC0203L;
import p017C.InterfaceC0425y;
import p041E6.C0900B;
import p050F6.AbstractC1148q;
import p150R4.C3968w0;
import p150R4.C3969w1;
import p159S4.C4143e0;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5147m;
import p188W.InterfaceC5113U0;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p228a5.C6017w0;
import p261e0.C6928a;
import p266e7.AbstractC7049p;
import p273f5.C7206H0;
import p273f5.C7319z1;
import p320k5.C9071I4;
import p320k5.C9180U6;
import p320k5.C9181U7;
import p320k5.C9193W1;
import p329l5.AbstractC9802X7;
import p329l5.AbstractC9882g2;
import p329l5.C9616D0;
import p329l5.C9631E6;
import p329l5.C9647G4;
import p329l5.C9912j5;

/* renamed from: Y4.f */
/* loaded from: classes3.dex */
public final /* synthetic */ class C5763f implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f22814m = 1;

    /* renamed from: n */
    public final /* synthetic */ int f22815n;

    /* renamed from: o */
    public final /* synthetic */ Object f22816o;

    /* renamed from: p */
    public final /* synthetic */ Object f22817p;

    /* renamed from: q */
    public final /* synthetic */ Object f22818q;

    /* renamed from: r */
    public final /* synthetic */ Object f22819r;

    /* renamed from: s */
    public final /* synthetic */ Object f22820s;

    /* renamed from: t */
    public final /* synthetic */ Object f22821t;

    public /* synthetic */ C5763f(int i8, C9071I4 c9071i4, C9193W1 c9193w1, C9181U7 c9181u7, InterfaceC5122Z interfaceC5122Z, InterfaceC5113U0 interfaceC5113U0, C9180U6 c9180u6) {
        this.f22815n = i8;
        this.f22816o = c9071i4;
        this.f22817p = c9193w1;
        this.f22818q = c9181u7;
        this.f22819r = interfaceC5122Z;
        this.f22820s = interfaceC5113U0;
        this.f22821t = c9180u6;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        InterfaceC0425y interfaceC0425y = (InterfaceC0425y) obj;
        switch (this.f22814m) {
            case 0:
                AbstractC5444k.m9028h(interfaceC0425y, "$this$LazyColumn");
                AbstractC0203L.m501b(interfaceC0425y, null, new C6928a(new C3969w1((List) this.f22818q, (EnumC5776s) this.f22819r, (InterfaceC5042c) this.f22820s, this.f22815n), true, -1916574828), 3);
                if (((ArrayList) this.f22816o).isEmpty()) {
                    AbstractC0203L.m501b(interfaceC0425y, null, AbstractC5760c.f22796e, 3);
                }
                for (Map.Entry entry : ((LinkedHashMap) this.f22817p).entrySet()) {
                    String str = (String) entry.getKey();
                    List<AppNotification> list = (List) entry.getValue();
                    AbstractC0203L.m501b(interfaceC0425y, AbstractC5147m.m8427F("header-", str), new C6928a(new C3968w0(str, 5), true, 1688500783), 2);
                    for (AppNotification appNotification : list) {
                        AbstractC0203L.m501b(interfaceC0425y, Integer.valueOf(appNotification.getId()), new C6928a(new C5769l(appNotification, (InterfaceC5042c) this.f22821t, 0), true, 982866372), 2);
                    }
                }
                break;
            default:
                AbstractC5444k.m9028h(interfaceC0425y, "$this$LazyColumn");
                AbstractC0203L.m501b(interfaceC0425y, "t", AbstractC9882g2.f42111b, 2);
                C9181U7 c9181u7 = (C9181U7) this.f22818q;
                C9071I4 c9071i4 = (C9071I4) this.f22816o;
                C9193W1 c9193w1 = (C9193W1) this.f22817p;
                int i8 = this.f22815n;
                AbstractC0203L.m501b(interfaceC0425y, "pages", new C6928a(new C3969w1(c9071i4, c9193w1, i8, c9181u7, 8), true, 1593848018), 2);
                if (i8 == AbstractC1148q.m2344g0(AbstractC9802X7.f41588c)) {
                    AbstractC0203L.m501b(interfaceC0425y, "stats", new C6928a(new C9616D0(15, c9181u7), true, 2002854390), 2);
                    AbstractC0203L.m501b(interfaceC0425y, "badges", new C6928a(new C9616D0(16, c9181u7), true, 1016410797), 2);
                } else {
                    InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) this.f22819r;
                    AbstractC0203L.m501b(interfaceC0425y, "search", new C6928a(new C7206H0(15, interfaceC5122Z), true, 1321411731), 2);
                    InterfaceC5113U0 interfaceC5113U0 = (InterfaceC5113U0) this.f22820s;
                    if (((List) interfaceC5113U0.getValue()).size() > 1 || !AbstractC7049p.m12354c1((String) interfaceC5122Z.getValue())) {
                        AbstractC0203L.m501b(interfaceC0425y, "library-order", new C6928a(new C4143e0(i8, c9071i4, 1), true, 517546157), 2);
                    }
                    if (((List) interfaceC5113U0.getValue()).isEmpty()) {
                        AbstractC0203L.m501b(interfaceC0425y, "empty", new C6928a(new C7319z1(i8, (C9180U6) this.f22821t, interfaceC5122Z, 1), true, 245109870), 2);
                    } else {
                        List list2 = (List) interfaceC5113U0.getValue();
                        interfaceC0425y.mo988c(list2.size(), new C9631E6(new C9912j5(1), 11, list2), new C9647G4(20, list2), new C6928a(new C6017w0(list2, c9071i4, i8, c9181u7, interfaceC5113U0, 2), true, -1091073711));
                    }
                }
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C5763f(ArrayList arrayList, LinkedHashMap linkedHashMap, List list, EnumC5776s enumC5776s, InterfaceC5042c interfaceC5042c, int i8, InterfaceC5042c interfaceC5042c2) {
        this.f22816o = arrayList;
        this.f22817p = linkedHashMap;
        this.f22818q = list;
        this.f22819r = enumC5776s;
        this.f22820s = interfaceC5042c;
        this.f22815n = i8;
        this.f22821t = interfaceC5042c2;
    }
}
