package p301i6;

import java.util.AbstractCollection;
import java.util.Iterator;
import p292h6.InterfaceC7619e;

/* renamed from: i6.X */
/* loaded from: classes3.dex */
public final class C8324X extends AbstractC8309H {

    /* renamed from: m */
    public final /* synthetic */ AbstractCollection f35914m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC7619e f35915n;

    public C8324X(AbstractCollection abstractCollection, InterfaceC7619e interfaceC7619e) {
        this.f35914m = abstractCollection;
        this.f35915n = interfaceC7619e;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        Iterator it = this.f35914m.iterator();
        InterfaceC7619e interfaceC7619e = this.f35915n;
        it.getClass();
        return new C8325Y(it, interfaceC7619e);
    }
}
