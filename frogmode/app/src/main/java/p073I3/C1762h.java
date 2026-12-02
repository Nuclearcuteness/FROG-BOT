package p073I3;

import android.view.View;
import com.frogmode.skeleton.R;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;

/* renamed from: I3.h */
/* loaded from: classes.dex */
public final class C1762h extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: o */
    public static final C1762h f6288o = new C1762h(1, 0);

    /* renamed from: p */
    public static final C1762h f6289p = new C1762h(1, 1);

    /* renamed from: n */
    public final /* synthetic */ int f6290n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1762h(int i8, int i9) {
        super(i8);
        this.f6290n = i9;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f6290n) {
            case 0:
                View view = (View) obj;
                AbstractC5444k.m9028h(view, "view");
                Object parent = view.getParent();
                if (parent instanceof View) {
                    return (View) parent;
                }
                return null;
            default:
                View view2 = (View) obj;
                AbstractC5444k.m9028h(view2, "view");
                Object tag = view2.getTag(R.id.view_tree_saved_state_registry_owner);
                if (tag instanceof InterfaceC1761g) {
                    return (InterfaceC1761g) tag;
                }
                return null;
        }
    }
}
