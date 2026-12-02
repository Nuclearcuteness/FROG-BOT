package p329l5;

import androidx.compose.foundation.layout.AbstractC6079e;
import p041E6.C0900B;
import p129P.AbstractC3489c;
import p162T.AbstractC4237E3;
import p162T.AbstractC4239F0;
import p169T7.AbstractC4587d;
import p176U5.AbstractC4802a;
import p181V1.AbstractC4881d;
import p186V6.InterfaceC5044e;
import p188W.C5155q;
import p295i0.C7735n;
import p320k5.C9180U6;
import p442z0.AbstractC12295c;

/* renamed from: l5.o0 */
/* loaded from: classes3.dex */
public final class C9952o0 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f42576m;

    /* renamed from: n */
    public final /* synthetic */ C9180U6 f42577n;

    public /* synthetic */ C9952o0(int i8, C9180U6 c9180u6) {
        this.f42576m = i8;
        this.f42577n = c9180u6;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f42576m) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    AbstractC4239F0.m7398b(AbstractC4881d.m8117w(), "Dismiss update notice", null, this.f42577n.f38631l, c5155q, 48, 4);
                }
                break;
            case 1:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    AbstractC4239F0.m7398b(AbstractC4802a.m7949t(), "Previous track", null, this.f42577n.f38630k, c5155q2, 48, 4);
                }
                break;
            case 2:
                C5155q c5155q3 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    AbstractC4239F0.m7398b(AbstractC4587d.m7658t(), "Next track", null, this.f42577n.f38630k, c5155q3, 48, 4);
                }
                break;
            case 3:
                C5155q c5155q4 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q4.m8487E()) {
                    c5155q4.m8500S();
                } else {
                    AbstractC4237E3.m7395b("−", null, this.f42577n.f38630k, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41704c, c5155q4, 6, 1572864, 65530);
                }
                break;
            case 4:
                C5155q c5155q5 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q5.m8487E()) {
                    c5155q5.m8500S();
                } else {
                    AbstractC4237E3.m7395b("+", null, this.f42577n.f38630k, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41704c, c5155q5, 6, 1572864, 65530);
                }
                break;
            case 5:
                C5155q c5155q6 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q6.m8487E()) {
                    c5155q6.m8500S();
                } else {
                    AbstractC4237E3.m7395b("Go to page", null, this.f42577n.f38630k, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q6, 6, 0, 131066);
                }
                break;
            case 6:
                C5155q c5155q7 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q7.m8487E()) {
                    c5155q7.m8500S();
                } else {
                    AbstractC4239F0.m7398b(AbstractC3489c.m6446Z(), null, AbstractC6079e.m10221l(C7735n.f31624m, 22), this.f42577n.f38630k, c5155q7, 432, 0);
                }
                break;
            case 7:
                C5155q c5155q8 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q8.m8487E()) {
                    c5155q8.m8500S();
                } else {
                    AbstractC9778V1.m15945g(this.f42577n.f38630k, AbstractC6079e.m10221l(C7735n.f31624m, 20), c5155q8, 48);
                }
                break;
            default:
                C5155q c5155q9 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q9.m8487E()) {
                    c5155q9.m8500S();
                } else {
                    AbstractC4239F0.m7398b(AbstractC12295c.m19542s(), null, AbstractC6079e.m10221l(C7735n.f31624m, 22), this.f42577n.f38630k, c5155q9, 432, 0);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
