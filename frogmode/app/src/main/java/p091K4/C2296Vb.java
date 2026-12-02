package p091K4;

import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;

/* renamed from: K4.Vb */
/* loaded from: classes.dex */
public final class C2296Vb {
    public static final C2283Ub Companion = new C2283Ub();

    /* renamed from: a */
    public final String f8317a;

    /* renamed from: b */
    public final int f8318b;

    /* renamed from: c */
    public final int f8319c;

    /* renamed from: d */
    public final int f8320d;

    public /* synthetic */ C2296Vb(int i8, String str, int i9, int i10, int i11) {
        this.f8317a = (i8 & 1) == 0 ? "" : str;
        if ((i8 & 2) == 0) {
            this.f8318b = 0;
        } else {
            this.f8318b = i9;
        }
        if ((i8 & 4) == 0) {
            this.f8319c = 0;
        } else {
            this.f8319c = i10;
        }
        if ((i8 & 8) == 0) {
            this.f8320d = 0;
        } else {
            this.f8320d = i11;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2296Vb)) {
            return false;
        }
        C2296Vb c2296Vb = (C2296Vb) obj;
        return AbstractC5444k.m9023c(this.f8317a, c2296Vb.f8317a) && this.f8318b == c2296Vb.f8318b && this.f8319c == c2296Vb.f8319c && this.f8320d == c2296Vb.f8320d;
    }

    public final int hashCode() {
        return (((((this.f8317a.hashCode() * 31) + this.f8318b) * 31) + this.f8319c) * 31) + this.f8320d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TmdbEpisodeGroupSummary(id=");
        sb.append(this.f8317a);
        sb.append(", type=");
        sb.append(this.f8318b);
        sb.append(", group_count=");
        sb.append(this.f8319c);
        sb.append(", episode_count=");
        return AbstractC0203L.m514o(sb, this.f8320d, ")");
    }
}
