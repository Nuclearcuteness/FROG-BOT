package p300i5;

import p009B0.C0283N;
import p041E6.C0900B;
import p129P.AbstractC3487a;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.InterfaceC5122Z;
import p350o0.C10333c;

/* renamed from: i5.v3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C8254v3 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f35490m;

    /* renamed from: n */
    public final /* synthetic */ C0283N f35491n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5122Z f35492o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5122Z f35493p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5122Z f35494q;

    public /* synthetic */ C8254v3(C0283N c0283n, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, int i8) {
        this.f35490m = i8;
        this.f35491n = c0283n;
        this.f35492o = interfaceC5122Z;
        this.f35493p = interfaceC5122Z2;
        this.f35494q = interfaceC5122Z3;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5122Z interfaceC5122Z = this.f35494q;
        InterfaceC5122Z interfaceC5122Z2 = this.f35493p;
        C0283N c0283n = this.f35491n;
        InterfaceC5122Z interfaceC5122Z3 = this.f35492o;
        switch (this.f35490m) {
            case 0:
                float m16533f = C10333c.m16533f(((C10333c) obj).f44133a);
                float f8 = (int) (c0283n.f927I >> 32);
                long longValue = ((Number) interfaceC5122Z3.getValue()).longValue();
                long j8 = 0;
                if (f8 > 0.0f && longValue > 0) {
                    j8 = (long) (AbstractC3487a.m6300D(m16533f / f8, 0.0f, 1.0f) * longValue);
                }
                ((InterfaceC5042c) interfaceC5122Z2.getValue()).mo350c(Long.valueOf(AbstractC3487a.m6303G(j8, 0L, ((Number) interfaceC5122Z3.getValue()).longValue())));
                ((InterfaceC5040a) interfaceC5122Z.getValue()).mo15a();
                break;
            default:
                float f9 = AbstractC8197p6.f35031a;
                ((InterfaceC5040a) interfaceC5122Z3.getValue()).mo15a();
                interfaceC5122Z.setValue(Long.valueOf(AbstractC8197p6.m13789l(C10333c.m16533f(((C10333c) obj).f44133a), (int) (c0283n.f927I >> 32), ((Number) interfaceC5122Z2.getValue()).longValue())));
                break;
        }
        return c0900b;
    }
}
