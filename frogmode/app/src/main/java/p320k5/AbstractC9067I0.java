package p320k5;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p041E6.C0916o;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p195W6.AbstractC5444k;
import p239b5.C6365P;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7047n;
import p442z0.AbstractC12295c;

/* renamed from: k5.I0 */
/* loaded from: classes3.dex */
public abstract class AbstractC9067I0 {

    /* renamed from: a */
    public static final C7047n f37969a = new C7047n("\\d+(?:\\.\\d+){1,3}");

    /* renamed from: b */
    public static final C0916o f37970b = AbstractC12295c.m19507B(new C6365P(23));

    /* renamed from: a */
    public static final int m15200a(String str, String str2) {
        AbstractC5444k.m9028h(str2, "second");
        ArrayList m15201b = m15201b(str);
        ArrayList m15201b2 = m15201b(str2);
        int max = Math.max(m15201b.size(), m15201b2.size());
        for (int i8 = 0; i8 < max; i8++) {
            Long l8 = (Long) AbstractC1147p.m2302N0(i8, m15201b);
            long longValue = l8 != null ? l8.longValue() : 0L;
            Long l9 = (Long) AbstractC1147p.m2302N0(i8, m15201b2);
            long longValue2 = l9 != null ? l9.longValue() : 0L;
            int i9 = longValue < longValue2 ? -1 : longValue == longValue2 ? 0 : 1;
            if (i9 != 0) {
                return i9;
            }
        }
        return 0;
    }

    /* renamed from: b */
    public static final ArrayList m15201b(String str) {
        List m12369r1 = AbstractC7049p.m12369r1(AbstractC7049p.m12376y1('-', str, str), new char[]{'.'}, 0, 6);
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(m12369r1, 10));
        Iterator it = m12369r1.iterator();
        while (it.hasNext()) {
            Long m12395M0 = AbstractC7056w.m12395M0((String) it.next());
            arrayList.add(Long.valueOf(m12395M0 != null ? m12395M0.longValue() : 0L));
        }
        return arrayList;
    }
}
