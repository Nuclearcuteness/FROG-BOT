package p333m0;

import p041E6.C0900B;
import p062H0.C1353I;
import p129P.AbstractC3487a;
import p129P.AbstractC3489c;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p244c1.C6454i;
import p244c1.C6457l;

/* renamed from: m0.d */
/* loaded from: classes3.dex */
public final class C10100d extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f43265n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5042c f43266o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C10100d(InterfaceC5042c interfaceC5042c, int i8) {
        super(1);
        this.f43265n = i8;
        this.f43266o = interfaceC5042c;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f43265n) {
            case 0:
                C1353I c1353i = (C1353I) obj;
                this.f43266o.mo350c(c1353i);
                c1353i.m2900a();
                return C0900B.f3255a;
            case 1:
                long j8 = ((C6457l) obj).f25998a;
                return new C6457l(AbstractC3487a.m6332g((int) (j8 >> 32), ((Number) this.f43266o.mo350c(Integer.valueOf((int) (j8 & 4294967295L)))).intValue()));
            case 2:
                long j9 = ((C6457l) obj).f25998a;
                return new C6457l(AbstractC3487a.m6332g((int) (j9 >> 32), ((Number) this.f43266o.mo350c(Integer.valueOf((int) (j9 & 4294967295L)))).intValue()));
            case 3:
                return new C6454i(AbstractC3489c.m6465j(((Number) this.f43266o.mo350c(Integer.valueOf((int) (((C6457l) obj).f25998a >> 32)))).intValue(), 0));
            case 4:
                return new C6454i(AbstractC3489c.m6465j(0, ((Number) this.f43266o.mo350c(Integer.valueOf((int) (((C6457l) obj).f25998a & 4294967295L)))).intValue()));
            case 5:
                return new C6454i(AbstractC3489c.m6465j(((Number) this.f43266o.mo350c(Integer.valueOf((int) (((C6457l) obj).f25998a >> 32)))).intValue(), 0));
            default:
                return new C6454i(AbstractC3489c.m6465j(0, ((Number) this.f43266o.mo350c(Integer.valueOf((int) (((C6457l) obj).f25998a & 4294967295L)))).intValue()));
        }
    }
}
