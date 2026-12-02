package p329l5;

import p041E6.C0900B;
import p137Q0.C3617M;
import p162T.AbstractC4237E3;
import p186V6.InterfaceC5044e;
import p188W.C5155q;
import p320k5.C9180U6;
import p320k5.C9402s0;
import p320k5.EnumC8999A4;

/* renamed from: l5.e0 */
/* loaded from: classes3.dex */
public final class C9862e0 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f41976m;

    /* renamed from: n */
    public final /* synthetic */ EnumC8999A4 f41977n;

    /* renamed from: o */
    public final /* synthetic */ C9402s0 f41978o;

    /* renamed from: p */
    public final /* synthetic */ C9180U6 f41979p;

    public /* synthetic */ C9862e0(EnumC8999A4 enumC8999A4, C9402s0 c9402s0, C9180U6 c9180u6, int i8) {
        this.f41976m = i8;
        this.f41977n = enumC8999A4;
        this.f41978o = c9402s0;
        this.f41979p = c9180u6;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f41976m) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    EnumC8999A4 enumC8999A4 = this.f41977n;
                    String str = enumC8999A4.f37681m;
                    C3617M c3617m = AbstractC9820Z7.f41707f;
                    EnumC8999A4 m15634d = this.f41978o.m15634d();
                    C9180U6 c9180u6 = this.f41979p;
                    AbstractC4237E3.m7395b(str, null, enumC8999A4 == m15634d ? c9180u6.f38620a : c9180u6.f38630k, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m, c5155q, 0, 1572864, 65530);
                }
                break;
            default:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    EnumC8999A4 enumC8999A42 = this.f41977n;
                    String str2 = enumC8999A42.f37681m;
                    C3617M c3617m2 = AbstractC9820Z7.f41707f;
                    EnumC8999A4 m15634d2 = this.f41978o.m15634d();
                    C9180U6 c9180u62 = this.f41979p;
                    AbstractC4237E3.m7395b(str2, null, enumC8999A42 == m15634d2 ? c9180u62.f38620a : c9180u62.f38630k, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m2, c5155q2, 0, 1572864, 65530);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
