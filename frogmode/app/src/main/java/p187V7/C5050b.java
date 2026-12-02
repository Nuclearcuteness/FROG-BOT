package p187V7;

import androidx.datastore.preferences.protobuf.C6140g;
import com.google.android.gms.internal.cast.C6680b2;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: V7.b */
/* loaded from: classes3.dex */
public final class C5050b implements Iterator {

    /* renamed from: m */
    public final /* synthetic */ int f20457m;

    /* renamed from: n */
    public int f20458n;

    /* renamed from: o */
    public int f20459o;

    /* renamed from: p */
    public final /* synthetic */ Iterable f20460p;

    public C5050b(C6680b2 c6680b2) {
        this.f20457m = 2;
        this.f20460p = c6680b2;
        this.f20458n = 0;
        this.f20459o = c6680b2.mo11911h();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f20457m) {
            case 0:
                C5051c c5051c = (C5051c) this.f20460p;
                if (c5051c.f20461m != this.f20458n) {
                    throw new ConcurrentModificationException("Use Iterator#remove() instead to remove attributes while iterating.");
                }
                while (true) {
                    int i8 = this.f20459o;
                    if (i8 < c5051c.f20461m && C5051c.m8224q(c5051c.f20462n[i8])) {
                        this.f20459o++;
                    }
                }
                return this.f20459o < c5051c.f20461m;
            case 1:
                return this.f20458n < this.f20459o;
            default:
                return this.f20458n < this.f20459o;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f20457m) {
            case 0:
                C5051c c5051c = (C5051c) this.f20460p;
                int i8 = c5051c.f20461m;
                if (i8 != this.f20458n) {
                    throw new ConcurrentModificationException("Use Iterator#remove() instead to remove attributes while iterating.");
                }
                int i9 = this.f20459o;
                if (i9 >= i8) {
                    throw new NoSuchElementException();
                }
                C5049a c5049a = new C5049a(c5051c.f20462n[i9], (String) c5051c.f20463o[this.f20459o], c5051c);
                this.f20459o++;
                return c5049a;
            case 1:
                int i10 = this.f20458n;
                if (i10 >= this.f20459o) {
                    throw new NoSuchElementException();
                }
                this.f20458n = i10 + 1;
                return Byte.valueOf(((C6140g) this.f20460p).mo10421l(i10));
            default:
                int i11 = this.f20458n;
                if (i11 >= this.f20459o) {
                    throw new NoSuchElementException();
                }
                this.f20458n = i11 + 1;
                return Byte.valueOf(((C6680b2) this.f20460p).mo11910b(i11));
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f20457m) {
            case 0:
                int i8 = this.f20459o - 1;
                this.f20459o = i8;
                ((C5051c) this.f20460p).m8236t(i8);
                this.f20458n--;
                return;
            case 1:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    public C5050b(C6140g c6140g) {
        this.f20457m = 1;
        this.f20460p = c6140g;
        this.f20458n = 0;
        this.f20459o = c6140g.size();
    }

    public C5050b(C5051c c5051c) {
        this.f20457m = 0;
        this.f20460p = c5051c;
        this.f20458n = c5051c.f20461m;
        this.f20459o = 0;
    }
}
