package p376r;

import java.util.Iterator;

/* renamed from: r.b */
/* loaded from: classes.dex */
public final class C10734b extends AbstractC10737e implements Iterator {

    /* renamed from: m */
    public C10735c f45682m;

    /* renamed from: n */
    public C10735c f45683n;

    /* renamed from: o */
    public final /* synthetic */ int f45684o;

    public C10734b(C10735c c10735c, C10735c c10735c2, int i8) {
        this.f45684o = i8;
        this.f45682m = c10735c2;
        this.f45683n = c10735c;
    }

    @Override // p376r.AbstractC10737e
    /* renamed from: a */
    public final void mo17208a(C10735c c10735c) {
        C10735c c10735c2;
        C10735c c10735c3 = null;
        if (this.f45682m == c10735c && c10735c == this.f45683n) {
            this.f45683n = null;
            this.f45682m = null;
        }
        C10735c c10735c4 = this.f45682m;
        if (c10735c4 == c10735c) {
            switch (this.f45684o) {
                case 0:
                    c10735c2 = c10735c4.f45688p;
                    break;
                default:
                    c10735c2 = c10735c4.f45687o;
                    break;
            }
            this.f45682m = c10735c2;
        }
        C10735c c10735c5 = this.f45683n;
        if (c10735c5 == c10735c) {
            C10735c c10735c6 = this.f45682m;
            if (c10735c5 != c10735c6 && c10735c6 != null) {
                c10735c3 = m17209b(c10735c5);
            }
            this.f45683n = c10735c3;
        }
    }

    /* renamed from: b */
    public final C10735c m17209b(C10735c c10735c) {
        switch (this.f45684o) {
            case 0:
                return c10735c.f45687o;
            default:
                return c10735c.f45688p;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f45683n != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        C10735c c10735c = this.f45683n;
        C10735c c10735c2 = this.f45682m;
        this.f45683n = (c10735c == c10735c2 || c10735c2 == null) ? null : m17209b(c10735c);
        return c10735c;
    }
}
