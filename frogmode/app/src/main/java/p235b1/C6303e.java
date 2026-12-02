package p235b1;

/* renamed from: b1.e */
/* loaded from: classes.dex */
public final class C6303e {

    /* renamed from: b */
    public static final int f25479b = 66305;

    /* renamed from: a */
    public final int f25480a;

    /* renamed from: a */
    public static String m10877a(int i8) {
        StringBuilder sb = new StringBuilder("LineBreak(strategy=");
        int i9 = i8 & 255;
        String str = "Invalid";
        sb.append((Object) (i9 == 1 ? "Strategy.Simple" : i9 == 2 ? "Strategy.HighQuality" : i9 == 3 ? "Strategy.Balanced" : i9 == 0 ? "Strategy.Unspecified" : "Invalid"));
        sb.append(", strictness=");
        int i10 = (i8 >> 8) & 255;
        sb.append((Object) (i10 == 1 ? "Strictness.None" : i10 == 2 ? "Strictness.Loose" : i10 == 3 ? "Strictness.Normal" : i10 == 4 ? "Strictness.Strict" : i10 == 0 ? "Strictness.Unspecified" : "Invalid"));
        sb.append(", wordBreak=");
        int i11 = (i8 >> 16) & 255;
        if (i11 == 1) {
            str = "WordBreak.None";
        } else if (i11 == 2) {
            str = "WordBreak.Phrase";
        } else if (i11 == 0) {
            str = "WordBreak.Unspecified";
        }
        sb.append((Object) str);
        sb.append(')');
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C6303e) {
            return this.f25480a == ((C6303e) obj).f25480a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f25480a;
    }

    public final String toString() {
        return m10877a(this.f25480a);
    }
}
