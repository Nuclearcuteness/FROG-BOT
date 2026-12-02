package p235b1;

/* renamed from: b1.g */
/* loaded from: classes.dex */
public final class C6305g {

    /* renamed from: c */
    public static final C6305g f25484c = new C6305g(17, AbstractC6304f.f25482b);

    /* renamed from: a */
    public final float f25485a;

    /* renamed from: b */
    public final int f25486b;

    public C6305g(int i8, float f8) {
        this.f25485a = f8;
        this.f25486b = i8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6305g)) {
            return false;
        }
        C6305g c6305g = (C6305g) obj;
        float f8 = c6305g.f25485a;
        float f9 = AbstractC6304f.f25481a;
        return Float.compare(this.f25485a, f8) == 0 && this.f25486b == c6305g.f25486b;
    }

    public final int hashCode() {
        float f8 = AbstractC6304f.f25481a;
        return (Float.floatToIntBits(this.f25485a) * 31) + this.f25486b;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("LineHeightStyle(alignment=");
        float f8 = this.f25485a;
        if (f8 == 0.0f) {
            float f9 = AbstractC6304f.f25481a;
            str = "LineHeightStyle.Alignment.Top";
        } else if (f8 == AbstractC6304f.f25481a) {
            str = "LineHeightStyle.Alignment.Center";
        } else if (f8 == AbstractC6304f.f25482b) {
            str = "LineHeightStyle.Alignment.Proportional";
        } else if (f8 == AbstractC6304f.f25483c) {
            str = "LineHeightStyle.Alignment.Bottom";
        } else {
            str = "LineHeightStyle.Alignment(topPercentage = " + f8 + ')';
        }
        sb.append((Object) str);
        sb.append(", trim=");
        int i8 = this.f25486b;
        sb.append((Object) (i8 == 1 ? "LineHeightStyle.Trim.FirstLineTop" : i8 == 16 ? "LineHeightStyle.Trim.LastLineBottom" : i8 == 17 ? "LineHeightStyle.Trim.Both" : i8 == 0 ? "LineHeightStyle.Trim.None" : "Invalid"));
        sb.append(')');
        return sb.toString();
    }
}
