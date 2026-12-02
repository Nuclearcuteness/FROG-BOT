package p137Q0;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: Q0.O */
/* loaded from: classes3.dex */
public final class C3619O {

    /* renamed from: a */
    public final String f13127a;

    public C3619O(String str) {
        this.f13127a = str;
    }

    /* renamed from: a */
    public final String m6729a() {
        return this.f13127a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C3619O) {
            return AbstractC5444k.m9023c(this.f13127a, ((C3619O) obj).f13127a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f13127a.hashCode();
    }

    public final String toString() {
        return AbstractC5147m.m8447r(new StringBuilder("VerbatimTtsAnnotation(verbatim="), this.f13127a, ')');
    }
}
