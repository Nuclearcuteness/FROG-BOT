package p241b7;

/* renamed from: b7.a */
/* loaded from: classes3.dex */
public final class C6429a implements InterfaceC6430b {

    /* renamed from: a */
    public final float f25931a;

    /* renamed from: b */
    public final float f25932b;

    public C6429a(float f8, float f9) {
        this.f25931a = f8;
        this.f25932b = f9;
    }

    /* renamed from: a */
    public final Comparable m11001a() {
        return Float.valueOf(this.f25932b);
    }

    /* renamed from: b */
    public final Comparable m11002b() {
        return Float.valueOf(this.f25931a);
    }

    /* renamed from: c */
    public final boolean m11003c() {
        return this.f25931a > this.f25932b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public final boolean m11004d(Comparable comparable, Comparable comparable2) {
        return ((Number) comparable).floatValue() <= ((Number) comparable2).floatValue();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C6429a)) {
            return false;
        }
        if (m11003c() && ((C6429a) obj).m11003c()) {
            return true;
        }
        C6429a c6429a = (C6429a) obj;
        return this.f25931a == c6429a.f25931a && this.f25932b == c6429a.f25932b;
    }

    public final int hashCode() {
        if (m11003c()) {
            return -1;
        }
        return Float.floatToIntBits(this.f25932b) + (Float.floatToIntBits(this.f25931a) * 31);
    }

    public final String toString() {
        return this.f25931a + ".." + this.f25932b;
    }
}
