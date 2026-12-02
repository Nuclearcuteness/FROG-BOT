package p399u;

import java.util.LinkedHashMap;
import p050F6.AbstractC1125G;
import p195W6.AbstractC5444k;

/* renamed from: u.N */
/* loaded from: classes.dex */
public final class C11160N {

    /* renamed from: b */
    public static final C11160N f47500b = new C11160N(new C11183f0((C11162P) null, (C11179d0) null, (C11147A) null, (C11167V) null, (LinkedHashMap) null, 63));

    /* renamed from: a */
    public final C11183f0 f47501a;

    public C11160N(C11183f0 c11183f0) {
        this.f47501a = c11183f0;
    }

    /* renamed from: a */
    public final C11160N m18405a(C11160N c11160n) {
        C11183f0 c11183f0 = c11160n.f47501a;
        C11162P c11162p = c11183f0.f47568a;
        if (c11162p == null) {
            c11162p = this.f47501a.f47568a;
        }
        C11179d0 c11179d0 = c11183f0.f47569b;
        if (c11179d0 == null) {
            c11179d0 = this.f47501a.f47569b;
        }
        C11147A c11147a = c11183f0.f47570c;
        if (c11147a == null) {
            c11147a = this.f47501a.f47570c;
        }
        C11167V c11167v = c11183f0.f47571d;
        if (c11167v == null) {
            c11167v = this.f47501a.f47571d;
        }
        return new C11160N(new C11183f0(c11162p, c11179d0, c11147a, c11167v, AbstractC1125G.m2229h0(this.f47501a.f47573f, c11183f0.f47573f), 16));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C11160N) && AbstractC5444k.m9023c(((C11160N) obj).f47501a, this.f47501a);
    }

    public final int hashCode() {
        return this.f47501a.hashCode();
    }

    public final String toString() {
        if (equals(f47500b)) {
            return "EnterTransition.None";
        }
        StringBuilder sb = new StringBuilder("EnterTransition: \nFade - ");
        C11183f0 c11183f0 = this.f47501a;
        C11162P c11162p = c11183f0.f47568a;
        sb.append(c11162p != null ? c11162p.toString() : null);
        sb.append(",\nSlide - ");
        C11179d0 c11179d0 = c11183f0.f47569b;
        sb.append(c11179d0 != null ? c11179d0.toString() : null);
        sb.append(",\nShrink - ");
        C11147A c11147a = c11183f0.f47570c;
        sb.append(c11147a != null ? c11147a.toString() : null);
        sb.append(",\nScale - ");
        C11167V c11167v = c11183f0.f47571d;
        sb.append(c11167v != null ? c11167v.toString() : null);
        return sb.toString();
    }
}
