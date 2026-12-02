package p141Q4;

import p041E6.C0900B;
import p062H0.C1353I;
import p186V6.InterfaceC5042c;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p290h4.C7575f;
import p342n0.EnumC10262u;

/* renamed from: Q4.e */
/* loaded from: classes.dex */
public final /* synthetic */ class C3681e implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f13369m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5122Z f13370n;

    public /* synthetic */ C3681e(int i8, InterfaceC5122Z interfaceC5122Z) {
        this.f13369m = i8;
        this.f13370n = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f13369m) {
            case 0:
                EnumC10262u enumC10262u = (EnumC10262u) obj;
                AbstractC5444k.m9028h(enumC10262u, "it");
                this.f13370n.setValue(Boolean.valueOf(enumC10262u.m16368b() || enumC10262u.m16367a()));
                break;
            case 1:
                EnumC10262u enumC10262u2 = (EnumC10262u) obj;
                AbstractC5444k.m9028h(enumC10262u2, "it");
                this.f13370n.setValue(Boolean.valueOf(enumC10262u2.m16368b() || enumC10262u2.m16367a()));
                break;
            case 2:
                EnumC10262u enumC10262u3 = (EnumC10262u) obj;
                AbstractC5444k.m9028h(enumC10262u3, "it");
                this.f13370n.setValue(Boolean.valueOf(enumC10262u3.m16368b() || enumC10262u3.m16367a()));
                break;
            case 3:
                AbstractC5444k.m9028h((C7575f) obj, "it");
                this.f13370n.setValue(Boolean.TRUE);
                break;
            default:
                C1353I c1353i = (C1353I) obj;
                AbstractC5444k.m9028h(c1353i, "$this$drawWithContent");
                if (((Boolean) this.f13370n.getValue()).booleanValue()) {
                    c1353i.m2900a();
                }
                break;
        }
        return C0900B.f3255a;
    }
}
