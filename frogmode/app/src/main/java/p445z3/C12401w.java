package p445z3;

import android.os.Bundle;
import p195W6.AbstractC5444k;

/* renamed from: z3.w */
/* loaded from: classes.dex */
public final class C12401w implements Comparable {

    /* renamed from: m */
    public final AbstractC12403y f52347m;

    /* renamed from: n */
    public final Bundle f52348n;

    /* renamed from: o */
    public final boolean f52349o;

    /* renamed from: p */
    public final int f52350p;

    /* renamed from: q */
    public final boolean f52351q;

    public C12401w(AbstractC12403y abstractC12403y, Bundle bundle, boolean z8, int i8, boolean z9) {
        AbstractC5444k.m9028h(abstractC12403y, "destination");
        this.f52347m = abstractC12403y;
        this.f52348n = bundle;
        this.f52349o = z8;
        this.f52350p = i8;
        this.f52351q = z9;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C12401w c12401w) {
        AbstractC5444k.m9028h(c12401w, "other");
        boolean z8 = c12401w.f52349o;
        boolean z9 = this.f52349o;
        if (z9 && !z8) {
            return 1;
        }
        if (!z9 && z8) {
            return -1;
        }
        int i8 = this.f52350p - c12401w.f52350p;
        if (i8 > 0) {
            return 1;
        }
        if (i8 < 0) {
            return -1;
        }
        Bundle bundle = c12401w.f52348n;
        Bundle bundle2 = this.f52348n;
        if (bundle2 != null && bundle == null) {
            return 1;
        }
        if (bundle2 == null && bundle != null) {
            return -1;
        }
        if (bundle2 != null) {
            int size = bundle2.size();
            AbstractC5444k.m9025e(bundle);
            int size2 = size - bundle.size();
            if (size2 > 0) {
                return 1;
            }
            if (size2 < 0) {
                return -1;
            }
        }
        boolean z10 = c12401w.f52351q;
        boolean z11 = this.f52351q;
        if (!z11 || z10) {
            return (z11 || !z10) ? 0 : -1;
        }
        return 1;
    }
}
