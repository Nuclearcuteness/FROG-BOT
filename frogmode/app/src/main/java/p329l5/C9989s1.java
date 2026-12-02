package p329l5;

import androidx.compose.foundation.layout.AbstractC6079e;
import p008B.AbstractC0203L;
import p041E6.C0900B;
import p085J7.AbstractC1957d;
import p162T.AbstractC4237E3;
import p162T.AbstractC4239F0;
import p186V6.InterfaceC5044e;
import p188W.C5155q;
import p295i0.C7735n;
import p320k5.C9180U6;
import p408v0.C11428g;

/* renamed from: l5.s1 */
/* loaded from: classes3.dex */
public final class C9989s1 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f42761m;

    /* renamed from: n */
    public final /* synthetic */ int f42762n;

    public /* synthetic */ C9989s1(int i8, int i9) {
        this.f42761m = i9;
        this.f42762n = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        long j8;
        switch (this.f42761m) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    int i8 = this.f42762n;
                    AbstractC4237E3.m7395b(i8 == 0 ? "Off" : AbstractC0203L.m511l(i8, " min"), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q, 0, 0, 131070);
                }
                break;
            default:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    C11428g m4089x = AbstractC1957d.m4089x();
                    if (this.f42762n > 0) {
                        c5155q2.m8506Y(722248102);
                        j8 = ((C9180U6) c5155q2.m8530l(AbstractC9778V1.f41423a)).f38620a;
                    } else {
                        c5155q2.m8506Y(722249156);
                        j8 = ((C9180U6) c5155q2.m8530l(AbstractC9778V1.f41423a)).f38630k;
                    }
                    c5155q2.m8536q(false);
                    AbstractC4239F0.m7398b(m4089x, null, AbstractC6079e.m10221l(C7735n.f31624m, 22), j8, c5155q2, 432, 0);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
