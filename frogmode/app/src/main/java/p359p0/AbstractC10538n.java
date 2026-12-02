package p359p0;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.util.DisplayMetrics;
import p368q0.AbstractC10659c;
import p368q0.C10660d;

/* renamed from: p0.n */
/* loaded from: classes.dex */
public abstract class AbstractC10538n {
    /* renamed from: a */
    public static final AbstractC10659c m17054a(Bitmap bitmap) {
        ColorSpace colorSpace;
        AbstractC10659c m16867b;
        colorSpace = bitmap.getColorSpace();
        return (colorSpace == null || (m16867b = AbstractC10499G.m16867b(colorSpace)) == null) ? C10660d.f45419c : m16867b;
    }

    /* renamed from: b */
    public static final Bitmap m17055b(int i8, int i9, int i10, boolean z8, AbstractC10659c abstractC10659c) {
        Bitmap createBitmap;
        createBitmap = Bitmap.createBitmap((DisplayMetrics) null, i8, i9, AbstractC10513V.m16885F(i10), z8, AbstractC10499G.m16866a(abstractC10659c));
        return createBitmap;
    }
}
