package p399u;

import java.util.LinkedHashMap;
import java.util.Map;
import p050F6.C1119A;
import p195W6.AbstractC5444k;
import p395t2.AbstractC10980c;

/* renamed from: u.f0 */
/* loaded from: classes.dex */
public final class C11183f0 {

    /* renamed from: a */
    public final C11162P f47568a;

    /* renamed from: b */
    public final C11179d0 f47569b;

    /* renamed from: c */
    public final C11147A f47570c;

    /* renamed from: d */
    public final C11167V f47571d;

    /* renamed from: e */
    public final boolean f47572e;

    /* renamed from: f */
    public final Map f47573f;

    public C11183f0(C11162P c11162p, C11179d0 c11179d0, C11147A c11147a, C11167V c11167v, boolean z8, Map map) {
        this.f47568a = c11162p;
        this.f47569b = c11179d0;
        this.f47570c = c11147a;
        this.f47571d = c11167v;
        this.f47572e = z8;
        this.f47573f = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11183f0)) {
            return false;
        }
        C11183f0 c11183f0 = (C11183f0) obj;
        return AbstractC5444k.m9023c(this.f47568a, c11183f0.f47568a) && AbstractC5444k.m9023c(this.f47569b, c11183f0.f47569b) && AbstractC5444k.m9023c(this.f47570c, c11183f0.f47570c) && AbstractC5444k.m9023c(this.f47571d, c11183f0.f47571d) && this.f47572e == c11183f0.f47572e && AbstractC5444k.m9023c(this.f47573f, c11183f0.f47573f);
    }

    public final int hashCode() {
        C11162P c11162p = this.f47568a;
        int hashCode = (c11162p == null ? 0 : c11162p.hashCode()) * 31;
        C11179d0 c11179d0 = this.f47569b;
        int hashCode2 = (hashCode + (c11179d0 == null ? 0 : c11179d0.hashCode())) * 31;
        C11147A c11147a = this.f47570c;
        int hashCode3 = (hashCode2 + (c11147a == null ? 0 : c11147a.hashCode())) * 31;
        C11167V c11167v = this.f47571d;
        return this.f47573f.hashCode() + ((AbstractC10980c.m17930l(this.f47572e) + ((hashCode3 + (c11167v != null ? c11167v.hashCode() : 0)) * 31)) * 31);
    }

    public final String toString() {
        return "TransitionData(fade=" + this.f47568a + ", slide=" + this.f47569b + ", changeSize=" + this.f47570c + ", scale=" + this.f47571d + ", hold=" + this.f47572e + ", effectsMap=" + this.f47573f + ')';
    }

    public /* synthetic */ C11183f0(C11162P c11162p, C11179d0 c11179d0, C11147A c11147a, C11167V c11167v, LinkedHashMap linkedHashMap, int i8) {
        this((i8 & 1) != 0 ? null : c11162p, (i8 & 2) != 0 ? null : c11179d0, (i8 & 4) != 0 ? null : c11147a, (i8 & 8) != 0 ? null : c11167v, (i8 & 16) == 0, (i8 & 32) != 0 ? C1119A.f3913m : linkedHashMap);
    }
}
