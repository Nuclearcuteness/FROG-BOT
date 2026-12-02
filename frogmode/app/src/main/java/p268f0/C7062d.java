package p268f0;

import java.util.LinkedHashMap;
import java.util.Map;
import p050F6.AbstractC1125G;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5445l;

/* renamed from: f0.d */
/* loaded from: classes.dex */
public final class C7062d extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: o */
    public static final C7062d f28410o = new C7062d(2, 0);

    /* renamed from: p */
    public static final C7062d f28411p = new C7062d(2, 1);

    /* renamed from: n */
    public final /* synthetic */ int f28412n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7062d(int i8, int i9) {
        super(i8);
        this.f28412n = i9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f28412n) {
            case 0:
                C7066h c7066h = (C7066h) obj2;
                LinkedHashMap m2235n0 = AbstractC1125G.m2235n0(c7066h.f28424a);
                for (C7064f c7064f : c7066h.f28425b.values()) {
                    if (c7064f.f28417b) {
                        Map m12399b = c7064f.f28418c.m12399b();
                        boolean isEmpty = m12399b.isEmpty();
                        Object obj3 = c7064f.f28416a;
                        if (isEmpty) {
                            m2235n0.remove(obj3);
                        } else {
                            m2235n0.put(obj3, m12399b);
                        }
                    }
                }
                if (m2235n0.isEmpty()) {
                    return null;
                }
                return m2235n0;
            default:
                return obj2;
        }
    }
}
