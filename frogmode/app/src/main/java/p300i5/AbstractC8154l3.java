package p300i5;

import p129P.AbstractC3488b;
import p188W.C5115V0;
import p239b5.C6365P;

/* renamed from: i5.l3 */
/* loaded from: classes3.dex */
public abstract class AbstractC8154l3 {

    /* renamed from: a */
    public static final C5115V0 f34756a = new C5115V0(new C6365P(12));

    /* renamed from: a */
    public static final C8144k3 m13772a(int i8, int i9) {
        boolean z8 = i9 < 300;
        if (i8 >= 1400) {
            float f8 = 34;
            return new C8144k3(28, 26, f8, 74, 36, 6, f8, AbstractC3488b.m6368I(15), AbstractC3488b.m6368I(24), 32, true, z8);
        }
        if (i8 >= 900) {
            return new C8144k3(22, 24, 26, 64, 31, 5, 30, AbstractC3488b.m6368I(14), AbstractC3488b.m6368I(21), 28, true, z8);
        }
        if (i8 >= 500) {
            float f9 = 16;
            return new C8144k3(f9, z8 ? 8 : 24, f9, 54, 26, 4, 28, AbstractC3488b.m6368I(13), AbstractC3488b.m6368I(18), 24, false, z8);
        }
        float f10 = 8;
        return new C8144k3(f10, z8 ? f10 : 20, f10, 48, 23, 4, 26, AbstractC3488b.m6368I(12), AbstractC3488b.m6368I(16), 16, false, z8);
    }
}
