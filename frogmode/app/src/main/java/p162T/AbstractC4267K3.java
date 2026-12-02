package p162T;

import p179V.AbstractC4815A;
import p179V.AbstractC4844y;
import p179V.AbstractC4845z;
import p188W.C5155q;
import p359p0.C10548x;

/* renamed from: T.K3 */
/* loaded from: classes.dex */
public abstract class AbstractC4267K3 {

    /* renamed from: a */
    public static final float f16092a = AbstractC4815A.f19078a;

    static {
        int i8 = AbstractC4845z.f19420a;
        int i9 = AbstractC4844y.f19419a;
    }

    /* renamed from: a */
    public static C4262J3 m7412a(long j8, C5155q c5155q) {
        long j9 = C10548x.f44721i;
        C4370i0 c4370i0 = (C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a);
        C4262J3 c4262j3 = c4370i0.f16762R;
        if (c4262j3 == null) {
            float f8 = AbstractC4815A.f19078a;
            C4262J3 c4262j32 = new C4262J3(AbstractC4380k0.m7492c(c4370i0, 35), AbstractC4380k0.m7492c(c4370i0, AbstractC4815A.f19082e), AbstractC4380k0.m7492c(c4370i0, AbstractC4815A.f19081d), AbstractC4380k0.m7492c(c4370i0, AbstractC4815A.f19079b), AbstractC4380k0.m7492c(c4370i0, AbstractC4815A.f19083f));
            c4370i0.f16762R = c4262j32;
            c4262j3 = c4262j32;
        }
        long j10 = j8 != 16 ? j8 : c4262j3.f16053a;
        long j11 = j9 != 16 ? j9 : c4262j3.f16054b;
        long j12 = j9 != 16 ? j9 : c4262j3.f16055c;
        long j13 = j9 != 16 ? j9 : c4262j3.f16056d;
        if (j9 == 16) {
            j9 = c4262j3.f16057e;
        }
        return new C4262J3(j10, j11, j12, j13, j9);
    }
}
