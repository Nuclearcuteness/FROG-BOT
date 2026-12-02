package p091K4;

import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;

/* renamed from: K4.A9 */
/* loaded from: classes3.dex */
public final class C2003A9 {

    /* renamed from: a */
    public final String f7231a;

    /* renamed from: b */
    public final int f7232b;

    /* renamed from: c */
    public final String f7233c;

    /* renamed from: d */
    public final int f7234d;

    public C2003A9(int i8, int i9, String str, String str2) {
        this.f7231a = str;
        this.f7232b = i8;
        this.f7233c = str2;
        this.f7234d = i9;
    }

    /* renamed from: a */
    public final int m4157a() {
        return this.f7232b;
    }

    /* renamed from: b */
    public final String m4158b() {
        return this.f7233c;
    }

    /* renamed from: c */
    public final int m4159c() {
        return this.f7234d;
    }

    /* renamed from: d */
    public final String m4160d() {
        return this.f7231a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2003A9)) {
            return false;
        }
        C2003A9 c2003a9 = (C2003A9) obj;
        return AbstractC5444k.m9023c(this.f7231a, c2003a9.f7231a) && this.f7232b == c2003a9.f7232b && AbstractC5444k.m9023c(this.f7233c, c2003a9.f7233c) && this.f7234d == c2003a9.f7234d;
    }

    public final int hashCode() {
        return AbstractC0203L.m503d(((this.f7231a.hashCode() * 31) + this.f7232b) * 31, 31, this.f7233c) + this.f7234d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NativeEpisodeRequest(provider=");
        sb.append(this.f7231a);
        sb.append(", anilistId=");
        sb.append(this.f7232b);
        sb.append(", audio=");
        sb.append(this.f7233c);
        sb.append(", episode=");
        return AbstractC0203L.m514o(sb, this.f7234d, ")");
    }
}
