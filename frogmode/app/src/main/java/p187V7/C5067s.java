package p187V7;

import android.support.v4.media.session.C6062z;
import p178U7.AbstractC4814i;
import p178U7.C4806a;
import p196W7.C5472G;

/* renamed from: V7.s */
/* loaded from: classes3.dex */
public class C5067s extends C6062z {

    /* renamed from: s */
    public boolean f20505s;

    /* renamed from: i0 */
    public static boolean m8303i0(AbstractC5065q abstractC5065q) {
        return (abstractC5065q instanceof C5072x) && AbstractC4814i.m7974g(((C5072x) abstractC5065q).m8279Q());
    }

    @Override // android.support.v4.media.session.C6062z
    /* renamed from: d */
    public final void mo8304d(C5060l c5060l, int i8) {
        if (m8309k0(c5060l)) {
            m10079M(i8);
        }
        c5060l.mo8239D((C4806a) this.f24122o, (C5055g) this.f24123p);
        if (c5060l.f20478p.m9048c(64)) {
            this.f20505s = true;
        }
    }

    @Override // android.support.v4.media.session.C6062z
    /* renamed from: e */
    public final void mo8305e(AbstractC5064p abstractC5064p, int i8) {
        if (m8309k0(abstractC5064p)) {
            m10079M(i8);
        }
        abstractC5064p.mo8239D((C4806a) this.f24122o, (C5055g) this.f24123p);
    }

    @Override // android.support.v4.media.session.C6062z
    /* renamed from: j */
    public final void mo8306j(C5060l c5060l, int i8) {
        AbstractC5065q m8296s = c5060l.m8296s();
        while (m8303i0(m8296s)) {
            m8296s = m8296s.m8300x();
        }
        if (m8309k0(m8296s)) {
            m10079M(i8);
        }
        c5060l.mo8265a0((C4806a) this.f24122o, (C5055g) this.f24123p);
        if (this.f20505s && c5060l.f20478p.m9048c(64)) {
            do {
                c5060l = c5060l.f20497m;
                if (c5060l == null) {
                    this.f20505s = false;
                    return;
                }
            } while (!c5060l.f20478p.m9055j());
        }
    }

    /* renamed from: j0 */
    public boolean m8307j0(AbstractC5065q abstractC5065q) {
        if (abstractC5065q == null || !(abstractC5065q instanceof C5060l)) {
            return false;
        }
        C5060l c5060l = (C5060l) abstractC5065q;
        if (c5060l.m8298v("br")) {
            return true;
        }
        C5472G c5472g = c5060l.f20478p;
        if (!c5472g.m9049d()) {
            if (!c5472g.m9051f()) {
                if (!(c5060l.f20497m instanceof C5056h)) {
                    C5060l m8263Y = c5060l.m8263Y();
                    for (int i8 = 0; i8 < 5 && m8263Y != null; i8++) {
                        C5472G c5472g2 = m8263Y.f20478p;
                        if (!c5472g2.m9049d() && c5472g2.m9051f()) {
                            m8263Y = m8263Y.m8299w();
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // android.support.v4.media.session.C6062z
    /* renamed from: k */
    public final void mo8308k(C5072x c5072x, int i8, int i9) {
        int i10 = 0;
        if (!this.f20505s) {
            int i11 = 4;
            if (m8307j0(c5072x.f20497m)) {
                AbstractC5065q m8285G = c5072x.m8285G();
                AbstractC5065q m8300x = c5072x.m8300x();
                if ((!(m8285G instanceof C5060l) || m8307j0(m8285G)) && (m8285G == null || (!(m8285G instanceof C5072x) && m8309k0(m8285G)))) {
                    i11 = 12;
                }
                if (m8300x != null && ((m8300x instanceof C5072x) || !m8309k0(m8300x))) {
                    while (m8303i0(m8300x)) {
                        m8300x = m8300x.m8300x();
                    }
                    if (!(m8300x instanceof C5072x) || !AbstractC4814i.m7977j(((AbstractC5064p) m8300x).m8279Q().codePointAt(0))) {
                        i10 = i11;
                    }
                }
                i10 = i11 | 16;
            } else {
                i10 = 4;
            }
            if (!AbstractC4814i.m7974g(c5072x.m8279Q()) && m8307j0(c5072x.f20497m) && m8309k0(c5072x)) {
                m10079M(i9);
            }
        }
        super.mo8308k(c5072x, i10, i9);
    }

    /* renamed from: k0 */
    public boolean m8309k0(AbstractC5065q abstractC5065q) {
        if (abstractC5065q != null && abstractC5065q != ((AbstractC5065q) this.f24121n) && !this.f20505s && !m8303i0(abstractC5065q)) {
            if (m8307j0(abstractC5065q)) {
                return true;
            }
            AbstractC5065q m8285G = abstractC5065q.m8285G();
            while (m8303i0(m8285G)) {
                m8285G = m8285G.m8285G();
            }
            if (m8307j0(m8285G)) {
                return true;
            }
            C5060l c5060l = abstractC5065q.f20497m;
            if (m8307j0(c5060l) && !c5060l.f20478p.m9048c(8)) {
                AbstractC5065q m8296s = c5060l.m8296s();
                int i8 = 0;
                while (true) {
                    if (i8 >= 5 || m8296s == null) {
                        break;
                    }
                    if (!(m8296s instanceof C5072x)) {
                        if (m8285G == null) {
                            return true;
                        }
                        if ((m8285G instanceof C5072x) || (!m8307j0(m8285G) && (m8285G instanceof C5060l))) {
                            break;
                        }
                        return true;
                    }
                    m8296s = m8296s.m8300x();
                    i8++;
                }
            }
        }
        return false;
    }
}
