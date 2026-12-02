package p193W4;

import java.util.List;
import java.util.Map;
import p050F6.C1119A;
import p050F6.C1157z;
import p195W6.AbstractC5444k;

/* renamed from: W4.x */
/* loaded from: classes3.dex */
public final class C5414x {

    /* renamed from: a */
    public final List f22029a;

    /* renamed from: b */
    public final Map f22030b;

    public C5414x(List list, Map map) {
        AbstractC5444k.m9028h(list, "urls");
        this.f22029a = list;
        this.f22030b = map;
    }

    /* renamed from: a */
    public final Map m8877a() {
        return this.f22030b;
    }

    /* renamed from: b */
    public final List m8878b() {
        return this.f22029a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5414x)) {
            return false;
        }
        C5414x c5414x = (C5414x) obj;
        return AbstractC5444k.m9023c(this.f22029a, c5414x.f22029a) && AbstractC5444k.m9023c(this.f22030b, c5414x.f22030b);
    }

    public final int hashCode() {
        return this.f22030b.hashCode() + (this.f22029a.hashCode() * 31);
    }

    public final String toString() {
        return "MangaChapterPages(urls=" + this.f22029a + ", alternateByIndex=" + this.f22030b + ")";
    }

    public /* synthetic */ C5414x(int i8, List list) {
        this((i8 & 1) != 0 ? C1157z.f3959m : list, C1119A.f3913m);
    }
}
