package p163T0;

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* renamed from: T0.l */
/* loaded from: classes3.dex */
public final class C4470l extends CharacterStyle {

    /* renamed from: a */
    public final boolean f17290a;

    /* renamed from: b */
    public final boolean f17291b;

    public C4470l(boolean z8, boolean z9) {
        this.f17290a = z8;
        this.f17291b = z9;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(this.f17290a);
        textPaint.setStrikeThruText(this.f17291b);
    }
}
