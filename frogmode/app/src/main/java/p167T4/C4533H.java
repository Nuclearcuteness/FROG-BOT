package p167T4;

import androidx.compose.foundation.layout.AbstractC6079e;
import p041E6.C0900B;
import p162T.AbstractC4239F0;
import p186V6.InterfaceC5044e;
import p188W.C5155q;
import p282g5.AbstractC7504j;
import p282g5.AbstractC7506l;
import p295i0.C7735n;
import p359p0.AbstractC10513V;
import p359p0.C10548x;
import p408v0.C11428g;

/* renamed from: T4.H */
/* loaded from: classes3.dex */
public final class C4533H implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ boolean f17541m;

    /* renamed from: n */
    public final /* synthetic */ boolean f17542n;

    /* renamed from: o */
    public final /* synthetic */ boolean f17543o;

    /* renamed from: p */
    public final /* synthetic */ C11428g f17544p;

    public C4533H(boolean z8, boolean z9, boolean z10, C11428g c11428g) {
        this.f17541m = z8;
        this.f17542n = z9;
        this.f17543o = z10;
        this.f17544p = c11428g;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        long j8;
        C5155q c5155q = (C5155q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            boolean z8 = this.f17541m;
            boolean z9 = this.f17542n;
            if (z8 && !z9) {
                c5155q.m8506Y(-1596423394);
                c5155q.m8536q(false);
                j8 = AbstractC10513V.m16895e(4289232260L);
            } else if (z9) {
                c5155q.m8506Y(-1596421036);
                j8 = ((C10548x) c5155q.m8530l(AbstractC7506l.f30966a)).f44723a;
                c5155q.m8536q(false);
            } else if (this.f17543o) {
                c5155q.m8506Y(-1596419374);
                j8 = AbstractC7504j.m13029g(c5155q);
                c5155q.m8536q(false);
            } else {
                c5155q.m8506Y(-1596417870);
                j8 = AbstractC7504j.m13023a(c5155q).f30949b;
                c5155q.m8536q(false);
            }
            AbstractC4239F0.m7398b(this.f17544p, null, AbstractC6079e.m10221l(C7735n.f31624m, 18), j8, c5155q, 432, 0);
        }
        return C0900B.f3255a;
    }
}
