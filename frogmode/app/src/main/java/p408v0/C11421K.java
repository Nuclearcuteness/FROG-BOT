package p408v0;

import java.util.List;
import p195W6.AbstractC5444k;
import p359p0.AbstractC10543s;
import p395t2.AbstractC10980c;

/* renamed from: v0.K */
/* loaded from: classes.dex */
public final class C11421K extends AbstractC11419I {

    /* renamed from: m */
    public final String f48468m;

    /* renamed from: n */
    public final Object f48469n;

    /* renamed from: o */
    public final int f48470o;

    /* renamed from: p */
    public final AbstractC10543s f48471p;

    /* renamed from: q */
    public final float f48472q;

    /* renamed from: r */
    public final AbstractC10543s f48473r;

    /* renamed from: s */
    public final float f48474s;

    /* renamed from: t */
    public final float f48475t;

    /* renamed from: u */
    public final int f48476u;

    /* renamed from: v */
    public final int f48477v;

    /* renamed from: w */
    public final float f48478w;

    /* renamed from: x */
    public final float f48479x;

    /* renamed from: y */
    public final float f48480y;

    /* renamed from: z */
    public final float f48481z;

    public C11421K(String str, List list, int i8, AbstractC10543s abstractC10543s, float f8, AbstractC10543s abstractC10543s2, float f9, float f10, int i9, int i10, float f11, float f12, float f13, float f14) {
        this.f48468m = str;
        this.f48469n = list;
        this.f48470o = i8;
        this.f48471p = abstractC10543s;
        this.f48472q = f8;
        this.f48473r = abstractC10543s2;
        this.f48474s = f9;
        this.f48475t = f10;
        this.f48476u = i9;
        this.f48477v = i10;
        this.f48478w = f11;
        this.f48479x = f12;
        this.f48480y = f13;
        this.f48481z = f14;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C11421K.class != obj.getClass()) {
            return false;
        }
        C11421K c11421k = (C11421K) obj;
        return this.f48468m.equals(c11421k.f48468m) && AbstractC5444k.m9023c(this.f48471p, c11421k.f48471p) && this.f48472q == c11421k.f48472q && AbstractC5444k.m9023c(this.f48473r, c11421k.f48473r) && this.f48474s == c11421k.f48474s && this.f48475t == c11421k.f48475t && this.f48476u == c11421k.f48476u && this.f48477v == c11421k.f48477v && this.f48478w == c11421k.f48478w && this.f48479x == c11421k.f48479x && this.f48480y == c11421k.f48480y && this.f48481z == c11421k.f48481z && this.f48470o == c11421k.f48470o && AbstractC5444k.m9023c(this.f48469n, c11421k.f48469n);
    }

    public final int hashCode() {
        int hashCode = (this.f48469n.hashCode() + (this.f48468m.hashCode() * 31)) * 31;
        AbstractC10543s abstractC10543s = this.f48471p;
        int m17928j = AbstractC10980c.m17928j(this.f48472q, (hashCode + (abstractC10543s != null ? abstractC10543s.hashCode() : 0)) * 31, 31);
        AbstractC10543s abstractC10543s2 = this.f48473r;
        return AbstractC10980c.m17928j(this.f48481z, AbstractC10980c.m17928j(this.f48480y, AbstractC10980c.m17928j(this.f48479x, AbstractC10980c.m17928j(this.f48478w, (((AbstractC10980c.m17928j(this.f48475t, AbstractC10980c.m17928j(this.f48474s, (m17928j + (abstractC10543s2 != null ? abstractC10543s2.hashCode() : 0)) * 31, 31), 31) + this.f48476u) * 31) + this.f48477v) * 31, 31), 31), 31), 31) + this.f48470o;
    }
}
