package p091K4;

import p195W6.AbstractC5444k;
import p271f3.AbstractC7166j;

/* renamed from: K4.g7 */
/* loaded from: classes3.dex */
public final class C2441g7 implements InterfaceC2455h7 {

    /* renamed from: a */
    public final C2182N6 f8848a;

    /* renamed from: b */
    public final boolean f8849b;

    public C2441g7(C2182N6 c2182n6, boolean z8) {
        AbstractC5444k.m9028h(c2182n6, "season");
        this.f8848a = c2182n6;
        this.f8849b = z8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2441g7)) {
            return false;
        }
        C2441g7 c2441g7 = (C2441g7) obj;
        return AbstractC5444k.m9023c(this.f8848a, c2441g7.f8848a) && this.f8849b == c2441g7.f8849b;
    }

    public final int hashCode() {
        return (this.f8848a.hashCode() * 31) + (this.f8849b ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Single(season=");
        sb.append(this.f8848a);
        sb.append(", partial=");
        return AbstractC7166j.m12520n(")", sb, this.f8849b);
    }
}
