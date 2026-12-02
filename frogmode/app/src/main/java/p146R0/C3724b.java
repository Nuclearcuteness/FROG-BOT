package p146R0;

import android.graphics.RectF;
import android.text.Layout;
import android.text.SegmentFinder;
import p095L.AbstractC2765r;
import p155S0.C4035b;
import p186V6.InterfaceC5044e;
import p403u3.C11272S;

/* renamed from: R0.b */
/* loaded from: classes3.dex */
public final class C3724b {

    /* renamed from: a */
    public static final C3724b f13521a = new C3724b();

    /* JADX WARN: Type inference failed for: r0v2, types: [R0.a] */
    /* renamed from: a */
    public final int[] m6892a(C3721A c3721a, RectF rectF, int i8, final InterfaceC5044e interfaceC5044e) {
        SegmentFinder m4984n;
        int[] rangeForRect;
        if (i8 == 1) {
            m4984n = C4035b.f14810a.m7206a(new C11272S(c3721a.f13506e.getText(), 16, c3721a.m6890j()));
        } else {
            AbstractC2765r.m4989s();
            m4984n = AbstractC2765r.m4984n(AbstractC2765r.m4983m(c3721a.f13506e.getText(), c3721a.f13502a));
        }
        rangeForRect = c3721a.f13506e.getRangeForRect(rectF, m4984n, new Layout.TextInclusionStrategy() { // from class: R0.a
            @Override // android.text.Layout.TextInclusionStrategy
            public final boolean isSegmentInside(RectF rectF2, RectF rectF3) {
                return ((Boolean) InterfaceC5044e.this.mo3i(rectF2, rectF3)).booleanValue();
            }
        });
        return rangeForRect;
    }
}
