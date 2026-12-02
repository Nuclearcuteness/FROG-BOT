package p150R4;

import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.LayoutWeightElement;
import p008B.AbstractC0240l;
import p008B.AbstractC0261v0;
import p008B.C0265x0;
import p041E6.C0900B;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p129P.AbstractC3488b;
import p137Q0.C3617M;
import p141Q4.C3693q;
import p162T.AbstractC4237E3;
import p162T.AbstractC4239F0;
import p162T.AbstractC4277M3;
import p162T.AbstractC4380k0;
import p162T.AbstractC4425t0;
import p162T.C4272L3;
import p162T.C4370i0;
import p181V1.AbstractC4881d;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p282g5.AbstractC7504j;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p349o.AbstractC10303E;
import p359p0.C10548x;

/* renamed from: R4.f2 */
/* loaded from: classes3.dex */
public final class C3885f2 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f14145m;

    /* renamed from: n */
    public final /* synthetic */ C3693q f14146n;

    /* renamed from: o */
    public final /* synthetic */ String f14147o;

    public /* synthetic */ C3885f2(C3693q c3693q, String str, int i8) {
        this.f14145m = i8;
        this.f14146n = c3693q;
        this.f14147o = str;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f14145m) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    C7735n c7735n = C7735n.f31624m;
                    InterfaceC7738q m10198i = AbstractC6075a.m10198i(c7735n, 14, 10);
                    C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.m577h(6), C7723b.f31609w, c5155q, 54);
                    int i8 = c5155q.f20740P;
                    InterfaceC5142j0 m8533n = c5155q.m8533n();
                    InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10198i);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j = C1390k.f4891b;
                    c5155q.m8513c0();
                    if (c5155q.f20739O) {
                        c5155q.m8532m(c1388j);
                    } else {
                        c5155q.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m589b);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
                    C1386i c1386i = C1390k.f4896g;
                    if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i8))) {
                        AbstractC10303E.m16437A(i8, c5155q, i8, c1386i);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
                    C3617M c3617m = ((C4272L3) c5155q.m8530l(AbstractC4277M3.f16205a)).f16152m;
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero");
                    }
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f, false);
                    long j8 = ((C10548x) c5155q.m8530l(AbstractC4425t0.f17068a)).f44723a;
                    C3693q c3693q = this.f14146n;
                    AbstractC4237E3.m7395b(this.f14147o, layoutWeightElement, c3693q.m6864f(j8), 0L, null, null, 0L, null, 0L, 2, false, 1, 0, null, c3617m, c5155q, 0, 3120, 55288);
                    AbstractC4239F0.m7398b(AbstractC3488b.m6364E(), null, AbstractC6079e.m10221l(c7735n, 18), c3693q.m6864f(((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16786s), c5155q, 432, 0);
                    c5155q.m8536q(true);
                }
                return C0900B.f3255a;
            default:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    AbstractC4239F0.m7398b(AbstractC4881d.m8117w(), this.f14147o, AbstractC6079e.m10221l(C7735n.f31624m, 18), this.f14146n.m6864f(AbstractC7504j.m13023a(c5155q2).f30949b), c5155q2, 384, 0);
                }
                return C0900B.f3255a;
        }
    }
}
