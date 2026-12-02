package p091K4;

import p195W6.AbstractC5444k;

/* renamed from: K4.bc */
/* loaded from: classes3.dex */
public final class C2376bc {
    public static final C2362ac Companion = new C2362ac();

    /* renamed from: a */
    public final String f8560a;

    /* renamed from: b */
    public final String f8561b;

    /* renamed from: c */
    public final double f8562c;

    public /* synthetic */ C2376bc(int i8, String str, String str2, double d8) {
        this.f8560a = (i8 & 1) == 0 ? "" : str;
        if ((i8 & 2) == 0) {
            this.f8561b = null;
        } else {
            this.f8561b = str2;
        }
        if ((i8 & 4) == 0) {
            this.f8562c = 0.0d;
        } else {
            this.f8562c = d8;
        }
    }

    /* renamed from: a */
    public final String m4505a() {
        return this.f8560a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2376bc)) {
            return false;
        }
        C2376bc c2376bc = (C2376bc) obj;
        return AbstractC5444k.m9023c(this.f8560a, c2376bc.f8560a) && AbstractC5444k.m9023c(this.f8561b, c2376bc.f8561b) && Double.compare(this.f8562c, c2376bc.f8562c) == 0;
    }

    public final int hashCode() {
        int hashCode = this.f8560a.hashCode() * 31;
        String str = this.f8561b;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        long doubleToLongBits = Double.doubleToLongBits(this.f8562c);
        return hashCode2 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
    }

    public final String toString() {
        return "TmdbImage(file_path=" + this.f8560a + ", iso_639_1=" + this.f8561b + ", vote_average=" + this.f8562c + ")";
    }
}
