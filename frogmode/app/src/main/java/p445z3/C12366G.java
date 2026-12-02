package p445z3;

import p195W6.AbstractC5444k;

/* renamed from: z3.G */
/* loaded from: classes.dex */
public final class C12366G {

    /* renamed from: a */
    public final boolean f52230a;

    /* renamed from: b */
    public final boolean f52231b;

    /* renamed from: c */
    public final int f52232c;

    /* renamed from: d */
    public final boolean f52233d;

    /* renamed from: e */
    public final boolean f52234e;

    /* renamed from: f */
    public final int f52235f;

    /* renamed from: g */
    public final int f52236g;

    /* renamed from: h */
    public String f52237h;

    public C12366G(boolean z8, boolean z9, int i8, boolean z10, boolean z11, int i9, int i10) {
        this.f52230a = z8;
        this.f52231b = z9;
        this.f52232c = i8;
        this.f52233d = z10;
        this.f52234e = z11;
        this.f52235f = i9;
        this.f52236g = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C12366G)) {
            return false;
        }
        C12366G c12366g = (C12366G) obj;
        return this.f52230a == c12366g.f52230a && this.f52231b == c12366g.f52231b && this.f52232c == c12366g.f52232c && AbstractC5444k.m9023c(this.f52237h, c12366g.f52237h) && this.f52233d == c12366g.f52233d && this.f52234e == c12366g.f52234e && this.f52235f == c12366g.f52235f && this.f52236g == c12366g.f52236g;
    }

    public final int hashCode() {
        int i8 = (((((this.f52230a ? 1 : 0) * 31) + (this.f52231b ? 1 : 0)) * 31) + this.f52232c) * 31;
        return ((((((((((((i8 + (this.f52237h != null ? r1.hashCode() : 0)) * 29791) + (this.f52233d ? 1 : 0)) * 31) + (this.f52234e ? 1 : 0)) * 31) + this.f52235f) * 31) + this.f52236g) * 31) - 1) * 31) - 1;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(C12366G.class.getSimpleName());
        sb.append("(");
        if (this.f52230a) {
            sb.append("launchSingleTop ");
        }
        if (this.f52231b) {
            sb.append("restoreState ");
        }
        String str = this.f52237h;
        if ((str != null || this.f52232c != -1) && str != null) {
            sb.append("popUpTo(");
            sb.append(str);
            if (this.f52233d) {
                sb.append(" inclusive");
            }
            if (this.f52234e) {
                sb.append(" saveState");
            }
            sb.append(")");
        }
        int i8 = this.f52236g;
        int i9 = this.f52235f;
        if (i9 != -1 || i8 != -1) {
            sb.append("anim(enterAnim=0x");
            sb.append(Integer.toHexString(i9));
            sb.append(" exitAnim=0x");
            sb.append(Integer.toHexString(i8));
            sb.append(" popEnterAnim=0x");
            sb.append(Integer.toHexString(-1));
            sb.append(" popExitAnim=0x");
            sb.append(Integer.toHexString(-1));
            sb.append(")");
        }
        String sb2 = sb.toString();
        AbstractC5444k.m9027g(sb2, "sb.toString()");
        return sb2;
    }
}
