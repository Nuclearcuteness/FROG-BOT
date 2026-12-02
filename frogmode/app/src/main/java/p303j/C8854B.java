package p303j;

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import java.util.WeakHashMap;
import p241b7.AbstractC6437i;
import p288h2.C7541b;
import p394t1.AbstractC10914J;
import p394t1.AbstractC10974z;

/* renamed from: j.B */
/* loaded from: classes3.dex */
public final class C8854B extends AbstractC6437i {

    /* renamed from: A */
    public final /* synthetic */ C8856D f36996A;

    /* renamed from: z */
    public final /* synthetic */ int f36997z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8854B(C8856D c8856d, int i8) {
        super(14);
        this.f36997z = i8;
        this.f36996A = c8856d;
    }

    @Override // p394t1.InterfaceC10921Q
    /* renamed from: a */
    public final void mo1264a() {
        View view;
        C8856D c8856d = this.f36996A;
        switch (this.f36997z) {
            case 0:
                if (c8856d.f37019o && (view = c8856d.f37011g) != null) {
                    view.setTranslationY(0.0f);
                    c8856d.f37008d.setTranslationY(0.0f);
                }
                c8856d.f37008d.setVisibility(8);
                c8856d.f37008d.setTransitioning(false);
                c8856d.f37023s = null;
                C7541b c7541b = c8856d.f37015k;
                if (c7541b != null) {
                    c7541b.m13062n(c8856d.f37014j);
                    c8856d.f37014j = null;
                    c8856d.f37015k = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = c8856d.f37007c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = AbstractC10914J.f46500a;
                    AbstractC10974z.m17896c(actionBarOverlayLayout);
                    break;
                }
                break;
            default:
                c8856d.f37023s = null;
                c8856d.f37008d.requestLayout();
                break;
        }
    }
}
