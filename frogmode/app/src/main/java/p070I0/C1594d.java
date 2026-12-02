package p070I0;

import p121O0.C3228p;
import p137Q0.C3613I;
import p195W6.AbstractC5444k;
import p235b1.EnumC6306h;

/* renamed from: I0.d */
/* loaded from: classes3.dex */
public final class C1594d extends AbstractC1588b {

    /* renamed from: e */
    public static C1594d f5622e;

    /* renamed from: c */
    public C3613I f5623c;

    /* renamed from: d */
    public C3228p f5624d;

    @Override // p070I0.AbstractC1588b
    /* renamed from: f */
    public final int[] mo3514f(int i8) {
        int i9;
        if (m3519k().length() <= 0 || i8 >= m3519k().length()) {
            return null;
        }
        try {
            C3228p c3228p = this.f5624d;
            if (c3228p == null) {
                AbstractC5444k.m9032l("node");
                throw null;
            }
            int round = Math.round(c3228p.m5619e().m16542c());
            if (i8 <= 0) {
                i8 = 0;
            }
            C3613I c3613i = this.f5623c;
            if (c3613i == null) {
                AbstractC5444k.m9032l("layoutResult");
                throw null;
            }
            int m6703f = c3613i.m6703f(i8);
            C3613I c3613i2 = this.f5623c;
            if (c3613i2 == null) {
                AbstractC5444k.m9032l("layoutResult");
                throw null;
            }
            float m6757d = c3613i2.f13106b.m6757d(m6703f) + round;
            C3613I c3613i3 = this.f5623c;
            if (c3613i3 == null) {
                AbstractC5444k.m9032l("layoutResult");
                throw null;
            }
            if (c3613i3 == null) {
                AbstractC5444k.m9032l("layoutResult");
                throw null;
            }
            if (m6757d < c3613i3.f13106b.m6757d(r0.f13175f - 1)) {
                C3613I c3613i4 = this.f5623c;
                if (c3613i4 == null) {
                    AbstractC5444k.m9032l("layoutResult");
                    throw null;
                }
                i9 = c3613i4.f13106b.m6756c(m6757d);
            } else {
                C3613I c3613i5 = this.f5623c;
                if (c3613i5 == null) {
                    AbstractC5444k.m9032l("layoutResult");
                    throw null;
                }
                i9 = c3613i5.f13106b.f13175f;
            }
            return m3518j(i8, m3533p(i9 - 1, EnumC6306h.f25487m) + 1);
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    @Override // p070I0.AbstractC1588b
    /* renamed from: n */
    public final int[] mo3522n(int i8) {
        int i9;
        if (m3519k().length() <= 0 || i8 <= 0) {
            return null;
        }
        try {
            C3228p c3228p = this.f5624d;
            if (c3228p == null) {
                AbstractC5444k.m9032l("node");
                throw null;
            }
            int round = Math.round(c3228p.m5619e().m16542c());
            int length = m3519k().length();
            if (length <= i8) {
                i8 = length;
            }
            C3613I c3613i = this.f5623c;
            if (c3613i == null) {
                AbstractC5444k.m9032l("layoutResult");
                throw null;
            }
            int m6703f = c3613i.m6703f(i8);
            C3613I c3613i2 = this.f5623c;
            if (c3613i2 == null) {
                AbstractC5444k.m9032l("layoutResult");
                throw null;
            }
            float m6757d = c3613i2.f13106b.m6757d(m6703f) - round;
            if (m6757d > 0.0f) {
                C3613I c3613i3 = this.f5623c;
                if (c3613i3 == null) {
                    AbstractC5444k.m9032l("layoutResult");
                    throw null;
                }
                i9 = c3613i3.f13106b.m6756c(m6757d);
            } else {
                i9 = 0;
            }
            if (i8 == m3519k().length() && i9 < m6703f) {
                i9++;
            }
            return m3518j(m3533p(i9, EnumC6306h.f25488n), i8);
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    /* renamed from: p */
    public final int m3533p(int i8, EnumC6306h enumC6306h) {
        C3613I c3613i = this.f5623c;
        if (c3613i == null) {
            AbstractC5444k.m9032l("layoutResult");
            throw null;
        }
        int m6706i = c3613i.m6706i(i8);
        C3613I c3613i2 = this.f5623c;
        if (c3613i2 == null) {
            AbstractC5444k.m9032l("layoutResult");
            throw null;
        }
        if (enumC6306h != c3613i2.m6707j(m6706i)) {
            C3613I c3613i3 = this.f5623c;
            if (c3613i3 != null) {
                return c3613i3.m6706i(i8);
            }
            AbstractC5444k.m9032l("layoutResult");
            throw null;
        }
        if (this.f5623c != null) {
            return r6.m6702e(i8, false) - 1;
        }
        AbstractC5444k.m9032l("layoutResult");
        throw null;
    }

    /* renamed from: q */
    public final void m3534q(String str, C3613I c3613i, C3228p c3228p) {
        this.f5600a = str;
        this.f5623c = c3613i;
        this.f5624d = c3228p;
    }
}
