package androidx.lifecycle;

import android.view.View;
import com.frogmode.skeleton.R;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;

/* renamed from: androidx.lifecycle.e0 */
/* loaded from: classes.dex */
public final class C6212e0 extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: o */
    public static final C6212e0 f24864o = new C6212e0(1, 0);

    /* renamed from: p */
    public static final C6212e0 f24865p = new C6212e0(1, 1);

    /* renamed from: q */
    public static final C6212e0 f24866q = new C6212e0(1, 2);

    /* renamed from: r */
    public static final C6212e0 f24867r = new C6212e0(1, 3);

    /* renamed from: n */
    public final /* synthetic */ int f24868n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6212e0(int i8, int i9) {
        super(i8);
        this.f24868n = i9;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f24868n) {
            case 0:
                View view = (View) obj;
                AbstractC5444k.m9028h(view, "currentView");
                Object parent = view.getParent();
                if (parent instanceof View) {
                    return (View) parent;
                }
                return null;
            case 1:
                View view2 = (View) obj;
                AbstractC5444k.m9028h(view2, "viewParent");
                Object tag = view2.getTag(R.id.view_tree_lifecycle_owner);
                if (tag instanceof InterfaceC6230w) {
                    return (InterfaceC6230w) tag;
                }
                return null;
            case 2:
                View view3 = (View) obj;
                AbstractC5444k.m9028h(view3, "view");
                Object parent2 = view3.getParent();
                if (parent2 instanceof View) {
                    return (View) parent2;
                }
                return null;
            default:
                View view4 = (View) obj;
                AbstractC5444k.m9028h(view4, "view");
                Object tag2 = view4.getTag(R.id.view_tree_view_model_store_owner);
                if (tag2 instanceof InterfaceC6210d0) {
                    return (InterfaceC6210d0) tag2;
                }
                return null;
        }
    }
}
