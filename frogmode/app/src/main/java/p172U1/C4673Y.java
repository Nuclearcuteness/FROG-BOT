package p172U1;

import java.util.Locale;
import p129P.AbstractC3489c;
import p199X1.AbstractC5617G;

/* renamed from: U1.Y */
/* loaded from: classes3.dex */
public final class C4673Y {

    /* renamed from: d */
    public static final C4673Y f18255d = new C4673Y(1.0f);

    /* renamed from: e */
    public static final String f18256e;

    /* renamed from: f */
    public static final String f18257f;

    /* renamed from: a */
    public final float f18258a;

    /* renamed from: b */
    public final float f18259b;

    /* renamed from: c */
    public final int f18260c;

    static {
        String str = AbstractC5617G.f22445a;
        f18256e = Integer.toString(0, 36);
        f18257f = Integer.toString(1, 36);
    }

    public C4673Y(float f8) {
        this(f8, 1.0f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C4673Y.class == obj.getClass()) {
            C4673Y c4673y = (C4673Y) obj;
            if (this.f18258a == c4673y.f18258a && this.f18259b == c4673y.f18259b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.f18259b) + ((Float.floatToRawIntBits(this.f18258a) + 527) * 31);
    }

    public final String toString() {
        Object[] objArr = {Float.valueOf(this.f18258a), Float.valueOf(this.f18259b)};
        String str = AbstractC5617G.f22445a;
        return String.format(Locale.US, "PlaybackParameters(speed=%.2f, pitch=%.2f)", objArr);
    }

    public C4673Y(float f8, float f9) {
        AbstractC3489c.m6489z(f8 > 0.0f);
        AbstractC3489c.m6489z(f9 > 0.0f);
        this.f18258a = f8;
        this.f18259b = f9;
        this.f18260c = Math.round(f8 * 1000.0f);
    }
}
