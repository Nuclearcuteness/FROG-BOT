package p038E3;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewGroup;

/* renamed from: E3.I */
/* loaded from: classes3.dex */
public class C0748I extends ViewGroup.MarginLayoutParams {

    /* renamed from: a */
    public AbstractC0762X f2617a;

    /* renamed from: b */
    public final Rect f2618b;

    /* renamed from: c */
    public boolean f2619c;

    /* renamed from: d */
    public boolean f2620d;

    public C0748I(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2618b = new Rect();
        this.f2619c = true;
        this.f2620d = false;
    }

    public C0748I(int i8, int i9) {
        super(i8, i9);
        this.f2618b = new Rect();
        this.f2619c = true;
        this.f2620d = false;
    }

    public C0748I(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.f2618b = new Rect();
        this.f2619c = true;
        this.f2620d = false;
    }

    public C0748I(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.f2618b = new Rect();
        this.f2619c = true;
        this.f2620d = false;
    }

    public C0748I(C0748I c0748i) {
        super((ViewGroup.LayoutParams) c0748i);
        this.f2618b = new Rect();
        this.f2619c = true;
        this.f2620d = false;
    }
}
