package p266e7;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p041E6.C0911j;
import p129P.AbstractC3487a;
import p195W6.AbstractC5444k;
import p204X6.InterfaceC5668a;
import p241b7.C6434f;

/* renamed from: e7.b */
/* loaded from: classes3.dex */
public final class C7035b implements Iterator, InterfaceC5668a {

    /* renamed from: m */
    public int f28357m = -1;

    /* renamed from: n */
    public int f28358n;

    /* renamed from: o */
    public int f28359o;

    /* renamed from: p */
    public C6434f f28360p;

    /* renamed from: q */
    public int f28361q;

    /* renamed from: r */
    public final /* synthetic */ C7036c f28362r;

    public C7035b(C7036c c7036c) {
        this.f28362r = c7036c;
        c7036c.getClass();
        int m6301E = AbstractC3487a.m6301E(0, 0, c7036c.f28363a.length());
        this.f28358n = m6301E;
        this.f28359o = m6301E;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0018, code lost:
    
        if (r6 < r3) goto L10;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m12310a() {
        int i8 = this.f28359o;
        if (i8 < 0) {
            this.f28357m = 0;
            this.f28360p = null;
            return;
        }
        C7036c c7036c = this.f28362r;
        int i9 = c7036c.f28364b;
        if (i9 > 0) {
            int i10 = this.f28361q + 1;
            this.f28361q = i10;
        }
        if (i8 <= c7036c.f28363a.length()) {
            C0911j c0911j = (C0911j) c7036c.f28365c.mo3i(c7036c.f28363a, Integer.valueOf(this.f28359o));
            if (c0911j == null) {
                this.f28360p = new C6434f(this.f28358n, AbstractC7049p.m12348W0(c7036c.f28363a), 1);
                this.f28359o = -1;
            } else {
                int intValue = ((Number) c0911j.f3268m).intValue();
                int intValue2 = ((Number) c0911j.f3269n).intValue();
                this.f28360p = AbstractC3487a.m6345m0(this.f28358n, intValue);
                int i11 = intValue + intValue2;
                this.f28358n = i11;
                this.f28359o = i11 + (intValue2 == 0 ? 1 : 0);
            }
            this.f28357m = 1;
        }
        this.f28360p = new C6434f(this.f28358n, AbstractC7049p.m12348W0(c7036c.f28363a), 1);
        this.f28359o = -1;
        this.f28357m = 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f28357m == -1) {
            m12310a();
        }
        return this.f28357m == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f28357m == -1) {
            m12310a();
        }
        if (this.f28357m == 0) {
            throw new NoSuchElementException();
        }
        C6434f c6434f = this.f28360p;
        AbstractC5444k.m9026f(c6434f, "null cannot be cast to non-null type kotlin.ranges.IntRange");
        this.f28360p = null;
        this.f28357m = -1;
        return c6434f;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
