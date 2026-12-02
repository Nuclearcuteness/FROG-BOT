package p437y4;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p195W6.AbstractC5444k;
import p248c5.AbstractC6537b;

/* renamed from: y4.R1 */
/* loaded from: classes3.dex */
public final class C12167R1 {

    /* renamed from: a */
    public final HashMap f51325a;

    /* renamed from: b */
    public final List[] f51326b;

    /* renamed from: c */
    public final String[][] f51327c;

    /* renamed from: d */
    public final int[] f51328d;

    /* renamed from: e */
    public final String[] f51329e;

    /* renamed from: f */
    public final int[] f51330f;

    /* renamed from: g */
    public final boolean[] f51331g;

    public C12167R1(List list) {
        Integer num;
        int i8;
        AbstractC5444k.m9028h(list, "entries");
        this.f51325a = new HashMap();
        int size = list.size();
        String[][] strArr = new String[size][];
        for (int i9 = 0; i9 < size; i9++) {
            C12243t c12243t = (C12243t) list.get(i9);
            ArrayList m11492K = AbstractC6537b.m11492K(c12243t.f51730b);
            long intValue = (c12243t.f51738j != null ? r9.intValue() : 0) + 1;
            int size2 = m11492K.size();
            String[] strArr2 = new String[size2];
            int i10 = 0;
            while (i10 < size2) {
                HashMap hashMap = this.f51325a;
                Object obj = m11492K.get(i10);
                Object obj2 = hashMap.get(obj);
                if (obj2 == null) {
                    i8 = size;
                    C12165Q1 c12165q1 = new C12165Q1((String) m11492K.get(i10));
                    hashMap.put(obj, c12165q1);
                    obj2 = c12165q1;
                } else {
                    i8 = size;
                }
                C12165Q1 c12165q12 = (C12165Q1) obj2;
                if (m11492K.indexOf(m11492K.get(i10)) == i10) {
                    c12165q12.f51317b += intValue;
                    if (!c12243t.f51739k.contains("Hentai")) {
                        c12165q12.f51318c += intValue;
                    }
                }
                strArr2[i10] = c12165q12.f51316a;
                i10++;
                size = i8;
            }
            strArr[i9] = strArr2;
        }
        this.f51327c = strArr;
        int size3 = list.size();
        int[] iArr = new int[size3];
        for (int i11 = 0; i11 < size3; i11++) {
            iArr[i11] = ((C12243t) list.get(i11)).f51729a;
        }
        this.f51328d = iArr;
        int size4 = list.size();
        String[] strArr3 = new String[size4];
        for (int i12 = 0; i12 < size4; i12++) {
            strArr3[i12] = ((C12243t) list.get(i12)).f51730b;
        }
        this.f51329e = strArr3;
        int size5 = list.size();
        int[] iArr2 = new int[size5];
        for (int i13 = 0; i13 < size5; i13++) {
            Integer num2 = ((C12243t) list.get(i13)).f51738j;
            iArr2[i13] = num2 != null ? num2.intValue() : 0;
        }
        this.f51330f = iArr2;
        int size6 = list.size();
        boolean[] zArr = new boolean[size6];
        for (int i14 = 0; i14 < size6; i14++) {
            zArr[i14] = ((C12243t) list.get(i14)).f51739k.contains("Hentai");
        }
        this.f51331g = zArr;
        Set keySet = this.f51325a.keySet();
        AbstractC5444k.m9027g(keySet, "<get-keys>(...)");
        Iterator it = keySet.iterator();
        if (it.hasNext()) {
            Integer valueOf = Integer.valueOf(((String) it.next()).length());
            while (it.hasNext()) {
                Integer valueOf2 = Integer.valueOf(((String) it.next()).length());
                if (valueOf.compareTo(valueOf2) < 0) {
                    valueOf = valueOf2;
                }
            }
            num = valueOf;
        } else {
            num = null;
        }
        int intValue2 = (num != null ? num.intValue() : 0) + 1;
        ArrayList[] arrayListArr = new ArrayList[intValue2];
        for (int i15 = 0; i15 < intValue2; i15++) {
            arrayListArr[i15] = new ArrayList();
        }
        Collection<C12165Q1> values = this.f51325a.values();
        AbstractC5444k.m9027g(values, "<get-values>(...)");
        for (C12165Q1 c12165q13 : values) {
            arrayListArr[c12165q13.f51316a.length()].add(c12165q13);
        }
        List[] listArr = new List[intValue2];
        for (int i16 = 0; i16 < intValue2; i16++) {
            listArr[i16] = arrayListArr[i16];
        }
        this.f51326b = listArr;
    }

    /* renamed from: a */
    public static long m19377a(C12165Q1 c12165q1, boolean z8) {
        return z8 ? c12165q1.f51318c : c12165q1.f51317b;
    }
}
