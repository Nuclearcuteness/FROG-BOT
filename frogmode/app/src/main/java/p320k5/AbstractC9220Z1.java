package p320k5;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import p041E6.C0913l;
import p050F6.AbstractC1147p;
import p050F6.C1157z;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p333m0.AbstractC10102f;
import p414v7.C11588d;
import p423w7.C11862s;

/* renamed from: k5.Z1 */
/* loaded from: classes3.dex */
public abstract class AbstractC9220Z1 {

    /* renamed from: a */
    public static final C11862s f38865a = AbstractC10102f.m16041H(new C9023D1(3));

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [E6.l] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.util.ArrayList] */
    /* renamed from: a */
    public static List m15382a(String str) {
        ?? m7903z;
        try {
            C11862s c11862s = f38865a;
            if (str == null) {
                str = "[]";
            }
            c11862s.getClass();
            Iterable iterable = (Iterable) c11862s.m19038b(str, new C11588d(C9132P2.Companion.serializer(), 0));
            ArrayList arrayList = new ArrayList();
            for (Object obj : iterable) {
                if (!AbstractC7049p.m12354c1(((C9132P2) obj).f38352c)) {
                    arrayList.add(obj);
                }
            }
            HashSet hashSet = new HashSet();
            m7903z = new ArrayList();
            int size = arrayList.size();
            int i8 = 0;
            while (i8 < size) {
                Object obj2 = arrayList.get(i8);
                i8++;
                if (hashSet.add(Integer.valueOf(((C9132P2) obj2).f38350a))) {
                    m7903z.add(obj2);
                }
            }
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        C1157z c1157z = C1157z.f3959m;
        boolean z8 = m7903z instanceof C0913l;
        C1157z c1157z2 = m7903z;
        if (z8) {
            c1157z2 = c1157z;
        }
        return c1157z2;
    }

    /* renamed from: b */
    public static String m15383b(Collection collection) {
        AbstractC5444k.m9028h(collection, "items");
        List m2332r1 = AbstractC1147p.m2332r1(collection);
        C11862s c11862s = f38865a;
        c11862s.getClass();
        return c11862s.m19039c(new C11588d(C9132P2.Companion.serializer(), 0), m2332r1);
    }
}
