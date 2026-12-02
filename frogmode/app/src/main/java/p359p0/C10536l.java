package p359p0;

import android.graphics.PathMeasure;
import p188W.AbstractC5147m;

/* renamed from: p0.l */
/* loaded from: classes3.dex */
public final class C10536l {

    /* renamed from: a */
    public final PathMeasure f44702a;

    public C10536l(PathMeasure pathMeasure) {
        this.f44702a = pathMeasure;
    }

    /* renamed from: a */
    public final float m17051a() {
        return this.f44702a.getLength();
    }

    /* renamed from: b */
    public final void m17052b(float f8, float f9, C10535k c10535k) {
        if (!AbstractC5147m.m8426E(c10535k)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        this.f44702a.getSegment(f8, f9, c10535k.f44698a, true);
    }

    /* renamed from: c */
    public final void m17053c(C10535k c10535k) {
        this.f44702a.setPath(c10535k != null ? c10535k.f44698a : null, false);
    }
}
