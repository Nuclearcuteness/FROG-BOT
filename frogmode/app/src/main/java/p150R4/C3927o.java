package p150R4;

import java.util.Iterator;
import java.util.List;
import p039E4.C0799B;
import p039E4.C0827c;
import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p228a5.AbstractC5927D0;
import p342n0.EnumC10262u;

/* renamed from: R4.o */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3927o implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f14361m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5042c f14362n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5122Z f14363o;

    public /* synthetic */ C3927o(int i8, InterfaceC5042c interfaceC5042c, InterfaceC5122Z interfaceC5122Z) {
        this.f14361m = i8;
        this.f14362n = interfaceC5042c;
        this.f14363o = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        Object obj2;
        switch (this.f14361m) {
            case 0:
                String str = (String) obj;
                AbstractC5444k.m9028h(str, "name");
                Iterator it = ((List) this.f14363o.getValue()).iterator();
                while (true) {
                    if (it.hasNext()) {
                        obj2 = it.next();
                        if (AbstractC5444k.m9023c(((C0827c) obj2).f2971a, str)) {
                        }
                    } else {
                        obj2 = null;
                    }
                }
                C0827c c0827c = (C0827c) obj2;
                if (c0827c != null) {
                    this.f14362n.mo350c(c0827c);
                }
                break;
            case 1:
                EnumC10262u enumC10262u = (EnumC10262u) obj;
                AbstractC5444k.m9028h(enumC10262u, "it");
                this.f14363o.setValue(Boolean.valueOf(enumC10262u.m16368b()));
                this.f14362n.mo350c(Boolean.valueOf(enumC10262u.m16368b()));
                break;
            case 2:
                EnumC10262u enumC10262u2 = (EnumC10262u) obj;
                AbstractC5444k.m9028h(enumC10262u2, "it");
                this.f14363o.setValue(Boolean.valueOf(enumC10262u2.m16368b()));
                this.f14362n.mo350c(Boolean.valueOf(enumC10262u2.m16368b()));
                break;
            case 3:
                EnumC10262u enumC10262u3 = (EnumC10262u) obj;
                AbstractC5444k.m9028h(enumC10262u3, "it");
                this.f14363o.setValue(Boolean.valueOf(enumC10262u3.m16368b()));
                this.f14362n.mo350c(Boolean.valueOf(enumC10262u3.m16368b()));
                break;
            case 4:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                this.f14363o.setValue(bool);
                this.f14362n.mo350c(bool);
                break;
            case 5:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                this.f14363o.setValue(bool2);
                this.f14362n.mo350c(bool2);
                break;
            case 6:
                EnumC10262u enumC10262u4 = (EnumC10262u) obj;
                AbstractC5444k.m9028h(enumC10262u4, "it");
                this.f14363o.setValue(Boolean.valueOf(enumC10262u4.m16368b()));
                this.f14362n.mo350c(Boolean.valueOf(enumC10262u4.m16368b()));
                break;
            case 7:
                C0799B c0799b = (C0799B) obj;
                AbstractC5444k.m9028h(c0799b, "it");
                AbstractC5927D0.m9831u(this.f14363o, false);
                this.f14362n.mo350c(c0799b);
                break;
            case 8:
                C0799B c0799b2 = (C0799B) obj;
                AbstractC5444k.m9028h(c0799b2, "it");
                AbstractC5927D0.m9831u(this.f14363o, false);
                this.f14362n.mo350c(c0799b2);
                break;
            case 9:
                C0799B c0799b3 = (C0799B) obj;
                AbstractC5444k.m9028h(c0799b3, "it");
                AbstractC5927D0.m9831u(this.f14363o, false);
                this.f14362n.mo350c(c0799b3);
                break;
            default:
                String str2 = (String) obj;
                AbstractC5444k.m9028h(str2, "url");
                this.f14363o.setValue(Boolean.FALSE);
                this.f14362n.mo350c(str2);
                break;
        }
        return C0900B.f3255a;
    }
}
