package p188W;

import java.util.concurrent.CancellationException;
import p093K6.InterfaceC2723j;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.C7636F0;
import p340m7.C10207e;

/* renamed from: W.Q */
/* loaded from: classes.dex */
public final class C5105Q implements InterfaceC5170x0 {

    /* renamed from: m */
    public final InterfaceC5044e f20624m;

    /* renamed from: n */
    public final C10207e f20625n;

    /* renamed from: o */
    public C7636F0 f20626o;

    public C5105Q(InterfaceC2723j interfaceC2723j, InterfaceC5044e interfaceC5044e) {
        this.f20624m = interfaceC5044e;
        this.f20625n = AbstractC7635F.m13221b(interfaceC2723j);
    }

    @Override // p188W.InterfaceC5170x0
    /* renamed from: b */
    public final void mo1540b() {
        C7636F0 c7636f0 = this.f20626o;
        if (c7636f0 != null) {
            CancellationException cancellationException = new CancellationException("Old job was still running!");
            cancellationException.initCause(null);
            c7636f0.mo13203c(cancellationException);
        }
        this.f20626o = AbstractC7635F.m13243x(this.f20625n, null, null, this.f20624m, 3);
    }

    @Override // p188W.InterfaceC5170x0
    /* renamed from: c */
    public final void mo1541c() {
        C7636F0 c7636f0 = this.f20626o;
        if (c7636f0 != null) {
            c7636f0.mo13331G(new C5110T());
        }
        this.f20626o = null;
    }

    @Override // p188W.InterfaceC5170x0
    /* renamed from: d */
    public final void mo1542d() {
        C7636F0 c7636f0 = this.f20626o;
        if (c7636f0 != null) {
            c7636f0.mo13331G(new C5110T());
        }
        this.f20626o = null;
    }
}
