package p035E;

import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5130d0;
import p188W.C5136g0;

/* renamed from: E.Y */
/* loaded from: classes.dex */
public final class C0667Y {

    /* renamed from: a */
    public final Object f2358a;

    /* renamed from: b */
    public final C0670a0 f2359b;

    /* renamed from: c */
    public final C5130d0 f2360c = AbstractC5157r.m8562Q(-1);

    /* renamed from: d */
    public final C5130d0 f2361d = AbstractC5157r.m8562Q(0);

    /* renamed from: e */
    public final C5136g0 f2362e;

    /* renamed from: f */
    public final C5136g0 f2363f;

    public C0667Y(Object obj, C0670a0 c0670a0) {
        this.f2358a = obj;
        this.f2359b = c0670a0;
        C5112U c5112u = C5112U.f20651r;
        this.f2362e = AbstractC5157r.m8564S(null, c5112u);
        this.f2363f = AbstractC5157r.m8564S(null, c5112u);
    }

    /* renamed from: a */
    public final C0667Y m1537a() {
        C5130d0 c5130d0 = this.f2361d;
        if (c5130d0.m8389f() == 0) {
            this.f2359b.f2370m.add(this);
            C0667Y c0667y = (C0667Y) this.f2363f.getValue();
            if (c0667y != null) {
                c0667y.m1537a();
            } else {
                c0667y = null;
            }
            this.f2362e.setValue(c0667y);
        }
        c5130d0.m8390g(c5130d0.m8389f() + 1);
        return this;
    }

    /* renamed from: b */
    public final void m1538b() {
        C5130d0 c5130d0 = this.f2361d;
        if (c5130d0.m8389f() <= 0) {
            throw new IllegalStateException("Release should only be called once");
        }
        c5130d0.m8390g(c5130d0.m8389f() - 1);
        if (c5130d0.m8389f() == 0) {
            this.f2359b.f2370m.remove(this);
            C5136g0 c5136g0 = this.f2362e;
            C0667Y c0667y = (C0667Y) c5136g0.getValue();
            if (c0667y != null) {
                c0667y.m1538b();
            }
            c5136g0.setValue(null);
        }
    }
}
