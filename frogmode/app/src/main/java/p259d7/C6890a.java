package p259d7;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: d7.a */
/* loaded from: classes.dex */
public final class C6890a implements InterfaceC6902m {

    /* renamed from: a */
    public final AtomicReference f27676a;

    public C6890a(InterfaceC6902m interfaceC6902m) {
        this.f27676a = new AtomicReference(interfaceC6902m);
    }

    @Override // p259d7.InterfaceC6902m
    public final Iterator iterator() {
        InterfaceC6902m interfaceC6902m = (InterfaceC6902m) this.f27676a.getAndSet(null);
        if (interfaceC6902m != null) {
            return interfaceC6902m.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
