package p205X7;

import p187V7.AbstractC5064p;
import p187V7.AbstractC5065q;
import p187V7.C5060l;

/* renamed from: X7.p */
/* loaded from: classes3.dex */
public abstract class AbstractC5693p {
    /* renamed from: c */
    public int mo9469c() {
        return 5;
    }

    /* renamed from: d */
    public abstract boolean mo9474d(C5060l c5060l, C5060l c5060l2);

    /* renamed from: e */
    public boolean mo9475e(C5060l c5060l, AbstractC5064p abstractC5064p) {
        return false;
    }

    /* renamed from: f */
    public final boolean m9485f(C5060l c5060l, AbstractC5065q abstractC5065q) {
        if (abstractC5065q instanceof C5060l) {
            return mo9474d(c5060l, (C5060l) abstractC5065q);
        }
        if ((abstractC5065q instanceof AbstractC5064p) && mo9476h()) {
            return mo9475e(c5060l, (AbstractC5064p) abstractC5065q);
        }
        return false;
    }

    /* renamed from: h */
    public boolean mo9476h() {
        return false;
    }

    /* renamed from: g */
    public void mo9470g() {
    }
}
