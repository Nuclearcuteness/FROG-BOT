package p399u;

import p244c1.C6457l;
import p271f3.AbstractC7166j;
import p407v.C11363c;

/* renamed from: u.X */
/* loaded from: classes3.dex */
public final class C11169X {

    /* renamed from: a */
    public final C11363c f47515a;

    /* renamed from: b */
    public long f47516b;

    public C11169X(C11363c c11363c, long j8) {
        this.f47515a = c11363c;
        this.f47516b = j8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11169X)) {
            return false;
        }
        C11169X c11169x = (C11169X) obj;
        return this.f47515a.equals(c11169x.f47515a) && C6457l.m11147a(this.f47516b, c11169x.f47516b);
    }

    public final int hashCode() {
        return AbstractC7166j.m12518l(this.f47516b) + (this.f47515a.hashCode() * 31);
    }

    public final String toString() {
        return "AnimData(anim=" + this.f47515a + ", startSize=" + ((Object) C6457l.m11148b(this.f47516b)) + ')';
    }
}
