package p180V0;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Typeface;
import p009B0.C0298o;
import p129P.AbstractC3488b;

/* renamed from: V0.A */
/* loaded from: classes3.dex */
public abstract class AbstractC4846A {

    /* renamed from: a */
    public static final ThreadLocal f19421a = new ThreadLocal();

    /* renamed from: a */
    public static Typeface m8025a(Typeface typeface, C4870s c4870s, Context context) {
        if (typeface == null) {
            return null;
        }
        if (c4870s.f19466a.isEmpty()) {
            return typeface;
        }
        ThreadLocal threadLocal = f19421a;
        Paint paint = (Paint) threadLocal.get();
        if (paint == null) {
            paint = new Paint();
            threadLocal.set(paint);
        }
        paint.setTypeface(typeface);
        paint.setFontVariationSettings(AbstractC3488b.m6361B(c4870s.f19466a, null, new C0298o(1, AbstractC3488b.m6388c(context)), 31));
        return paint.getTypeface();
    }
}
