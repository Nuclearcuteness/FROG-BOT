package p320k5;

import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;
import p271f3.AbstractC7166j;

/* renamed from: k5.e3 */
/* loaded from: classes3.dex */
public final class C9271e3 {

    /* renamed from: a */
    public final int f39081a;

    /* renamed from: b */
    public final int f39082b;

    /* renamed from: c */
    public final String f39083c;

    /* renamed from: d */
    public final String f39084d;

    /* renamed from: e */
    public final String f39085e;

    /* renamed from: f */
    public final String f39086f;

    /* renamed from: g */
    public final boolean f39087g;

    public C9271e3(int i8, int i9, String str, String str2, String str3, String str4, boolean z8) {
        this.f39081a = i8;
        this.f39082b = i9;
        this.f39083c = str;
        this.f39084d = str2;
        this.f39085e = str3;
        this.f39086f = str4;
        this.f39087g = z8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9271e3)) {
            return false;
        }
        C9271e3 c9271e3 = (C9271e3) obj;
        return this.f39081a == c9271e3.f39081a && this.f39082b == c9271e3.f39082b && AbstractC5444k.m9023c(this.f39083c, c9271e3.f39083c) && AbstractC5444k.m9023c(this.f39084d, c9271e3.f39084d) && AbstractC5444k.m9023c(this.f39085e, c9271e3.f39085e) && AbstractC5444k.m9023c(this.f39086f, c9271e3.f39086f) && this.f39087g == c9271e3.f39087g;
    }

    public final int hashCode() {
        int m503d = AbstractC0203L.m503d(AbstractC0203L.m503d(AbstractC0203L.m503d(((this.f39081a * 31) + this.f39082b) * 31, 31, this.f39083c), 31, this.f39084d), 31, this.f39085e);
        String str = this.f39086f;
        return ((m503d + (str == null ? 0 : str.hashCode())) * 31) + (this.f39087g ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NowPlaying(mode=");
        sb.append(this.f39081a);
        sb.append(", itemId=");
        sb.append(this.f39082b);
        sb.append(", title=");
        sb.append(this.f39083c);
        sb.append(", artist=");
        sb.append(this.f39084d);
        sb.append(", collection=");
        sb.append(this.f39085e);
        sb.append(", offlineKey=");
        sb.append(this.f39086f);
        sb.append(", playing=");
        return AbstractC7166j.m12520n(")", sb, this.f39087g);
    }
}
