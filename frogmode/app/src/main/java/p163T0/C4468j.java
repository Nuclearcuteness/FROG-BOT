package p163T0;

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* renamed from: T0.j */
/* loaded from: classes3.dex */
public final class C4468j extends CharacterStyle {

    /* renamed from: a */
    public final int f17285a;

    /* renamed from: b */
    public final float f17286b;

    /* renamed from: c */
    public final float f17287c;

    /* renamed from: d */
    public final float f17288d;

    public C4468j(float f8, float f9, float f10, int i8) {
        this.f17285a = i8;
        this.f17286b = f8;
        this.f17287c = f9;
        this.f17288d = f10;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setShadowLayer(this.f17288d, this.f17286b, this.f17287c, this.f17285a);
    }
}
