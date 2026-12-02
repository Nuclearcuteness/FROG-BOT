package p152R6;

import java.io.BufferedReader;
import java.util.Iterator;
import java.util.NoSuchElementException;
import p050F6.C1146o;
import p195W6.AbstractC5444k;
import p204X6.InterfaceC5668a;

/* renamed from: R6.m */
/* loaded from: classes3.dex */
public final class C4001m implements Iterator, InterfaceC5668a {

    /* renamed from: m */
    public String f14690m;

    /* renamed from: n */
    public boolean f14691n;

    /* renamed from: o */
    public final /* synthetic */ C1146o f14692o;

    public C4001m(C1146o c1146o) {
        this.f14692o = c1146o;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f14690m == null && !this.f14691n) {
            String readLine = ((BufferedReader) this.f14692o.f3953b).readLine();
            this.f14690m = readLine;
            if (readLine == null) {
                this.f14691n = true;
            }
        }
        return this.f14690m != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        String str = this.f14690m;
        this.f14690m = null;
        AbstractC5444k.m9025e(str);
        return str;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
