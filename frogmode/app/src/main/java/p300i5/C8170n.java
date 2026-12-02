package p300i5;

import p008B.AbstractC0203L;

/* renamed from: i5.n */
/* loaded from: classes3.dex */
public final class C8170n implements InterfaceC8180o {

    /* renamed from: a */
    public final int f34844a;

    public C8170n(int i8) {
        this.f34844a = i8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8170n) && this.f34844a == ((C8170n) obj).f34844a;
    }

    public final int hashCode() {
        return this.f34844a;
    }

    public final String toString() {
        return AbstractC0203L.m514o(new StringBuilder("Select(index="), this.f34844a, ")");
    }
}
