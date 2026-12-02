package p293h7;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p340m7.C10225w;

/* renamed from: h7.c */
/* loaded from: classes.dex */
public final class C7673c extends AbstractC7700p0 {

    /* renamed from: t */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f31499t = AtomicReferenceFieldUpdater.newUpdater(C7673c.class, Object.class, "_disposer$volatile");
    private volatile /* synthetic */ Object _disposer$volatile;

    /* renamed from: q */
    public final C7691l f31500q;

    /* renamed from: r */
    public InterfaceC7660S f31501r;

    /* renamed from: s */
    public final /* synthetic */ C7677e f31502s;

    public C7673c(C7677e c7677e, C7691l c7691l) {
        this.f31502s = c7677e;
        this.f31500q = c7691l;
    }

    @Override // p293h7.InterfaceC7686i0
    /* renamed from: c */
    public final void mo13259c(Throwable th) {
        C7691l c7691l = this.f31500q;
        if (th != null) {
            c7691l.getClass();
            C10225w m13302H = c7691l.m13302H(new C7707t(th, false), null);
            if (m13302H != null) {
                c7691l.mo13294x(m13302H);
                C7675d c7675d = (C7675d) f31499t.get(this);
                if (c7675d != null) {
                    c7675d.m13289a();
                    return;
                }
                return;
            }
            return;
        }
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = C7677e.f31506b;
        C7677e c7677e = this.f31502s;
        if (atomicIntegerFieldUpdater.decrementAndGet(c7677e) == 0) {
            InterfaceC7641I[] interfaceC7641IArr = c7677e.f31507a;
            ArrayList arrayList = new ArrayList(interfaceC7641IArr.length);
            for (InterfaceC7641I interfaceC7641I : interfaceC7641IArr) {
                arrayList.add(interfaceC7641I.mo13254e());
            }
            c7691l.mo623k(arrayList);
        }
    }
}
