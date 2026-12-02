package p091K4;

import com.anilili.data.model.SkipTimes;
import p195W6.AbstractC5444k;

/* renamed from: K4.n9 */
/* loaded from: classes3.dex */
public final class C2541n9 {

    /* renamed from: a */
    public final double f9160a;

    /* renamed from: b */
    public final String f9161b;

    /* renamed from: c */
    public final String f9162c;

    /* renamed from: d */
    public final String f9163d;

    /* renamed from: e */
    public final String f9164e;

    /* renamed from: f */
    public final SkipTimes f9165f;

    public C2541n9(double d8, String str, String str2, String str3, String str4, SkipTimes skipTimes) {
        this.f9160a = d8;
        this.f9161b = str;
        this.f9162c = str2;
        this.f9163d = str3;
        this.f9164e = str4;
        this.f9165f = skipTimes;
    }

    /* renamed from: a */
    public final double m4760a() {
        return this.f9160a;
    }

    /* renamed from: b */
    public final SkipTimes m4761b() {
        return this.f9165f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2541n9)) {
            return false;
        }
        C2541n9 c2541n9 = (C2541n9) obj;
        return Double.compare(this.f9160a, c2541n9.f9160a) == 0 && AbstractC5444k.m9023c(this.f9161b, c2541n9.f9161b) && AbstractC5444k.m9023c(this.f9162c, c2541n9.f9162c) && AbstractC5444k.m9023c(this.f9163d, c2541n9.f9163d) && AbstractC5444k.m9023c(this.f9164e, c2541n9.f9164e) && AbstractC5444k.m9023c(this.f9165f, c2541n9.f9165f);
    }

    public final int hashCode() {
        long doubleToLongBits = Double.doubleToLongBits(this.f9160a);
        int i8 = ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32))) * 31;
        String str = this.f9161b;
        int hashCode = (i8 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f9162c;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f9163d;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f9164e;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        SkipTimes skipTimes = this.f9165f;
        return hashCode4 + (skipTimes != null ? skipTimes.hashCode() : 0);
    }

    public final String toString() {
        return "Episode(number=" + this.f9160a + ", title=" + this.f9161b + ", thumbnail=" + this.f9162c + ", airedOn=" + this.f9163d + ", canonType=" + this.f9164e + ", skip=" + this.f9165f + ")";
    }
}
