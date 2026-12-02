package androidx.appcompat.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.ListView;
import p294i.AbstractC7721a;

/* loaded from: classes3.dex */
public class AlertController$RecycleListView extends ListView {

    /* renamed from: m */
    public final int f24124m;

    /* renamed from: n */
    public final int f24125n;

    public AlertController$RecycleListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC7721a.f31586t);
        this.f24125n = obtainStyledAttributes.getDimensionPixelOffset(0, -1);
        this.f24124m = obtainStyledAttributes.getDimensionPixelOffset(1, -1);
    }
}
