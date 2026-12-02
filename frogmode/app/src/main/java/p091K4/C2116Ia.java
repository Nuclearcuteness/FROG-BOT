package p091K4;

import java.util.Map;
import p195W6.AbstractC5444k;

/* renamed from: K4.Ia */
/* loaded from: classes3.dex */
public final class C2116Ia {

    /* renamed from: a */
    public final int f7669a;

    /* renamed from: b */
    public final Map f7670b;

    public C2116Ia(int i8, Map map) {
        this.f7669a = i8;
        this.f7670b = map;
    }

    /* renamed from: a */
    public static C2116Ia m4258a(C2116Ia c2116Ia, int i8) {
        Map map = c2116Ia.f7670b;
        c2116Ia.getClass();
        return new C2116Ia(i8, map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2116Ia)) {
            return false;
        }
        C2116Ia c2116Ia = (C2116Ia) obj;
        return this.f7669a == c2116Ia.f7669a && AbstractC5444k.m9023c(this.f7670b, c2116Ia.f7670b);
    }

    public final int hashCode() {
        return this.f7670b.hashCode() + (this.f7669a * 31);
    }

    public final String toString() {
        return "Episode(number=" + this.f7669a + ", languages=" + this.f7670b + ")";
    }
}
