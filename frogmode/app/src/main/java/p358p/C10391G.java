package p358p;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.frogmode.skeleton.R;
import p241b7.AbstractC6437i;
import p294i.AbstractC7721a;
import p335m2.C10127h;
import p394t1.AbstractC10914J;

/* renamed from: p.G */
/* loaded from: classes3.dex */
public final class C10391G extends C10381B {

    /* renamed from: e */
    public final C10389F f44321e;

    /* renamed from: f */
    public Drawable f44322f;

    /* renamed from: g */
    public ColorStateList f44323g;

    /* renamed from: h */
    public PorterDuff.Mode f44324h;

    /* renamed from: i */
    public boolean f44325i;

    /* renamed from: j */
    public boolean f44326j;

    public C10391G(C10389F c10389f) {
        super(c10389f);
        this.f44323g = null;
        this.f44324h = null;
        this.f44325i = false;
        this.f44326j = false;
        this.f44321e = c10389f;
    }

    @Override // p358p.C10381B
    /* renamed from: b */
    public final void mo16643b(AttributeSet attributeSet, int i8) {
        super.mo16643b(attributeSet, R.attr.seekBarStyle);
        C10389F c10389f = this.f44321e;
        Context context = c10389f.getContext();
        int[] iArr = AbstractC7721a.f31573g;
        C10127h m16219C = C10127h.m16219C(context, attributeSet, iArr, R.attr.seekBarStyle);
        AbstractC10914J.m17773g(c10389f, c10389f.getContext(), iArr, attributeSet, (TypedArray) m16219C.f43375o, R.attr.seekBarStyle);
        Drawable m16245x = m16219C.m16245x(0);
        if (m16245x != null) {
            c10389f.setThumb(m16245x);
        }
        Drawable m16244w = m16219C.m16244w(1);
        Drawable drawable = this.f44322f;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        this.f44322f = m16244w;
        if (m16244w != null) {
            m16244w.setCallback(c10389f);
            AbstractC6437i.m11023M(m16244w, c10389f.getLayoutDirection());
            if (m16244w.isStateful()) {
                m16244w.setState(c10389f.getDrawableState());
            }
            m16658f();
        }
        c10389f.invalidate();
        TypedArray typedArray = (TypedArray) m16219C.f43375o;
        if (typedArray.hasValue(3)) {
            this.f44324h = AbstractC10464l0.m16777b(typedArray.getInt(3, -1), this.f44324h);
            this.f44326j = true;
        }
        if (typedArray.hasValue(2)) {
            this.f44323g = m16219C.m16243v(2);
            this.f44325i = true;
        }
        m16219C.m16223D();
        m16658f();
    }

    /* renamed from: f */
    public final void m16658f() {
        Drawable drawable = this.f44322f;
        if (drawable != null) {
            if (this.f44325i || this.f44326j) {
                Drawable m11028R = AbstractC6437i.m11028R(drawable.mutate());
                this.f44322f = m11028R;
                if (this.f44325i) {
                    m11028R.setTintList(this.f44323g);
                }
                if (this.f44326j) {
                    this.f44322f.setTintMode(this.f44324h);
                }
                if (this.f44322f.isStateful()) {
                    this.f44322f.setState(this.f44321e.getDrawableState());
                }
            }
        }
    }

    /* renamed from: g */
    public final void m16659g(Canvas canvas) {
        if (this.f44322f != null) {
            int max = this.f44321e.getMax();
            if (max > 1) {
                int intrinsicWidth = this.f44322f.getIntrinsicWidth();
                int intrinsicHeight = this.f44322f.getIntrinsicHeight();
                int i8 = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i9 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.f44322f.setBounds(-i8, -i9, i8, i9);
                float width = ((r0.getWidth() - r0.getPaddingLeft()) - r0.getPaddingRight()) / max;
                int save = canvas.save();
                canvas.translate(r0.getPaddingLeft(), r0.getHeight() / 2);
                for (int i10 = 0; i10 <= max; i10++) {
                    this.f44322f.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(save);
            }
        }
    }
}
