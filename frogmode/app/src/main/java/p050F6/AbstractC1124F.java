package p050F6;

import java.util.Iterator;
import p204X6.InterfaceC5668a;

/* renamed from: F6.F */
/* loaded from: classes.dex */
public abstract class AbstractC1124F implements Iterator, InterfaceC5668a {
    /* renamed from: a */
    public abstract int mo2221a();

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return Integer.valueOf(mo2221a());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
