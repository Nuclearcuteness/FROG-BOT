package p359p0;

import android.graphics.RenderEffect;
import p395t2.AbstractC10980c;

/* renamed from: p0.r */
/* loaded from: classes3.dex */
public final class C10542r extends AbstractC10514W {

    /* renamed from: b */
    public final float f44708b;

    /* renamed from: c */
    public final float f44709c;

    /* renamed from: d */
    public final int f44710d;

    public C10542r(float f8, float f9, int i8) {
        this.f44708b = f8;
        this.f44709c = f9;
        this.f44710d = i8;
    }

    @Override // p359p0.AbstractC10514W
    /* renamed from: b */
    public final RenderEffect mo16918b() {
        return C10515X.f44635a.m16919a(null, this.f44708b, this.f44709c, this.f44710d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10542r)) {
            return false;
        }
        C10542r c10542r = (C10542r) obj;
        return this.f44708b == c10542r.f44708b && this.f44709c == c10542r.f44709c && this.f44710d == c10542r.f44710d;
    }

    public final int hashCode() {
        return AbstractC10980c.m17928j(this.f44709c, Float.floatToIntBits(this.f44708b) * 31, 31) + this.f44710d;
    }

    public final String toString() {
        return "BlurEffect(renderEffect=null, radiusX=" + this.f44708b + ", radiusY=" + this.f44709c + ", edgeTreatment=" + ((Object) AbstractC10513V.m16888I(this.f44710d)) + ')';
    }
}
