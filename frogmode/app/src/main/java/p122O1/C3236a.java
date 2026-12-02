package p122O1;

import p093K6.InterfaceC2723j;
import p195W6.AbstractC5444k;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;

/* renamed from: O1.a */
/* loaded from: classes.dex */
public final class C3236a implements AutoCloseable, InterfaceC7631D {

    /* renamed from: m */
    public final InterfaceC2723j f11688m;

    public C3236a(InterfaceC2723j interfaceC2723j) {
        AbstractC5444k.m9028h(interfaceC2723j, "coroutineContext");
        this.f11688m = interfaceC2723j;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        AbstractC7635F.m13227h(this.f11688m, null);
    }

    @Override // p293h7.InterfaceC7631D
    /* renamed from: l */
    public final InterfaceC2723j mo3532l() {
        return this.f11688m;
    }
}
