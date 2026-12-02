package p402u2;

import p172U1.C4711s;
import p301i6.AbstractC8321U;
import p301i6.AbstractC8367u;
import p301i6.C8364s0;

/* renamed from: u2.j */
/* loaded from: classes3.dex */
public final class C11238j {

    /* renamed from: a */
    public final int f47774a;

    /* renamed from: b */
    public final int f47775b;

    /* renamed from: c */
    public final C4711s f47776c;

    /* renamed from: d */
    public final AbstractC8321U f47777d;

    /* renamed from: e */
    public final String f47778e;

    public C11238j(C4711s c4711s, int i8, int i9, C8364s0 c8364s0, String str) {
        this.f47774a = i8;
        this.f47775b = i9;
        this.f47776c = c4711s;
        this.f47777d = AbstractC8321U.m13932a(c8364s0);
        this.f47778e = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C11238j.class == obj.getClass()) {
            C11238j c11238j = (C11238j) obj;
            if (this.f47774a == c11238j.f47774a && this.f47775b == c11238j.f47775b && this.f47776c.equals(c11238j.f47776c)) {
                AbstractC8321U abstractC8321U = this.f47777d;
                abstractC8321U.getClass();
                if (AbstractC8367u.m13982k(c11238j.f47777d, abstractC8321U) && this.f47778e.equals(c11238j.f47778e)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f47778e.hashCode() + ((this.f47777d.hashCode() + ((this.f47776c.hashCode() + ((((217 + this.f47774a) * 31) + this.f47775b) * 31)) * 31)) * 31);
    }
}
