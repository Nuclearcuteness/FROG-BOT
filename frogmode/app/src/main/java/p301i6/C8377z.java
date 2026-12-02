package p301i6;

import java.io.Serializable;
import java.util.Comparator;

/* renamed from: i6.z */
/* loaded from: classes3.dex */
public final class C8377z extends AbstractC8350l0 implements Serializable {

    /* renamed from: m */
    public final Comparator f36039m;

    public C8377z(Comparator comparator) {
        comparator.getClass();
        this.f36039m = comparator;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return this.f36039m.compare(obj, obj2);
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C8377z) {
            return this.f36039m.equals(((C8377z) obj).f36039m);
        }
        return false;
    }

    public final int hashCode() {
        return this.f36039m.hashCode();
    }

    public final String toString() {
        return this.f36039m.toString();
    }
}
