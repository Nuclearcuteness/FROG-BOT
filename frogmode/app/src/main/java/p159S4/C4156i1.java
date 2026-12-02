package p159S4;

import p008B.AbstractC0203L;
import p041E6.C0900B;
import p121O0.AbstractC3234v;
import p121O0.C3223k;
import p186V6.InterfaceC5042c;
import p188W.C5130d0;
import p188W.InterfaceC5122Z;
import p193W4.AbstractC5343e2;
import p193W4.EnumC5375m2;
import p195W6.AbstractC5444k;
import p244c1.AbstractC6453h;
import p395t2.AbstractC10980c;

/* renamed from: S4.i1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4156i1 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f15449m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5122Z f15450n;

    /* renamed from: o */
    public final /* synthetic */ C5130d0 f15451o;

    public /* synthetic */ C4156i1(InterfaceC5122Z interfaceC5122Z, C5130d0 c5130d0, int i8) {
        this.f15449m = i8;
        this.f15450n = interfaceC5122Z;
        this.f15451o = c5130d0;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        boolean z8 = true;
        C0900B c0900b = C0900B.f3255a;
        C5130d0 c5130d0 = this.f15451o;
        InterfaceC5122Z interfaceC5122Z = this.f15450n;
        switch (this.f15449m) {
            case 0:
                int intValue = ((Integer) obj).intValue();
                interfaceC5122Z.setValue("");
                c5130d0.m8390g(intValue);
                return c0900b;
            case 1:
                EnumC5375m2 enumC5375m2 = (EnumC5375m2) obj;
                AbstractC5444k.m9028h(enumC5375m2, "it");
                int i8 = AbstractC5343e2.f21676c;
                interfaceC5122Z.setValue(enumC5375m2);
                c5130d0.m8390g(1);
                return c0900b;
            case 2:
                String str = (String) obj;
                String str2 = str != null ? str : "";
                int i9 = AbstractC5343e2.f21676c;
                interfaceC5122Z.setValue(str2);
                c5130d0.m8390g(1);
                return c0900b;
            case 3:
                Boolean bool = (Boolean) obj;
                if (bool.booleanValue() && ((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
                    z8 = false;
                } else {
                    interfaceC5122Z.setValue(bool);
                    AbstractC10980c.m17936r(c5130d0, 1);
                }
                return Boolean.valueOf(z8);
            default:
                C3223k c3223k = (C3223k) obj;
                AbstractC5444k.m9028h(c3223k, "$this$semantics");
                AbstractC3234v.m5640k(c3223k, AbstractC6453h.m11085e(interfaceC5122Z) ? "Thank you!" : AbstractC0203L.m511l(c5130d0.m8389f(), " of 3 taps"));
                return c0900b;
        }
    }
}
