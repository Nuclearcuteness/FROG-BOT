package p445z3;

import p195W6.AbstractC5444k;

/* renamed from: z3.g */
/* loaded from: classes.dex */
public final class C12385g {

    /* renamed from: a */
    public final AbstractC12375P f52278a;

    /* renamed from: b */
    public final boolean f52279b;

    /* renamed from: c */
    public final boolean f52280c;

    /* renamed from: d */
    public final Object f52281d;

    public C12385g(AbstractC12375P abstractC12375P, boolean z8, Object obj, boolean z9) {
        if (!abstractC12375P.f52262a && z8) {
            throw new IllegalArgumentException(abstractC12375P.mo19609b().concat(" does not allow nullable values").toString());
        }
        if (!z8 && z9 && obj == null) {
            throw new IllegalArgumentException(("Argument with type " + abstractC12375P.mo19609b() + " has null value but is not nullable.").toString());
        }
        this.f52278a = abstractC12375P;
        this.f52279b = z8;
        this.f52281d = obj;
        this.f52280c = z9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !C12385g.class.equals(obj.getClass())) {
            return false;
        }
        C12385g c12385g = (C12385g) obj;
        if (this.f52279b != c12385g.f52279b || this.f52280c != c12385g.f52280c || !this.f52278a.equals(c12385g.f52278a)) {
            return false;
        }
        Object obj2 = c12385g.f52281d;
        Object obj3 = this.f52281d;
        return obj3 != null ? obj3.equals(obj2) : obj2 == null;
    }

    public final int hashCode() {
        int hashCode = ((((this.f52278a.hashCode() * 31) + (this.f52279b ? 1 : 0)) * 31) + (this.f52280c ? 1 : 0)) * 31;
        Object obj = this.f52281d;
        return hashCode + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(C12385g.class.getSimpleName());
        sb.append(" Type: " + this.f52278a);
        sb.append(" Nullable: " + this.f52279b);
        if (this.f52280c) {
            sb.append(" DefaultValue: " + this.f52281d);
        }
        String sb2 = sb.toString();
        AbstractC5444k.m9027g(sb2, "sb.toString()");
        return sb2;
    }
}
