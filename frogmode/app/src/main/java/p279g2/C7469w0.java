package p279g2;

/* renamed from: g2.w0 */
/* loaded from: classes3.dex */
public final class C7469w0 {

    /* renamed from: c */
    public static final C7469w0 f30766c = new C7469w0(0, false);

    /* renamed from: a */
    public final int f30767a;

    /* renamed from: b */
    public final boolean f30768b;

    public C7469w0(int i8, boolean z8) {
        this.f30767a = i8;
        this.f30768b = z8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C7469w0.class == obj.getClass()) {
            C7469w0 c7469w0 = (C7469w0) obj;
            if (this.f30767a == c7469w0.f30767a && this.f30768b == c7469w0.f30768b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.f30767a << 1) + (this.f30768b ? 1 : 0);
    }
}
