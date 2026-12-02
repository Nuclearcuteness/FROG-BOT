package p446z4;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: z4.S */
/* loaded from: classes3.dex */
public final class C12422S {
    public static final C12421Q Companion = new C12421Q();

    /* renamed from: a */
    public final String f52413a;

    public /* synthetic */ C12422S(int i8, String str) {
        if ((i8 & 1) == 0) {
            this.f52413a = null;
        } else {
            this.f52413a = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C12422S) && AbstractC5444k.m9023c(this.f52413a, ((C12422S) obj).f52413a);
    }

    public final int hashCode() {
        String str = this.f52413a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return AbstractC5147m.m8448s(new StringBuilder("SimklOAuthError(error="), this.f52413a, ")");
    }
}
