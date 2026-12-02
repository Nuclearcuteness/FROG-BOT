package p041E6;

import p195W6.AbstractC5444k;

/* renamed from: E6.q */
/* loaded from: classes.dex */
public final class C0918q implements Comparable {

    /* renamed from: m */
    public final byte f3281m;

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return AbstractC5444k.m9029i(this.f3281m & 255, ((C0918q) obj).f3281m & 255);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0918q) {
            return this.f3281m == ((C0918q) obj).f3281m;
        }
        return false;
    }

    public final int hashCode() {
        return this.f3281m;
    }

    public final String toString() {
        return String.valueOf(this.f3281m & 255);
    }
}
