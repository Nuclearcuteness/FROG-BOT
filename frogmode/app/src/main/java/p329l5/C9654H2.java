package p329l5;

import com.anilili.data.model.Media;
import java.util.Set;
import p041E6.C0900B;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p159S4.C4077H0;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p320k5.C9071I4;
import p320k5.C9132P2;
import p320k5.C9181U7;

/* renamed from: l5.H2 */
/* loaded from: classes3.dex */
public final class C9654H2 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f40736m;

    /* renamed from: n */
    public final /* synthetic */ boolean f40737n;

    /* renamed from: o */
    public final /* synthetic */ Object f40738o;

    /* renamed from: p */
    public final /* synthetic */ Object f40739p;

    public /* synthetic */ C9654H2(boolean z8, Object obj, Object obj2, int i8) {
        this.f40736m = i8;
        this.f40737n = z8;
        this.f40738o = obj;
        this.f40739p = obj2;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f40736m) {
            case 0:
                C9181U7 c9181u7 = (C9181U7) this.f40738o;
                boolean z8 = this.f40737n;
                C9132P2 c9132p2 = (C9132P2) this.f40739p;
                C9071I4 c9071i4 = c9181u7.f38641c;
                if (z8) {
                    c9071i4.m15209h(AbstractC4759u.m7871M(Integer.valueOf(c9132p2.f38350a)));
                } else {
                    c9071i4.m15210i(AbstractC1130L.m2241T((Set) c9071i4.f38005m.getValue(), AbstractC1147p.m2337w1(AbstractC4759u.m7871M(Integer.valueOf(c9132p2.f38350a)))));
                }
                break;
            default:
                if (!this.f40737n) {
                    ((C4077H0) this.f40738o).m7250n(((Media) this.f40739p).getId());
                }
                break;
        }
        return C0900B.f3255a;
    }
}
