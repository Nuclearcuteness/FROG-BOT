package p279g2;

import p304j$.util.Objects;

/* renamed from: g2.Q */
/* loaded from: classes3.dex */
public final class C7415Q {

    /* renamed from: a */
    public final long f30485a;

    /* renamed from: b */
    public final float f30486b;

    /* renamed from: c */
    public final long f30487c;

    public C7415Q(C7414P c7414p) {
        this.f30485a = c7414p.f30482a;
        this.f30486b = c7414p.f30483b;
        this.f30487c = c7414p.f30484c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7415Q)) {
            return false;
        }
        C7415Q c7415q = (C7415Q) obj;
        return this.f30485a == c7415q.f30485a && this.f30486b == c7415q.f30486b && this.f30487c == c7415q.f30487c;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.f30485a), Float.valueOf(this.f30486b), Long.valueOf(this.f30487c));
    }
}
