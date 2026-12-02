package p091K4;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: K4.Y8 */
/* loaded from: classes3.dex */
public final class C2332Y8 {
    public static final C2319X8 Companion = new C2319X8();

    /* renamed from: a */
    public final String f8412a;

    public /* synthetic */ C2332Y8(int i8, String str) {
        if ((i8 & 1) == 0) {
            this.f8412a = null;
        } else {
            this.f8412a = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2332Y8) && AbstractC5444k.m9023c(this.f8412a, ((C2332Y8) obj).f8412a);
    }

    public final int hashCode() {
        String str = this.f8412a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return AbstractC5147m.m8448s(new StringBuilder("MalPaging(next="), this.f8412a, ")");
    }
}
