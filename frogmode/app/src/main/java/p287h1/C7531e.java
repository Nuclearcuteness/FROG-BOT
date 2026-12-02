package p287h1;

import p129P.AbstractC3488b;

/* renamed from: h1.e */
/* loaded from: classes3.dex */
public final class C7531e extends AbstractC3488b {
    @Override // p129P.AbstractC3488b
    /* renamed from: W */
    public final void mo6414W(C7532f c7532f, C7532f c7532f2) {
        c7532f.f31012b = c7532f2;
    }

    @Override // p129P.AbstractC3488b
    /* renamed from: X */
    public final void mo6415X(C7532f c7532f, Thread thread) {
        c7532f.f31011a = thread;
    }

    @Override // p129P.AbstractC3488b
    /* renamed from: o */
    public final boolean mo6416o(AbstractC7533g abstractC7533g, C7529c c7529c, C7529c c7529c2) {
        synchronized (abstractC7533g) {
            try {
                if (abstractC7533g.f31018n != c7529c) {
                    return false;
                }
                abstractC7533g.f31018n = c7529c2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p129P.AbstractC3488b
    /* renamed from: p */
    public final boolean mo6417p(AbstractC7533g abstractC7533g, Object obj, Object obj2) {
        synchronized (abstractC7533g) {
            try {
                if (abstractC7533g.f31017m != obj) {
                    return false;
                }
                abstractC7533g.f31017m = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p129P.AbstractC3488b
    /* renamed from: q */
    public final boolean mo6418q(AbstractC7533g abstractC7533g, C7532f c7532f, C7532f c7532f2) {
        synchronized (abstractC7533g) {
            try {
                if (abstractC7533g.f31019o != c7532f) {
                    return false;
                }
                abstractC7533g.f31019o = c7532f2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
