package p380r4;

import java.util.Map;
import p050F6.C1119A;
import p195W6.AbstractC5444k;

/* renamed from: r4.q */
/* loaded from: classes.dex */
public final class C10790q {

    /* renamed from: b */
    public static final C10790q f45958b = new C10790q(C1119A.f3913m);

    /* renamed from: a */
    public final Map f45959a;

    public C10790q(Map map) {
        this.f45959a = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C10790q) {
            return AbstractC5444k.m9023c(this.f45959a, ((C10790q) obj).f45959a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f45959a.hashCode();
    }

    public final String toString() {
        return "Tags(tags=" + this.f45959a + ')';
    }
}
