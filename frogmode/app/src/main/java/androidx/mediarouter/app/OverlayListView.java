package androidx.mediarouter.app;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import android.view.animation.Interpolator;
import android.widget.ListView;
import java.util.ArrayList;
import java.util.Iterator;
import p403u3.C11272S;
import p436y3.C12066A;

/* loaded from: classes3.dex */
final class OverlayListView extends ListView {

    /* renamed from: m */
    public final ArrayList f25093m;

    public OverlayListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f25093m = new ArrayList();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        boolean z8;
        super.onDraw(canvas);
        ArrayList arrayList = this.f25093m;
        if (arrayList.size() > 0) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C6248O c6248o = (C6248O) it.next();
                BitmapDrawable bitmapDrawable = c6248o.f25081a;
                if (bitmapDrawable != null) {
                    bitmapDrawable.draw(canvas);
                }
                long drawingTime = getDrawingTime();
                if (c6248o.f25091k) {
                    z8 = false;
                } else {
                    float max = c6248o.f25090j ? Math.max(0.0f, Math.min(1.0f, (drawingTime - c6248o.f25089i) / c6248o.f25085e)) : 0.0f;
                    Interpolator interpolator = c6248o.f25084d;
                    float interpolation = interpolator == null ? max : interpolator.getInterpolation(max);
                    int i8 = (int) (c6248o.f25087g * interpolation);
                    Rect rect = c6248o.f25086f;
                    int i9 = rect.top + i8;
                    Rect rect2 = c6248o.f25083c;
                    rect2.top = i9;
                    rect2.bottom = rect.bottom + i8;
                    float f8 = ((c6248o.f25088h - 1.0f) * interpolation) + 1.0f;
                    c6248o.f25082b = f8;
                    BitmapDrawable bitmapDrawable2 = c6248o.f25081a;
                    if (bitmapDrawable2 != null) {
                        bitmapDrawable2.setAlpha((int) (f8 * 255.0f));
                        bitmapDrawable2.setBounds(rect2);
                    }
                    if (c6248o.f25090j && max >= 1.0f) {
                        c6248o.f25091k = true;
                        C11272S c11272s = c6248o.f25092l;
                        if (c11272s != null) {
                            DialogC6269s dialogC6269s = (DialogC6269s) c11272s.f47927o;
                            dialogC6269s.f25197V.remove((C12066A) c11272s.f47926n);
                            dialogC6269s.f25193R.notifyDataSetChanged();
                        }
                    }
                    z8 = !c6248o.f25091k;
                }
                if (!z8) {
                    it.remove();
                }
            }
        }
    }
}
