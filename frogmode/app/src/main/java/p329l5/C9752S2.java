package p329l5;

import p041E6.C0900B;
import p162T.AbstractC4237E3;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p188W.C5155q;
import p320k5.EnumC9062H4;

/* renamed from: l5.S2 */
/* loaded from: classes3.dex */
public final class C9752S2 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f41249m;

    /* renamed from: n */
    public final /* synthetic */ EnumC9062H4 f41250n;

    public /* synthetic */ C9752S2(EnumC9062H4 enumC9062H4, int i8) {
        this.f41249m = i8;
        this.f41250n = enumC9062H4;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f41249m) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    AbstractC4237E3.m7395b(AbstractC5147m.m8443n("Clear ", this.f41250n.m15198a(), " library data?"), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41704c, c5155q, 0, 1572864, 65534);
                }
                break;
            default:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    AbstractC4237E3.m7395b(AbstractC5147m.m8443n("This clears saved titles, reading marks and recent searches for ", this.f41250n.m15198a(), "."), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41706e, c5155q2, 0, 1572864, 65534);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
