package p260e;

import android.R;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.AbstractC6195S;
import p070I0.C1649v0;
import p213Y6.AbstractC5779a;
import p251d.AbstractActivityC6803m;
import p261e0.C6928a;

/* renamed from: e.g */
/* loaded from: classes.dex */
public abstract class AbstractC6919g {

    /* renamed from: a */
    public static final ViewGroup.LayoutParams f27744a = new ViewGroup.LayoutParams(-2, -2);

    /* renamed from: a */
    public static void m12215a(AbstractActivityC6803m abstractActivityC6803m, C6928a c6928a) {
        View childAt = ((ViewGroup) abstractActivityC6803m.getWindow().getDecorView().findViewById(R.id.content)).getChildAt(0);
        C1649v0 c1649v0 = childAt instanceof C1649v0 ? (C1649v0) childAt : null;
        if (c1649v0 != null) {
            c1649v0.setParentCompositionContext(null);
            c1649v0.setContent(c6928a);
            return;
        }
        C1649v0 c1649v02 = new C1649v0(abstractActivityC6803m);
        c1649v02.setParentCompositionContext(null);
        c1649v02.setContent(c6928a);
        View decorView = abstractActivityC6803m.getWindow().getDecorView();
        if (AbstractC6195S.m10577f(decorView) == null) {
            AbstractC6195S.m10582k(decorView, abstractActivityC6803m);
        }
        if (AbstractC6195S.m10578g(decorView) == null) {
            decorView.setTag(com.frogmode.skeleton.R.id.view_tree_view_model_store_owner, abstractActivityC6803m);
        }
        if (AbstractC5779a.m9600s(decorView) == null) {
            AbstractC5779a.m9572O(decorView, abstractActivityC6803m);
        }
        abstractActivityC6803m.setContentView(c1649v02, f27744a);
    }
}
