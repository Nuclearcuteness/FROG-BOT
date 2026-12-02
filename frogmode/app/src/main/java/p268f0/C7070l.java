package p268f0;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1148q;
import p129P.AbstractC3487a;
import p129P.AbstractC3489c;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5147m;
import p195W6.AbstractC5445l;
import p247c4.C6491A;

/* renamed from: f0.l */
/* loaded from: classes.dex */
public final class C7070l implements InterfaceC7069k {

    /* renamed from: a */
    public final AbstractC5445l f28430a;

    /* renamed from: b */
    public final LinkedHashMap f28431b;

    /* renamed from: c */
    public final LinkedHashMap f28432c;

    /* JADX WARN: Multi-variable type inference failed */
    public C7070l(Map map, InterfaceC5042c interfaceC5042c) {
        this.f28430a = (AbstractC5445l) interfaceC5042c;
        this.f28431b = map != null ? AbstractC1125G.m2235n0(map) : new LinkedHashMap();
        this.f28432c = new LinkedHashMap();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [V6.c, W6.l] */
    @Override // p268f0.InterfaceC7069k
    /* renamed from: a */
    public final boolean mo1553a(Object obj) {
        return ((Boolean) this.f28430a.mo350c(obj)).booleanValue();
    }

    /* renamed from: b */
    public final Map m12399b() {
        LinkedHashMap m2235n0 = AbstractC1125G.m2235n0(this.f28431b);
        for (Map.Entry entry : this.f28432c.entrySet()) {
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            if (list.size() == 1) {
                Object mo15a = ((InterfaceC5040a) list.get(0)).mo15a();
                if (mo15a == null) {
                    continue;
                } else {
                    if (!mo1553a(mo15a)) {
                        throw new IllegalStateException(AbstractC3489c.m6439S(mo15a).toString());
                    }
                    m2235n0.put(str, AbstractC1148q.m2341d0(mo15a));
                }
            } else {
                int size = list.size();
                ArrayList arrayList = new ArrayList(size);
                for (int i8 = 0; i8 < size; i8++) {
                    Object mo15a2 = ((InterfaceC5040a) list.get(i8)).mo15a();
                    if (mo15a2 != null && !mo1553a(mo15a2)) {
                        throw new IllegalStateException(AbstractC3489c.m6439S(mo15a2).toString());
                    }
                    arrayList.add(mo15a2);
                }
                m2235n0.put(str, arrayList);
            }
        }
        return m2235n0;
    }

    @Override // p268f0.InterfaceC7069k
    /* renamed from: c */
    public final InterfaceC7068j mo1555c(String str, InterfaceC5040a interfaceC5040a) {
        int length = str.length();
        for (int i8 = 0; i8 < length; i8++) {
            if (!AbstractC3487a.m6315U(str.charAt(i8))) {
                LinkedHashMap linkedHashMap = this.f28432c;
                Object obj = linkedHashMap.get(str);
                if (obj == null) {
                    obj = AbstractC5147m.m8453x(str, linkedHashMap);
                }
                ((List) obj).add(interfaceC5040a);
                return new C6491A(this, str, interfaceC5040a);
            }
        }
        throw new IllegalArgumentException("Registered key is empty or blank");
    }

    @Override // p268f0.InterfaceC7069k
    /* renamed from: d */
    public final Object mo1556d(String str) {
        LinkedHashMap linkedHashMap = this.f28431b;
        List list = (List) linkedHashMap.remove(str);
        if (list == null || list.isEmpty()) {
            return null;
        }
        if (list.size() > 1) {
            linkedHashMap.put(str, list.subList(1, list.size()));
        }
        return list.get(0);
    }
}
