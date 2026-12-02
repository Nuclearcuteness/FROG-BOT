package p041E6;

import java.io.Serializable;
import p195W6.AbstractC5444k;

/* renamed from: E6.m */
/* loaded from: classes.dex */
public final class C0914m implements Serializable {

    /* renamed from: m */
    public final Object f3271m;

    /* renamed from: a */
    public static final Throwable m1988a(Object obj) {
        if (obj instanceof C0913l) {
            return ((C0913l) obj).f3270m;
        }
        return null;
    }

    /* renamed from: b */
    public static String m1989b(Object obj) {
        if (obj instanceof C0913l) {
            return ((C0913l) obj).toString();
        }
        return "Success(" + obj + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0914m) {
            return AbstractC5444k.m9023c(this.f3271m, ((C0914m) obj).f3271m);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f3271m;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        return m1989b(this.f3271m);
    }
}
