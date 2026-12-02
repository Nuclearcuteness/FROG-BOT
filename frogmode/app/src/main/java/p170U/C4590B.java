package p170U;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import p195W6.AbstractC5444k;

/* renamed from: U.B */
/* loaded from: classes3.dex */
public final class C4590B {

    /* renamed from: a */
    public final Object f17818a;

    public C4590B(Map map) {
        this.f17818a = map;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.Map] */
    /* renamed from: a */
    public final Object m7665a(float f8) {
        Object next;
        Iterator it = this.f17818a.entrySet().iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                float abs = Math.abs(f8 - ((Number) ((Map.Entry) next).getValue()).floatValue());
                do {
                    Object next2 = it.next();
                    float abs2 = Math.abs(f8 - ((Number) ((Map.Entry) next2).getValue()).floatValue());
                    if (Float.compare(abs, abs2) > 0) {
                        next = next2;
                        abs = abs2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            return entry.getKey();
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.Map] */
    /* renamed from: b */
    public final Object m7666b(float f8, boolean z8) {
        Object next;
        Iterator it = this.f17818a.entrySet().iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                float floatValue = ((Number) ((Map.Entry) next).getValue()).floatValue();
                float f9 = z8 ? floatValue - f8 : f8 - floatValue;
                if (f9 < 0.0f) {
                    f9 = Float.POSITIVE_INFINITY;
                }
                do {
                    Object next2 = it.next();
                    float floatValue2 = ((Number) ((Map.Entry) next2).getValue()).floatValue();
                    float f10 = z8 ? floatValue2 - f8 : f8 - floatValue2;
                    if (f10 < 0.0f) {
                        f10 = Float.POSITIVE_INFINITY;
                    }
                    if (Float.compare(f9, f10) > 0) {
                        next = next2;
                        f9 = f10;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            return entry.getKey();
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.Map] */
    /* renamed from: c */
    public final float m7667c() {
        Float valueOf;
        Collection values = this.f17818a.values();
        AbstractC5444k.m9028h(values, "<this>");
        Iterator it = values.iterator();
        if (it.hasNext()) {
            float floatValue = ((Number) it.next()).floatValue();
            while (it.hasNext()) {
                floatValue = Math.min(floatValue, ((Number) it.next()).floatValue());
            }
            valueOf = Float.valueOf(floatValue);
        } else {
            valueOf = null;
        }
        if (valueOf != null) {
            return valueOf.floatValue();
        }
        return Float.NaN;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.Map] */
    /* renamed from: d */
    public final float m7668d(Object obj) {
        Float f8 = (Float) this.f17818a.get(obj);
        if (f8 != null) {
            return f8.floatValue();
        }
        return Float.NaN;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4590B)) {
            return false;
        }
        return AbstractC5444k.m9023c(this.f17818a, ((C4590B) obj).f17818a);
    }

    public final int hashCode() {
        return this.f17818a.hashCode() * 31;
    }

    public final String toString() {
        return "MapDraggableAnchors(" + this.f17818a + ')';
    }
}
