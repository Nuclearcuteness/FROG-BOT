package p359p0;

import android.graphics.RenderEffect;
import p350o0.C10333c;

/* renamed from: p0.X */
/* loaded from: classes3.dex */
public final class C10515X {

    /* renamed from: a */
    public static final C10515X f44635a = new C10515X();

    /* renamed from: a */
    public final RenderEffect m16919a(AbstractC10514W abstractC10514W, float f8, float f9, int i8) {
        RenderEffect createBlurEffect;
        RenderEffect createBlurEffect2;
        if (abstractC10514W == null) {
            createBlurEffect2 = RenderEffect.createBlurEffect(f8, f9, AbstractC10513V.m16883D(i8));
            return createBlurEffect2;
        }
        createBlurEffect = RenderEffect.createBlurEffect(f8, f9, abstractC10514W.m16917a(), AbstractC10513V.m16883D(i8));
        return createBlurEffect;
    }

    /* renamed from: b */
    public final RenderEffect m16920b(AbstractC10514W abstractC10514W, long j8) {
        RenderEffect createOffsetEffect;
        RenderEffect createOffsetEffect2;
        if (abstractC10514W == null) {
            createOffsetEffect2 = RenderEffect.createOffsetEffect(C10333c.m16533f(j8), C10333c.m16534g(j8));
            return createOffsetEffect2;
        }
        createOffsetEffect = RenderEffect.createOffsetEffect(C10333c.m16533f(j8), C10333c.m16534g(j8), abstractC10514W.m16917a());
        return createOffsetEffect;
    }
}
