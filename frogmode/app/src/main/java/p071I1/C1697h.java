package p071I1;

import android.animation.AnimatorSet;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.view.ViewGroup;
import p095L.C2770w;
import p195W6.AbstractC5444k;
import p251d.C6792b;

/* renamed from: I1.h */
/* loaded from: classes3.dex */
public final class C1697h extends AbstractC1686Y {

    /* renamed from: b */
    public final C1695f f5999b;

    /* renamed from: c */
    public AnimatorSet f6000c;

    public C1697h(C1695f c1695f) {
        this.f5999b = c1695f;
    }

    @Override // p071I1.AbstractC1686Y
    /* renamed from: a */
    public final void mo3700a(ViewGroup viewGroup) {
        AbstractC5444k.m9028h(viewGroup, "container");
        AnimatorSet animatorSet = this.f6000c;
        animatorSet.getClass();
        animatorSet.start();
        if (AbstractC1675M.m3610J(2)) {
            Log.v("FragmentManager", "Animator from operation " + ((Object) null) + " has started.");
        }
    }

    @Override // p071I1.AbstractC1686Y
    /* renamed from: b */
    public final void mo3701b(C6792b c6792b, ViewGroup viewGroup) {
        AbstractC5444k.m9028h(c6792b, "backEvent");
        AbstractC5444k.m9028h(viewGroup, "container");
        this.f6000c.getClass();
        if (Build.VERSION.SDK_INT >= 34) {
            throw null;
        }
    }

    @Override // p071I1.AbstractC1686Y
    /* renamed from: c */
    public final void mo3702c(ViewGroup viewGroup) {
        AbstractC5444k.m9028h(viewGroup, "container");
        C1695f c1695f = this.f5999b;
        if (c1695f.m8943E()) {
            return;
        }
        Context context = viewGroup.getContext();
        AbstractC5444k.m9027g(context, "context");
        C2770w m3713d0 = c1695f.m3713d0(context);
        this.f6000c = m3713d0 != null ? (AnimatorSet) m3713d0.f9799o : null;
        throw null;
    }
}
