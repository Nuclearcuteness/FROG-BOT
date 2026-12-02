package p180V0;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1154w;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: V0.s */
/* loaded from: classes3.dex */
public final class C4870s {

    /* renamed from: a */
    public final ArrayList f19466a;

    public C4870s(InterfaceC4869r... interfaceC4869rArr) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (interfaceC4869rArr.length > 0) {
            InterfaceC4869r interfaceC4869r = interfaceC4869rArr[0];
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            if (list.size() != 1) {
                throw new IllegalArgumentException(AbstractC5147m.m8447r(AbstractC5147m.m8452w("'", str, "' must be unique. Actual [ ["), AbstractC1147p.m2306R0(list, null, null, null, 0, null, null, 63), ']').toString());
            }
            AbstractC1154w.m2361v0(arrayList, list);
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        this.f19466a = arrayList2;
        if (arrayList2.size() <= 0) {
            return;
        }
        arrayList2.get(0).getClass();
        throw new ClassCastException();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4870s) && AbstractC5444k.m9023c(this.f19466a, ((C4870s) obj).f19466a);
    }

    public final int hashCode() {
        return this.f19466a.hashCode();
    }
}
