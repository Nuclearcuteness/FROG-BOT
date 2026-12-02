package com.anilili.data.model;

import java.util.ArrayList;
import java.util.Map;
import p050F6.AbstractC1149r;
import p050F6.C1157z;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p333m0.AbstractC10108l;
import p414v7.C11589d0;
import p423w7.AbstractC11841E;
import p423w7.AbstractC11843G;
import p423w7.AbstractC11857n;
import p423w7.AbstractC11858o;
import p423w7.C11849f;
import p423w7.C11869z;

/* loaded from: classes3.dex */
public final class CustomListNamesSerializer extends AbstractC11843G {
    public static final CustomListNamesSerializer INSTANCE = new CustomListNamesSerializer();
    public static final int $stable = 8;

    private CustomListNamesSerializer() {
        super(AbstractC10108l.m16108K(C11589d0.f49223a));
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0073, code lost:
    
        if (r4 != false) goto L34;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [F6.z] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Object, w7.n] */
    @Override // p423w7.AbstractC11843G
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AbstractC11857n transformDeserialize(AbstractC11857n abstractC11857n) {
        ?? r02;
        String mo19035a;
        AbstractC5444k.m9028h(abstractC11857n, "element");
        if (abstractC11857n instanceof C11849f) {
            r02 = new ArrayList();
            for (AbstractC11857n abstractC11857n2 : (Iterable) abstractC11857n) {
                if (abstractC11857n2 instanceof AbstractC11841E) {
                    if (!((AbstractC11841E) abstractC11857n2).mo19036h()) {
                        abstractC11857n2 = null;
                    }
                    AbstractC11841E abstractC11841E = (AbstractC11841E) abstractC11857n2;
                    if (abstractC11841E != null) {
                        mo19035a = abstractC11841E.mo19035a();
                    }
                    mo19035a = null;
                } else {
                    if (abstractC11857n2 instanceof C11869z) {
                        C11869z c11869z = (C11869z) abstractC11857n2;
                        Object obj = c11869z.get("enabled");
                        AbstractC11841E abstractC11841E2 = obj instanceof AbstractC11841E ? (AbstractC11841E) obj : null;
                        boolean m9023c = AbstractC5444k.m9023c(abstractC11841E2 != null ? abstractC11841E2.mo19035a() : null, "true");
                        Object obj2 = c11869z.get("name");
                        AbstractC11841E abstractC11841E3 = obj2 instanceof AbstractC11841E ? (AbstractC11841E) obj2 : null;
                        if (abstractC11841E3 != null) {
                            mo19035a = abstractC11841E3.mo19035a();
                            if (mo19035a != null) {
                            }
                        }
                    }
                    mo19035a = null;
                }
                if (mo19035a != null) {
                    r02.add(mo19035a);
                }
            }
        } else if (abstractC11857n instanceof C11869z) {
            r02 = new ArrayList();
            for (Map.Entry entry : ((Map) abstractC11857n).entrySet()) {
                String str = (String) entry.getKey();
                AbstractC11857n abstractC11857n3 = (AbstractC11857n) entry.getValue();
                AbstractC11841E abstractC11841E4 = abstractC11857n3 instanceof AbstractC11841E ? (AbstractC11841E) abstractC11857n3 : null;
                if (!AbstractC5444k.m9023c(abstractC11841E4 != null ? abstractC11841E4.mo19035a() : null, "true")) {
                    str = null;
                }
                if (str != null) {
                    r02.add(str);
                }
            }
        } else {
            r02 = C1157z.f3959m;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj3 : (Iterable) r02) {
            if (!AbstractC7049p.m12354c1((String) obj3)) {
                arrayList.add(obj3);
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(arrayList, 10));
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj4 = arrayList.get(i8);
            i8++;
            arrayList2.add(AbstractC11858o.m19045b((String) obj4));
        }
        return new C11849f(arrayList2);
    }
}
