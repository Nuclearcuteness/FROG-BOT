package p199X1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p335m2.C10132m;

/* renamed from: X1.k */
/* loaded from: classes3.dex */
public final class C5628k implements Iterable {

    /* renamed from: m */
    public final Object f22484m = new Object();

    /* renamed from: n */
    public final HashMap f22485n = new HashMap();

    /* renamed from: o */
    public Set f22486o = Collections.EMPTY_SET;

    /* renamed from: p */
    public List f22487p = Collections.EMPTY_LIST;

    /* renamed from: a */
    public final int m9380a(C10132m c10132m) {
        int intValue;
        synchronized (this.f22484m) {
            try {
                intValue = this.f22485n.containsKey(c10132m) ? ((Integer) this.f22485n.get(c10132m)).intValue() : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return intValue;
    }

    /* renamed from: b */
    public final void m9381b(C10132m c10132m) {
        synchronized (this.f22484m) {
            try {
                Integer num = (Integer) this.f22485n.get(c10132m);
                if (num == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList(this.f22487p);
                arrayList.remove(c10132m);
                this.f22487p = Collections.unmodifiableList(arrayList);
                if (num.intValue() == 1) {
                    this.f22485n.remove(c10132m);
                    HashSet hashSet = new HashSet(this.f22486o);
                    hashSet.remove(c10132m);
                    this.f22486o = Collections.unmodifiableSet(hashSet);
                } else {
                    this.f22485n.put(c10132m, Integer.valueOf(num.intValue() - 1));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        Iterator it;
        synchronized (this.f22484m) {
            it = this.f22487p.iterator();
        }
        return it;
    }
}
