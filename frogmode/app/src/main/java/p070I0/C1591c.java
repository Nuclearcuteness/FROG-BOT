package p070I0;

import java.text.BreakIterator;
import p137Q0.C3613I;
import p195W6.AbstractC5444k;
import p235b1.EnumC6306h;

/* renamed from: I0.c */
/* loaded from: classes3.dex */
public final class C1591c extends AbstractC1588b {

    /* renamed from: e */
    public static C1591c f5611e;

    /* renamed from: f */
    public static C1591c f5612f;

    /* renamed from: g */
    public static C1591c f5613g;

    /* renamed from: c */
    public final /* synthetic */ int f5614c;

    /* renamed from: d */
    public Object f5615d;

    public /* synthetic */ C1591c(int i8) {
        this.f5614c = i8;
    }

    @Override // p070I0.AbstractC1588b
    /* renamed from: f */
    public final int[] mo3514f(int i8) {
        int i9;
        switch (this.f5614c) {
            case 0:
                int length = m3519k().length();
                if (length <= 0 || i8 >= length) {
                    return null;
                }
                if (i8 < 0) {
                    i8 = 0;
                }
                do {
                    BreakIterator breakIterator = (BreakIterator) this.f5615d;
                    if (breakIterator == null) {
                        AbstractC5444k.m9032l("impl");
                        throw null;
                    }
                    if (breakIterator.isBoundary(i8)) {
                        BreakIterator breakIterator2 = (BreakIterator) this.f5615d;
                        if (breakIterator2 == null) {
                            AbstractC5444k.m9032l("impl");
                            throw null;
                        }
                        int following = breakIterator2.following(i8);
                        if (following == -1) {
                            return null;
                        }
                        return m3518j(i8, following);
                    }
                    BreakIterator breakIterator3 = (BreakIterator) this.f5615d;
                    if (breakIterator3 == null) {
                        AbstractC5444k.m9032l("impl");
                        throw null;
                    }
                    i8 = breakIterator3.following(i8);
                } while (i8 != -1);
                return null;
            case 1:
                if (m3519k().length() <= 0 || i8 >= m3519k().length()) {
                    return null;
                }
                if (i8 < 0) {
                    i8 = 0;
                }
                while (!m3530s(i8) && (!m3530s(i8) || (i8 != 0 && m3530s(i8 - 1)))) {
                    BreakIterator breakIterator4 = (BreakIterator) this.f5615d;
                    if (breakIterator4 == null) {
                        AbstractC5444k.m9032l("impl");
                        throw null;
                    }
                    i8 = breakIterator4.following(i8);
                    if (i8 == -1) {
                        return null;
                    }
                }
                BreakIterator breakIterator5 = (BreakIterator) this.f5615d;
                if (breakIterator5 == null) {
                    AbstractC5444k.m9032l("impl");
                    throw null;
                }
                int following2 = breakIterator5.following(i8);
                if (following2 == -1 || !m3529r(following2)) {
                    return null;
                }
                return m3518j(i8, following2);
            default:
                if (m3519k().length() <= 0 || i8 >= m3519k().length()) {
                    return null;
                }
                EnumC6306h enumC6306h = EnumC6306h.f25488n;
                if (i8 < 0) {
                    C3613I c3613i = (C3613I) this.f5615d;
                    if (c3613i == null) {
                        AbstractC5444k.m9032l("layoutResult");
                        throw null;
                    }
                    i9 = c3613i.m6703f(0);
                } else {
                    C3613I c3613i2 = (C3613I) this.f5615d;
                    if (c3613i2 == null) {
                        AbstractC5444k.m9032l("layoutResult");
                        throw null;
                    }
                    int m6703f = c3613i2.m6703f(i8);
                    i9 = m3527p(m6703f, enumC6306h) == i8 ? m6703f : m6703f + 1;
                }
                C3613I c3613i3 = (C3613I) this.f5615d;
                if (c3613i3 == null) {
                    AbstractC5444k.m9032l("layoutResult");
                    throw null;
                }
                if (i9 >= c3613i3.f13106b.f13175f) {
                    return null;
                }
                return m3518j(m3527p(i9, enumC6306h), m3527p(i9, EnumC6306h.f25487m) + 1);
        }
    }

    @Override // p070I0.AbstractC1588b
    /* renamed from: l */
    public void mo3520l(String str) {
        switch (this.f5614c) {
            case 0:
                this.f5600a = str;
                BreakIterator breakIterator = (BreakIterator) this.f5615d;
                if (breakIterator != null) {
                    breakIterator.setText(str);
                    return;
                } else {
                    AbstractC5444k.m9032l("impl");
                    throw null;
                }
            case 1:
                this.f5600a = str;
                BreakIterator breakIterator2 = (BreakIterator) this.f5615d;
                if (breakIterator2 != null) {
                    breakIterator2.setText(str);
                    return;
                } else {
                    AbstractC5444k.m9032l("impl");
                    throw null;
                }
            default:
                super.mo3520l(str);
                return;
        }
    }

    @Override // p070I0.AbstractC1588b
    /* renamed from: n */
    public final int[] mo3522n(int i8) {
        int i9;
        switch (this.f5614c) {
            case 0:
                int length = m3519k().length();
                if (length <= 0 || i8 <= 0) {
                    return null;
                }
                if (i8 > length) {
                    i8 = length;
                }
                do {
                    BreakIterator breakIterator = (BreakIterator) this.f5615d;
                    if (breakIterator == null) {
                        AbstractC5444k.m9032l("impl");
                        throw null;
                    }
                    if (breakIterator.isBoundary(i8)) {
                        BreakIterator breakIterator2 = (BreakIterator) this.f5615d;
                        if (breakIterator2 == null) {
                            AbstractC5444k.m9032l("impl");
                            throw null;
                        }
                        int preceding = breakIterator2.preceding(i8);
                        if (preceding == -1) {
                            return null;
                        }
                        return m3518j(preceding, i8);
                    }
                    BreakIterator breakIterator3 = (BreakIterator) this.f5615d;
                    if (breakIterator3 == null) {
                        AbstractC5444k.m9032l("impl");
                        throw null;
                    }
                    i8 = breakIterator3.preceding(i8);
                } while (i8 != -1);
                return null;
            case 1:
                int length2 = m3519k().length();
                if (length2 <= 0 || i8 <= 0) {
                    return null;
                }
                if (i8 > length2) {
                    i8 = length2;
                }
                while (i8 > 0 && !m3530s(i8 - 1) && !m3529r(i8)) {
                    BreakIterator breakIterator4 = (BreakIterator) this.f5615d;
                    if (breakIterator4 == null) {
                        AbstractC5444k.m9032l("impl");
                        throw null;
                    }
                    i8 = breakIterator4.preceding(i8);
                    if (i8 == -1) {
                        return null;
                    }
                }
                BreakIterator breakIterator5 = (BreakIterator) this.f5615d;
                if (breakIterator5 == null) {
                    AbstractC5444k.m9032l("impl");
                    throw null;
                }
                int preceding2 = breakIterator5.preceding(i8);
                if (preceding2 == -1 || !m3530s(preceding2)) {
                    return null;
                }
                if (preceding2 == 0 || !m3530s(preceding2 - 1)) {
                    return m3518j(preceding2, i8);
                }
                return null;
            default:
                if (m3519k().length() <= 0 || i8 <= 0) {
                    return null;
                }
                int length3 = m3519k().length();
                EnumC6306h enumC6306h = EnumC6306h.f25487m;
                if (i8 > length3) {
                    C3613I c3613i = (C3613I) this.f5615d;
                    if (c3613i == null) {
                        AbstractC5444k.m9032l("layoutResult");
                        throw null;
                    }
                    i9 = c3613i.m6703f(m3519k().length());
                } else {
                    C3613I c3613i2 = (C3613I) this.f5615d;
                    if (c3613i2 == null) {
                        AbstractC5444k.m9032l("layoutResult");
                        throw null;
                    }
                    int m6703f = c3613i2.m6703f(i8);
                    i9 = m3527p(m6703f, enumC6306h) + 1 == i8 ? m6703f : m6703f - 1;
                }
                if (i9 < 0) {
                    return null;
                }
                return m3518j(m3527p(i9, EnumC6306h.f25488n), m3527p(i9, enumC6306h) + 1);
        }
    }

    /* renamed from: p */
    public int m3527p(int i8, EnumC6306h enumC6306h) {
        C3613I c3613i = (C3613I) this.f5615d;
        if (c3613i == null) {
            AbstractC5444k.m9032l("layoutResult");
            throw null;
        }
        int m6706i = c3613i.m6706i(i8);
        C3613I c3613i2 = (C3613I) this.f5615d;
        if (c3613i2 == null) {
            AbstractC5444k.m9032l("layoutResult");
            throw null;
        }
        if (enumC6306h != c3613i2.m6707j(m6706i)) {
            C3613I c3613i3 = (C3613I) this.f5615d;
            if (c3613i3 != null) {
                return c3613i3.m6706i(i8);
            }
            AbstractC5444k.m9032l("layoutResult");
            throw null;
        }
        if (((C3613I) this.f5615d) != null) {
            return r6.m6702e(i8, false) - 1;
        }
        AbstractC5444k.m9032l("layoutResult");
        throw null;
    }

    /* renamed from: q */
    public void m3528q(String str, C3613I c3613i) {
        this.f5600a = str;
        this.f5615d = c3613i;
    }

    /* renamed from: r */
    public boolean m3529r(int i8) {
        if (i8 <= 0 || !m3530s(i8 - 1)) {
            return false;
        }
        return i8 == m3519k().length() || !m3530s(i8);
    }

    /* renamed from: s */
    public boolean m3530s(int i8) {
        if (i8 < 0 || i8 >= m3519k().length()) {
            return false;
        }
        return Character.isLetterOrDigit(m3519k().codePointAt(i8));
    }
}
