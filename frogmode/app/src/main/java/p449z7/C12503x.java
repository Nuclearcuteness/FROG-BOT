package p449z7;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TreeMap;
import p008B.AbstractC0203L;
import p016B7.AbstractC0387c;
import p041E6.C0911j;
import p050F6.AbstractC1145n;
import p050F6.C1157z;
import p188W.C5144k0;
import p195W6.AbstractC5444k;
import p204X6.InterfaceC5668a;
import p213Y6.AbstractC5779a;
import p266e7.AbstractC7056w;

/* renamed from: z7.x */
/* loaded from: classes.dex */
public final class C12503x implements Iterable, InterfaceC5668a {

    /* renamed from: m */
    public final String[] f52722m;

    public C12503x(String[] strArr) {
        this.f52722m = strArr;
    }

    /* renamed from: a */
    public final String m19768a(String str) {
        AbstractC5444k.m9028h(str, "name");
        String[] strArr = this.f52722m;
        int length = strArr.length - 2;
        int m9606z = AbstractC5779a.m9606z(length, 0, -2);
        if (m9606z > length) {
            return null;
        }
        while (!AbstractC7056w.m12384B0(str, strArr[length], true)) {
            if (length == m9606z) {
                return null;
            }
            length -= 2;
        }
        return strArr[length + 1];
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C12503x) {
            return Arrays.equals(this.f52722m, ((C12503x) obj).f52722m);
        }
        return false;
    }

    /* renamed from: h */
    public final String m19769h(int i8) {
        return this.f52722m[i8 * 2];
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f52722m);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        int size = size();
        C0911j[] c0911jArr = new C0911j[size];
        for (int i8 = 0; i8 < size; i8++) {
            c0911jArr[i8] = new C0911j(m19769h(i8), m19772l(i8));
        }
        return AbstractC5444k.m9030j(c0911jArr);
    }

    /* renamed from: j */
    public final C5144k0 m19770j() {
        C5144k0 c5144k0 = new C5144k0(4);
        ArrayList arrayList = c5144k0.f20693a;
        AbstractC5444k.m9028h(arrayList, "<this>");
        String[] strArr = this.f52722m;
        AbstractC5444k.m9028h(strArr, "elements");
        arrayList.addAll(AbstractC1145n.m2259S(strArr));
        return c5144k0;
    }

    /* renamed from: k */
    public final TreeMap m19771k() {
        Comparator comparator = String.CASE_INSENSITIVE_ORDER;
        AbstractC5444k.m9027g(comparator, "CASE_INSENSITIVE_ORDER");
        TreeMap treeMap = new TreeMap(comparator);
        int size = size();
        for (int i8 = 0; i8 < size; i8++) {
            String m19769h = m19769h(i8);
            Locale locale = Locale.US;
            String m516q = AbstractC0203L.m516q(locale, "US", m19769h, locale, "this as java.lang.String).toLowerCase(locale)");
            List list = (List) treeMap.get(m516q);
            if (list == null) {
                list = new ArrayList(2);
                treeMap.put(m516q, list);
            }
            list.add(m19772l(i8));
        }
        return treeMap;
    }

    /* renamed from: l */
    public final String m19772l(int i8) {
        return this.f52722m[(i8 * 2) + 1];
    }

    /* renamed from: m */
    public final List m19773m(String str) {
        AbstractC5444k.m9028h(str, "name");
        int size = size();
        ArrayList arrayList = null;
        for (int i8 = 0; i8 < size; i8++) {
            if (str.equalsIgnoreCase(m19769h(i8))) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(m19772l(i8));
            }
        }
        if (arrayList == null) {
            return C1157z.f3959m;
        }
        List unmodifiableList = Collections.unmodifiableList(arrayList);
        AbstractC5444k.m9027g(unmodifiableList, "{\n      Collections.unmodifiableList(result)\n    }");
        return unmodifiableList;
    }

    public final int size() {
        return this.f52722m.length / 2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int size = size();
        for (int i8 = 0; i8 < size; i8++) {
            String m19769h = m19769h(i8);
            String m19772l = m19772l(i8);
            sb.append(m19769h);
            sb.append(": ");
            if (AbstractC0387c.m948r(m19769h)) {
                m19772l = "██";
            }
            sb.append(m19772l);
            sb.append("\n");
        }
        String sb2 = sb.toString();
        AbstractC5444k.m9027g(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }
}
