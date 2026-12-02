package p050F6;

import java.util.Iterator;
import p186V6.InterfaceC5040a;
import p204X6.InterfaceC5668a;

/* renamed from: F6.E */
/* loaded from: classes.dex */
public final class C1123E implements Iterable, InterfaceC5668a {

    /* renamed from: m */
    public final InterfaceC5040a f3917m;

    public C1123E(InterfaceC5040a interfaceC5040a) {
        this.f3917m = interfaceC5040a;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C1134c((Iterator) this.f3917m.mo15a());
    }
}
