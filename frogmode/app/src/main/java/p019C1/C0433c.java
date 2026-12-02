package p019C1;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p195W6.AbstractC5444k;

/* renamed from: C1.c */
/* loaded from: classes.dex */
public final class C0433c {

    /* renamed from: a */
    public final LinkedHashMap f1535a;

    /* renamed from: b */
    public final C0431a f1536b;

    public C0433c(LinkedHashMap linkedHashMap, boolean z8) {
        this.f1535a = linkedHashMap;
        this.f1536b = new C0431a(z8);
    }

    /* renamed from: a */
    public final Map m1031a() {
        C0911j c0911j;
        Set<Map.Entry> entrySet = this.f1535a.entrySet();
        int m2224c0 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(entrySet, 10));
        if (m2224c0 < 16) {
            m2224c0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(m2224c0);
        for (Map.Entry entry : entrySet) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                Object key = entry.getKey();
                byte[] bArr = (byte[]) value;
                byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
                AbstractC5444k.m9027g(copyOf, "copyOf(this, size)");
                c0911j = new C0911j(key, copyOf);
            } else {
                c0911j = new C0911j(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(c0911j.f3268m, c0911j.f3269n);
        }
        Map unmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        AbstractC5444k.m9027g(unmodifiableMap, "unmodifiableMap(map)");
        return unmodifiableMap;
    }

    /* renamed from: b */
    public final void m1032b() {
        if (this.f1536b.f1533a.get()) {
            throw new IllegalStateException("Do mutate preferences once returned to DataStore.");
        }
    }

    /* renamed from: c */
    public final Object m1033c(C0436f c0436f) {
        AbstractC5444k.m9028h(c0436f, "key");
        Object obj = this.f1535a.get(c0436f);
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
        AbstractC5444k.m9027g(copyOf, "copyOf(this, size)");
        return copyOf;
    }

    /* renamed from: d */
    public final void m1034d(C0436f c0436f) {
        AbstractC5444k.m9028h(c0436f, "key");
        m1032b();
        this.f1535a.remove(c0436f);
    }

    /* renamed from: e */
    public final void m1035e(C0436f c0436f, Object obj) {
        AbstractC5444k.m9028h(c0436f, "key");
        m1036f(c0436f, obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0062 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[LOOP:0: B:10:0x002c->B:24:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(Object obj) {
        boolean z8;
        if (obj instanceof C0433c) {
            C0433c c0433c = (C0433c) obj;
            LinkedHashMap linkedHashMap = c0433c.f1535a;
            LinkedHashMap linkedHashMap2 = this.f1535a;
            if (linkedHashMap != linkedHashMap2) {
                if (linkedHashMap.size() == linkedHashMap2.size()) {
                    LinkedHashMap linkedHashMap3 = c0433c.f1535a;
                    if (!linkedHashMap3.isEmpty()) {
                        for (Map.Entry entry : linkedHashMap3.entrySet()) {
                            Object obj2 = linkedHashMap2.get(entry.getKey());
                            if (obj2 != null) {
                                Object value = entry.getValue();
                                if (!(value instanceof byte[])) {
                                    z8 = AbstractC5444k.m9023c(value, obj2);
                                } else if ((obj2 instanceof byte[]) && Arrays.equals((byte[]) value, (byte[]) obj2)) {
                                    z8 = true;
                                }
                                if (z8) {
                                }
                            }
                            z8 = false;
                            if (z8) {
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* renamed from: f */
    public final void m1036f(C0436f c0436f, Object obj) {
        AbstractC5444k.m9028h(c0436f, "key");
        m1032b();
        if (obj == null) {
            m1034d(c0436f);
            return;
        }
        boolean z8 = obj instanceof Set;
        LinkedHashMap linkedHashMap = this.f1535a;
        if (z8) {
            Set unmodifiableSet = Collections.unmodifiableSet(AbstractC1147p.m2337w1((Set) obj));
            AbstractC5444k.m9027g(unmodifiableSet, "unmodifiableSet(set.toSet())");
            linkedHashMap.put(c0436f, unmodifiableSet);
        } else {
            if (!(obj instanceof byte[])) {
                linkedHashMap.put(c0436f, obj);
                return;
            }
            byte[] bArr = (byte[]) obj;
            byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
            AbstractC5444k.m9027g(copyOf, "copyOf(this, size)");
            linkedHashMap.put(c0436f, copyOf);
        }
    }

    public final int hashCode() {
        Iterator it = this.f1535a.entrySet().iterator();
        int i8 = 0;
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            i8 += value instanceof byte[] ? Arrays.hashCode((byte[]) value) : value.hashCode();
        }
        return i8;
    }

    public final String toString() {
        return AbstractC1147p.m2306R0(this.f1535a.entrySet(), ",\n", "{\n", "\n}", 0, null, C0432b.f1534n, 24);
    }

    public /* synthetic */ C0433c(boolean z8) {
        this(new LinkedHashMap(), z8);
    }
}
