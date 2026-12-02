package p050F6;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import p195W6.AbstractC5444k;

/* renamed from: F6.r */
/* loaded from: classes.dex */
public abstract class AbstractC1149r extends AbstractC1148q {
    /* renamed from: q0 */
    public static int m2354q0(Iterable iterable, int i8) {
        AbstractC5444k.m9028h(iterable, "<this>");
        return iterable instanceof Collection ? ((Collection) iterable).size() : i8;
    }

    /* renamed from: r0 */
    public static ArrayList m2355r0(Iterable iterable) {
        AbstractC5444k.m9028h(iterable, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            AbstractC1154w.m2361v0(arrayList, (Iterable) it.next());
        }
        return arrayList;
    }
}
