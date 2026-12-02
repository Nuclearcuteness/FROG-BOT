package p391s6;

/* renamed from: s6.c */
/* loaded from: classes3.dex */
public final class C10892c {

    /* renamed from: a */
    public int f46302a;

    /* renamed from: b */
    public int f46303b;

    /* renamed from: c */
    public int f46304c;

    /* renamed from: d */
    public int[] f46305d;

    /* renamed from: a */
    public static String m17567a(int[] iArr) {
        StringBuilder sb = new StringBuilder();
        sb.append('\"');
        for (int i8 : iArr) {
            AbstractC10900k.m17726b(i8, sb);
        }
        sb.append('\"');
        return sb.toString();
    }

    public final String toString() {
        switch (this.f46302a) {
            case 1:
                return "alt -> " + this.f46303b + ", " + this.f46304c;
            case 2:
                return "altmatch -> " + this.f46303b + ", " + this.f46304c;
            case 3:
                return "cap " + this.f46304c + " -> " + this.f46303b;
            case 4:
                return "empty " + this.f46304c + " -> " + this.f46303b;
            case 5:
                return "fail";
            case 6:
                return "match";
            case 7:
                return "nop -> " + this.f46303b;
            case 8:
                if (this.f46305d == null) {
                    return "rune <null>";
                }
                StringBuilder sb = new StringBuilder("rune ");
                sb.append(m17567a(this.f46305d));
                sb.append((this.f46304c & 1) != 0 ? "/i" : "");
                sb.append(" -> ");
                sb.append(this.f46303b);
                return sb.toString();
            case 9:
                return "rune1 " + m17567a(this.f46305d) + " -> " + this.f46303b;
            case 10:
                return "any -> " + this.f46303b;
            case 11:
                return "anynotnl -> " + this.f46303b;
            default:
                throw new IllegalStateException("unhandled case in Inst.toString");
        }
    }
}
