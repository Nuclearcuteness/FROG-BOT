package androidx.lifecycle;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import p073I3.C1760f;
import p073I3.InterfaceC1758d;
import p073I3.InterfaceC1761g;
import p195W6.AbstractC5444k;

/* renamed from: androidx.lifecycle.k */
/* loaded from: classes3.dex */
public final class C6218k implements InterfaceC1758d {
    /* renamed from: a */
    public final void m10598a(InterfaceC1761g interfaceC1761g) {
        if (!(interfaceC1761g instanceof InterfaceC6210d0)) {
            throw new IllegalStateException("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner");
        }
        C6208c0 mo3696g = ((InterfaceC6210d0) interfaceC1761g).mo3696g();
        C1760f mo3691b = interfaceC1761g.mo3691b();
        mo3696g.getClass();
        LinkedHashMap linkedHashMap = mo3696g.f24860a;
        Iterator it = new HashSet(linkedHashMap.keySet()).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            AbstractC5444k.m9028h(str, "key");
            AbstractC6201Y abstractC6201Y = (AbstractC6201Y) linkedHashMap.get(str);
            AbstractC5444k.m9025e(abstractC6201Y);
            AbstractC6195S.m10572a(abstractC6201Y, mo3691b, interfaceC1761g.mo3697h());
        }
        if (new HashSet(linkedHashMap.keySet()).isEmpty()) {
            return;
        }
        mo3691b.m3842d();
    }
}
