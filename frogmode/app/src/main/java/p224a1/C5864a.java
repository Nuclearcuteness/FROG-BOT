package p224a1;

import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
import p195W6.AbstractC5444k;
import p377r0.AbstractC10743e;
import p377r0.C10745g;
import p377r0.C10746h;

/* renamed from: a1.a */
/* loaded from: classes3.dex */
public final class C5864a extends CharacterStyle implements UpdateAppearance {

    /* renamed from: a */
    public final AbstractC10743e f23106a;

    public C5864a(AbstractC10743e abstractC10743e) {
        this.f23106a = abstractC10743e;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        if (textPaint != null) {
            C10745g c10745g = C10745g.f45705a;
            AbstractC10743e abstractC10743e = this.f23106a;
            if (AbstractC5444k.m9023c(abstractC10743e, c10745g)) {
                textPaint.setStyle(Paint.Style.FILL);
                return;
            }
            if (abstractC10743e instanceof C10746h) {
                textPaint.setStyle(Paint.Style.STROKE);
                textPaint.setStrokeWidth(((C10746h) abstractC10743e).f45706a);
                textPaint.setStrokeMiter(((C10746h) abstractC10743e).f45707b);
                int i8 = ((C10746h) abstractC10743e).f45709d;
                textPaint.setStrokeJoin(i8 == 0 ? Paint.Join.MITER : i8 == 1 ? Paint.Join.ROUND : i8 == 2 ? Paint.Join.BEVEL : Paint.Join.MITER);
                int i9 = ((C10746h) abstractC10743e).f45708c;
                textPaint.setStrokeCap(i9 == 0 ? Paint.Cap.BUTT : i9 == 1 ? Paint.Cap.ROUND : i9 == 2 ? Paint.Cap.SQUARE : Paint.Cap.BUTT);
                ((C10746h) abstractC10743e).getClass();
                textPaint.setPathEffect(null);
            }
        }
    }
}
