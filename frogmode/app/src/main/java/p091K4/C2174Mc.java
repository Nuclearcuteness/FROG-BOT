package p091K4;

import java.util.ArrayList;
import java.util.List;

/* renamed from: K4.Mc */
/* loaded from: classes3.dex */
public final class C2174Mc {

    /* renamed from: a */
    public final List f7912a;

    /* renamed from: b */
    public final ArrayList f7913b;

    public C2174Mc(List list, ArrayList arrayList) {
        this.f7912a = list;
        this.f7913b = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2174Mc)) {
            return false;
        }
        C2174Mc c2174Mc = (C2174Mc) obj;
        return this.f7912a.equals(c2174Mc.f7912a) && this.f7913b.equals(c2174Mc.f7913b);
    }

    public final int hashCode() {
        return this.f7913b.hashCode() + (this.f7912a.hashCode() * 31);
    }

    public final String toString() {
        return "Catalog(seasons=" + this.f7912a + ", episodes=" + this.f7913b + ")";
    }
}
