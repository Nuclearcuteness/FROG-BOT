package p163T0;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.style.LeadingMarginSpan;
import p129P.AbstractC3489c;
import p146R0.AbstractC3722B;
import p146R0.C3748z;
import p195W6.AbstractC5444k;

/* renamed from: T0.c */
/* loaded from: classes3.dex */
public final class C4461c implements LeadingMarginSpan {
    @Override // android.text.style.LeadingMarginSpan
    public final void drawLeadingMargin(Canvas canvas, Paint paint, int i8, int i9, int i10, int i11, int i12, CharSequence charSequence, int i13, int i14, boolean z8, Layout layout) {
        int lineForOffset;
        if (layout == null || paint == null || (lineForOffset = layout.getLineForOffset(i13)) != layout.getLineCount() - 1) {
            return;
        }
        C3748z c3748z = AbstractC3722B.f13518a;
        if (layout.getEllipsisCount(lineForOffset) > 0) {
            float m6441U = AbstractC3489c.m6441U(layout, lineForOffset, paint) + AbstractC3489c.m6440T(layout, lineForOffset, paint);
            if (m6441U == 0.0f) {
                return;
            }
            AbstractC5444k.m9025e(canvas);
            canvas.translate(m6441U, 0.0f);
        }
    }

    @Override // android.text.style.LeadingMarginSpan
    public final int getLeadingMargin(boolean z8) {
        return 0;
    }
}
