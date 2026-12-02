package p200X2;

import java.util.Locale;
import p129P.AbstractC3489c;
import p199X1.AbstractC5617G;
import p304j$.util.Objects;

/* renamed from: X2.b */
/* loaded from: classes3.dex */
public final class C5645b {

    /* renamed from: a */
    public final long f22550a;

    /* renamed from: b */
    public final long f22551b;

    /* renamed from: c */
    public final int f22552c;

    public C5645b(int i8, long j8, long j9) {
        AbstractC3489c.m6489z(j8 < j9);
        this.f22550a = j8;
        this.f22551b = j9;
        this.f22552c = i8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C5645b.class == obj.getClass()) {
            C5645b c5645b = (C5645b) obj;
            if (this.f22550a == c5645b.f22550a && this.f22551b == c5645b.f22551b && this.f22552c == c5645b.f22552c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.f22550a), Long.valueOf(this.f22551b), Integer.valueOf(this.f22552c));
    }

    public final String toString() {
        String str = AbstractC5617G.f22445a;
        Locale locale = Locale.US;
        return "Segment: startTimeMs=" + this.f22550a + ", endTimeMs=" + this.f22551b + ", speedDivisor=" + this.f22552c;
    }
}
