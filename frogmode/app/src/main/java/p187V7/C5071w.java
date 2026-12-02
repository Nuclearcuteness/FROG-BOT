package p187V7;

import p304j$.util.Objects;

/* renamed from: V7.w */
/* loaded from: classes3.dex */
public final class C5071w {

    /* renamed from: c */
    public static final C5071w f20512c;

    /* renamed from: a */
    public final C5070v f20513a;

    /* renamed from: b */
    public final C5070v f20514b;

    static {
        C5070v c5070v = new C5070v(-1, -1, -1);
        f20512c = new C5071w(c5070v, c5070v);
    }

    public C5071w(C5070v c5070v, C5070v c5070v2) {
        this.f20513a = c5070v;
        this.f20514b = c5070v2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C5071w.class != obj.getClass()) {
            return false;
        }
        C5071w c5071w = (C5071w) obj;
        if (this.f20513a.equals(c5071w.f20513a)) {
            return this.f20514b.equals(c5071w.f20514b);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f20513a, this.f20514b);
    }

    public final String toString() {
        return this.f20513a + "-" + this.f20514b;
    }
}
