package p300i5;

/* renamed from: i5.X1 */
/* loaded from: classes3.dex */
public final class C8015X1 {

    /* renamed from: a */
    public final float f33620a;

    public C8015X1(float f8) {
        this.f33620a = f8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8015X1) && Float.compare(this.f33620a, ((C8015X1) obj).f33620a) == 0;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f33620a);
    }

    public final String toString() {
        return "GestureLevel(fraction=" + this.f33620a + ")";
    }
}
