package p359p0;

import android.graphics.ColorFilter;
import android.graphics.ColorMatrixColorFilter;
import android.os.Build;
import java.util.Arrays;

/* renamed from: p0.z */
/* loaded from: classes3.dex */
public final class C10550z extends AbstractC10549y {

    /* renamed from: b */
    public float[] f44725b;

    public C10550z(float[] fArr) {
        super(new ColorMatrixColorFilter(fArr));
        this.f44725b = fArr;
    }

    /* renamed from: a */
    public final float[] m17069a() {
        float[] fArr = this.f44725b;
        if (fArr != null) {
            return fArr;
        }
        ColorFilter colorFilter = this.f44724a;
        if (!(colorFilter instanceof ColorMatrixColorFilter) || 26 > Build.VERSION.SDK_INT) {
            throw new IllegalArgumentException("Unable to obtain ColorMatrix from Android ColorMatrixColorFilter. This method was invoked on an unsupported Android version");
        }
        float[] m16835a = C10494B.f44606a.m16835a((ColorMatrixColorFilter) colorFilter);
        this.f44725b = m16835a;
        return m16835a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C10550z) && Arrays.equals(m17069a(), ((C10550z) obj).m17069a());
    }

    public final int hashCode() {
        float[] fArr = this.f44725b;
        if (fArr != null) {
            return Arrays.hashCode(fArr);
        }
        return 0;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("ColorMatrixColorFilter(colorMatrix=");
        float[] fArr = this.f44725b;
        if (fArr == null) {
            str = "null";
        } else {
            str = "ColorMatrix(values=" + Arrays.toString(fArr) + ')';
        }
        sb.append((Object) str);
        sb.append(')');
        return sb.toString();
    }
}
