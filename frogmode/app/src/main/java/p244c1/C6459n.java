package p244c1;

import p253d1.InterfaceC6819a;
import p395t2.AbstractC10980c;

/* renamed from: c1.n */
/* loaded from: classes.dex */
public final class C6459n implements InterfaceC6819a {

    /* renamed from: a */
    public final float f26002a;

    public C6459n(float f8) {
        this.f26002a = f8;
    }

    @Override // p253d1.InterfaceC6819a
    /* renamed from: a */
    public final float mo11149a(float f8) {
        return f8 / this.f26002a;
    }

    @Override // p253d1.InterfaceC6819a
    /* renamed from: b */
    public final float mo11150b(float f8) {
        return f8 * this.f26002a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6459n) && Float.compare(this.f26002a, ((C6459n) obj).f26002a) == 0;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f26002a);
    }

    public final String toString() {
        return AbstractC10980c.m17933o(new StringBuilder("LinearFontScaleConverter(fontScale="), this.f26002a, ')');
    }
}
