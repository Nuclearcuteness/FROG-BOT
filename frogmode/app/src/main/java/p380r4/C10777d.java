package p380r4;

import android.graphics.drawable.Drawable;
import p195W6.AbstractC5444k;

/* renamed from: r4.d */
/* loaded from: classes3.dex */
public final class C10777d extends AbstractC10782i {

    /* renamed from: a */
    public final Drawable f45876a;

    /* renamed from: b */
    public final C10781h f45877b;

    /* renamed from: c */
    public final Throwable f45878c;

    public C10777d(Drawable drawable, C10781h c10781h, Throwable th) {
        this.f45876a = drawable;
        this.f45877b = c10781h;
        this.f45878c = th;
    }

    @Override // p380r4.AbstractC10782i
    /* renamed from: a */
    public final Drawable mo17335a() {
        return this.f45876a;
    }

    @Override // p380r4.AbstractC10782i
    /* renamed from: b */
    public final C10781h mo17336b() {
        return this.f45877b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10777d)) {
            return false;
        }
        C10777d c10777d = (C10777d) obj;
        if (AbstractC5444k.m9023c(this.f45876a, c10777d.f45876a)) {
            return AbstractC5444k.m9023c(this.f45877b, c10777d.f45877b) && AbstractC5444k.m9023c(this.f45878c, c10777d.f45878c);
        }
        return false;
    }

    public final int hashCode() {
        Drawable drawable = this.f45876a;
        return this.f45878c.hashCode() + ((this.f45877b.hashCode() + ((drawable != null ? drawable.hashCode() : 0) * 31)) * 31);
    }
}
