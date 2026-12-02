package p320k5;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p050F6.C1119A;
import p050F6.C1157z;
import p195W6.AbstractC5444k;

/* renamed from: k5.K4 */
/* loaded from: classes3.dex */
public final class C9089K4 {

    /* renamed from: a */
    public final List f38141a;

    /* renamed from: b */
    public final Map f38142b;

    /* renamed from: c */
    public final boolean f38143c;

    /* renamed from: d */
    public final long f38144d;

    public C9089K4(List list, Map map, boolean z8, long j8) {
        AbstractC5444k.m9028h(list, "candidates");
        this.f38141a = list;
        this.f38142b = map;
        this.f38143c = z8;
        this.f38144d = j8;
    }

    /* renamed from: a */
    public static C9089K4 m15222a(C9089K4 c9089k4, List list, Map map, int i8) {
        if ((i8 & 1) != 0) {
            list = c9089k4.f38141a;
        }
        List list2 = list;
        if ((i8 & 2) != 0) {
            map = c9089k4.f38142b;
        }
        Map map2 = map;
        boolean z8 = (i8 & 4) != 0 ? c9089k4.f38143c : false;
        long j8 = c9089k4.f38144d;
        c9089k4.getClass();
        AbstractC5444k.m9028h(list2, "candidates");
        AbstractC5444k.m9028h(map2, "failures");
        return new C9089K4(list2, map2, z8, j8);
    }

    /* renamed from: b */
    public static C9089K4 m15223b(C9089K4 c9089k4) {
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        List list = c9089k4.f38141a;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C9144Q5 m15280d = ((C9144Q5) it.next()).m15280d(currentTimeMillis);
            if (m15280d != null) {
                arrayList.add(m15280d);
            }
        }
        if (!arrayList.isEmpty() || c9089k4.f38143c) {
            return arrayList.equals(list) ? c9089k4 : m15222a(c9089k4, arrayList, null, 14);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9089K4)) {
            return false;
        }
        C9089K4 c9089k4 = (C9089K4) obj;
        return AbstractC5444k.m9023c(this.f38141a, c9089k4.f38141a) && AbstractC5444k.m9023c(this.f38142b, c9089k4.f38142b) && this.f38143c == c9089k4.f38143c && this.f38144d == c9089k4.f38144d;
    }

    public final int hashCode() {
        int hashCode = (this.f38142b.hashCode() + (this.f38141a.hashCode() * 31)) * 31;
        int i8 = this.f38143c ? 1231 : 1237;
        long j8 = this.f38144d;
        return ((hashCode + i8) * 31) + ((int) (j8 ^ (j8 >>> 32)));
    }

    public final String toString() {
        return "Snapshot(candidates=" + this.f38141a + ", failures=" + this.f38142b + ", searching=" + this.f38143c + ", startedAt=" + this.f38144d + ")";
    }

    public /* synthetic */ C9089K4(int i8, long j8, List list, boolean z8) {
        this((i8 & 1) != 0 ? C1157z.f3959m : list, C1119A.f3913m, (i8 & 4) != 0 ? true : z8, (i8 & 8) != 0 ? 0L : j8);
    }
}
