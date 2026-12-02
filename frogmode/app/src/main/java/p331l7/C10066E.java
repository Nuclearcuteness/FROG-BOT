package p331l7;

import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2723j;
import p111M6.InterfaceC3098d;

/* renamed from: l7.E */
/* loaded from: classes3.dex */
public final class C10066E implements InterfaceC2717d, InterfaceC3098d {

    /* renamed from: m */
    public final InterfaceC2717d f43185m;

    /* renamed from: n */
    public final InterfaceC2723j f43186n;

    public C10066E(InterfaceC2717d interfaceC2717d, InterfaceC2723j interfaceC2723j) {
        this.f43185m = interfaceC2717d;
        this.f43186n = interfaceC2723j;
    }

    @Override // p111M6.InterfaceC3098d
    /* renamed from: f */
    public final InterfaceC3098d mo4915f() {
        InterfaceC2717d interfaceC2717d = this.f43185m;
        if (interfaceC2717d instanceof InterfaceC3098d) {
            return (InterfaceC3098d) interfaceC2717d;
        }
        return null;
    }

    @Override // p093K6.InterfaceC2717d
    /* renamed from: h */
    public final InterfaceC2723j mo620h() {
        return this.f43186n;
    }

    @Override // p093K6.InterfaceC2717d
    /* renamed from: k */
    public final void mo623k(Object obj) {
        this.f43185m.mo623k(obj);
    }
}
