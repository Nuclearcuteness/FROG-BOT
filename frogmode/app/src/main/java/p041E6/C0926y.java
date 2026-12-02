package p041E6;

import p195W6.AbstractC5444k;

/* renamed from: E6.y */
/* loaded from: classes.dex */
public final class C0926y implements Comparable {

    /* renamed from: m */
    public final short f3291m;

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return AbstractC5444k.m9029i(this.f3291m & 65535, ((C0926y) obj).f3291m & 65535);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0926y) {
            return this.f3291m == ((C0926y) obj).f3291m;
        }
        return false;
    }

    public final int hashCode() {
        return this.f3291m;
    }

    public final String toString() {
        return String.valueOf(65535 & this.f3291m);
    }
}
