package p091K4;

import java.util.ArrayList;
import p041E6.C0900B;
import p100L4.AbstractC2810G;
import p186V6.InterfaceC5040a;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p322k7.C9528m0;
import p423w7.C11862s;

/* renamed from: K4.T9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C2268T9 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f8222m;

    /* renamed from: n */
    public final /* synthetic */ String f8223n;

    public /* synthetic */ C2268T9(String str, int i8) {
        this.f8222m = i8;
        this.f8223n = str;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        String str = this.f8223n;
        switch (this.f8222m) {
            case 0:
                return AbstractC5147m.m8448s(new StringBuilder("(document.readyState === 'complete' && location.host === '"), str, "') ? document.documentElement.outerHTML : ''");
            case 1:
                String m12376y1 = AbstractC7049p.m12376y1((char) 8211, str, str);
                return AbstractC7049p.m12333E1(AbstractC7049p.m12376y1('-', m12376y1, m12376y1)).toString();
            case 2:
                return str;
            default:
                C11862s c11862s = AbstractC2810G.f9923a;
                AbstractC5444k.m9028h(str, "query");
                C9528m0 c9528m0 = AbstractC2810G.f9925c;
                Iterable iterable = (Iterable) c9528m0.getValue();
                ArrayList arrayList = new ArrayList();
                for (Object obj : iterable) {
                    if (!AbstractC7056w.m12384B0((String) obj, AbstractC7049p.m12333E1(str).toString(), true)) {
                        arrayList.add(obj);
                    }
                }
                if (!arrayList.equals(c9528m0.getValue())) {
                    c9528m0.m15773k(null, arrayList);
                    AbstractC2810G.m5123b(arrayList);
                }
                return C0900B.f3255a;
        }
    }
}
