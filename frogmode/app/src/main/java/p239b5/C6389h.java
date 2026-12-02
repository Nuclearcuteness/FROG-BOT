package p239b5;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: b5.h */
/* loaded from: classes3.dex */
public final class C6389h {

    /* renamed from: a */
    public final String f25808a;

    public C6389h(String str) {
        this.f25808a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6389h) && AbstractC5444k.m9023c(this.f25808a, ((C6389h) obj).f25808a);
    }

    public final int hashCode() {
        String str = this.f25808a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return AbstractC5147m.m8448s(new StringBuilder("ChosenPicture(url="), this.f25808a, ")");
    }
}
