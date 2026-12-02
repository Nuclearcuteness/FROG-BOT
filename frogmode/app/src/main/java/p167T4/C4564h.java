package p167T4;

import java.util.List;
import java.util.Set;
import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p188W.C5130d0;
import p195W6.AbstractC5444k;
import p244c1.C6457l;
import p300i5.AbstractC7979T1;
import p300i5.AbstractC8276x5;
import p320k5.C9243b5;
import p395t2.AbstractC10980c;

/* renamed from: T4.h */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4564h implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f17703m;

    /* renamed from: n */
    public final /* synthetic */ C5130d0 f17704n;

    public /* synthetic */ C4564h(C5130d0 c5130d0, int i8) {
        this.f17703m = i8;
        this.f17704n = c5130d0;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C0900B c0900b = C0900B.f3255a;
        C5130d0 c5130d0 = this.f17704n;
        switch (this.f17703m) {
            case 0:
                c5130d0.m8390g((int) (4294967295L & ((C6457l) obj).f25998a));
                return c0900b;
            case 1:
                C6457l c6457l = (C6457l) obj;
                if (c5130d0.m8389f() == 0) {
                    c5130d0.m8390g((int) (4294967295L & c6457l.f25998a));
                }
                return c0900b;
            case 2:
                c5130d0.m8390g((int) (4294967295L & ((C6457l) obj).f25998a));
                return c0900b;
            case 3:
                int intValue = ((Integer) obj).intValue();
                Set set = AbstractC7979T1.f33363a;
                c5130d0.m8390g(intValue);
                return c0900b;
            case 4:
                AbstractC10980c.m17936r(c5130d0, 1);
                return c0900b;
            case 5:
                AbstractC10980c.m17936r(c5130d0, 1);
                return c0900b;
            case 6:
                AbstractC10980c.m17936r(c5130d0, 1);
                return c0900b;
            case 7:
                int intValue2 = ((Integer) obj).intValue();
                List list = AbstractC8276x5.f35673a;
                c5130d0.m8390g(intValue2);
                return c0900b;
            case 8:
                c5130d0.m8390g(((Integer) obj).intValue());
                return c0900b;
            default:
                C9243b5 c9243b5 = (C9243b5) obj;
                AbstractC5444k.m9028h(c9243b5, "it");
                return c5130d0.m8389f() + ":" + c9243b5.f38964a;
        }
    }
}
