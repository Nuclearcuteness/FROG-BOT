package p293h7;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: h7.s0 */
/* loaded from: classes.dex */
public final class C7706s0 implements InterfaceC7680f0 {

    /* renamed from: n */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f31542n = AtomicIntegerFieldUpdater.newUpdater(C7706s0.class, "_isCompleting$volatile");

    /* renamed from: o */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f31543o = AtomicReferenceFieldUpdater.newUpdater(C7706s0.class, Object.class, "_rootCause$volatile");

    /* renamed from: p */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f31544p = AtomicReferenceFieldUpdater.newUpdater(C7706s0.class, Object.class, "_exceptionsHolder$volatile");
    private volatile /* synthetic */ Object _exceptionsHolder$volatile;
    private volatile /* synthetic */ int _isCompleting$volatile = 0;
    private volatile /* synthetic */ Object _rootCause$volatile;

    /* renamed from: m */
    public final C7626A0 f31545m;

    public C7706s0(C7626A0 c7626a0, Throwable th) {
        this.f31545m = c7626a0;
        this._rootCause$volatile = th;
    }

    /* renamed from: a */
    public final void m13320a(Throwable th) {
        Throwable m13321c = m13321c();
        if (m13321c == null) {
            f31543o.set(this, th);
            return;
        }
        if (th == m13321c) {
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f31544p;
        Object obj = atomicReferenceFieldUpdater.get(this);
        if (obj == null) {
            atomicReferenceFieldUpdater.set(this, th);
            return;
        }
        if (!(obj instanceof Throwable)) {
            if (obj instanceof ArrayList) {
                ((ArrayList) obj).add(th);
                return;
            } else {
                throw new IllegalStateException(("State is " + obj).toString());
            }
        }
        if (th == obj) {
            return;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(th);
        atomicReferenceFieldUpdater.set(this, arrayList);
    }

    @Override // p293h7.InterfaceC7680f0
    /* renamed from: b */
    public final boolean mo13197b() {
        return m13321c() == null;
    }

    /* renamed from: c */
    public final Throwable m13321c() {
        return (Throwable) f31543o.get(this);
    }

    /* renamed from: d */
    public final boolean m13322d() {
        return m13321c() != null;
    }

    @Override // p293h7.InterfaceC7680f0
    /* renamed from: e */
    public final C7626A0 mo13198e() {
        return this.f31545m;
    }

    /* renamed from: f */
    public final boolean m13323f() {
        return f31542n.get(this) != 0;
    }

    /* renamed from: g */
    public final ArrayList m13324g(Throwable th) {
        ArrayList arrayList;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f31544p;
        Object obj = atomicReferenceFieldUpdater.get(this);
        if (obj == null) {
            arrayList = new ArrayList(4);
        } else if (obj instanceof Throwable) {
            ArrayList arrayList2 = new ArrayList(4);
            arrayList2.add(obj);
            arrayList = arrayList2;
        } else {
            if (!(obj instanceof ArrayList)) {
                throw new IllegalStateException(("State is " + obj).toString());
            }
            arrayList = (ArrayList) obj;
        }
        Throwable m13321c = m13321c();
        if (m13321c != null) {
            arrayList.add(0, m13321c);
        }
        if (th != null && !th.equals(m13321c)) {
            arrayList.add(th);
        }
        atomicReferenceFieldUpdater.set(this, AbstractC7635F.f31455h);
        return arrayList;
    }

    public final String toString() {
        return "Finishing[cancelling=" + m13322d() + ", completing=" + m13323f() + ", rootCause=" + m13321c() + ", exceptions=" + f31544p.get(this) + ", list=" + this.f31545m + ']';
    }
}
