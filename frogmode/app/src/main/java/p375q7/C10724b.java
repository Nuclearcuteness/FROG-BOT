package p375q7;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p004A3.C0113E;
import p041E6.C0900B;
import p093K6.InterfaceC2723j;
import p186V6.InterfaceC5042c;
import p293h7.C7691l;
import p293h7.InterfaceC7659R0;
import p293h7.InterfaceC7689k;
import p329l5.C9631E6;
import p340m7.AbstractC10223u;
import p340m7.C10225w;

/* renamed from: q7.b */
/* loaded from: classes.dex */
public final class C10724b implements InterfaceC7689k, InterfaceC7659R0 {

    /* renamed from: m */
    public final C7691l f45661m;

    /* renamed from: n */
    public final /* synthetic */ C10725c f45662n;

    public C10724b(C10725c c10725c, C7691l c7691l) {
        this.f45662n = c10725c;
        this.f45661m = c7691l;
    }

    @Override // p293h7.InterfaceC7659R0
    /* renamed from: a */
    public final void mo13271a(AbstractC10223u abstractC10223u, int i8) {
        this.f45661m.mo13271a(abstractC10223u, i8);
    }

    @Override // p293h7.InterfaceC7689k
    /* renamed from: g */
    public final void mo13291g(Object obj, InterfaceC5042c interfaceC5042c) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C10725c.f45663h;
        C10725c c10725c = this.f45662n;
        atomicReferenceFieldUpdater.set(c10725c, null);
        C9631E6 c9631e6 = new C9631E6(c10725c, 19, this);
        this.f45661m.mo13291g((C0900B) obj, c9631e6);
    }

    @Override // p093K6.InterfaceC2717d
    /* renamed from: h */
    public final InterfaceC2723j mo620h() {
        return this.f45661m.f31525q;
    }

    @Override // p093K6.InterfaceC2717d
    /* renamed from: k */
    public final void mo623k(Object obj) {
        this.f45661m.mo623k(obj);
    }

    @Override // p293h7.InterfaceC7689k
    /* renamed from: o */
    public final boolean mo13292o(Throwable th) {
        return this.f45661m.mo13292o(th);
    }

    @Override // p293h7.InterfaceC7689k
    /* renamed from: r */
    public final C10225w mo13293r(Object obj, InterfaceC5042c interfaceC5042c) {
        C10725c c10725c = this.f45662n;
        C0113E c0113e = new C0113E(c10725c, 20, this);
        C10225w m13302H = this.f45661m.m13302H((C0900B) obj, c0113e);
        if (m13302H != null) {
            C10725c.f45663h.set(c10725c, null);
        }
        return m13302H;
    }

    @Override // p293h7.InterfaceC7689k
    /* renamed from: x */
    public final void mo13294x(Object obj) {
        this.f45661m.mo13294x(obj);
    }
}
