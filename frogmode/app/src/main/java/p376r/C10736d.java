package p376r;

import java.util.Iterator;

/* renamed from: r.d */
/* loaded from: classes.dex */
public final class C10736d extends AbstractC10737e implements Iterator {

    /* renamed from: m */
    public C10735c f45689m;

    /* renamed from: n */
    public boolean f45690n = true;

    /* renamed from: o */
    public final /* synthetic */ C10738f f45691o;

    public C10736d(C10738f c10738f) {
        this.f45691o = c10738f;
    }

    @Override // p376r.AbstractC10737e
    /* renamed from: a */
    public final void mo17208a(C10735c c10735c) {
        C10735c c10735c2 = this.f45689m;
        if (c10735c == c10735c2) {
            C10735c c10735c3 = c10735c2.f45688p;
            this.f45689m = c10735c3;
            this.f45690n = c10735c3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f45690n) {
            return this.f45691o.f45692m != null;
        }
        C10735c c10735c = this.f45689m;
        return (c10735c == null || c10735c.f45687o == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f45690n) {
            this.f45690n = false;
            this.f45689m = this.f45691o.f45692m;
        } else {
            C10735c c10735c = this.f45689m;
            this.f45689m = c10735c != null ? c10735c.f45687o : null;
        }
        return this.f45689m;
    }
}
