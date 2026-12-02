package p091K4;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: K4.o0 */
/* loaded from: classes3.dex */
public final class C2546o0 {

    /* renamed from: a */
    public final String f9191a;

    /* renamed from: b */
    public final String f9192b;

    public C2546o0(String str, String str2) {
        this.f9191a = str;
        this.f9192b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2546o0)) {
            return false;
        }
        C2546o0 c2546o0 = (C2546o0) obj;
        return AbstractC5444k.m9023c(this.f9191a, c2546o0.f9191a) && AbstractC5444k.m9023c(this.f9192b, c2546o0.f9192b);
    }

    public final int hashCode() {
        return this.f9192b.hashCode() + (this.f9191a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Server(audio=");
        sb.append(this.f9191a);
        sb.append(", path=");
        return AbstractC5147m.m8448s(sb, this.f9192b, ")");
    }
}
