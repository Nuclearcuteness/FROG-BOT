package p320k5;

import java.util.ArrayList;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;

/* renamed from: k5.Y1 */
/* loaded from: classes3.dex */
public final class C9211Y1 {

    /* renamed from: a */
    public final ArrayList f38822a;

    /* renamed from: b */
    public final String f38823b;

    /* renamed from: c */
    public final String f38824c;

    public C9211Y1(C9132P2 c9132p2) {
        ArrayList m2317c1 = AbstractC1147p.m2317c1(AbstractC1148q.m2345h0(c9132p2.f38352c, c9132p2.f38367r, c9132p2.f38353d, c9132p2.f38354e), c9132p2.f38364o);
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(m2317c1, 10));
        int size = m2317c1.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = m2317c1.get(i8);
            i8++;
            arrayList.add(AbstractC9202X1.m15361b((String) obj));
        }
        this.f38822a = arrayList;
        int i9 = c9132p2.f38355f;
        Integer valueOf = i9 <= 0 ? null : Integer.valueOf(i9);
        String num = valueOf != null ? valueOf.toString() : null;
        this.f38823b = num == null ? "" : num;
        this.f38824c = String.valueOf(c9132p2.f38351b);
    }
}
