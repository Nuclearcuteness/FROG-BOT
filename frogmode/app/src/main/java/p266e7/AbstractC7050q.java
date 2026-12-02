package p266e7;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p129P.AbstractC3487a;
import p129P.AbstractC3489c;
import p195W6.AbstractC5444k;

/* renamed from: e7.q */
/* loaded from: classes.dex */
public abstract class AbstractC7050q extends AbstractC3489c {
    /* renamed from: t0 */
    public static String m12378t0(String str) {
        AbstractC5444k.m9028h(str, "<this>");
        List m12359h1 = AbstractC7049p.m12359h1(str);
        List list = m12359h1;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!AbstractC7049p.m12354c1((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(arrayList, 10));
        int size = arrayList.size();
        int i8 = 0;
        int i9 = 0;
        while (i9 < size) {
            Object obj2 = arrayList.get(i9);
            i9++;
            String str2 = (String) obj2;
            int length = str2.length();
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    i10 = -1;
                    break;
                }
                if (!AbstractC3487a.m6315U(str2.charAt(i10))) {
                    break;
                }
                i10++;
            }
            if (i10 == -1) {
                i10 = str2.length();
            }
            arrayList2.add(Integer.valueOf(i10));
        }
        Integer num = (Integer) AbstractC1147p.m2313Y0(arrayList2);
        int intValue = num != null ? num.intValue() : 0;
        int length2 = str.length();
        m12359h1.size();
        int m2344g0 = AbstractC1148q.m2344g0(m12359h1);
        ArrayList arrayList3 = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                StringBuilder sb = new StringBuilder(length2);
                AbstractC1147p.m2305Q0(arrayList3, sb, null, 124);
                return sb.toString();
            }
            Object next = it.next();
            int i11 = i8 + 1;
            if (i8 < 0) {
                AbstractC1148q.m2353p0();
                throw null;
            }
            String str3 = (String) next;
            String m12343R0 = ((i8 == 0 || i8 == m2344g0) && AbstractC7049p.m12354c1(str3)) ? null : AbstractC7049p.m12343R0(intValue, str3);
            if (m12343R0 != null) {
                arrayList3.add(m12343R0);
            }
            i8 = i11;
        }
    }

    /* renamed from: u0 */
    public static String m12379u0(String str) {
        AbstractC5444k.m9028h(str, "<this>");
        if (AbstractC7049p.m12354c1("|")) {
            throw new IllegalArgumentException("marginPrefix must be non-blank string.");
        }
        List m12359h1 = AbstractC7049p.m12359h1(str);
        int length = str.length();
        m12359h1.size();
        int m2344g0 = AbstractC1148q.m2344g0(m12359h1);
        ArrayList arrayList = new ArrayList();
        Iterator it = m12359h1.iterator();
        int i8 = 0;
        while (true) {
            String str2 = null;
            if (!it.hasNext()) {
                StringBuilder sb = new StringBuilder(length);
                AbstractC1147p.m2305Q0(arrayList, sb, null, 124);
                return sb.toString();
            }
            Object next = it.next();
            int i9 = i8 + 1;
            if (i8 < 0) {
                AbstractC1148q.m2353p0();
                throw null;
            }
            String str3 = (String) next;
            if ((i8 != 0 && i8 != m2344g0) || !AbstractC7049p.m12354c1(str3)) {
                int length2 = str3.length();
                int i10 = 0;
                while (true) {
                    if (i10 >= length2) {
                        i10 = -1;
                        break;
                    }
                    if (!AbstractC3487a.m6315U(str3.charAt(i10))) {
                        break;
                    }
                    i10++;
                }
                if (i10 != -1 && AbstractC7056w.m12390H0(i10, str3, "|", false)) {
                    str2 = str3.substring("|".length() + i10);
                    AbstractC5444k.m9027g(str2, "substring(...)");
                }
                if (str2 == null) {
                    str2 = str3;
                }
            }
            if (str2 != null) {
                arrayList.add(str2);
            }
            i8 = i9;
        }
    }
}
