package p384s;

import com.google.android.gms.internal.cast.AbstractC6577C;
import java.util.Iterator;
import java.util.NoSuchElementException;
import p204X6.InterfaceC5668a;

/* renamed from: s.a */
/* loaded from: classes3.dex */
public final class C10821a implements Iterator, InterfaceC5668a {

    /* renamed from: m */
    public int f46033m;

    /* renamed from: n */
    public int f46034n;

    /* renamed from: o */
    public boolean f46035o;

    /* renamed from: p */
    public final /* synthetic */ int f46036p;

    /* renamed from: q */
    public final /* synthetic */ Object f46037q;

    public C10821a(int i8) {
        this.f46033m = i8;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f46034n < this.f46033m;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object m17372f;
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i8 = this.f46034n;
        switch (this.f46036p) {
            case 0:
                m17372f = ((C10825e) this.f46037q).m17372f(i8);
                break;
            case 1:
                m17372f = ((C10825e) this.f46037q).m17375i(i8);
                break;
            default:
                m17372f = ((C10826f) this.f46037q).f46048n[i8];
                break;
        }
        this.f46034n++;
        this.f46035o = true;
        return m17372f;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f46035o) {
            AbstractC6577C.m11701N("Call next() before removing an element.");
            throw null;
        }
        int i8 = this.f46034n - 1;
        this.f46034n = i8;
        switch (this.f46036p) {
            case 0:
                ((C10825e) this.f46037q).m17373g(i8);
                break;
            case 1:
                ((C10825e) this.f46037q).m17373g(i8);
                break;
            default:
                ((C10826f) this.f46037q).m17388a(i8);
                break;
        }
        this.f46033m--;
        this.f46035o = false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C10821a(C10826f c10826f) {
        this(c10826f.f46049o);
        this.f46036p = 2;
        this.f46037q = c10826f;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C10821a(C10825e c10825e, int i8) {
        this(c10825e.f46025o);
        this.f46036p = i8;
        switch (i8) {
            case 1:
                this.f46037q = c10825e;
                this(c10825e.f46025o);
                break;
            default:
                this.f46037q = c10825e;
                break;
        }
    }
}
