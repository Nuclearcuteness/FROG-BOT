package p358p;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import p248c5.AbstractC6537b;
import p294i.AbstractC7721a;
import p334m1.AbstractC10109a;

/* renamed from: p.R0 */
/* loaded from: classes3.dex */
public abstract class AbstractC10413R0 {

    /* renamed from: a */
    public static final ThreadLocal f44378a = new ThreadLocal();

    /* renamed from: b */
    public static final int[] f44379b = {-16842910};

    /* renamed from: c */
    public static final int[] f44380c = {R.attr.state_focused};

    /* renamed from: d */
    public static final int[] f44381d = {R.attr.state_pressed};

    /* renamed from: e */
    public static final int[] f44382e = {R.attr.state_checked};

    /* renamed from: f */
    public static final int[] f44383f = new int[0];

    /* renamed from: g */
    public static final int[] f44384g = new int[1];

    /* renamed from: a */
    public static void m16692a(View view, Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(AbstractC7721a.f31576j);
        try {
            if (!obtainStyledAttributes.hasValue(117)) {
                Log.e("ThemeUtils", "View " + view.getClass() + " is an AppCompat widget that can only be used with a Theme.AppCompat theme (or descendant).");
            }
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: b */
    public static int m16693b(Context context, int i8) {
        ColorStateList m16695d = m16695d(context, i8);
        if (m16695d != null && m16695d.isStateful()) {
            return m16695d.getColorForState(f44379b, m16695d.getDefaultColor());
        }
        ThreadLocal threadLocal = f44378a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        context.getTheme().resolveAttribute(R.attr.disabledAlpha, typedValue, true);
        float f8 = typedValue.getFloat();
        return AbstractC10109a.m16169h(m16694c(context, i8), Math.round(Color.alpha(r4) * f8));
    }

    /* renamed from: c */
    public static int m16694c(Context context, int i8) {
        int[] iArr = f44384g;
        iArr[0] = i8;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, iArr);
        try {
            return obtainStyledAttributes.getColor(0, 0);
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: d */
    public static ColorStateList m16695d(Context context, int i8) {
        ColorStateList colorStateList;
        int resourceId;
        int[] iArr = f44384g;
        iArr[0] = i8;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, iArr);
        try {
            if (!obtainStyledAttributes.hasValue(0) || (resourceId = obtainStyledAttributes.getResourceId(0, 0)) == 0 || (colorStateList = AbstractC6537b.m11484C(context, resourceId)) == null) {
                colorStateList = obtainStyledAttributes.getColorStateList(0);
            }
            return colorStateList;
        } finally {
            obtainStyledAttributes.recycle();
        }
    }
}
