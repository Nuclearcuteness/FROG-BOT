package com.google.android.gms.internal.cast;

import p247c4.AbstractC6513v;

/* renamed from: com.google.android.gms.internal.cast.G1 */
/* loaded from: classes3.dex */
public final class C6595G1 extends AbstractC6513v {
    @Override // p247c4.AbstractC6513v
    /* renamed from: K */
    public final C6587E1 mo11432K(AbstractC6611K1 abstractC6611K1) {
        C6587E1 c6587e1;
        C6587E1 c6587e12 = C6587E1.f26762d;
        synchronized (abstractC6611K1) {
            c6587e1 = abstractC6611K1.f26847n;
            if (c6587e1 != c6587e12) {
                abstractC6611K1.f26847n = c6587e12;
            }
        }
        return c6587e1;
    }

    @Override // p247c4.AbstractC6513v
    /* renamed from: L */
    public final C6607J1 mo11433L(AbstractC6611K1 abstractC6611K1) {
        C6607J1 c6607j1;
        C6607J1 c6607j12 = C6607J1.f26834c;
        synchronized (abstractC6611K1) {
            c6607j1 = abstractC6611K1.f26848o;
            if (c6607j1 != c6607j12) {
                abstractC6611K1.f26848o = c6607j12;
            }
        }
        return c6607j1;
    }

    @Override // p247c4.AbstractC6513v
    /* renamed from: M */
    public final void mo11434M(C6607J1 c6607j1, C6607J1 c6607j12) {
        c6607j1.f26836b = c6607j12;
    }

    @Override // p247c4.AbstractC6513v
    /* renamed from: N */
    public final void mo11435N(C6607J1 c6607j1, Thread thread) {
        c6607j1.f26835a = thread;
    }

    @Override // p247c4.AbstractC6513v
    /* renamed from: O */
    public final boolean mo11436O(AbstractC6611K1 abstractC6611K1, C6587E1 c6587e1, C6587E1 c6587e12) {
        synchronized (abstractC6611K1) {
            try {
                if (abstractC6611K1.f26847n != c6587e1) {
                    return false;
                }
                abstractC6611K1.f26847n = c6587e12;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p247c4.AbstractC6513v
    /* renamed from: P */
    public final boolean mo11437P(AbstractC6611K1 abstractC6611K1, Object obj, Object obj2) {
        synchronized (abstractC6611K1) {
            try {
                if (abstractC6611K1.f26846m != obj) {
                    return false;
                }
                abstractC6611K1.f26846m = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p247c4.AbstractC6513v
    /* renamed from: Q */
    public final boolean mo11438Q(AbstractC6611K1 abstractC6611K1, C6607J1 c6607j1, C6607J1 c6607j12) {
        synchronized (abstractC6611K1) {
            try {
                if (abstractC6611K1.f26848o != c6607j1) {
                    return false;
                }
                abstractC6611K1.f26848o = c6607j12;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
