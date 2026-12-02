package p339m6;

import com.google.android.gms.internal.cast.AbstractC6773z;

/* renamed from: m6.f */
/* loaded from: classes3.dex */
public final class C10181f extends AbstractC6773z {
    @Override // com.google.android.gms.internal.cast.AbstractC6773z
    /* renamed from: k */
    public final boolean mo12099k(AbstractC10190o abstractC10190o, C10178c c10178c, C10178c c10178c2) {
        synchronized (abstractC10190o) {
            try {
                if (abstractC10190o.f43548n != c10178c) {
                    return false;
                }
                abstractC10190o.f43548n = c10178c2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6773z
    /* renamed from: l */
    public final boolean mo12100l(AbstractC10190o abstractC10190o, Object obj, Object obj2) {
        synchronized (abstractC10190o) {
            try {
                if (abstractC10190o.f43547m != obj) {
                    return false;
                }
                abstractC10190o.f43547m = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6773z
    /* renamed from: m */
    public final boolean mo12101m(AbstractC10190o abstractC10190o, C10189n c10189n, C10189n c10189n2) {
        synchronized (abstractC10190o) {
            try {
                if (abstractC10190o.f43549o != c10189n) {
                    return false;
                }
                abstractC10190o.f43549o = c10189n2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6773z
    /* renamed from: o */
    public final C10178c mo12102o(AbstractC10190o abstractC10190o) {
        C10178c c10178c;
        C10178c c10178c2 = C10178c.f43523d;
        synchronized (abstractC10190o) {
            c10178c = abstractC10190o.f43548n;
            if (c10178c != c10178c2) {
                abstractC10190o.f43548n = c10178c2;
            }
        }
        return c10178c;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6773z
    /* renamed from: p */
    public final C10189n mo12103p(AbstractC10190o abstractC10190o) {
        C10189n c10189n;
        C10189n c10189n2 = C10189n.f43540c;
        synchronized (abstractC10190o) {
            c10189n = abstractC10190o.f43549o;
            if (c10189n != c10189n2) {
                abstractC10190o.f43549o = c10189n2;
            }
        }
        return c10189n;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6773z
    /* renamed from: s */
    public final void mo12104s(C10189n c10189n, C10189n c10189n2) {
        c10189n.f43542b = c10189n2;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6773z
    /* renamed from: t */
    public final void mo12105t(C10189n c10189n, Thread thread) {
        c10189n.f43541a = thread;
    }
}
