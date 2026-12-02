package p141Q4;

import p022C4.EnumC0461a;
import p129P.AbstractC3487a;
import p188W.C5115V0;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p395t2.AbstractC10980c;

/* renamed from: Q4.c */
/* loaded from: classes.dex */
public final class C3679c {

    /* renamed from: a */
    public final EnumC3683g f13359a;

    /* renamed from: b */
    public final int f13360b;

    /* renamed from: c */
    public final boolean f13361c;

    /* renamed from: d */
    public final Integer f13362d;

    /* renamed from: e */
    public final float f13363e;

    /* renamed from: f */
    public final EnumC0461a f13364f;

    public C3679c(EnumC3683g enumC3683g, int i8, boolean z8, Integer num, float f8, EnumC0461a enumC0461a) {
        this.f13359a = enumC3683g;
        this.f13360b = i8;
        this.f13361c = z8;
        this.f13362d = num;
        this.f13363e = f8;
        this.f13364f = enumC0461a;
    }

    /* renamed from: a */
    public final int m6839a() {
        if (m6847i()) {
            return AbstractC3487a.m6301E(AbstractC5779a.m9570M(8 / this.f13363e), 3, 12);
        }
        if (this.f13360b >= 1000) {
            return 8;
        }
        if (m6845g()) {
            return 7;
        }
        return m6846h() ? 6 : 5;
    }

    /* renamed from: b */
    public final float m6840b() {
        return m6847i() ? 48 : m6845g() ? 32 : m6846h() ? 24 : 16;
    }

    /* renamed from: c */
    public final int m6841c() {
        if (m6847i()) {
            return AbstractC3487a.m6301E(AbstractC5779a.m9570M(6 / this.f13363e), 3, 12);
        }
        if (this.f13360b >= 1000) {
            return 7;
        }
        if (m6845g()) {
            return 6;
        }
        return m6846h() ? 4 : 3;
    }

    /* renamed from: d */
    public final float m6842d() {
        int i8;
        if (m6847i()) {
            return 150;
        }
        if (m6845g()) {
            i8 = 132;
        } else {
            if (!m6846h()) {
                C5115V0 c5115v0 = AbstractC3682f.f13371a;
                return AbstractC3487a.m6300D((this.f13360b - 62) / 3.35f, 108, 150);
            }
            i8 = 120;
        }
        return i8;
    }

    /* renamed from: e */
    public final boolean m6843e() {
        boolean m6847i = m6847i();
        C5115V0 c5115v0 = AbstractC3682f.f13371a;
        if (!m6847i) {
            return false;
        }
        if (this.f13361c) {
            return true;
        }
        Integer num = this.f13362d;
        return num != null && num.intValue() <= 256;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3679c)) {
            return false;
        }
        C3679c c3679c = (C3679c) obj;
        return this.f13359a == c3679c.f13359a && this.f13360b == c3679c.f13360b && this.f13361c == c3679c.f13361c && AbstractC5444k.m9023c(this.f13362d, c3679c.f13362d) && Float.compare(this.f13363e, c3679c.f13363e) == 0 && this.f13364f == c3679c.f13364f;
    }

    /* renamed from: f */
    public final boolean m6844f() {
        return this.f13360b >= 600 || m6847i();
    }

    /* renamed from: g */
    public final boolean m6845g() {
        return this.f13360b >= 840 || m6847i();
    }

    /* renamed from: h */
    public final boolean m6846h() {
        return this.f13359a == EnumC3683g.f13381n;
    }

    public final int hashCode() {
        int m17930l = (AbstractC10980c.m17930l(this.f13361c) + (((this.f13359a.hashCode() * 31) + this.f13360b) * 31)) * 31;
        Integer num = this.f13362d;
        int m17928j = AbstractC10980c.m17928j(this.f13363e, (m17930l + (num == null ? 0 : num.hashCode())) * 31, 31);
        EnumC0461a enumC0461a = this.f13364f;
        return m17928j + (enumC0461a != null ? enumC0461a.hashCode() : 0);
    }

    /* renamed from: i */
    public final boolean m6847i() {
        return this.f13359a == EnumC3683g.f13382o;
    }

    public final String toString() {
        return "AppDeviceProfile(formFactor=" + this.f13359a + ", widthDp=" + this.f13360b + ", isLowRamDevice=" + this.f13361c + ", memoryClassMb=" + this.f13362d + ", uiScale=" + this.f13363e + ", televisionSignal=" + this.f13364f + ")";
    }
}
