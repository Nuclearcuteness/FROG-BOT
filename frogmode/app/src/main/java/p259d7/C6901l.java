package p259d7;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p204X6.InterfaceC5668a;

/* renamed from: d7.l */
/* loaded from: classes.dex */
public final class C6901l implements Iterator, InterfaceC5668a {

    /* renamed from: m */
    public Object f27705m;

    /* renamed from: n */
    public int f27706n = -2;

    /* renamed from: o */
    public final /* synthetic */ C6892c f27707o;

    public C6901l(C6892c c6892c) {
        this.f27707o = c6892c;
    }

    /* renamed from: a */
    public final void m12194a() {
        Object mo350c;
        int i8 = this.f27706n;
        C6892c c6892c = this.f27707o;
        if (i8 == -2) {
            mo350c = ((InterfaceC5040a) c6892c.f27682c).mo15a();
        } else {
            InterfaceC5042c interfaceC5042c = c6892c.f27681b;
            Object obj = this.f27705m;
            AbstractC5444k.m9025e(obj);
            mo350c = interfaceC5042c.mo350c(obj);
        }
        this.f27705m = mo350c;
        this.f27706n = mo350c == null ? 0 : 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f27706n < 0) {
            m12194a();
        }
        return this.f27706n == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f27706n < 0) {
            m12194a();
        }
        if (this.f27706n == 0) {
            throw new NoSuchElementException();
        }
        Object obj = this.f27705m;
        AbstractC5444k.m9026f(obj, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
        this.f27706n = -1;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
