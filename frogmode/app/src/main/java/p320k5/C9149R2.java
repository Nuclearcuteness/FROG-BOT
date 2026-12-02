package p320k5;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: k5.R2 */
/* loaded from: classes3.dex */
public final class C9149R2 {

    /* renamed from: a */
    public final String f38450a;

    public C9149R2(String str) {
        this.f38450a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9149R2) && AbstractC5444k.m9023c(this.f38450a, ((C9149R2) obj).f38450a);
    }

    public final int hashCode() {
        return this.f38450a.hashCode();
    }

    public final String toString() {
        return AbstractC5147m.m8448s(new StringBuilder("LibraryMediaRequest(id="), this.f38450a, ")");
    }
}
