package p320k5;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import p008B.AbstractC0203L;
import p050F6.C1144m;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p375q7.C10725c;

/* renamed from: k5.l6 */
/* loaded from: classes3.dex */
public final class C9344l6 {

    /* renamed from: a */
    public final C9334k6 f39356a;

    /* renamed from: b */
    public final String f39357b;

    /* renamed from: c */
    public final C9132P2 f39358c;

    /* renamed from: d */
    public final long f39359d;

    /* renamed from: e */
    public final ArrayList f39360e;

    /* renamed from: f */
    public final C1144m f39361f;

    /* renamed from: g */
    public final LinkedHashSet f39362g;

    /* renamed from: h */
    public final LinkedHashSet f39363h;

    /* renamed from: i */
    public final C10725c f39364i;

    public C9344l6(C9334k6 c9334k6, String str, C9132P2 c9132p2) {
        AbstractC5444k.m9028h(c9334k6, "initial");
        AbstractC5444k.m9028h(str, "scope");
        this.f39356a = c9334k6;
        this.f39357b = str;
        this.f39358c = c9132p2;
        this.f39359d = System.nanoTime();
        this.f39360e = new ArrayList();
        this.f39361f = new C1144m(AbstractC4759u.m7871M(c9334k6));
        this.f39362g = new LinkedHashSet();
        this.f39363h = new LinkedHashSet();
        this.f39364i = new C10725c();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9344l6)) {
            return false;
        }
        C9344l6 c9344l6 = (C9344l6) obj;
        return AbstractC5444k.m9023c(this.f39356a, c9344l6.f39356a) && AbstractC5444k.m9023c(this.f39357b, c9344l6.f39357b) && AbstractC5444k.m9023c(this.f39358c, c9344l6.f39358c);
    }

    public final int hashCode() {
        int m503d = AbstractC0203L.m503d(this.f39356a.hashCode() * 31, 31, this.f39357b);
        C9132P2 c9132p2 = this.f39358c;
        return m503d + (c9132p2 == null ? 0 : c9132p2.hashCode());
    }

    public final String toString() {
        return "Sequence(initial=" + this.f39356a + ", scope=" + this.f39357b + ", parent=" + this.f39358c + ")";
    }
}
