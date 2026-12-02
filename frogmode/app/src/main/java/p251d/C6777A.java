package p251d;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.lifecycle.EnumC6222o;
import androidx.lifecycle.InterfaceC6228u;
import androidx.lifecycle.InterfaceC6230w;
import p041E6.C0916o;
import p195W6.AbstractC5444k;
import p442z0.AbstractC12295c;

/* renamed from: d.A */
/* loaded from: classes3.dex */
public final class C6777A implements InterfaceC6228u {

    /* renamed from: n */
    public static final C0916o f27200n = AbstractC12295c.m19507B(C6814x.f27289n);

    /* renamed from: m */
    public final AbstractActivityC6803m f27201m;

    public C6777A(AbstractActivityC6803m abstractActivityC6803m) {
        this.f27201m = abstractActivityC6803m;
    }

    @Override // androidx.lifecycle.InterfaceC6228u
    /* renamed from: i */
    public final void mo368i(InterfaceC6230w interfaceC6230w, EnumC6222o enumC6222o) {
        if (enumC6222o != EnumC6222o.ON_DESTROY) {
            return;
        }
        Object systemService = this.f27201m.getSystemService("input_method");
        AbstractC5444k.m9026f(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        InputMethodManager inputMethodManager = (InputMethodManager) systemService;
        AbstractC6813w abstractC6813w = (AbstractC6813w) f27200n.getValue();
        Object mo12138b = abstractC6813w.mo12138b(inputMethodManager);
        if (mo12138b == null) {
            return;
        }
        synchronized (mo12138b) {
            View mo12139c = abstractC6813w.mo12139c(inputMethodManager);
            if (mo12139c == null) {
                return;
            }
            if (mo12139c.isAttachedToWindow()) {
                return;
            }
            boolean mo12137a = abstractC6813w.mo12137a(inputMethodManager);
            if (mo12137a) {
                inputMethodManager.isActive();
            }
        }
    }
}
