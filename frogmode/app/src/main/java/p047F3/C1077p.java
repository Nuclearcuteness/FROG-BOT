package p047F3;

import android.util.Log;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p056G3.AbstractC1242a;
import p174U3.C4749k;
import p195W6.AbstractC5444k;
import p247c4.C6503l;
import p380r4.C10788o;

/* renamed from: F3.p */
/* loaded from: classes.dex */
public final class C1077p {

    /* renamed from: a */
    public final LinkedHashMap f3818a;

    public C1077p(C10788o c10788o) {
        this.f3818a = AbstractC1125G.m2235n0(c10788o.f45950m);
    }

    /* renamed from: a */
    public void m2157a(AbstractC1242a... abstractC1242aArr) {
        AbstractC5444k.m9028h(abstractC1242aArr, "migrations");
        for (AbstractC1242a abstractC1242a : abstractC1242aArr) {
            int i8 = abstractC1242a.f4303a;
            LinkedHashMap linkedHashMap = this.f3818a;
            Integer valueOf = Integer.valueOf(i8);
            Object obj = linkedHashMap.get(valueOf);
            if (obj == null) {
                obj = new TreeMap();
                linkedHashMap.put(valueOf, obj);
            }
            TreeMap treeMap = (TreeMap) obj;
            int i9 = abstractC1242a.f4304b;
            if (treeMap.containsKey(Integer.valueOf(i9))) {
                Log.w("ROOM", "Overriding migration " + treeMap.get(Integer.valueOf(i9)) + " with " + abstractC1242a);
            }
            treeMap.put(Integer.valueOf(i9), abstractC1242a);
        }
    }

    /* renamed from: b */
    public C4749k m2158b(C6503l c6503l) {
        AbstractC5444k.m9028h(c6503l, "id");
        return (C4749k) this.f3818a.remove(c6503l);
    }

    /* renamed from: c */
    public List m2159c(String str) {
        AbstractC5444k.m9028h(str, "workSpecId");
        LinkedHashMap linkedHashMap = this.f3818a;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (AbstractC5444k.m9023c(((C6503l) entry.getKey()).f26241a, str)) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap2.keySet().iterator();
        while (it.hasNext()) {
            linkedHashMap.remove((C6503l) it.next());
        }
        return AbstractC1147p.m2332r1(linkedHashMap2.values());
    }

    /* renamed from: d */
    public C4749k m2160d(C6503l c6503l) {
        LinkedHashMap linkedHashMap = this.f3818a;
        Object obj = linkedHashMap.get(c6503l);
        if (obj == null) {
            obj = new C4749k(c6503l);
            linkedHashMap.put(c6503l, obj);
        }
        return (C4749k) obj;
    }

    public C1077p(int i8) {
        switch (i8) {
            case 1:
                this.f3818a = new LinkedHashMap();
                break;
            case 2:
                this.f3818a = new LinkedHashMap();
                break;
            case 3:
                this.f3818a = new LinkedHashMap(0, 0.75f, true);
                break;
            default:
                this.f3818a = new LinkedHashMap();
                break;
        }
    }
}
