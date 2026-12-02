package p167T4;

import androidx.compose.foundation.layout.AbstractC6079e;
import p041E6.C0900B;
import p085J7.AbstractC1965l;
import p162T.AbstractC4239F0;
import p162T.AbstractC4352e2;
import p186V6.InterfaceC5044e;
import p188W.C5155q;
import p282g5.AbstractC7506l;
import p295i0.C7735n;
import p359p0.C10548x;

/* renamed from: T4.I */
/* loaded from: classes3.dex */
public final class C4534I implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f17545m;

    /* renamed from: n */
    public final /* synthetic */ boolean f17546n;

    /* renamed from: o */
    public final /* synthetic */ boolean f17547o;

    public /* synthetic */ C4534I(int i8, boolean z8, boolean z9) {
        this.f17545m = i8;
        this.f17546n = z8;
        this.f17547o = z9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f17545m) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    C7735n c7735n = C7735n.f31624m;
                    if (this.f17546n) {
                        c5155q.m8506Y(-1389723844);
                        AbstractC4352e2.m7457b(2, 0, 390, 24, ((C10548x) c5155q.m8530l(AbstractC7506l.f30966a)).f44723a, 0L, c5155q, AbstractC6079e.m10221l(c7735n, 16));
                        c5155q.m8536q(false);
                    } else if (this.f17547o) {
                        c5155q.m8506Y(-1389501016);
                        AbstractC4239F0.m7398b(AbstractC1965l.m4121q(), "Current status", AbstractC6079e.m10221l(c7735n, 16), ((C10548x) c5155q.m8530l(AbstractC7506l.f30966a)).f44723a, c5155q, 432, 0);
                        c5155q.m8536q(false);
                    } else {
                        c5155q.m8506Y(-1389250722);
                        c5155q.m8536q(false);
                    }
                }
                break;
            default:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    AbstractC4554b0.m7600f(this.f17546n, null, this.f17547o, c5155q2, 0);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
