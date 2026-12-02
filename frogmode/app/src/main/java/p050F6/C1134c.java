package p050F6;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p195W6.AbstractC5444k;
import p204X6.InterfaceC5668a;
import p384s.C10818I;

/* renamed from: F6.c */
/* loaded from: classes.dex */
public class C1134c implements Iterator, InterfaceC5668a {

    /* renamed from: m */
    public final /* synthetic */ int f3939m;

    /* renamed from: n */
    public int f3940n;

    /* renamed from: o */
    public final Object f3941o;

    public /* synthetic */ C1134c(int i8, Object obj) {
        this.f3939m = i8;
        this.f3941o = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f3939m) {
            case 0:
                return this.f3940n < ((AbstractC1137f) this.f3941o).mo2237a();
            case 1:
                return ((Iterator) this.f3941o).hasNext();
            case 2:
                return this.f3940n < ((Object[]) this.f3941o).length;
            default:
                return this.f3940n < ((C10818I) this.f3941o).m17381f();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f3939m) {
            case 0:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                int i8 = this.f3940n;
                this.f3940n = i8 + 1;
                return ((AbstractC1137f) this.f3941o).get(i8);
            case 1:
                int i9 = this.f3940n;
                this.f3940n = i9 + 1;
                if (i9 >= 0) {
                    return new C1122D(i9, ((Iterator) this.f3941o).next());
                }
                AbstractC1148q.m2353p0();
                throw null;
            case 2:
                try {
                    Object[] objArr = (Object[]) this.f3941o;
                    int i10 = this.f3940n;
                    this.f3940n = i10 + 1;
                    return objArr[i10];
                } catch (ArrayIndexOutOfBoundsException e3) {
                    this.f3940n--;
                    throw new NoSuchElementException(e3.getMessage());
                }
            default:
                int i11 = this.f3940n;
                this.f3940n = i11 + 1;
                return ((C10818I) this.f3941o).m17382g(i11);
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f3939m) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 2:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public C1134c(Object[] objArr) {
        this.f3939m = 2;
        AbstractC5444k.m9028h(objArr, "array");
        this.f3941o = objArr;
    }

    public C1134c(Iterator it) {
        this.f3939m = 1;
        AbstractC5444k.m9028h(it, "iterator");
        this.f3941o = it;
    }
}
