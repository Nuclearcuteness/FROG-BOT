package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import p248c5.AbstractC6537b;

/* loaded from: classes3.dex */
public class ActivityChooserView$InnerLayout extends LinearLayout {

    /* renamed from: m */
    public static final int[] f24227m = {R.attr.background};

    public ActivityChooserView$InnerLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        int resourceId;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f24227m);
        setBackgroundDrawable((!obtainStyledAttributes.hasValue(0) || (resourceId = obtainStyledAttributes.getResourceId(0, 0)) == 0) ? obtainStyledAttributes.getDrawable(0) : AbstractC6537b.m11485D(context, resourceId));
        obtainStyledAttributes.recycle();
    }
}
