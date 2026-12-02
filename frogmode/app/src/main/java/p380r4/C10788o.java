package p380r4;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import p041E6.C0911j;
import p050F6.C1119A;
import p195W6.AbstractC5444k;
import p204X6.InterfaceC5668a;

/* renamed from: r4.o */
/* loaded from: classes.dex */
public final class C10788o implements Iterable, InterfaceC5668a {

    /* renamed from: n */
    public static final C10788o f45949n = new C10788o(C1119A.f3913m);

    /* renamed from: m */
    public final Map f45950m;

    public C10788o(Map map) {
        this.f45950m = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C10788o) {
            return AbstractC5444k.m9023c(this.f45950m, ((C10788o) obj).f45950m);
        }
        return false;
    }

    public final int hashCode() {
        return this.f45950m.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        Map map = this.f45950m;
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            arrayList.add(new C0911j((String) entry.getKey(), (C10787n) entry.getValue()));
        }
        return arrayList.iterator();
    }

    public final String toString() {
        return "Parameters(entries=" + this.f45950m + ')';
    }
}
