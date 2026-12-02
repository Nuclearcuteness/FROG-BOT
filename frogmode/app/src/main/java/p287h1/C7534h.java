package p287h1;

import com.google.android.gms.internal.cast.C6579C1;

/* renamed from: h1.h */
/* loaded from: classes.dex */
public final class C7534h {

    /* renamed from: a */
    public Object f31020a;

    /* renamed from: b */
    public C7537k f31021b;

    /* renamed from: c */
    public C7539m f31022c;

    /* renamed from: d */
    public boolean f31023d;

    /* renamed from: a */
    public final void m13049a(Object obj) {
        this.f31023d = true;
        C7537k c7537k = this.f31021b;
        if (c7537k != null) {
            C7536j c7536j = c7537k.f31026n;
            c7536j.getClass();
            if (obj == null) {
                obj = AbstractC7533g.f31016s;
            }
            if (AbstractC7533g.f31015r.mo6417p(c7536j, null, obj)) {
                AbstractC7533g.m13041b(c7536j);
                this.f31020a = null;
                this.f31021b = null;
                this.f31022c = null;
            }
        }
    }

    /* renamed from: b */
    public final void m13050b(Throwable th) {
        this.f31023d = true;
        C7537k c7537k = this.f31021b;
        if (c7537k == null || !c7537k.f31026n.mo13048i(th)) {
            return;
        }
        this.f31020a = null;
        this.f31021b = null;
        this.f31022c = null;
    }

    public final void finalize() {
        C7539m c7539m;
        C7537k c7537k = this.f31021b;
        if (c7537k != null) {
            C7536j c7536j = c7537k.f31026n;
            if (!c7536j.isDone()) {
                c7536j.mo13048i(new C6579C1("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.f31020a, 2));
            }
        }
        if (this.f31023d || (c7539m = this.f31022c) == null) {
            return;
        }
        c7539m.m13051j(null);
    }
}
