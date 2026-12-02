package p125O4;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p003A2.C0047P;
import p003A2.C0105y;
import p037E2.C0726h;
import p037E2.C0727i;
import p050F6.AbstractC1147p;
import p101L5.C2967i;
import p225a2.C5901y;
import p241b7.C6434f;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;

/* renamed from: O4.Q2 */
/* loaded from: classes3.dex */
public final class C3317Q2 extends C2967i {
    public C3317Q2() {
        super(8);
    }

    @Override // p101L5.C2967i
    /* renamed from: C */
    public final long mo5258C(C0047P c0047p) {
        Map map;
        Set entrySet;
        Object obj;
        List list;
        IOException iOException = (IOException) c0047p.f107p;
        String str = null;
        C5901y c5901y = iOException instanceof C5901y ? (C5901y) iOException : null;
        Integer valueOf = c5901y != null ? Integer.valueOf(c5901y.f23223q) : null;
        if (((valueOf != null && valueOf.intValue() == 401) || (valueOf != null && valueOf.intValue() == 403)) || (((C0105y) c0047p.f106o).f409c == 0 && c0047p.f105n >= 2)) {
            return -9223372036854775807L;
        }
        if (c5901y != null && (map = c5901y.f23224r) != null && (entrySet = map.entrySet()) != null) {
            Iterator it = entrySet.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (AbstractC7056w.m12384B0((String) ((Map.Entry) obj).getKey(), "Retry-After", true)) {
                    break;
                }
            }
            Map.Entry entry = (Map.Entry) obj;
            if (entry != null && (list = (List) entry.getValue()) != null) {
                str = (String) AbstractC1147p.m2301M0(list);
            }
        }
        long mo5258C = super.mo5258C(c0047p);
        if (mo5258C == -9223372036854775807L || valueOf == null || !new C6434f(502, 504, 1).m11008h(valueOf.intValue())) {
            return mo5258C;
        }
        return Math.max(mo5258C, (str == null || AbstractC7049p.m12354c1(str)) ? 1000L : AbstractC3265D2.m5793X(str, System.currentTimeMillis(), 0));
    }

    @Override // p101L5.C2967i
    /* renamed from: w */
    public final C0727i mo5260w(C0726h c0726h, C0047P c0047p) {
        IOException iOException = (IOException) c0047p.f107p;
        C5901y c5901y = iOException instanceof C5901y ? (C5901y) iOException : null;
        Integer valueOf = c5901y != null ? Integer.valueOf(c5901y.f23223q) : null;
        boolean m1589a = c0726h.m1589a(1);
        if (((valueOf != null && valueOf.intValue() == 401) || (valueOf != null && valueOf.intValue() == 403)) && !m1589a) {
            return null;
        }
        return super.mo5260w(c0726h, c0047p);
    }
}
