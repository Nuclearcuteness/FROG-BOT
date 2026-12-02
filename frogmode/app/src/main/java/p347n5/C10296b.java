package p347n5;

import p188W.AbstractC5147m;

/* renamed from: n5.b */
/* loaded from: classes3.dex */
public final class C10296b {

    /* renamed from: a */
    public final String f43956a;

    public C10296b(String str) {
        if (str == null) {
            throw new NullPointerException("name is null");
        }
        this.f43956a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10296b)) {
            return false;
        }
        return this.f43956a.equals(((C10296b) obj).f43956a);
    }

    public final int hashCode() {
        return this.f43956a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return AbstractC5147m.m8448s(new StringBuilder("Encoding{name=\""), this.f43956a, "\"}");
    }
}
