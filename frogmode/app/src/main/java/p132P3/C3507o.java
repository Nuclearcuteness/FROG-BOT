package p132P3;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;

/* renamed from: P3.o */
/* loaded from: classes3.dex */
public final class C3507o extends Drawable.ConstantState {

    /* renamed from: a */
    public int f12742a;

    /* renamed from: b */
    public C3506n f12743b;

    /* renamed from: c */
    public ColorStateList f12744c;

    /* renamed from: d */
    public PorterDuff.Mode f12745d;

    /* renamed from: e */
    public boolean f12746e;

    /* renamed from: f */
    public Bitmap f12747f;

    /* renamed from: g */
    public ColorStateList f12748g;

    /* renamed from: h */
    public PorterDuff.Mode f12749h;

    /* renamed from: i */
    public int f12750i;

    /* renamed from: j */
    public boolean f12751j;

    /* renamed from: k */
    public boolean f12752k;

    /* renamed from: l */
    public Paint f12753l;

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        return this.f12742a;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        return new C3509q(this);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        return new C3509q(this);
    }
}
