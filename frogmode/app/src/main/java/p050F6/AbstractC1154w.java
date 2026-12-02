package p050F6;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import p059G6.C1326d;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5433A;
import p195W6.AbstractC5444k;
import p204X6.InterfaceC5668a;
import p204X6.InterfaceC5669b;
import p259d7.InterfaceC6902m;

/* renamed from: F6.w */
/* loaded from: classes.dex */
public abstract class AbstractC1154w extends AbstractC1153v {
    /* renamed from: A0 */
    public static Object m2358A0(List list) {
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.remove(0);
    }

    /* renamed from: B0 */
    public static Object m2359B0(List list) {
        AbstractC5444k.m9028h(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.remove(AbstractC1148q.m2344g0(list));
    }

    /* renamed from: u0 */
    public static void m2360u0(C1326d c1326d, InterfaceC6902m interfaceC6902m) {
        AbstractC5444k.m9028h(interfaceC6902m, "elements");
        Iterator it = interfaceC6902m.iterator();
        while (it.hasNext()) {
            c1326d.add(it.next());
        }
    }

    /* renamed from: v0 */
    public static void m2361v0(Collection collection, Iterable iterable) {
        AbstractC5444k.m9028h(collection, "<this>");
        AbstractC5444k.m9028h(iterable, "elements");
        if (iterable instanceof Collection) {
            collection.addAll((Collection) iterable);
            return;
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            collection.add(it.next());
        }
    }

    /* renamed from: w0 */
    public static final Collection m2362w0(Iterable iterable) {
        AbstractC5444k.m9028h(iterable, "<this>");
        return iterable instanceof Collection ? (Collection) iterable : AbstractC1147p.m2332r1(iterable);
    }

    /* renamed from: x0 */
    public static final boolean m2363x0(Iterable iterable, InterfaceC5042c interfaceC5042c, boolean z8) {
        Iterator it = iterable.iterator();
        boolean z9 = false;
        while (it.hasNext()) {
            if (((Boolean) interfaceC5042c.mo350c(it.next())).booleanValue() == z8) {
                it.remove();
                z9 = true;
            }
        }
        return z9;
    }

    /* renamed from: y0 */
    public static void m2364y0(InterfaceC5042c interfaceC5042c, List list) {
        int m2344g0;
        AbstractC5444k.m9028h(list, "<this>");
        AbstractC5444k.m9028h(interfaceC5042c, "predicate");
        if (!(list instanceof RandomAccess)) {
            if ((list instanceof InterfaceC5668a) && !(list instanceof InterfaceC5669b)) {
                AbstractC5433A.m9012f(list, "kotlin.collections.MutableIterable");
                throw null;
            }
            try {
                m2363x0(list, interfaceC5042c, true);
                return;
            } catch (ClassCastException e3) {
                AbstractC5444k.m9031k(e3, AbstractC5433A.class.getName());
                throw e3;
            }
        }
        int m2344g02 = AbstractC1148q.m2344g0(list);
        int i8 = 0;
        if (m2344g02 >= 0) {
            int i9 = 0;
            while (true) {
                Object obj = list.get(i8);
                if (!((Boolean) interfaceC5042c.mo350c(obj)).booleanValue()) {
                    if (i9 != i8) {
                        list.set(i9, obj);
                    }
                    i9++;
                }
                if (i8 == m2344g02) {
                    break;
                } else {
                    i8++;
                }
            }
            i8 = i9;
        }
        if (i8 >= list.size() || i8 > (m2344g0 = AbstractC1148q.m2344g0(list))) {
            return;
        }
        while (true) {
            list.remove(m2344g0);
            if (m2344g0 == i8) {
                return;
            } else {
                m2344g0--;
            }
        }
    }

    /* renamed from: z0 */
    public static void m2365z0(Iterable iterable, InterfaceC5042c interfaceC5042c) {
        AbstractC5444k.m9028h(iterable, "<this>");
        m2363x0(iterable, interfaceC5042c, true);
    }
}
