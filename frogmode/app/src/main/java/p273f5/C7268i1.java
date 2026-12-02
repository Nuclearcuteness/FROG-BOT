package p273f5;

import androidx.compose.foundation.layout.AbstractC6079e;
import p041E6.C0900B;
import p162T.AbstractC4239F0;
import p186V6.InterfaceC5044e;
import p188W.C5155q;
import p222a.AbstractC5852a;
import p264e5.C6996i;
import p295i0.C7735n;
import p408v0.C11428g;

/* renamed from: f5.i1 */
/* loaded from: classes3.dex */
public final class C7268i1 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f29548m;

    /* renamed from: n */
    public final /* synthetic */ Object f29549n;

    /* renamed from: o */
    public final /* synthetic */ long f29550o;

    public /* synthetic */ C7268i1(Object obj, long j8, int i8) {
        this.f29548m = i8;
        this.f29549n = obj;
        this.f29550o = j8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f29548m) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    AbstractC4239F0.m7398b((C11428g) this.f29549n, null, AbstractC6079e.m10221l(C7735n.f31624m, 20), this.f29550o, c5155q, 432, 0);
                }
                break;
            case 1:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    AbstractC4239F0.m7398b((C11428g) this.f29549n, null, AbstractC6079e.m10221l(C7735n.f31624m, 22), this.f29550o, c5155q2, 432, 0);
                }
                break;
            default:
                C5155q c5155q3 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    AbstractC4239F0.m7398b(AbstractC5852a.m9687z(), "Delete " + ((C6996i) this.f29549n).f28179b, null, this.f29550o, c5155q3, 0, 4);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
