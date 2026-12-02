package p449z7;

import java.util.ArrayList;
import java.util.Set;
import p050F6.AbstractC1147p;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;

/* renamed from: z7.k */
/* loaded from: classes.dex */
public final class C12490k {

    /* renamed from: c */
    public static final C12490k f52670c = new C12490k(AbstractC1147p.m2337w1(new ArrayList()), null);

    /* renamed from: a */
    public final Set f52671a;

    /* renamed from: b */
    public final AbstractC4759u f52672b;

    public C12490k(Set set, AbstractC4759u abstractC4759u) {
        this.f52671a = set;
        this.f52672b = abstractC4759u;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C12490k)) {
            return false;
        }
        C12490k c12490k = (C12490k) obj;
        return AbstractC5444k.m9023c(c12490k.f52671a, this.f52671a) && AbstractC5444k.m9023c(c12490k.f52672b, this.f52672b);
    }

    public final int hashCode() {
        int hashCode = (this.f52671a.hashCode() + 1517) * 41;
        AbstractC4759u abstractC4759u = this.f52672b;
        return hashCode + (abstractC4759u != null ? abstractC4759u.hashCode() : 0);
    }
}
