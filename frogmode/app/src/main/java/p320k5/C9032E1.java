package p320k5;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p041E6.C0911j;
import p041E6.C0913l;
import p050F6.AbstractC1149r;
import p152R6.AbstractC4000l;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p423w7.C11862s;

/* renamed from: k5.E1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C9032E1 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f37786m;

    /* renamed from: n */
    public final /* synthetic */ C9193W1 f37787n;

    public /* synthetic */ C9032E1(C9193W1 c9193w1, int i8) {
        this.f37786m = i8;
        this.f37787n = c9193w1;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        Object m7903z;
        C9193W1 c9193w1 = this.f37787n;
        switch (this.f37786m) {
            case 0:
                File file = (File) obj;
                AbstractC5444k.m9028h(file, "file");
                try {
                    C11862s c11862s = AbstractC9220Z1.f38865a;
                    m7903z = AbstractC9220Z1.m15382a(AbstractC4000l.m7148y0(file));
                } catch (Throwable th) {
                    m7903z = AbstractC4759u.m7903z(th);
                }
                if (m7903z instanceof C0913l) {
                    m7903z = null;
                }
                List list = (List) m7903z;
                if (list == null) {
                    return null;
                }
                if (list.isEmpty()) {
                    list = null;
                }
                if (list == null) {
                    return null;
                }
                List<C9132P2> list2 = list;
                ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list2, 10));
                for (C9132P2 c9132p2 : list2) {
                    c9193w1.getClass();
                    arrayList.add(C9193W1.m15339t(c9132p2));
                }
                return new C9050G1(arrayList, file);
            default:
                Map.Entry entry = (Map.Entry) obj;
                AbstractC5444k.m9028h(entry, "row");
                C9132P2 m15345m = c9193w1.m15345m(((Number) entry.getKey()).intValue());
                if (m15345m != null) {
                    return new C0911j(m15345m, entry.getValue());
                }
                return null;
        }
    }
}
