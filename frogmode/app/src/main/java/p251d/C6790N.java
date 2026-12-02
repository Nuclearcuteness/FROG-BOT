package p251d;

import android.view.View;
import com.frogmode.skeleton.R;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;

/* renamed from: d.N */
/* loaded from: classes.dex */
public final class C6790N extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: o */
    public static final C6790N f27229o = new C6790N(1, 0);

    /* renamed from: p */
    public static final C6790N f27230p = new C6790N(1, 1);

    /* renamed from: n */
    public final /* synthetic */ int f27231n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6790N(int i8, int i9) {
        super(i8);
        this.f27231n = i9;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f27231n) {
            case 0:
                View view = (View) obj;
                AbstractC5444k.m9028h(view, "it");
                Object parent = view.getParent();
                if (parent instanceof View) {
                    return (View) parent;
                }
                return null;
            default:
                View view2 = (View) obj;
                AbstractC5444k.m9028h(view2, "it");
                Object tag = view2.getTag(R.id.view_tree_on_back_pressed_dispatcher_owner);
                if (tag instanceof InterfaceC6788L) {
                    return (InterfaceC6788L) tag;
                }
                return null;
        }
    }
}
