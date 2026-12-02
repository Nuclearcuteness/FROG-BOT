package p369q1;

import java.util.List;
import p304j$.util.Objects;

/* renamed from: q1.b */
/* loaded from: classes.dex */
public final class C10677b {

    /* renamed from: a */
    public String f45488a;

    /* renamed from: b */
    public String f45489b;

    /* renamed from: c */
    public List f45490c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10677b)) {
            return false;
        }
        C10677b c10677b = (C10677b) obj;
        return Objects.equals(this.f45488a, c10677b.f45488a) && Objects.equals(this.f45489b, c10677b.f45489b) && Objects.equals(this.f45490c, c10677b.f45490c);
    }

    public final int hashCode() {
        return Objects.hash(this.f45488a, this.f45489b, this.f45490c);
    }
}
