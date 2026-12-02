package p394t1;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import p304j$.util.Objects;

/* renamed from: t1.h0 */
/* loaded from: classes.dex */
public class C10945h0 extends C10943g0 {
    public C10945h0(C10955m0 c10955m0, WindowInsets windowInsets) {
        super(c10955m0, windowInsets);
    }

    @Override // p394t1.C10951k0
    /* renamed from: a */
    public C10955m0 mo17860a() {
        WindowInsets consumeDisplayCutout;
        consumeDisplayCutout = this.f46563c.consumeDisplayCutout();
        return C10955m0.m17875c(null, consumeDisplayCutout);
    }

    @Override // p394t1.C10951k0
    /* renamed from: e */
    public C10946i mo17861e() {
        DisplayCutout displayCutout;
        displayCutout = this.f46563c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new C10946i(displayCutout);
    }

    @Override // p394t1.AbstractC10941f0, p394t1.C10951k0
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10945h0)) {
            return false;
        }
        C10945h0 c10945h0 = (C10945h0) obj;
        return Objects.equals(this.f46563c, c10945h0.f46563c) && Objects.equals(this.f46567g, c10945h0.f46567g);
    }

    @Override // p394t1.C10951k0
    public int hashCode() {
        return this.f46563c.hashCode();
    }
}
