package p349o;

import android.view.CollapsibleActionView;
import android.view.View;
import android.widget.FrameLayout;
import p341n.InterfaceC10230b;

/* renamed from: o.q */
/* loaded from: classes3.dex */
public final class C10321q extends FrameLayout implements InterfaceC10230b {

    /* renamed from: m */
    public final CollapsibleActionView f44107m;

    /* JADX WARN: Multi-variable type inference failed */
    public C10321q(View view) {
        super(view.getContext());
        this.f44107m = (CollapsibleActionView) view;
        addView(view);
    }
}
