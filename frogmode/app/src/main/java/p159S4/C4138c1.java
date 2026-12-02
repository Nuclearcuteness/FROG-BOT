package p159S4;

import java.util.List;
import p000A.C0001b;
import p000A.C0015p;
import p000A.InterfaceC0011l;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p125O4.InterfaceC3408l;
import p188W.C5115V0;
import p188W.InterfaceC5122Z;
import p228a5.AbstractC5927D0;
import p320k5.C9089K4;
import p322k7.InterfaceC9519i;
import p329l5.AbstractC9778V1;
import p350o0.C10333c;

/* renamed from: S4.c1 */
/* loaded from: classes3.dex */
public final class C4138c1 implements InterfaceC9519i {

    /* renamed from: m */
    public final /* synthetic */ int f15316m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5122Z f15317n;

    public /* synthetic */ C4138c1(int i8, InterfaceC5122Z interfaceC5122Z) {
        this.f15316m = i8;
        this.f15317n = interfaceC5122Z;
    }

    @Override // p322k7.InterfaceC9519i
    /* renamed from: j */
    public final Object mo2j(Object obj, InterfaceC2717d interfaceC2717d) {
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5122Z interfaceC5122Z = this.f15317n;
        switch (this.f15316m) {
            case 0:
                interfaceC5122Z.setValue((InterfaceC3408l) obj);
                break;
            case 1:
                if (((InterfaceC0011l) obj) instanceof C0001b) {
                    List list = AbstractC5927D0.f23408a;
                    interfaceC5122Z.setValue(Boolean.TRUE);
                    break;
                }
                break;
            case 2:
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            case 3:
                InterfaceC0011l interfaceC0011l = (InterfaceC0011l) obj;
                if (interfaceC0011l instanceof C0015p) {
                    long j8 = ((C0015p) interfaceC0011l).f18a;
                    C5115V0 c5115v0 = AbstractC9778V1.f41423a;
                    interfaceC5122Z.setValue(new C10333c(j8));
                    break;
                }
                break;
            default:
                interfaceC5122Z.setValue((C9089K4) obj);
                break;
        }
        return c0900b;
    }
}
