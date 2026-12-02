package p320k5;

import p008B.AbstractC0203L;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p414v7.AbstractC11572P;

/* renamed from: k5.P7 */
/* loaded from: classes3.dex */
public final class C9137P7 {
    public static final C9128O7 Companion = new C9128O7();

    /* renamed from: a */
    public final C9132P2 f38384a;

    /* renamed from: b */
    public final int f38385b;

    /* renamed from: c */
    public final String f38386c;

    /* renamed from: d */
    public final String f38387d;

    public /* synthetic */ C9137P7(int i8, C9132P2 c9132p2, int i9, String str, String str2) {
        if (15 != (i8 & 15)) {
            AbstractC11572P.m18854e(i8, 15, C9119N7.INSTANCE.getDescriptor());
            throw null;
        }
        this.f38384a = c9132p2;
        this.f38385b = i9;
        this.f38386c = str;
        this.f38387d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9137P7)) {
            return false;
        }
        C9137P7 c9137p7 = (C9137P7) obj;
        return AbstractC5444k.m9023c(this.f38384a, c9137p7.f38384a) && this.f38385b == c9137p7.f38385b && AbstractC5444k.m9023c(this.f38386c, c9137p7.f38386c) && AbstractC5444k.m9023c(this.f38387d, c9137p7.f38387d);
    }

    public final int hashCode() {
        return this.f38387d.hashCode() + AbstractC0203L.m503d(((this.f38384a.hashCode() * 31) + this.f38385b) * 31, 31, this.f38386c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SavedSong(source=");
        sb.append(this.f38384a);
        sb.append(", index=");
        sb.append(this.f38385b);
        sb.append(", title=");
        sb.append(this.f38386c);
        sb.append(", artist=");
        return AbstractC5147m.m8448s(sb, this.f38387d, ")");
    }

    public C9137P7(C9132P2 c9132p2, int i8, String str, String str2) {
        AbstractC5444k.m9028h(str, "title");
        AbstractC5444k.m9028h(str2, "artist");
        this.f38384a = c9132p2;
        this.f38385b = i8;
        this.f38386c = str;
        this.f38387d = str2;
    }
}
