package p121O0;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import p041E6.InterfaceC0906e;
import p169T7.AbstractC4587d;
import p195W6.AbstractC5444k;
import p204X6.InterfaceC5668a;
import p395t2.AbstractC10980c;

/* renamed from: O0.k */
/* loaded from: classes.dex */
public final class C3223k implements Iterable, InterfaceC5668a {

    /* renamed from: m */
    public final LinkedHashMap f11622m = new LinkedHashMap();

    /* renamed from: n */
    public boolean f11623n;

    /* renamed from: o */
    public boolean f11624o;

    /* renamed from: a */
    public final Object m5609a(C3235w c3235w) {
        Object obj = this.f11622m.get(c3235w);
        if (obj != null) {
            return obj;
        }
        throw new IllegalStateException("Key not present: " + c3235w + " - consider getOrElse or getOrNull");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3223k)) {
            return false;
        }
        C3223k c3223k = (C3223k) obj;
        return AbstractC5444k.m9023c(this.f11622m, c3223k.f11622m) && this.f11623n == c3223k.f11623n && this.f11624o == c3223k.f11624o;
    }

    /* renamed from: h */
    public final void m5610h(C3235w c3235w, Object obj) {
        boolean z8 = obj instanceof C3213a;
        LinkedHashMap linkedHashMap = this.f11622m;
        if (!z8 || !linkedHashMap.containsKey(c3235w)) {
            linkedHashMap.put(c3235w, obj);
            return;
        }
        Object obj2 = linkedHashMap.get(c3235w);
        AbstractC5444k.m9026f(obj2, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
        C3213a c3213a = (C3213a) obj2;
        C3213a c3213a2 = (C3213a) obj;
        String str = c3213a2.f11578a;
        if (str == null) {
            str = c3213a.f11578a;
        }
        InterfaceC0906e interfaceC0906e = c3213a2.f11579b;
        if (interfaceC0906e == null) {
            interfaceC0906e = c3213a.f11579b;
        }
        linkedHashMap.put(c3235w, new C3213a(str, interfaceC0906e));
    }

    public final int hashCode() {
        return AbstractC10980c.m17930l(this.f11624o) + ((AbstractC10980c.m17930l(this.f11623n) + (this.f11622m.hashCode() * 31)) * 31);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f11622m.entrySet().iterator();
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        if (this.f11623n) {
            sb.append("mergeDescendants=true");
            str = ", ";
        } else {
            str = "";
        }
        if (this.f11624o) {
            sb.append(str);
            sb.append("isClearingSemantics=true");
            str = ", ";
        }
        for (Map.Entry entry : this.f11622m.entrySet()) {
            C3235w c3235w = (C3235w) entry.getKey();
            Object value = entry.getValue();
            sb.append(str);
            sb.append(c3235w.f11685a);
            sb.append(" : ");
            sb.append(value);
            str = ", ";
        }
        return AbstractC4587d.m7637O(this) + "{ " + ((Object) sb) + " }";
    }
}
