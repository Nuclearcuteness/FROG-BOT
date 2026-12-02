package p199X1;

import p011B2.C0320d;

/* renamed from: X1.s */
/* loaded from: classes3.dex */
public final class C5636s {

    /* renamed from: a */
    public final Object f22507a;

    /* renamed from: b */
    public C0320d f22508b = new C0320d(5);

    /* renamed from: c */
    public boolean f22509c;

    /* renamed from: d */
    public boolean f22510d;

    public C5636s(Object obj) {
        this.f22507a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C5636s.class != obj.getClass()) {
            return false;
        }
        return this.f22507a.equals(((C5636s) obj).f22507a);
    }

    public final int hashCode() {
        return this.f22507a.hashCode();
    }
}
