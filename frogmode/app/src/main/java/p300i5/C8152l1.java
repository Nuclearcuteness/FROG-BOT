package p300i5;

import java.util.List;
import java.util.Set;
import p041E6.C0900B;
import p041E6.C0911j;
import p186V6.InterfaceC5040a;
import p188W.InterfaceC5122Z;

/* renamed from: i5.l1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C8152l1 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f34743m;

    /* renamed from: n */
    public final /* synthetic */ C0911j f34744n;

    /* renamed from: o */
    public final /* synthetic */ boolean f34745o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5122Z f34746p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5122Z f34747q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5122Z f34748r;

    public /* synthetic */ C8152l1(C0911j c0911j, boolean z8, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, int i8) {
        this.f34743m = i8;
        this.f34744n = c0911j;
        this.f34745o = z8;
        this.f34746p = interfaceC5122Z;
        this.f34747q = interfaceC5122Z2;
        this.f34748r = interfaceC5122Z3;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        boolean z8;
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5122Z interfaceC5122Z = this.f34748r;
        InterfaceC5122Z interfaceC5122Z2 = this.f34747q;
        boolean z9 = this.f34745o;
        InterfaceC5122Z interfaceC5122Z3 = this.f34746p;
        C0911j c0911j = this.f34744n;
        switch (this.f34743m) {
            case 0:
                z8 = c0911j != null;
                Set set = AbstractC7979T1.f33363a;
                interfaceC5122Z3.setValue(Boolean.valueOf(z8));
                interfaceC5122Z2.setValue(Boolean.valueOf(z9));
                if (c0911j == null) {
                    interfaceC5122Z.setValue(Boolean.FALSE);
                    break;
                }
                break;
            default:
                z8 = c0911j != null;
                List list = AbstractC8276x5.f35673a;
                interfaceC5122Z3.setValue(Boolean.valueOf(z8));
                interfaceC5122Z2.setValue(Boolean.valueOf(z9));
                if (c0911j == null) {
                    interfaceC5122Z.setValue(Boolean.FALSE);
                    break;
                }
                break;
        }
        return c0900b;
    }
}
