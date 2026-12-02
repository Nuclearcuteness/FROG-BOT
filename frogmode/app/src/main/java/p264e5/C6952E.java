package p264e5;

import androidx.compose.foundation.layout.AbstractC6079e;
import p041E6.C0900B;
import p162T.AbstractC4237E3;
import p162T.AbstractC4239F0;
import p181V1.AbstractC4881d;
import p186V6.InterfaceC5044e;
import p188W.C5155q;
import p295i0.C7735n;

/* renamed from: e5.E */
/* loaded from: classes3.dex */
public final class C6952E implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f27854m;

    /* renamed from: n */
    public final /* synthetic */ C6980a f27855n;

    public /* synthetic */ C6952E(C6980a c6980a, int i8) {
        this.f27854m = i8;
        this.f27855n = c6980a;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f27854m) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    AbstractC4237E3.m7395b(this.f27855n.f28032b, null, 0L, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, null, null, c5155q, 0, 3120, 120830);
                }
                break;
            default:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    AbstractC4239F0.m7398b(AbstractC4881d.m8117w(), "Remove " + this.f27855n.f28032b, AbstractC6079e.m10221l(C7735n.f31624m, 16), 0L, c5155q2, 384, 8);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
