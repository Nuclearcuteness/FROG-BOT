package p091K4;

import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;
import p271f3.AbstractC7166j;

/* renamed from: K4.R9 */
/* loaded from: classes3.dex */
public final class C2240R9 {

    /* renamed from: a */
    public final long f8119a;

    /* renamed from: b */
    public final String f8120b;

    /* renamed from: c */
    public final String f8121c;

    /* renamed from: d */
    public final String f8122d;

    /* renamed from: e */
    public final int f8123e;

    /* renamed from: f */
    public final boolean f8124f;

    /* renamed from: g */
    public final boolean f8125g;

    /* renamed from: h */
    public final boolean f8126h;

    /* renamed from: i */
    public final boolean f8127i;

    public C2240R9(long j8, String str, String str2, String str3, int i8, boolean z8, boolean z9, boolean z10, boolean z11) {
        this.f8119a = j8;
        this.f8120b = str;
        this.f8121c = str2;
        this.f8122d = str3;
        this.f8123e = i8;
        this.f8124f = z8;
        this.f8125g = z9;
        this.f8126h = z10;
        this.f8127i = z11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2240R9)) {
            return false;
        }
        C2240R9 c2240r9 = (C2240R9) obj;
        return this.f8119a == c2240r9.f8119a && AbstractC5444k.m9023c(this.f8120b, c2240r9.f8120b) && AbstractC5444k.m9023c(this.f8121c, c2240r9.f8121c) && AbstractC5444k.m9023c(this.f8122d, c2240r9.f8122d) && this.f8123e == c2240r9.f8123e && this.f8124f == c2240r9.f8124f && this.f8125g == c2240r9.f8125g && this.f8126h == c2240r9.f8126h && this.f8127i == c2240r9.f8127i;
    }

    public final int hashCode() {
        long j8 = this.f8119a;
        return ((((((((AbstractC0203L.m503d(AbstractC0203L.m503d(AbstractC0203L.m503d(((int) (j8 ^ (j8 >>> 32))) * 31, 31, this.f8120b), 31, this.f8121c), 31, this.f8122d) + this.f8123e) * 31) + (this.f8124f ? 1231 : 1237)) * 31) + (this.f8125g ? 1231 : 1237)) * 31) + (this.f8126h ? 1231 : 1237)) * 31) + (this.f8127i ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OpenSubtitleSearchResult(fileId=");
        sb.append(this.f8119a);
        sb.append(", language=");
        sb.append(this.f8120b);
        sb.append(", releaseName=");
        sb.append(this.f8121c);
        sb.append(", fileName=");
        sb.append(this.f8122d);
        sb.append(", downloads=");
        sb.append(this.f8123e);
        sb.append(", hearingImpaired=");
        sb.append(this.f8124f);
        sb.append(", trusted=");
        sb.append(this.f8125g);
        sb.append(", aiTranslated=");
        sb.append(this.f8126h);
        sb.append(", machineTranslated=");
        return AbstractC7166j.m12520n(")", sb, this.f8127i);
    }
}
