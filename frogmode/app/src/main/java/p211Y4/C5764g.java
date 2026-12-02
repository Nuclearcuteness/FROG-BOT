package p211Y4;

import com.anilili.data.model.AppNotification;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p005A4.AbstractC0165m;
import p026D.C0507o;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p150R4.C3968w0;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5147m;
import p188W.C5130d0;
import p188W.InterfaceC5122Z;
import p193W4.C5325a0;
import p195W6.AbstractC5444k;
import p261e0.C6928a;
import p320k5.C9186V3;
import p329l5.AbstractC9790W4;
import p342n0.C10257p;

/* renamed from: Y4.g */
/* loaded from: classes3.dex */
public final /* synthetic */ class C5764g implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f22822m = 0;

    /* renamed from: n */
    public final /* synthetic */ List f22823n;

    /* renamed from: o */
    public final /* synthetic */ int f22824o;

    /* renamed from: p */
    public final /* synthetic */ Object f22825p;

    /* renamed from: q */
    public final /* synthetic */ Object f22826q;

    /* renamed from: r */
    public final /* synthetic */ Object f22827r;

    /* renamed from: s */
    public final /* synthetic */ Object f22828s;

    /* renamed from: t */
    public final /* synthetic */ Object f22829t;

    /* renamed from: u */
    public final /* synthetic */ Object f22830u;

    public /* synthetic */ C5764g(ArrayList arrayList, LinkedHashMap linkedHashMap, List list, EnumC5776s enumC5776s, C10257p c10257p, InterfaceC5042c interfaceC5042c, int i8, InterfaceC5042c interfaceC5042c2) {
        this.f22825p = arrayList;
        this.f22826q = linkedHashMap;
        this.f22823n = list;
        this.f22827r = enumC5776s;
        this.f22828s = c10257p;
        this.f22829t = interfaceC5042c;
        this.f22824o = i8;
        this.f22830u = interfaceC5042c2;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        int i8 = 6;
        int i9 = 1;
        C0900B c0900b = C0900B.f3255a;
        Object obj2 = this.f22830u;
        Object obj3 = this.f22829t;
        Object obj4 = this.f22828s;
        Object obj5 = this.f22827r;
        Object obj6 = this.f22825p;
        Object obj7 = this.f22826q;
        switch (this.f22822m) {
            case 0:
                C0507o c0507o = (C0507o) obj;
                AbstractC5444k.m9028h(c0507o, "$this$LazyVerticalGrid");
                AbstractC0165m.m409u(c0507o, null, new C5325a0(24), new C6928a(new C5772o(this.f22823n, (EnumC5776s) obj5, (C10257p) obj4, (InterfaceC5042c) obj3, this.f22824o), true, 1990197972), 5);
                if (((ArrayList) obj6).isEmpty()) {
                    AbstractC0165m.m409u(c0507o, null, new C5325a0(25), AbstractC5760c.f22797f, 5);
                }
                for (Map.Entry entry : ((LinkedHashMap) obj7).entrySet()) {
                    String str = (String) entry.getKey();
                    List<AppNotification> list = (List) entry.getValue();
                    AbstractC0165m.m409u(c0507o, AbstractC5147m.m8427F("header-", str), new C5325a0(26), new C6928a(new C3968w0(str, i8), true, -685139495), 4);
                    for (AppNotification appNotification : list) {
                        AbstractC0165m.m409u(c0507o, Integer.valueOf(appNotification.getId()), null, new C6928a(new C5769l(appNotification, (InterfaceC5042c) obj2, i9), true, -486367516), 6);
                    }
                }
                break;
            default:
                Boolean bool = (Boolean) obj;
                boolean booleanValue = bool.booleanValue();
                Set set = AbstractC9790W4.f41535a;
                C9186V3 c9186v3 = (C9186V3) AbstractC1147p.m2302N0(((C5130d0) obj7).m8389f(), this.f22823n);
                if (AbstractC5444k.m9023c(c9186v3 != null ? c9186v3.f38675a : null, ((C9186V3) obj6).f38675a) && ((C5130d0) obj5).m8389f() == this.f22824o && ((Long) ((InterfaceC5122Z) obj4).getValue()) == null) {
                    ((InterfaceC5122Z) obj3).setValue(bool);
                    if (booleanValue) {
                        ((InterfaceC5122Z) obj2).setValue(Boolean.TRUE);
                        break;
                    }
                }
                break;
        }
        return c0900b;
    }

    public /* synthetic */ C5764g(List list, C9186V3 c9186v3, int i8, C5130d0 c5130d0, C5130d0 c5130d02, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3) {
        this.f22823n = list;
        this.f22825p = c9186v3;
        this.f22824o = i8;
        this.f22826q = c5130d0;
        this.f22827r = c5130d02;
        this.f22828s = interfaceC5122Z;
        this.f22829t = interfaceC5122Z2;
        this.f22830u = interfaceC5122Z3;
    }
}
