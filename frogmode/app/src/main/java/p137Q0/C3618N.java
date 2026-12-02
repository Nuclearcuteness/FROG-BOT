package p137Q0;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: Q0.N */
/* loaded from: classes3.dex */
public final class C3618N {

    /* renamed from: a */
    public final String f13126a;

    public C3618N(String str) {
        this.f13126a = str;
    }

    /* renamed from: a */
    public final String m6728a() {
        return this.f13126a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C3618N) {
            return AbstractC5444k.m9023c(this.f13126a, ((C3618N) obj).f13126a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f13126a.hashCode();
    }

    public final String toString() {
        return AbstractC5147m.m8447r(new StringBuilder("UrlAnnotation(url="), this.f13126a, ')');
    }
}
