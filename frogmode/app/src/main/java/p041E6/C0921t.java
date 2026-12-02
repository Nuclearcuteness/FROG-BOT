package p041E6;

import p195W6.AbstractC5444k;

/* renamed from: E6.t */
/* loaded from: classes.dex */
public final class C0921t implements Comparable {

    /* renamed from: m */
    public final int f3286m;

    public /* synthetic */ C0921t(int i8) {
        this.f3286m = i8;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return AbstractC5444k.m9029i(this.f3286m ^ Integer.MIN_VALUE, ((C0921t) obj).f3286m ^ Integer.MIN_VALUE);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0921t) {
            return this.f3286m == ((C0921t) obj).f3286m;
        }
        return false;
    }

    public final int hashCode() {
        return this.f3286m;
    }

    public final String toString() {
        return String.valueOf(this.f3286m & 4294967295L);
    }
}
