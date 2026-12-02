package p039E4;

import java.util.ArrayList;
import java.util.LinkedHashSet;

/* renamed from: E4.h0 */
/* loaded from: classes3.dex */
public final class C0838h0 {

    /* renamed from: a */
    public final ArrayList f3000a;

    /* renamed from: b */
    public final LinkedHashSet f3001b;

    public C0838h0(ArrayList arrayList, LinkedHashSet linkedHashSet) {
        this.f3000a = arrayList;
        this.f3001b = linkedHashSet;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0838h0)) {
            return false;
        }
        C0838h0 c0838h0 = (C0838h0) obj;
        return this.f3000a.equals(c0838h0.f3000a) && this.f3001b.equals(c0838h0.f3001b);
    }

    public final int hashCode() {
        return this.f3001b.hashCode() + (this.f3000a.hashCode() * 31);
    }

    public final String toString() {
        return "WatchedDeliveryPlan(push=" + this.f3000a + ", settled=" + this.f3001b + ")";
    }
}
