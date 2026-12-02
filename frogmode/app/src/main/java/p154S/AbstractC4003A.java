package p154S;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import p195W6.AbstractC5444k;

/* renamed from: S.A */
/* loaded from: classes.dex */
public abstract class AbstractC4003A {

    /* renamed from: a */
    public static final boolean f14704a = AbstractC5444k.m9023c(Build.DEVICE, "layoutlib");

    /* renamed from: a */
    public static final C4025r m7186a(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = viewGroup.getChildAt(i8);
            if (childAt instanceof C4025r) {
                return (C4025r) childAt;
            }
        }
        C4025r c4025r = new C4025r(viewGroup.getContext());
        viewGroup.addView(c4025r);
        return c4025r;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [android.view.ViewParent] */
    /* renamed from: b */
    public static final ViewGroup m7187b(View view) {
        while (!(view instanceof ViewGroup)) {
            ?? parent = view.getParent();
            if (!(parent instanceof View)) {
                throw new IllegalArgumentException(("Couldn't find a valid parent for " + view + ". Are you overriding LocalView and providing a View that is not attached to the view hierarchy?").toString());
            }
            view = parent;
        }
        return (ViewGroup) view;
    }
}
