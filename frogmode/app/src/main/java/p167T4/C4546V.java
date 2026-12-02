package p167T4;

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.List;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p070I0.C1655x0;
import p070I0.InterfaceC1599e1;
import p100L4.C2880c2;
import p125O4.C3356a2;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.InterfaceC5122Z;
import p193W4.AbstractC5347f2;
import p195W6.AbstractC5444k;
import p264e5.C6961I0;
import p271f3.AbstractC7166j;
import p304j$.time.format.DateTimeFormatter;
import p320k5.C9011B7;
import p320k5.C9181U7;
import p320k5.EnumC9062H4;
import p322k7.C9528m0;
import p329l5.AbstractC9802X7;
import p342n0.InterfaceC10248g;

/* renamed from: T4.V */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4546V implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f17626m;

    /* renamed from: n */
    public final /* synthetic */ boolean f17627n;

    /* renamed from: o */
    public final /* synthetic */ Object f17628o;

    /* renamed from: p */
    public final /* synthetic */ Object f17629p;

    /* renamed from: q */
    public final /* synthetic */ Object f17630q;

    public /* synthetic */ C4546V(InterfaceC5042c interfaceC5042c, boolean z8, List list, String str) {
        this.f17626m = 3;
        this.f17629p = interfaceC5042c;
        this.f17627n = z8;
        this.f17630q = list;
        this.f17628o = str;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        SharedPreferences.Editor edit;
        SharedPreferences.Editor putBoolean;
        ArrayList m2318d1;
        C0900B c0900b = C0900B.f3255a;
        Object obj = this.f17628o;
        boolean z8 = this.f17627n;
        Object obj2 = this.f17629p;
        Object obj3 = this.f17630q;
        switch (this.f17626m) {
            case 0:
                ((InterfaceC5042c) obj2).mo350c(obj3);
                if (z8) {
                    ((InterfaceC5040a) obj).mo15a();
                    break;
                }
                break;
            case 1:
                if (z8) {
                    ((InterfaceC5040a) obj).mo15a();
                    break;
                } else if (((C3356a2) obj2).m5994f()) {
                    ((InterfaceC5040a) obj3).mo15a();
                    break;
                }
                break;
            case 2:
                if (!z8) {
                    InterfaceC1599e1 interfaceC1599e1 = (InterfaceC1599e1) obj2;
                    if (interfaceC1599e1 != null) {
                        ((C1655x0) interfaceC1599e1).m3563a();
                    }
                    AbstractC7166j.m12510d((InterfaceC10248g) obj3);
                }
                boolean z9 = !z8;
                if (((C6961I0) obj).f27922b) {
                    SharedPreferences sharedPreferences = AbstractC5347f2.f21702a;
                    Boolean valueOf = Boolean.valueOf(z9);
                    C9528m0 c9528m0 = AbstractC5347f2.f21705d;
                    c9528m0.getClass();
                    c9528m0.m15773k(null, valueOf);
                    SharedPreferences sharedPreferences2 = AbstractC5347f2.f21702a;
                    if (sharedPreferences2 != null && (edit = sharedPreferences2.edit()) != null && (putBoolean = edit.putBoolean("header_collapsed", z9)) != null) {
                        putBoolean.apply();
                        break;
                    }
                } else {
                    C2880c2 c2880c2 = C2880c2.f10210a;
                    C2880c2.m5159d0(C2880c2.f10169R3, z9, C2880c2.f10172S1);
                    break;
                }
                break;
            case 3:
                String str = (String) obj;
                List list = (List) obj3;
                if (z8) {
                    m2318d1 = new ArrayList();
                    for (Object obj4 : list) {
                        if (!AbstractC5444k.m9023c((String) obj4, str)) {
                            m2318d1.add(obj4);
                        }
                    }
                } else {
                    m2318d1 = AbstractC1147p.m2318d1(list, str);
                }
                ((InterfaceC5042c) obj2).mo350c(m2318d1);
                break;
            default:
                C9181U7 c9181u7 = (C9181U7) obj3;
                String str2 = (String) obj2;
                if (str2 != null) {
                    c9181u7.m15318o(new C9011B7(str2));
                    break;
                } else if (!z8) {
                    DateTimeFormatter dateTimeFormatter = AbstractC9802X7.f41586a;
                    InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) obj;
                    c9181u7.m15326w((String) interfaceC5122Z.getValue());
                    c9181u7.f38641c.m15203b((String) interfaceC5122Z.getValue(), c9181u7.f38639a == EnumC9062H4.f37942w ? C9181U7.m15304a(c9181u7) : null);
                    break;
                }
                break;
        }
        return c0900b;
    }

    public /* synthetic */ C4546V(Object obj, Object obj2, boolean z8, Object obj3, int i8) {
        this.f17626m = i8;
        this.f17629p = obj;
        this.f17630q = obj2;
        this.f17627n = z8;
        this.f17628o = obj3;
    }

    public /* synthetic */ C4546V(boolean z8, InterfaceC1599e1 interfaceC1599e1, InterfaceC10248g interfaceC10248g, C6961I0 c6961i0) {
        this.f17626m = 2;
        this.f17627n = z8;
        this.f17629p = interfaceC1599e1;
        this.f17630q = interfaceC10248g;
        this.f17628o = c6961i0;
    }

    public /* synthetic */ C4546V(boolean z8, InterfaceC5040a interfaceC5040a, C3356a2 c3356a2, InterfaceC5040a interfaceC5040a2) {
        this.f17626m = 1;
        this.f17627n = z8;
        this.f17628o = interfaceC5040a;
        this.f17629p = c3356a2;
        this.f17630q = interfaceC5040a2;
    }
}
