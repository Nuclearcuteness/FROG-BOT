package p091K4;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: K4.uc */
/* loaded from: classes.dex */
public final class C2642uc {
    public static final C2628tc Companion = new C2628tc();

    /* renamed from: a */
    public final int f9476a;

    /* renamed from: b */
    public final int f9477b;

    /* renamed from: c */
    public final String f9478c;

    public /* synthetic */ C2642uc(int i8, int i9, int i10, String str) {
        if ((i8 & 1) == 0) {
            this.f9476a = 0;
        } else {
            this.f9476a = i9;
        }
        if ((i8 & 2) == 0) {
            this.f9477b = 0;
        } else {
            this.f9477b = i10;
        }
        if ((i8 & 4) == 0) {
            this.f9478c = null;
        } else {
            this.f9478c = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2642uc)) {
            return false;
        }
        C2642uc c2642uc = (C2642uc) obj;
        return this.f9476a == c2642uc.f9476a && this.f9477b == c2642uc.f9477b && AbstractC5444k.m9023c(this.f9478c, c2642uc.f9478c);
    }

    public final int hashCode() {
        int i8 = ((this.f9476a * 31) + this.f9477b) * 31;
        String str = this.f9478c;
        return i8 + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TmdbSeasonSummary(season_number=");
        sb.append(this.f9476a);
        sb.append(", episode_count=");
        sb.append(this.f9477b);
        sb.append(", air_date=");
        return AbstractC5147m.m8448s(sb, this.f9478c, ")");
    }

    public C2642uc(int i8, int i9, String str) {
        this.f9476a = i8;
        this.f9477b = i9;
        this.f9478c = str;
    }
}
