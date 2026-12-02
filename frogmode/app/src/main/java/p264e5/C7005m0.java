package p264e5;

import java.util.List;
import java.util.Set;
import p008B.InterfaceC0262w;
import p041E6.C0900B;
import p050F6.AbstractC1130L;
import p100L4.EnumC2884d2;
import p141Q4.C3679c;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.InterfaceC5122Z;
import p266e7.AbstractC7049p;
import p329l5.AbstractC9674J4;
import p329l5.C9887g7;
import p342n0.C10257p;

/* renamed from: e5.m0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7005m0 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f28209m = 0;

    /* renamed from: n */
    public final /* synthetic */ boolean f28210n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5122Z f28211o;

    /* renamed from: p */
    public final /* synthetic */ Object f28212p;

    /* renamed from: q */
    public final /* synthetic */ Object f28213q;

    /* renamed from: r */
    public final /* synthetic */ Object f28214r;

    public /* synthetic */ C7005m0(C3679c c3679c, boolean z8, InterfaceC0262w interfaceC0262w, C10257p c10257p, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2) {
        this.f28212p = c3679c;
        this.f28210n = z8;
        this.f28213q = c10257p;
        this.f28211o = interfaceC5122Z;
        this.f28214r = interfaceC5122Z2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x008f, code lost:
    
        if ((r1 instanceof p041E6.C0913l) == false) goto L34;
     */
    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo15a() {
        Object m7903z;
        Object obj = C0900B.f3255a;
        Object obj2 = this.f28213q;
        Object obj3 = this.f28214r;
        boolean z8 = this.f28210n;
        Object obj4 = this.f28212p;
        InterfaceC5122Z interfaceC5122Z = this.f28211o;
        switch (this.f28209m) {
            case 0:
                C10257p c10257p = (C10257p) obj2;
                if (((C3679c) obj4).m6847i()) {
                    if (z8) {
                        try {
                            c10257p.m16366b();
                            m7903z = obj;
                        } catch (Throwable th) {
                            m7903z = AbstractC4759u.m7903z(th);
                        }
                        break;
                    }
                    float f8 = AbstractC7027x0.f28337a;
                    Boolean bool = Boolean.TRUE;
                    interfaceC5122Z.setValue(bool);
                    ((InterfaceC5122Z) obj3).setValue(bool);
                    break;
                }
                break;
            case 1:
                interfaceC5122Z.setValue(Boolean.TRUE);
                EnumC2884d2 enumC2884d2 = (EnumC2884d2) obj3;
                Set set = (Set) obj2;
                ((InterfaceC5042c) obj4).mo350c(z8 ? AbstractC1130L.m2240S(set, enumC2884d2) : AbstractC1130L.m2243V(set, enumC2884d2));
                break;
            default:
                List list = AbstractC9674J4.f40847a;
                boolean m12354c1 = AbstractC7049p.m12354c1((String) interfaceC5122Z.getValue());
                String str = ((C9887g7) obj4).f42159a;
                if (!m12354c1) {
                    InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) obj2;
                    interfaceC5122Z2.setValue(z8 ? AbstractC1130L.m2243V((Set) interfaceC5122Z2.getValue(), str) : AbstractC1130L.m2240S((Set) interfaceC5122Z2.getValue(), str));
                    break;
                } else {
                    InterfaceC5122Z interfaceC5122Z3 = (InterfaceC5122Z) obj3;
                    interfaceC5122Z3.setValue(z8 ? AbstractC1130L.m2240S((Set) interfaceC5122Z3.getValue(), str) : AbstractC1130L.m2243V((Set) interfaceC5122Z3.getValue(), str));
                    break;
                }
        }
        return obj;
    }

    public /* synthetic */ C7005m0(InterfaceC5042c interfaceC5042c, boolean z8, Set set, EnumC2884d2 enumC2884d2, InterfaceC5122Z interfaceC5122Z) {
        this.f28212p = interfaceC5042c;
        this.f28210n = z8;
        this.f28213q = set;
        this.f28214r = enumC2884d2;
        this.f28211o = interfaceC5122Z;
    }

    public /* synthetic */ C7005m0(boolean z8, C9887g7 c9887g7, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3) {
        this.f28210n = z8;
        this.f28212p = c9887g7;
        this.f28211o = interfaceC5122Z;
        this.f28214r = interfaceC5122Z2;
        this.f28213q = interfaceC5122Z3;
    }
}
