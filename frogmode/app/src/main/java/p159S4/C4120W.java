package p159S4;

import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import com.anilili.data.model.Media;
import p041E6.C0900B;
import p129P.AbstractC3487a;
import p129P.AbstractC3488b;
import p129P.AbstractC3489c;
import p137Q0.C3617M;
import p162T.AbstractC4237E3;
import p162T.AbstractC4239F0;
import p162T.AbstractC4277M3;
import p162T.C4272L3;
import p180V0.C4871t;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p188W.C5155q;
import p295i0.C7735n;
import p359p0.C10548x;

/* renamed from: S4.W */
/* loaded from: classes3.dex */
public final class C4120W implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f15209m;

    /* renamed from: n */
    public final /* synthetic */ Media f15210n;

    public /* synthetic */ C4120W(int i8, Media media) {
        this.f15209m = i8;
        this.f15210n = media;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f15209m) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    AbstractC3489c.m6469l(this.f15210n.getTitle().getPreferred(), C3617M.m6723a(((C4272L3) c5155q.m8530l(AbstractC4277M3.f16205a)).f16146g, 0L, 0L, C4871t.f19476w, null, 0L, null, null, 0, 0L, null, 16777211), 3, null, 0L, AbstractC3488b.m6368I(15), 0L, c5155q, 196992, 88);
                }
                break;
            case 1:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    AbstractC4239F0.m7398b(AbstractC3487a.m6312Q(), AbstractC5147m.m8427F("Watch ", this.f15210n.getTitle().getPreferred()), null, 0L, c5155q2, 0, 12);
                }
                break;
            case 2:
                C5155q c5155q3 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    AbstractC4239F0.m7398b(AbstractC3487a.m6312Q(), AbstractC5147m.m8427F("Watch ", this.f15210n.getTitle().getPreferred()), null, 0L, c5155q3, 0, 12);
                }
                break;
            case 3:
                C5155q c5155q4 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q4.m8487E()) {
                    c5155q4.m8500S();
                } else {
                    AbstractC3489c.m6469l(this.f15210n.getTitle().getPreferred(), C3617M.m6723a((C3617M) c5155q4.m8530l(AbstractC4237E3.f15929a), 0L, AbstractC3488b.m6368I(30), C4871t.f19476w, null, 0L, null, null, 0, AbstractC3488b.m6368I(33), null, 16646137), 2, AbstractC6079e.m10225p(C7735n.f31624m, 560), C10548x.f44717e, AbstractC3488b.m6368I(22), 0L, c5155q4, 224640, 64);
                }
                break;
            default:
                C5155q c5155q5 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q5.m8487E()) {
                    c5155q5.m8500S();
                } else {
                    AbstractC3489c.m6469l(this.f15210n.getTitle().getPreferred(), C3617M.m6723a((C3617M) c5155q5.m8530l(AbstractC4237E3.f15929a), 0L, AbstractC3488b.m6368I(32), C4871t.f19476w, null, 0L, null, null, 0, AbstractC3488b.m6368I(34), null, 16646137), 2, AbstractC6075a.m10201l(C7735n.f31624m, 0.0f, 8, 0.0f, 0.0f, 13), C10548x.f44717e, AbstractC3488b.m6368I(21), 0L, c5155q5, 224640, 64);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
