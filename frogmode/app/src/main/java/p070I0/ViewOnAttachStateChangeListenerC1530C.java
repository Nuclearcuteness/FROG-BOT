package p070I0;

import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import com.frogmode.skeleton.R;
import java.util.Iterator;
import p195W6.AbstractC5444k;
import p259d7.AbstractC6904o;
import p293h7.C7636F0;
import p394t1.C10917M;

/* renamed from: I0.C */
/* loaded from: classes.dex */
public final class ViewOnAttachStateChangeListenerC1530C implements View.OnAttachStateChangeListener {

    /* renamed from: m */
    public final /* synthetic */ int f5380m;

    /* renamed from: n */
    public final /* synthetic */ Object f5381n;

    public /* synthetic */ ViewOnAttachStateChangeListenerC1530C(int i8, Object obj) {
        this.f5380m = i8;
        this.f5381n = obj;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        switch (this.f5380m) {
            case 0:
                C1556L c1556l = (C1556L) this.f5381n;
                AccessibilityManager accessibilityManager = c1556l.f5474g;
                accessibilityManager.addAccessibilityStateChangeListener(c1556l.f5476i);
                accessibilityManager.addTouchExplorationStateChangeListener(c1556l.f5477j);
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        boolean z8;
        switch (this.f5380m) {
            case 0:
                C1556L c1556l = (C1556L) this.f5381n;
                c1556l.f5479l.removeCallbacks(c1556l.f5468K);
                AccessibilityManager accessibilityManager = c1556l.f5474g;
                accessibilityManager.removeAccessibilityStateChangeListener(c1556l.f5476i);
                accessibilityManager.removeTouchExplorationStateChangeListener(c1556l.f5477j);
                break;
            case 1:
                AbstractC1585a abstractC1585a = (AbstractC1585a) this.f5381n;
                AbstractC5444k.m9028h(abstractC1585a, "<this>");
                Iterator it = AbstractC6904o.m12207t0(abstractC1585a.getParent(), C10917M.f46509u).iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object obj = (ViewParent) it.next();
                        if (obj instanceof View) {
                            View view2 = (View) obj;
                            AbstractC5444k.m9028h(view2, "<this>");
                            Object tag = view2.getTag(R.id.is_pooling_container_tag);
                            Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
                            if (bool != null ? bool.booleanValue() : false) {
                                z8 = true;
                            }
                        }
                    }
                }
                if (!z8) {
                    abstractC1585a.m3502e();
                    break;
                }
                break;
            default:
                view.removeOnAttachStateChangeListener(this);
                ((C7636F0) this.f5381n).mo13203c(null);
                break;
        }
    }

    /* renamed from: a */
    private final void m3270a(View view) {
    }

    /* renamed from: b */
    private final void m3271b(View view) {
    }
}
