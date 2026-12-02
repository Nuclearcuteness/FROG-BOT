package p320k5;

import p008B.AbstractC0203L;

/* renamed from: k5.A7 */
/* loaded from: classes3.dex */
public final class C9002A7 implements InterfaceC9110M7 {

    /* renamed from: a */
    public final int f37690a;

    public C9002A7(int i8) {
        this.f37690a = i8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9002A7) && this.f37690a == ((C9002A7) obj).f37690a;
    }

    public final int hashCode() {
        return this.f37690a;
    }

    public final String toString() {
        return AbstractC0203L.m514o(new StringBuilder("Detail(id="), this.f37690a, ")");
    }
}
