package p408v0;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p050F6.C1150s;
import p195W6.AbstractC5444k;
import p204X6.InterfaceC5668a;
import p349o.AbstractC10303E;
import p395t2.AbstractC10980c;

/* renamed from: v0.G */
/* loaded from: classes.dex */
public final class C11417G extends AbstractC11419I implements Iterable, InterfaceC5668a {

    /* renamed from: m */
    public final String f48450m;

    /* renamed from: n */
    public final float f48451n;

    /* renamed from: o */
    public final float f48452o;

    /* renamed from: p */
    public final float f48453p;

    /* renamed from: q */
    public final float f48454q;

    /* renamed from: r */
    public final float f48455r;

    /* renamed from: s */
    public final float f48456s;

    /* renamed from: t */
    public final float f48457t;

    /* renamed from: u */
    public final List f48458u;

    /* renamed from: v */
    public final ArrayList f48459v;

    public C11417G(String str, float f8, float f9, float f10, float f11, float f12, float f13, float f14, List list, ArrayList arrayList) {
        this.f48450m = str;
        this.f48451n = f8;
        this.f48452o = f9;
        this.f48453p = f10;
        this.f48454q = f11;
        this.f48455r = f12;
        this.f48456s = f13;
        this.f48457t = f14;
        this.f48458u = list;
        this.f48459v = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C11417G)) {
            return false;
        }
        C11417G c11417g = (C11417G) obj;
        return AbstractC5444k.m9023c(this.f48450m, c11417g.f48450m) && this.f48451n == c11417g.f48451n && this.f48452o == c11417g.f48452o && this.f48453p == c11417g.f48453p && this.f48454q == c11417g.f48454q && this.f48455r == c11417g.f48455r && this.f48456s == c11417g.f48456s && this.f48457t == c11417g.f48457t && AbstractC5444k.m9023c(this.f48458u, c11417g.f48458u) && AbstractC5444k.m9023c(this.f48459v, c11417g.f48459v);
    }

    public final int hashCode() {
        return this.f48459v.hashCode() + AbstractC10303E.m16462p(AbstractC10980c.m17928j(this.f48457t, AbstractC10980c.m17928j(this.f48456s, AbstractC10980c.m17928j(this.f48455r, AbstractC10980c.m17928j(this.f48454q, AbstractC10980c.m17928j(this.f48453p, AbstractC10980c.m17928j(this.f48452o, AbstractC10980c.m17928j(this.f48451n, this.f48450m.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31, this.f48458u);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C1150s(this);
    }
}
