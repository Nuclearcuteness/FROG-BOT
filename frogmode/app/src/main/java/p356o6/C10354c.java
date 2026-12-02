package p356o6;

import java.util.Collections;
import java.util.Map;

/* renamed from: o6.c */
/* loaded from: classes3.dex */
public final class C10354c {

    /* renamed from: a */
    public final String f44211a;

    /* renamed from: b */
    public final Map f44212b;

    public C10354c(String str, Map map) {
        this.f44211a = str;
        this.f44212b = map;
    }

    /* renamed from: a */
    public static C10354c m16581a(String str) {
        return new C10354c(str, Collections.EMPTY_MAP);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10354c)) {
            return false;
        }
        C10354c c10354c = (C10354c) obj;
        return this.f44211a.equals(c10354c.f44211a) && this.f44212b.equals(c10354c.f44212b);
    }

    public final int hashCode() {
        return this.f44212b.hashCode() + (this.f44211a.hashCode() * 31);
    }

    public final String toString() {
        return "FieldDescriptor{name=" + this.f44211a + ", properties=" + this.f44212b.values() + "}";
    }
}
