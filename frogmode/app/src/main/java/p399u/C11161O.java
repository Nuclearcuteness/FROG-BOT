package p399u;

import java.util.LinkedHashMap;
import p050F6.AbstractC1125G;
import p195W6.AbstractC5444k;

/* renamed from: u.O */
/* loaded from: classes.dex */
public final class C11161O {

    /* renamed from: b */
    public static final C11161O f47502b = new C11161O(new C11183f0((C11162P) null, (C11179d0) null, (C11147A) null, (C11167V) null, (LinkedHashMap) null, 63));

    /* renamed from: c */
    public static final C11161O f47503c = new C11161O(new C11183f0((C11162P) null, (C11179d0) null, (C11147A) null, (C11167V) null, (LinkedHashMap) null, 47));

    /* renamed from: a */
    public final C11183f0 f47504a;

    public C11161O(C11183f0 c11183f0) {
        this.f47504a = c11183f0;
    }

    /* renamed from: a */
    public final C11161O m18406a(C11161O c11161o) {
        C11183f0 c11183f0 = c11161o.f47504a;
        C11162P c11162p = c11183f0.f47568a;
        if (c11162p == null) {
            c11162p = this.f47504a.f47568a;
        }
        C11179d0 c11179d0 = c11183f0.f47569b;
        if (c11179d0 == null) {
            c11179d0 = this.f47504a.f47569b;
        }
        C11147A c11147a = c11183f0.f47570c;
        if (c11147a == null) {
            c11147a = this.f47504a.f47570c;
        }
        C11167V c11167v = c11183f0.f47571d;
        if (c11167v == null) {
            c11167v = this.f47504a.f47571d;
        }
        return new C11161O(new C11183f0(c11162p, c11179d0, c11147a, c11167v, c11183f0.f47572e || this.f47504a.f47572e, AbstractC1125G.m2229h0(this.f47504a.f47573f, c11183f0.f47573f)));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C11161O) && AbstractC5444k.m9023c(((C11161O) obj).f47504a, this.f47504a);
    }

    public final int hashCode() {
        return this.f47504a.hashCode();
    }

    public final String toString() {
        if (equals(f47502b)) {
            return "ExitTransition.None";
        }
        if (equals(f47503c)) {
            return "ExitTransition.KeepUntilTransitionsFinished";
        }
        StringBuilder sb = new StringBuilder("ExitTransition: \nFade - ");
        C11183f0 c11183f0 = this.f47504a;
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
        sb.append(",\nKeepUntilTransitionsFinished - ");
        sb.append(c11183f0.f47572e);
        return sb.toString();
    }
}
