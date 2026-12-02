package p295i0;

import p186V6.InterfaceC5044e;
import p195W6.AbstractC5445l;

/* renamed from: i0.j */
/* loaded from: classes3.dex */
public final class C7731j extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public static final C7731j f31619n = new C7731j(2);

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        String str = (String) obj;
        InterfaceC7736o interfaceC7736o = (InterfaceC7736o) obj2;
        if (str.length() == 0) {
            return interfaceC7736o.toString();
        }
        return str + ", " + interfaceC7736o;
    }
}
