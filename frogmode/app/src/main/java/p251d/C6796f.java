package p251d;

import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.EnumC6222o;
import androidx.lifecycle.InterfaceC6228u;
import androidx.lifecycle.InterfaceC6230w;
import p195W6.AbstractC5444k;

/* renamed from: d.f */
/* loaded from: classes.dex */
public final /* synthetic */ class C6796f implements InterfaceC6228u {

    /* renamed from: m */
    public final /* synthetic */ C6786J f27241m;

    /* renamed from: n */
    public final /* synthetic */ AbstractActivityC6803m f27242n;

    public /* synthetic */ C6796f(C6786J c6786j, AbstractActivityC6803m abstractActivityC6803m) {
        this.f27241m = c6786j;
        this.f27242n = abstractActivityC6803m;
    }

    @Override // androidx.lifecycle.InterfaceC6228u
    /* renamed from: i */
    public final void mo368i(InterfaceC6230w interfaceC6230w, EnumC6222o enumC6222o) {
        C6786J c6786j = this.f27241m;
        AbstractActivityC6803m abstractActivityC6803m = this.f27242n;
        if (enumC6222o == EnumC6222o.ON_CREATE) {
            OnBackInvokedDispatcher m12122a = C6797g.f27243a.m12122a(abstractActivityC6803m);
            AbstractC5444k.m9028h(m12122a, "invoker");
            c6786j.f27225e = m12122a;
            c6786j.m12114d(c6786j.f27227g);
        }
    }
}
