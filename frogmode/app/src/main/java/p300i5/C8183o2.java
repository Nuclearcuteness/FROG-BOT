package p300i5;

import com.anilili.data.model.EpisodesResult;
import p041E6.C0914m;
import p195W6.AbstractC5444k;
import p271f3.AbstractC7166j;

/* renamed from: i5.o2 */
/* loaded from: classes3.dex */
public final class C8183o2 {

    /* renamed from: a */
    public final C0914m f34922a;

    /* renamed from: b */
    public final EpisodesResult f34923b;

    /* renamed from: c */
    public final boolean f34924c;

    public /* synthetic */ C8183o2(C0914m c0914m, EpisodesResult episodesResult, int i8) {
        this(c0914m, (i8 & 2) != 0 ? null : episodesResult, false);
    }

    /* renamed from: a */
    public final C0914m m13777a() {
        return this.f34922a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8183o2)) {
            return false;
        }
        C8183o2 c8183o2 = (C8183o2) obj;
        return AbstractC5444k.m9023c(this.f34922a, c8183o2.f34922a) && AbstractC5444k.m9023c(this.f34923b, c8183o2.f34923b) && this.f34924c == c8183o2.f34924c;
    }

    public final int hashCode() {
        Object obj;
        C0914m c0914m = this.f34922a;
        int hashCode = ((c0914m == null || (obj = c0914m.f3271m) == null) ? 0 : obj.hashCode()) * 31;
        EpisodesResult episodesResult = this.f34923b;
        return ((hashCode + (episodesResult != null ? episodesResult.hashCode() : 0)) * 31) + (this.f34924c ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InitialWatchCatalogs(miruro=");
        sb.append(this.f34922a);
        sb.append(", native=");
        sb.append(this.f34923b);
        sb.append(", nativeStartedFirst=");
        return AbstractC7166j.m12520n(")", sb, this.f34924c);
    }

    public C8183o2(C0914m c0914m, EpisodesResult episodesResult, boolean z8) {
        this.f34922a = c0914m;
        this.f34923b = episodesResult;
        this.f34924c = z8;
    }
}
