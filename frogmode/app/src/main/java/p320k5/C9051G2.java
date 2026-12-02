package p320k5;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import p050F6.AbstractC1130L;
import p195W6.AbstractC5444k;
import p271f3.AbstractC7166j;

/* renamed from: k5.G2 */
/* loaded from: classes3.dex */
public final class C9051G2 {

    /* renamed from: a */
    public final List f37885a;

    /* renamed from: b */
    public final Set f37886b;

    /* renamed from: c */
    public final boolean f37887c;

    public C9051G2(List list, Set set, boolean z8) {
        AbstractC5444k.m9028h(list, "order");
        AbstractC5444k.m9028h(set, "hidden");
        this.f37885a = list;
        this.f37886b = set;
        this.f37887c = z8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.Set] */
    /* renamed from: a */
    public static C9051G2 m15166a(C9051G2 c9051g2, ArrayList arrayList, LinkedHashSet linkedHashSet, int i8) {
        ArrayList arrayList2 = arrayList;
        if ((i8 & 1) != 0) {
            arrayList2 = c9051g2.f37885a;
        }
        LinkedHashSet linkedHashSet2 = linkedHashSet;
        if ((i8 & 2) != 0) {
            linkedHashSet2 = c9051g2.f37886b;
        }
        boolean z8 = c9051g2.f37887c;
        c9051g2.getClass();
        AbstractC5444k.m9028h(arrayList2, "order");
        AbstractC5444k.m9028h(linkedHashSet2, "hidden");
        return new C9051G2(arrayList2, linkedHashSet2, z8);
    }

    /* renamed from: b */
    public final ArrayList m15167b() {
        List list = this.f37885a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!this.f37886b.contains((EnumC9062H4) obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: c */
    public final boolean m15168c(EnumC9062H4 enumC9062H4) {
        AbstractC5444k.m9028h(enumC9062H4, "mode");
        return this.f37885a.contains(enumC9062H4) && !this.f37886b.contains(enumC9062H4);
    }

    /* renamed from: d */
    public final C9051G2 m15169d(EnumC9062H4 enumC9062H4, boolean z8) {
        AbstractC5444k.m9028h(enumC9062H4, "mode");
        if (!this.f37885a.contains(enumC9062H4) || m15168c(enumC9062H4) == z8 || (!z8 && m15167b().size() == 1)) {
            return this;
        }
        Set set = this.f37886b;
        return m15166a(this, null, z8 ? AbstractC1130L.m2240S(set, enumC9062H4) : AbstractC1130L.m2243V(set, enumC9062H4), 5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9051G2)) {
            return false;
        }
        C9051G2 c9051g2 = (C9051G2) obj;
        return AbstractC5444k.m9023c(this.f37885a, c9051g2.f37885a) && AbstractC5444k.m9023c(this.f37886b, c9051g2.f37886b) && this.f37887c == c9051g2.f37887c;
    }

    public final int hashCode() {
        return ((this.f37886b.hashCode() + (this.f37885a.hashCode() * 31)) * 31) + (this.f37887c ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HeadConfiguration(order=");
        sb.append(this.f37885a);
        sb.append(", hidden=");
        sb.append(this.f37886b);
        sb.append(", sixthUnlocked=");
        return AbstractC7166j.m12520n(")", sb, this.f37887c);
    }
}
