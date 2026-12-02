package p067H5;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import p083J5.C1930b;

/* renamed from: H5.h */
/* loaded from: classes3.dex */
public final class C1481h implements InterfaceC1474a {

    /* renamed from: m */
    public final /* synthetic */ int f5180m;

    /* renamed from: n */
    public final /* synthetic */ C1483j f5181n;

    public /* synthetic */ C1481h(C1483j c1483j, int i8) {
        this.f5180m = i8;
        this.f5181n = c1483j;
    }

    @Override // p067H5.InterfaceC1474a
    /* renamed from: f */
    public final void mo3161f(Bitmap bitmap) {
        C1483j c1483j = this.f5181n;
        switch (this.f5180m) {
            case 0:
                C1930b c1930b = C1483j.f5183v;
                Bitmap bitmap2 = null;
                if (bitmap != null) {
                    int width = bitmap.getWidth();
                    float f8 = width;
                    int i8 = (int) (((9.0f * f8) / 16.0f) + 0.5f);
                    float f9 = (i8 - r4) / 2.0f;
                    RectF rectF = new RectF(0.0f, f9, f8, bitmap.getHeight() + f9);
                    Bitmap.Config config = bitmap.getConfig();
                    if (config == null) {
                        config = Bitmap.Config.ARGB_8888;
                    }
                    Bitmap createBitmap = Bitmap.createBitmap(width, i8, config);
                    new Canvas(createBitmap).drawBitmap(bitmap, (Rect) null, rectF, (Paint) null);
                    bitmap2 = createBitmap;
                }
                c1483j.m3176e(bitmap2, 0);
                break;
            default:
                c1483j.m3176e(bitmap, 3);
                break;
        }
    }
}
