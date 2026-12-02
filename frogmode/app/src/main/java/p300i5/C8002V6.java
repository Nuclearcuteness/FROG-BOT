package p300i5;

import android.content.Context;
import java.util.List;
import java.util.Set;
import p041E6.C0900B;
import p050F6.AbstractC1130L;
import p100L4.EnumC2932r;
import p100L4.EnumC2935s;
import p125O4.C3306O;
import p125O4.InterfaceC3294L;
import p150R4.C3946r3;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.C5130d0;
import p188W.InterfaceC5122Z;
import p260e.C6922j;
import p320k5.C9115N3;
import p320k5.C9186V3;
import p329l5.AbstractC9790W4;
import p395t2.AbstractC10980c;

/* renamed from: i5.V6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C8002V6 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f33556m = 1;

    /* renamed from: n */
    public final /* synthetic */ C5130d0 f33557n;

    /* renamed from: o */
    public final /* synthetic */ List f33558o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5122Z f33559p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5122Z f33560q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5122Z f33561r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f33562s;

    /* renamed from: t */
    public final /* synthetic */ Object f33563t;

    /* renamed from: u */
    public final /* synthetic */ Object f33564u;

    /* renamed from: v */
    public final /* synthetic */ Object f33565v;

    /* renamed from: w */
    public final /* synthetic */ Object f33566w;

    public /* synthetic */ C8002V6(C5130d0 c5130d0, List list, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, C5130d0 c5130d02, InterfaceC5122Z interfaceC5122Z3, InterfaceC5122Z interfaceC5122Z4, InterfaceC5122Z interfaceC5122Z5, InterfaceC5122Z interfaceC5122Z6, C5130d0 c5130d03) {
        this.f33557n = c5130d0;
        this.f33558o = list;
        this.f33559p = interfaceC5122Z;
        this.f33560q = interfaceC5122Z2;
        this.f33563t = c5130d02;
        this.f33561r = interfaceC5122Z3;
        this.f33562s = interfaceC5122Z4;
        this.f33564u = interfaceC5122Z5;
        this.f33565v = interfaceC5122Z6;
        this.f33566w = c5130d03;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        C0900B c0900b = C0900B.f3255a;
        Object obj = this.f33566w;
        Object obj2 = this.f33565v;
        Object obj3 = this.f33564u;
        InterfaceC5122Z interfaceC5122Z = this.f33562s;
        InterfaceC5122Z interfaceC5122Z2 = this.f33561r;
        Object obj4 = this.f33563t;
        InterfaceC5122Z interfaceC5122Z3 = this.f33560q;
        InterfaceC5122Z interfaceC5122Z4 = this.f33559p;
        C5130d0 c5130d0 = this.f33557n;
        switch (this.f33556m) {
            case 0:
                EnumC2935s enumC2935s = (EnumC2935s) interfaceC5122Z4.getValue();
                EnumC2932r enumC2932r = (EnumC2932r) interfaceC5122Z3.getValue();
                boolean z8 = c5130d0.m8389f() > 1;
                int m8389f = c5130d0.m8389f();
                List list = this.f33558o;
                int size = list.size();
                int i8 = m8389f > size ? size : m8389f;
                interfaceC5122Z2.setValue(Boolean.FALSE);
                C3946r3 c3946r3 = new C3946r3(z8, list, (InterfaceC5044e) obj2, i8, enumC2935s, (InterfaceC5044e) obj, enumC2932r);
                if (!z8 && enumC2932r.m5223c()) {
                    Context context = (Context) obj4;
                    InterfaceC3294L m5880b = C3306O.f11891a.m5880b(context);
                    if (C3306O.m5871i(m5880b) && !C3306O.m5868e(context, m5880b)) {
                        interfaceC5122Z.setValue(c3946r3);
                        ((C6922j) obj3).m12217t0("android.permission.WRITE_EXTERNAL_STORAGE");
                        break;
                    }
                }
                c3946r3.mo15a();
                break;
            default:
                Set set = AbstractC9790W4.f41535a;
                int m8389f2 = c5130d0.m8389f();
                if (m8389f2 >= 0) {
                    List list2 = this.f33558o;
                    if (m8389f2 < list2.size()) {
                        C9115N3 c9115n3 = C9115N3.f38260a;
                        C9115N3.m15244p((C9186V3) list2.get(m8389f2), false, 4);
                        c5130d0.m8390g(m8389f2);
                        interfaceC5122Z4.setValue(AbstractC1130L.m2240S((Set) interfaceC5122Z4.getValue(), Integer.valueOf(m8389f2)));
                        interfaceC5122Z3.setValue(null);
                        ((C5130d0) obj4).m8390g(0);
                        interfaceC5122Z2.setValue(null);
                        interfaceC5122Z.setValue(Boolean.FALSE);
                        ((InterfaceC5122Z) obj3).setValue(null);
                        AbstractC9790W4.m15978c((InterfaceC5122Z) obj2, false);
                        AbstractC10980c.m17936r((C5130d0) obj, 1);
                        break;
                    }
                }
                break;
        }
        return c0900b;
    }

    public /* synthetic */ C8002V6(List list, Context context, C6922j c6922j, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, C5130d0 c5130d0, InterfaceC5122Z interfaceC5122Z3, InterfaceC5044e interfaceC5044e, InterfaceC5044e interfaceC5044e2, InterfaceC5122Z interfaceC5122Z4) {
        this.f33558o = list;
        this.f33563t = context;
        this.f33564u = c6922j;
        this.f33559p = interfaceC5122Z;
        this.f33560q = interfaceC5122Z2;
        this.f33557n = c5130d0;
        this.f33561r = interfaceC5122Z3;
        this.f33565v = interfaceC5044e;
        this.f33566w = interfaceC5044e2;
        this.f33562s = interfaceC5122Z4;
    }
}
