package p320k5;

import java.util.ArrayList;

/* renamed from: k5.j6 */
/* loaded from: classes3.dex */
public final class C9324j6 {

    /* renamed from: a */
    public final ArrayList f39285a;

    /* renamed from: b */
    public final ArrayList f39286b;

    public C9324j6(ArrayList arrayList, ArrayList arrayList2) {
        this.f39285a = arrayList;
        this.f39286b = arrayList2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9324j6)) {
            return false;
        }
        C9324j6 c9324j6 = (C9324j6) obj;
        return this.f39285a.equals(c9324j6.f39285a) && this.f39286b.equals(c9324j6.f39286b);
    }

    public final int hashCode() {
        return this.f39286b.hashCode() + (this.f39285a.hashCode() * 31);
    }

    public final String toString() {
        return "Batch(items=" + this.f39285a + ", next=" + this.f39286b + ")";
    }
}
