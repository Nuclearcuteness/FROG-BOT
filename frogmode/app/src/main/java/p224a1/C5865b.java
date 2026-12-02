package p224a1;

import android.graphics.Shader;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
import p017C.C0399L;
import p188W.AbstractC5157r;
import p188W.C5083F;
import p188W.C5112U;
import p188W.C5136g0;
import p207Y0.AbstractC5718i;
import p350o0.C10336f;
import p359p0.AbstractC10517Z;

/* renamed from: a1.b */
/* loaded from: classes.dex */
public final class C5865b extends CharacterStyle implements UpdateAppearance {

    /* renamed from: a */
    public final AbstractC10517Z f23107a;

    /* renamed from: b */
    public final float f23108b;

    /* renamed from: c */
    public final C5136g0 f23109c = AbstractC5157r.m8564S(new C10336f(9205357640488583168L), C5112U.f20651r);

    /* renamed from: d */
    public final C5083F f23110d = AbstractC5157r.m8552G(new C0399L(16, this));

    public C5865b(AbstractC10517Z abstractC10517Z, float f8) {
        this.f23107a = abstractC10517Z;
        this.f23108b = f8;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        AbstractC5718i.m9526c(textPaint, this.f23108b);
        textPaint.setShader((Shader) this.f23110d.getValue());
    }
}
