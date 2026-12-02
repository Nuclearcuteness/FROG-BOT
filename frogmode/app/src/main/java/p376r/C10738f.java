package p376r;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* renamed from: r.f */
/* loaded from: classes.dex */
public class C10738f implements Iterable {

    /* renamed from: m */
    public C10735c f45692m;

    /* renamed from: n */
    public C10735c f45693n;

    /* renamed from: o */
    public final WeakHashMap f45694o = new WeakHashMap();

    /* renamed from: p */
    public int f45695p = 0;

    /* renamed from: a */
    public C10735c mo17206a(Object obj) {
        C10735c c10735c = this.f45692m;
        while (c10735c != null && !c10735c.f45685m.equals(obj)) {
            c10735c = c10735c.f45687o;
        }
        return c10735c;
    }

    /* renamed from: b */
    public Object mo17207b(Object obj) {
        C10735c mo17206a = mo17206a(obj);
        if (mo17206a == null) {
            return null;
        }
        this.f45695p--;
        WeakHashMap weakHashMap = this.f45694o;
        if (!weakHashMap.isEmpty()) {
            Iterator it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((AbstractC10737e) it.next()).mo17208a(mo17206a);
            }
        }
        C10735c c10735c = mo17206a.f45688p;
        if (c10735c != null) {
            c10735c.f45687o = mo17206a.f45687o;
        } else {
            this.f45692m = mo17206a.f45687o;
        }
        C10735c c10735c2 = mo17206a.f45687o;
        if (c10735c2 != null) {
            c10735c2.f45688p = c10735c;
        } else {
            this.f45693n = c10735c;
        }
        mo17206a.f45687o = null;
        mo17206a.f45688p = null;
        return mo17206a.f45686n;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0048, code lost:
    
        if (r3.hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0050, code lost:
    
        if (((p376r.C10734b) r7).hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0052, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0053, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C10738f)) {
            return false;
        }
        C10738f c10738f = (C10738f) obj;
        if (this.f45695p != c10738f.f45695p) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = c10738f.iterator();
        while (true) {
            C10734b c10734b = (C10734b) it;
            if (!c10734b.hasNext()) {
                break;
            }
            C10734b c10734b2 = (C10734b) it2;
            if (!c10734b2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) c10734b.next();
            Object next = c10734b2.next();
            if ((entry != null || next == null) && (entry == null || entry.equals(next))) {
            }
        }
        return false;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int i8 = 0;
        while (true) {
            C10734b c10734b = (C10734b) it;
            if (!c10734b.hasNext()) {
                return i8;
            }
            i8 += ((Map.Entry) c10734b.next()).hashCode();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        C10734b c10734b = new C10734b(this.f45692m, this.f45693n, 0);
        this.f45694o.put(c10734b, Boolean.FALSE);
        return c10734b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            C10734b c10734b = (C10734b) it;
            if (!c10734b.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) c10734b.next()).toString());
            if (c10734b.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
