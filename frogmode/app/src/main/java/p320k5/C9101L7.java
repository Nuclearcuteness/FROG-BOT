package p320k5;

import p008B.AbstractC0203L;

/* renamed from: k5.L7 */
/* loaded from: classes3.dex */
public final class C9101L7 implements InterfaceC9110M7 {

    /* renamed from: a */
    public final int f38193a;

    /* renamed from: b */
    public final int f38194b;

    public C9101L7(int i8, int i9) {
        this.f38193a = i8;
        this.f38194b = i9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9101L7)) {
            return false;
        }
        C9101L7 c9101l7 = (C9101L7) obj;
        return this.f38193a == c9101l7.f38193a && this.f38194b == c9101l7.f38194b;
    }

    public final int hashCode() {
        return (this.f38193a * 31) + this.f38194b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Viewer(id=");
        sb.append(this.f38193a);
        sb.append(", entry=");
        return AbstractC0203L.m514o(sb, this.f38194b, ")");
    }
}
