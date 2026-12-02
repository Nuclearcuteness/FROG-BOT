package p035E;

import java.util.Iterator;
import java.util.Map;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5445l;
import p268f0.InterfaceC7061c;

/* renamed from: E.l0 */
/* loaded from: classes.dex */
public final class C0692l0 extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public static final C0692l0 f2443n = new C0692l0(2);

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C0696n0 c0696n0 = (C0696n0) obj2;
        InterfaceC7061c interfaceC7061c = (InterfaceC7061c) c0696n0.f2453b.getValue();
        if (interfaceC7061c != null) {
            Iterator it = c0696n0.f2454c.iterator();
            while (it.hasNext()) {
                interfaceC7061c.mo1557e(it.next());
            }
        }
        Map m12399b = c0696n0.f2452a.m12399b();
        if (m12399b.isEmpty()) {
            return null;
        }
        return m12399b;
    }
}
