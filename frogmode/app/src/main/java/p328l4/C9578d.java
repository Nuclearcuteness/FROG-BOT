package p328l4;

import android.graphics.drawable.Drawable;
import p195W6.AbstractC5444k;
import p299i4.EnumC7783f;

/* renamed from: l4.d */
/* loaded from: classes3.dex */
public final class C9578d extends AbstractC9579e {

    /* renamed from: a */
    public final Drawable f40384a;

    /* renamed from: b */
    public final boolean f40385b;

    /* renamed from: c */
    public final EnumC7783f f40386c;

    public C9578d(Drawable drawable, boolean z8, EnumC7783f enumC7783f) {
        this.f40384a = drawable;
        this.f40385b = z8;
        this.f40386c = enumC7783f;
    }

    /* renamed from: a */
    public final EnumC7783f m15890a() {
        return this.f40386c;
    }

    /* renamed from: b */
    public final Drawable m15891b() {
        return this.f40384a;
    }

    /* renamed from: c */
    public final boolean m15892c() {
        return this.f40385b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9578d)) {
            return false;
        }
        C9578d c9578d = (C9578d) obj;
        return AbstractC5444k.m9023c(this.f40384a, c9578d.f40384a) && this.f40385b == c9578d.f40385b && this.f40386c == c9578d.f40386c;
    }

    public final int hashCode() {
        return this.f40386c.hashCode() + (((this.f40384a.hashCode() * 31) + (this.f40385b ? 1231 : 1237)) * 31);
    }
}
