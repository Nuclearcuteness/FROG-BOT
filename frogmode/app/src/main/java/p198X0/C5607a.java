package p198X0;

import java.util.Locale;
import p169T7.AbstractC4587d;
import p195W6.AbstractC5444k;

/* renamed from: X0.a */
/* loaded from: classes.dex */
public final class C5607a {

    /* renamed from: a */
    public final Locale f22427a;

    public C5607a(Locale locale) {
        this.f22427a = locale;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C5607a)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return AbstractC5444k.m9023c(AbstractC4587d.m7656r(this.f22427a), AbstractC4587d.m7656r(((C5607a) obj).f22427a));
    }

    public final int hashCode() {
        return AbstractC4587d.m7656r(this.f22427a).hashCode();
    }

    public final String toString() {
        return AbstractC4587d.m7656r(this.f22427a);
    }
}
