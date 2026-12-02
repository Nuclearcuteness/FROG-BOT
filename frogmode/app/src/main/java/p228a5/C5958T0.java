package p228a5;

import p041E6.C0911j;
import p100L4.C2792A;
import p186V6.InterfaceC5042c;
import p359p0.C10548x;

/* renamed from: a5.T0 */
/* loaded from: classes3.dex */
public final class C5958T0 implements InterfaceC5042c {

    /* renamed from: n */
    public static final C5958T0 f23591n = new C5958T0(0);

    /* renamed from: o */
    public static final C5958T0 f23592o = new C5958T0(1);

    /* renamed from: m */
    public final /* synthetic */ int f23593m;

    public /* synthetic */ C5958T0(int i8) {
        this.f23593m = i8;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f23593m) {
            case 0:
                long j8 = ((C10548x) obj).f44723a;
                return C2792A.m5114t(new C0911j[]{new C0911j(Float.valueOf(0.0f), new C10548x(j8)), new C0911j(Float.valueOf(0.36f), new C10548x(C10548x.m17061c(0.88f, j8))), new C0911j(Float.valueOf(0.7f), new C10548x(C10548x.m17061c(0.34f, j8))), new C0911j(Float.valueOf(1.0f), new C10548x(C10548x.m17061c(0.08f, j8)))}, 0.0f, 0.0f, 14);
            default:
                long j9 = ((C10548x) obj).f44723a;
                return C2792A.m5119z(new C0911j[]{new C0911j(Float.valueOf(0.0f), new C10548x(j9)), new C0911j(Float.valueOf(0.3f), new C10548x(C10548x.m17061c(0.25f, j9))), new C0911j(Float.valueOf(0.55f), new C10548x(C10548x.f44720h)), new C0911j(Float.valueOf(1.0f), new C10548x(j9))}, 0.0f, 0.0f, 14);
        }
    }
}
