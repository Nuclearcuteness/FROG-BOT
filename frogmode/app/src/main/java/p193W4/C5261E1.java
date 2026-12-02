package p193W4;

import java.util.List;
import p041E6.C0900B;
import p041E6.C0917p;
import p129P.AbstractC3487a;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.InterfaceC5122Z;

/* renamed from: W4.E1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C5261E1 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f21216m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5122Z f21217n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5122Z f21218o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5122Z f21219p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5122Z f21220q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5122Z f21221r;

    public /* synthetic */ C5261E1(InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC5122Z interfaceC5122Z4, InterfaceC5122Z interfaceC5122Z5, int i8) {
        this.f21216m = i8;
        this.f21217n = interfaceC5122Z;
        this.f21218o = interfaceC5122Z2;
        this.f21219p = interfaceC5122Z3;
        this.f21220q = interfaceC5122Z4;
        this.f21221r = interfaceC5122Z5;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5122Z interfaceC5122Z = this.f21221r;
        InterfaceC5122Z interfaceC5122Z2 = this.f21220q;
        InterfaceC5122Z interfaceC5122Z3 = this.f21219p;
        InterfaceC5122Z interfaceC5122Z4 = this.f21218o;
        InterfaceC5122Z interfaceC5122Z5 = this.f21217n;
        switch (this.f21216m) {
            case 0:
                int i8 = AbstractC5343e2.f21676c;
                C5379n2 c5379n2 = (C5379n2) interfaceC5122Z5.getValue();
                C5359i2 c5359i2 = (C5359i2) interfaceC5122Z4.getValue();
                C5411w c5411w = (C5411w) interfaceC5122Z3.getValue();
                if (c5379n2 != null && c5359i2 != null && c5411w != null && !((List) interfaceC5122Z2.getValue()).isEmpty()) {
                    interfaceC5122Z.setValue(new C0917p(c5379n2, c5359i2, c5411w));
                    break;
                }
                break;
            default:
                Float f8 = (Float) interfaceC5122Z5.getValue();
                if (f8 != null) {
                    ((InterfaceC5042c) interfaceC5122Z3.getValue()).mo350c(Long.valueOf(AbstractC3487a.m6303G((long) (f8.floatValue() * ((Number) interfaceC5122Z4.getValue()).longValue()), 0L, ((Number) interfaceC5122Z4.getValue()).longValue())));
                    ((InterfaceC5040a) interfaceC5122Z2.getValue()).mo15a();
                }
                interfaceC5122Z5.setValue(null);
                ((InterfaceC5042c) interfaceC5122Z.getValue()).mo350c(null);
                break;
        }
        return c0900b;
    }
}
