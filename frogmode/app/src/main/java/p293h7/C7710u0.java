package p293h7;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p195W6.AbstractC5444k;
import p340m7.AbstractC10204b;
import p340m7.AbstractC10212j;
import p340m7.C10213k;
import p340m7.C10225w;

/* renamed from: h7.u0 */
/* loaded from: classes.dex */
public final class C7710u0 extends AbstractC10204b {

    /* renamed from: b */
    public final AbstractC7700p0 f31550b;

    /* renamed from: c */
    public C7626A0 f31551c;

    /* renamed from: d */
    public final /* synthetic */ C7716x0 f31552d;

    /* renamed from: e */
    public final /* synthetic */ InterfaceC7680f0 f31553e;

    public C7710u0(AbstractC7700p0 abstractC7700p0, C7716x0 c7716x0, InterfaceC7680f0 interfaceC7680f0) {
        this.f31552d = c7716x0;
        this.f31553e = interfaceC7680f0;
        this.f31550b = abstractC7700p0;
    }

    @Override // p340m7.AbstractC10204b
    /* renamed from: b */
    public final void mo13325b(Object obj, Object obj2) {
        C10213k c10213k = (C10213k) obj;
        boolean z8 = obj2 == null;
        C10213k c10213k2 = this.f31550b;
        C10213k c10213k3 = z8 ? c10213k2 : this.f31551c;
        if (c10213k3 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C10213k.f43595m;
            while (!atomicReferenceFieldUpdater.compareAndSet(c10213k, this, c10213k3)) {
                if (atomicReferenceFieldUpdater.get(c10213k) != this) {
                    return;
                }
            }
            if (z8) {
                C10213k c10213k4 = this.f31551c;
                AbstractC5444k.m9025e(c10213k4);
                c10213k2.m16321g(c10213k4);
            }
        }
    }

    @Override // p340m7.AbstractC10204b
    /* renamed from: c */
    public final C10225w mo13326c(Object obj) {
        if (this.f31552d.m13339V() == this.f31553e) {
            return null;
        }
        return AbstractC10212j.f43594a;
    }
}
