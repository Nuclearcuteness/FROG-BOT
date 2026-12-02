package p329l5;

import p009B0.C0283N;
import p041E6.C0900B;
import p129P.AbstractC3487a;
import p186V6.InterfaceC5042c;
import p188W.InterfaceC5122Z;
import p350o0.C10333c;

/* renamed from: l5.b8 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C9840b8 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f41861m;

    /* renamed from: n */
    public final /* synthetic */ C0283N f41862n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5122Z f41863o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5122Z f41864p;

    public /* synthetic */ C9840b8(C0283N c0283n, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, int i8) {
        this.f41861m = i8;
        this.f41862n = c0283n;
        this.f41863o = interfaceC5122Z;
        this.f41864p = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C10333c c10333c = (C10333c) obj;
        switch (this.f41861m) {
            case 0:
                ((InterfaceC5042c) this.f41863o.getValue()).mo350c(Float.valueOf(AbstractC3487a.m6300D(C10333c.m16533f(c10333c.f44133a) / ((int) (this.f41862n.f927I >> 32)), 0.0f, 1.0f)));
                ((InterfaceC5042c) this.f41864p.getValue()).mo350c(Boolean.FALSE);
                break;
            default:
                ((InterfaceC5042c) this.f41863o.getValue()).mo350c(Boolean.TRUE);
                ((InterfaceC5042c) this.f41864p.getValue()).mo350c(Float.valueOf(AbstractC3487a.m6300D(C10333c.m16533f(c10333c.f44133a) / ((int) (this.f41862n.f927I >> 32)), 0.0f, 1.0f)));
                break;
        }
        return C0900B.f3255a;
    }
}
