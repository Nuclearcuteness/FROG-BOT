package p300i5;

import com.anilili.data.model.Category;
import com.anilili.data.model.SourceVariant;
import p195W6.AbstractC5444k;

/* renamed from: i5.U7 */
/* loaded from: classes3.dex */
public final class C7994U7 {

    /* renamed from: a */
    public final String f33519a;

    /* renamed from: b */
    public final Category f33520b;

    /* renamed from: c */
    public final boolean f33521c;

    /* renamed from: d */
    public final int f33522d;

    /* renamed from: e */
    public final SourceVariant f33523e;

    /* renamed from: f */
    public final boolean f33524f;

    public C7994U7(String str, Category category, boolean z8, int i8, SourceVariant sourceVariant, boolean z9) {
        AbstractC5444k.m9028h(str, "provider");
        AbstractC5444k.m9028h(sourceVariant, "variant");
        this.f33519a = str;
        this.f33520b = category;
        this.f33521c = z8;
        this.f33522d = i8;
        this.f33523e = sourceVariant;
        this.f33524f = z9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7994U7)) {
            return false;
        }
        C7994U7 c7994u7 = (C7994U7) obj;
        return AbstractC5444k.m9023c(this.f33519a, c7994u7.f33519a) && this.f33520b == c7994u7.f33520b && this.f33521c == c7994u7.f33521c && this.f33522d == c7994u7.f33522d && this.f33523e == c7994u7.f33523e && this.f33524f == c7994u7.f33524f;
    }

    public final int hashCode() {
        return ((this.f33523e.hashCode() + ((((((this.f33520b.hashCode() + (this.f33519a.hashCode() * 31)) * 31) + (this.f33521c ? 1231 : 1237)) * 31) + this.f33522d) * 31)) * 31) + (this.f33524f ? 1231 : 1237);
    }

    public final String toString() {
        return "WatchSourceOption(provider=" + this.f33519a + ", category=" + this.f33520b + ", hasCurrentEpisode=" + this.f33521c + ", episodeCount=" + this.f33522d + ", variant=" + this.f33523e + ", recentlyFailed=" + this.f33524f + ")";
    }
}
