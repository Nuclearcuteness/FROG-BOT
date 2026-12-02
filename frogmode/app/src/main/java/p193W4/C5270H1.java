package p193W4;

import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p188W.C5130d0;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p300i5.AbstractC8197p6;
import p342n0.EnumC10262u;

/* renamed from: W4.H1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C5270H1 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f21290m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5122Z f21291n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5122Z f21292o;

    /* renamed from: p */
    public final /* synthetic */ C5130d0 f21293p;

    public /* synthetic */ C5270H1(InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, C5130d0 c5130d0, int i8) {
        this.f21290m = i8;
        this.f21291n = interfaceC5122Z;
        this.f21292o = interfaceC5122Z2;
        this.f21293p = c5130d0;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C0900B c0900b = C0900B.f3255a;
        C5130d0 c5130d0 = this.f21293p;
        InterfaceC5122Z interfaceC5122Z = this.f21292o;
        InterfaceC5122Z interfaceC5122Z2 = this.f21291n;
        switch (this.f21290m) {
            case 0:
                EnumC5375m2 enumC5375m2 = (EnumC5375m2) obj;
                AbstractC5444k.m9028h(enumC5375m2, "it");
                int i8 = AbstractC5343e2.f21676c;
                interfaceC5122Z2.setValue(enumC5375m2);
                interfaceC5122Z.setValue(null);
                c5130d0.m8390g(1);
                break;
            default:
                EnumC10262u enumC10262u = (EnumC10262u) obj;
                AbstractC5444k.m9028h(enumC10262u, "state");
                if (!enumC10262u.m16368b()) {
                    interfaceC5122Z.setValue(null);
                    AbstractC8197p6.m13781d(c5130d0, 0);
                    break;
                } else {
                    interfaceC5122Z2.setValue("Seek");
                    break;
                }
        }
        return c0900b;
    }
}
