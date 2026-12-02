package p301i6;

import java.io.Serializable;

/* renamed from: i6.u0 */
/* loaded from: classes3.dex */
public final class C8368u0 extends AbstractC8350l0 implements Serializable {

    /* renamed from: m */
    public final AbstractC8350l0 f36013m;

    public C8368u0(AbstractC8350l0 abstractC8350l0) {
        this.f36013m = abstractC8350l0;
    }

    @Override // p301i6.AbstractC8350l0
    /* renamed from: a */
    public final AbstractC8350l0 mo13960a() {
        return this.f36013m;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return this.f36013m.compare(obj2, obj);
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C8368u0) {
            return this.f36013m.equals(((C8368u0) obj).f36013m);
        }
        return false;
    }

    public final int hashCode() {
        return -this.f36013m.hashCode();
    }

    public final String toString() {
        return this.f36013m + ".reverse()";
    }
}
