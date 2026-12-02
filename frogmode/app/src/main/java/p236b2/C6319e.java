package p236b2;

import p189W0.C5179E;
import p225a2.C5896t;
import p225a2.InterfaceC5883g;
import p225a2.InterfaceC5884h;

/* renamed from: b2.e */
/* loaded from: classes.dex */
public final class C6319e implements InterfaceC5883g {

    /* renamed from: m */
    public InterfaceC6316b f25517m;

    /* renamed from: n */
    public boolean f25518n;

    /* renamed from: o */
    public InterfaceC5883g f25519o;

    /* renamed from: p */
    public int f25520p;

    @Override // p225a2.InterfaceC5883g
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C6320f mo254d() {
        InterfaceC5883g interfaceC5883g = this.f25519o;
        return m10885c(interfaceC5883g != null ? interfaceC5883g.mo254d() : null, this.f25520p);
    }

    /* renamed from: b */
    public final C6320f m10884b() {
        InterfaceC5883g interfaceC5883g = this.f25519o;
        return m10885c(interfaceC5883g != null ? interfaceC5883g.mo254d() : null, this.f25520p | 1);
    }

    /* renamed from: c */
    public final C6320f m10885c(InterfaceC5884h interfaceC5884h, int i8) {
        C6318d c6318d;
        InterfaceC6316b interfaceC6316b = this.f25517m;
        interfaceC6316b.getClass();
        if (this.f25518n || interfaceC5884h == null) {
            c6318d = null;
        } else {
            C5179E c5179e = new C5179E(4, false);
            c5179e.m8669x(interfaceC6316b);
            c6318d = c5179e.m8662l();
        }
        return new C6320f(interfaceC6316b, interfaceC5884h, new C5896t(), c6318d, i8);
    }
}
