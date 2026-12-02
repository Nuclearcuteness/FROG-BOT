package p225a2;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* renamed from: a2.G */
/* loaded from: classes3.dex */
public final class C5872G implements InterfaceC5884h {

    /* renamed from: m */
    public final InterfaceC5884h f23123m;

    /* renamed from: n */
    public long f23124n;

    /* renamed from: o */
    public Uri f23125o;

    public C5872G(InterfaceC5884h interfaceC5884h) {
        interfaceC5884h.getClass();
        this.f23123m = interfaceC5884h;
        this.f23125o = Uri.EMPTY;
        Map map = Collections.EMPTY_MAP;
    }

    @Override // p225a2.InterfaceC5884h
    /* renamed from: D */
    public final Uri mo342D() {
        return this.f23123m.mo342D();
    }

    @Override // p172U1.InterfaceC4691i
    /* renamed from: N */
    public final int mo343N(byte[] bArr, int i8, int i9) {
        int mo343N = this.f23123m.mo343N(bArr, i8, i9);
        if (mo343N != -1) {
            this.f23124n += mo343N;
        }
        return mo343N;
    }

    @Override // p225a2.InterfaceC5884h
    public final void close() {
        this.f23123m.close();
    }

    @Override // p225a2.InterfaceC5884h
    /* renamed from: r */
    public final Map mo344r() {
        return this.f23123m.mo344r();
    }

    @Override // p225a2.InterfaceC5884h
    /* renamed from: s */
    public final void mo345s(InterfaceC5874I interfaceC5874I) {
        interfaceC5874I.getClass();
        this.f23123m.mo345s(interfaceC5874I);
    }

    @Override // p225a2.InterfaceC5884h
    /* renamed from: w */
    public final long mo346w(C5889m c5889m) {
        InterfaceC5884h interfaceC5884h = this.f23123m;
        this.f23125o = c5889m.f23179a;
        Map map = Collections.EMPTY_MAP;
        try {
            return interfaceC5884h.mo346w(c5889m);
        } finally {
            Uri mo342D = interfaceC5884h.mo342D();
            if (mo342D != null) {
                this.f23125o = mo342D;
            }
            interfaceC5884h.mo344r();
        }
    }
}
