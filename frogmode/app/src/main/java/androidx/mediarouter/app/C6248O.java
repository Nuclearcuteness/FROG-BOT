package androidx.mediarouter.app;

import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.view.animation.Interpolator;
import p403u3.C11272S;

/* renamed from: androidx.mediarouter.app.O */
/* loaded from: classes3.dex */
public final class C6248O {

    /* renamed from: a */
    public final BitmapDrawable f25081a;

    /* renamed from: c */
    public final Rect f25083c;

    /* renamed from: d */
    public Interpolator f25084d;

    /* renamed from: e */
    public long f25085e;

    /* renamed from: f */
    public final Rect f25086f;

    /* renamed from: g */
    public int f25087g;

    /* renamed from: i */
    public long f25089i;

    /* renamed from: j */
    public boolean f25090j;

    /* renamed from: k */
    public boolean f25091k;

    /* renamed from: l */
    public C11272S f25092l;

    /* renamed from: b */
    public float f25082b = 1.0f;

    /* renamed from: h */
    public float f25088h = 1.0f;

    public C6248O(BitmapDrawable bitmapDrawable, Rect rect) {
        this.f25081a = bitmapDrawable;
        this.f25086f = rect;
        Rect rect2 = new Rect(rect);
        this.f25083c = rect2;
        if (bitmapDrawable != null) {
            bitmapDrawable.setAlpha((int) (this.f25082b * 255.0f));
            bitmapDrawable.setBounds(rect2);
        }
    }
}
