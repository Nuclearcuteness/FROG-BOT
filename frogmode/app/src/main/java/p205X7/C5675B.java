package p205X7;

import p187V7.AbstractC5065q;
import p187V7.C5060l;

/* renamed from: X7.B */
/* loaded from: classes3.dex */
public final class C5675B extends AbstractC5677D {
    @Override // p205X7.AbstractC5693p
    /* renamed from: c */
    public final int mo9469c() {
        return this.f22580a.mo9469c() + 2;
    }

    @Override // p205X7.AbstractC5677D
    /* renamed from: k */
    public final boolean mo9471k(C5060l c5060l, AbstractC5065q abstractC5065q) {
        AbstractC5065q abstractC5065q2;
        if (c5060l == abstractC5065q) {
            return false;
        }
        if (!this.f22581b) {
            abstractC5065q.getClass();
            while (true) {
                abstractC5065q = abstractC5065q.m8285G();
                if (abstractC5065q == null) {
                    abstractC5065q2 = null;
                    break;
                }
                if (abstractC5065q instanceof C5060l) {
                    abstractC5065q2 = (C5060l) abstractC5065q;
                    break;
                }
            }
        } else {
            abstractC5065q2 = abstractC5065q.m8285G();
        }
        return abstractC5065q2 != null && m9477l(c5060l, abstractC5065q2);
    }

    public final String toString() {
        return String.format("%s + ", this.f22580a);
    }
}
