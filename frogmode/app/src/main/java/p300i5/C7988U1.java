package p300i5;

import android.util.SparseBooleanArray;
import p011B2.C0320d;
import p123O2.AbstractC3243d;
import p129P.AbstractC3489c;
import p172U1.C4676a0;
import p172U1.InterfaceC4684e0;
import p264e5.C6946B;
import p396t3.C11122w;

/* renamed from: i5.U1 */
/* loaded from: classes3.dex */
public final class C7988U1 extends AbstractC3243d {

    /* renamed from: o */
    public final boolean f33453o;

    /* renamed from: p */
    public final boolean f33454p;

    /* renamed from: q */
    public final C6946B f33455q;

    /* renamed from: r */
    public final C6946B f33456r;

    public C7988U1(C11122w c11122w, boolean z8, boolean z9, C6946B c6946b, C6946B c6946b2) {
        super(2, c11122w);
        this.f33453o = z8;
        this.f33454p = z9;
        this.f33455q = c6946b;
        this.f33456r = c6946b2;
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: B */
    public final C4676a0 mo6092B() {
        C4676a0 mo6092B = ((InterfaceC4684e0) this.f11719n).mo6092B();
        mo6092B.getClass();
        C0320d c0320d = new C0320d(5);
        c0320d.m813b(mo6092B.f18287a);
        int[] iArr = {9, 8, 7, 6};
        for (int i8 = 0; i8 < 4; i8++) {
            int i9 = iArr[i8];
            AbstractC3489c.m6426F(!c0320d.f1022n);
            ((SparseBooleanArray) c0320d.f1023o).delete(i9);
        }
        boolean z8 = this.f33453o;
        if (z8) {
            c0320d.m812a(9);
        }
        if (z8) {
            c0320d.m812a(8);
        }
        boolean z9 = this.f33454p;
        if (z9) {
            c0320d.m812a(7);
        }
        if (z9) {
            c0320d.m812a(6);
        }
        return new C4676a0(c0320d.m815d());
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: C0 */
    public final void mo5652C0() {
        if (this.f33453o) {
            this.f33455q.mo15a();
        }
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: G */
    public final void mo5659G() {
        if (this.f33453o) {
            this.f33455q.mo15a();
        }
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: K0 */
    public final void mo5668K0() {
        if (this.f33454p) {
            this.f33456r.mo15a();
        }
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: Q0 */
    public final boolean mo5680Q0(int i8) {
        switch (i8) {
            case 6:
            case 7:
                return this.f33454p;
            case 8:
            case 9:
                return this.f33453o;
            default:
                return ((InterfaceC4684e0) this.f11719n).mo5680Q0(i8);
        }
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: U */
    public final void mo5687U() {
        if (this.f33454p) {
            this.f33456r.mo15a();
        }
    }
}
