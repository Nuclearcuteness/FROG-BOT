package p111M6;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p093K6.C2718e;
import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2721h;
import p093K6.InterfaceC2723j;
import p195W6.AbstractC5444k;
import p293h7.C7691l;
import p340m7.AbstractC10203a;
import p340m7.C10210h;

/* renamed from: M6.c */
/* loaded from: classes.dex */
public abstract class AbstractC3097c extends AbstractC3095a {

    /* renamed from: n */
    public final InterfaceC2723j f11112n;

    /* renamed from: o */
    public transient InterfaceC2717d f11113o;

    public AbstractC3097c(InterfaceC2717d interfaceC2717d, InterfaceC2723j interfaceC2723j) {
        super(interfaceC2717d);
        this.f11112n = interfaceC2723j;
    }

    @Override // p093K6.InterfaceC2717d
    /* renamed from: h */
    public InterfaceC2723j mo620h() {
        InterfaceC2723j interfaceC2723j = this.f11112n;
        AbstractC5444k.m9025e(interfaceC2723j);
        return interfaceC2723j;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: q */
    public void mo5477q() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        InterfaceC2717d interfaceC2717d = this.f11113o;
        if (interfaceC2717d != null && interfaceC2717d != this) {
            InterfaceC2721h mo3363z = mo620h().mo3363z(C2718e.f9704m);
            AbstractC5444k.m9025e(mo3363z);
            C10210h c10210h = (C10210h) interfaceC2717d;
            do {
                atomicReferenceFieldUpdater = C10210h.f43583t;
            } while (atomicReferenceFieldUpdater.get(c10210h) == AbstractC10203a.f43574d);
            Object obj = atomicReferenceFieldUpdater.get(c10210h);
            C7691l c7691l = obj instanceof C7691l ? (C7691l) obj : null;
            if (c7691l != null) {
                c7691l.m13306p();
            }
        }
        this.f11113o = C3096b.f11111m;
    }

    public AbstractC3097c(InterfaceC2717d interfaceC2717d) {
        this(interfaceC2717d, interfaceC2717d != null ? interfaceC2717d.mo620h() : null);
    }
}
