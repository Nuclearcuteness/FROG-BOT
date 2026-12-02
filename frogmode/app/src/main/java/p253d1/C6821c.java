package p253d1;

import java.util.Arrays;
import p100L4.C2792A;
import p195W6.AbstractC5444k;

/* renamed from: d1.c */
/* loaded from: classes.dex */
public final class C6821c implements InterfaceC6819a {

    /* renamed from: a */
    public final float[] f27299a;

    /* renamed from: b */
    public final float[] f27300b;

    public C6821c(float[] fArr, float[] fArr2) {
        if (fArr.length != fArr2.length || fArr.length == 0) {
            throw new IllegalArgumentException("Array lengths must match and be nonzero");
        }
        this.f27299a = fArr;
        this.f27300b = fArr2;
    }

    @Override // p253d1.InterfaceC6819a
    /* renamed from: a */
    public final float mo11149a(float f8) {
        return C2792A.m5102f(f8, this.f27300b, this.f27299a);
    }

    @Override // p253d1.InterfaceC6819a
    /* renamed from: b */
    public final float mo11150b(float f8) {
        return C2792A.m5102f(f8, this.f27299a, this.f27300b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C6821c)) {
            return false;
        }
        C6821c c6821c = (C6821c) obj;
        return Arrays.equals(this.f27299a, c6821c.f27299a) && Arrays.equals(this.f27300b, c6821c.f27300b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f27300b) + (Arrays.hashCode(this.f27299a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FontScaleConverter{fromSpValues=");
        String arrays = Arrays.toString(this.f27299a);
        AbstractC5444k.m9027g(arrays, "toString(this)");
        sb.append(arrays);
        sb.append(", toDpValues=");
        String arrays2 = Arrays.toString(this.f27300b);
        AbstractC5444k.m9027g(arrays2, "toString(this)");
        sb.append(arrays2);
        sb.append('}');
        return sb.toString();
    }
}
