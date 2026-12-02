package p205X7;

import p187V7.C5060l;

/* renamed from: X7.k */
/* loaded from: classes3.dex */
public final class C5688k extends AbstractC5693p {

    /* renamed from: a */
    public final int f22600a;

    /* renamed from: b */
    public final /* synthetic */ int f22601b;

    public C5688k(int i8, int i9) {
        this.f22601b = i9;
        this.f22600a = i8;
    }

    @Override // p205X7.AbstractC5693p
    /* renamed from: d */
    public final boolean mo9474d(C5060l c5060l, C5060l c5060l2) {
        switch (this.f22601b) {
            case 0:
                if (c5060l2.m8261W() == this.f22600a) {
                }
                break;
            case 1:
                if (c5060l2.m8261W() > this.f22600a) {
                }
                break;
            default:
                if (c5060l == c5060l2 || c5060l2.m8261W() >= this.f22600a) {
                }
                break;
        }
        return false;
    }

    public final String toString() {
        int i8 = this.f22600a;
        switch (this.f22601b) {
            case 0:
                return String.format(":eq(%d)", Integer.valueOf(i8));
            case 1:
                return String.format(":gt(%d)", Integer.valueOf(i8));
            default:
                return String.format(":lt(%d)", Integer.valueOf(i8));
        }
    }
}
