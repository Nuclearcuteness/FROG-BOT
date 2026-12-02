package p205X7;

import p187V7.AbstractC5065q;
import p187V7.C5060l;

/* renamed from: X7.y */
/* loaded from: classes3.dex */
public final class C5702y extends AbstractC5677D {

    /* renamed from: d */
    public final /* synthetic */ int f22621d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5702y(AbstractC5693p abstractC5693p, int i8) {
        super(abstractC5693p);
        this.f22621d = i8;
    }

    @Override // p205X7.AbstractC5693p
    /* renamed from: c */
    public final int mo9469c() {
        switch (this.f22621d) {
        }
        return this.f22580a.mo9469c() + 2;
    }

    @Override // p205X7.AbstractC5677D
    /* renamed from: k */
    public final boolean mo9471k(C5060l c5060l, AbstractC5065q abstractC5065q) {
        switch (this.f22621d) {
            case 0:
                if (c5060l != abstractC5065q) {
                    for (C5060l mo8256F = abstractC5065q.mo8256F(); mo8256F != null; mo8256F = mo8256F.f20497m) {
                        if (m9477l(c5060l, mo8256F)) {
                            return true;
                        }
                        if (mo8256F != c5060l) {
                        }
                    }
                }
                return false;
            case 1:
                return this.f22580a.m9485f(c5060l, abstractC5065q);
            default:
                return !m9477l(c5060l, abstractC5065q);
        }
    }

    public final String toString() {
        AbstractC5693p abstractC5693p = this.f22580a;
        switch (this.f22621d) {
            case 0:
                return String.format("%s ", abstractC5693p);
            case 1:
                return String.format(":is(%s)", abstractC5693p);
            default:
                return String.format(":not(%s)", abstractC5693p);
        }
    }
}
