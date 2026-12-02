package p225a2;

import android.net.Uri;
import java.util.Map;

/* renamed from: a2.F */
/* loaded from: classes3.dex */
public final class C5871F implements InterfaceC5884h {

    /* renamed from: m */
    public final InterfaceC5884h f23120m;

    /* renamed from: n */
    public final InterfaceC5870E f23121n;

    /* renamed from: o */
    public boolean f23122o;

    public C5871F(InterfaceC5884h interfaceC5884h, InterfaceC5870E interfaceC5870E) {
        this.f23120m = interfaceC5884h;
        this.f23121n = interfaceC5870E;
    }

    @Override // p225a2.InterfaceC5884h
    /* renamed from: D */
    public final Uri mo342D() {
        Uri mo342D = this.f23120m.mo342D();
        if (mo342D == null) {
            return null;
        }
        return this.f23121n.mo187g(mo342D);
    }

    @Override // p172U1.InterfaceC4691i
    /* renamed from: N */
    public final int mo343N(byte[] bArr, int i8, int i9) {
        return this.f23120m.mo343N(bArr, i8, i9);
    }

    @Override // p225a2.InterfaceC5884h
    public final void close() {
        if (this.f23122o) {
            this.f23122o = false;
            this.f23120m.close();
        }
    }

    @Override // p225a2.InterfaceC5884h
    /* renamed from: r */
    public final Map mo344r() {
        return this.f23120m.mo344r();
    }

    @Override // p225a2.InterfaceC5884h
    /* renamed from: s */
    public final void mo345s(InterfaceC5874I interfaceC5874I) {
        interfaceC5874I.getClass();
        this.f23120m.mo345s(interfaceC5874I);
    }

    @Override // p225a2.InterfaceC5884h
    /* renamed from: w */
    public final long mo346w(C5889m c5889m) {
        C5889m mo189i = this.f23121n.mo189i(c5889m);
        this.f23122o = true;
        return this.f23120m.mo346w(mo189i);
    }
}
