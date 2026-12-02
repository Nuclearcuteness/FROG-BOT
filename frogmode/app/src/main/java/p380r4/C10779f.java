package p380r4;

import androidx.lifecycle.EnumC6223p;
import androidx.lifecycle.InterfaceC6211e;
import androidx.lifecycle.InterfaceC6229v;
import p106M1.AbstractC2997b;

/* renamed from: r4.f */
/* loaded from: classes3.dex */
public final class C10779f extends AbstractC2997b {

    /* renamed from: b */
    public static final C10779f f45879b = new C10779f(1);

    /* renamed from: c */
    public static final C10778e f45880c = new C10778e();

    @Override // p106M1.AbstractC2997b
    /* renamed from: a */
    public final void mo5282a(InterfaceC6229v interfaceC6229v) {
        if (!(interfaceC6229v instanceof InterfaceC6211e)) {
            throw new IllegalArgumentException((interfaceC6229v + " must implement androidx.lifecycle.DefaultLifecycleObserver.").toString());
        }
        InterfaceC6211e interfaceC6211e = (InterfaceC6211e) interfaceC6229v;
        C10778e c10778e = f45880c;
        interfaceC6211e.mo1350e(c10778e);
        interfaceC6211e.mo1352q(c10778e);
        interfaceC6211e.mo1348b(c10778e);
    }

    @Override // p106M1.AbstractC2997b
    /* renamed from: b */
    public final EnumC6223p mo5283b() {
        return EnumC6223p.f24880q;
    }

    public final String toString() {
        return "coil.request.GlobalLifecycle";
    }

    @Override // p106M1.AbstractC2997b
    /* renamed from: e */
    public final void mo5286e(InterfaceC6229v interfaceC6229v) {
    }
}
