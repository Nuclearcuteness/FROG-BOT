package p093K6;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p041E6.C0913l;
import p102L6.EnumC2975a;
import p111M6.InterfaceC3098d;

/* renamed from: K6.l */
/* loaded from: classes3.dex */
public final class C2725l implements InterfaceC2717d, InterfaceC3098d {

    /* renamed from: n */
    public static final AtomicReferenceFieldUpdater f9707n = AtomicReferenceFieldUpdater.newUpdater(C2725l.class, Object.class, "result");

    /* renamed from: m */
    public final InterfaceC2717d f9708m;
    private volatile Object result;

    public C2725l(InterfaceC2717d interfaceC2717d, EnumC2975a enumC2975a) {
        this.f9708m = interfaceC2717d;
        this.result = enumC2975a;
    }

    /* renamed from: a */
    public final Object m4914a() {
        Object obj = this.result;
        EnumC2975a enumC2975a = EnumC2975a.f10725n;
        if (obj == enumC2975a) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f9707n;
            EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, enumC2975a, enumC2975a2)) {
                if (atomicReferenceFieldUpdater.get(this) != enumC2975a) {
                    obj = this.result;
                }
            }
            return EnumC2975a.f10724m;
        }
        if (obj == EnumC2975a.f10726o) {
            return EnumC2975a.f10724m;
        }
        if (obj instanceof C0913l) {
            throw ((C0913l) obj).f3270m;
        }
        return obj;
    }

    @Override // p111M6.InterfaceC3098d
    /* renamed from: f */
    public final InterfaceC3098d mo4915f() {
        InterfaceC2717d interfaceC2717d = this.f9708m;
        if (interfaceC2717d instanceof InterfaceC3098d) {
            return (InterfaceC3098d) interfaceC2717d;
        }
        return null;
    }

    @Override // p093K6.InterfaceC2717d
    /* renamed from: h */
    public final InterfaceC2723j mo620h() {
        return this.f9708m.mo620h();
    }

    @Override // p093K6.InterfaceC2717d
    /* renamed from: k */
    public final void mo623k(Object obj) {
        while (true) {
            Object obj2 = this.result;
            EnumC2975a enumC2975a = EnumC2975a.f10725n;
            if (obj2 == enumC2975a) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f9707n;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, enumC2975a, obj)) {
                    if (atomicReferenceFieldUpdater.get(this) != enumC2975a) {
                        break;
                    }
                }
                return;
            }
            EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
            if (obj2 != enumC2975a2) {
                throw new IllegalStateException("Already resumed");
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f9707n;
            EnumC2975a enumC2975a3 = EnumC2975a.f10726o;
            while (!atomicReferenceFieldUpdater2.compareAndSet(this, enumC2975a2, enumC2975a3)) {
                if (atomicReferenceFieldUpdater2.get(this) != enumC2975a2) {
                    break;
                }
            }
            this.f9708m.mo623k(obj);
            return;
        }
    }

    public final String toString() {
        return "SafeContinuation for " + this.f9708m;
    }

    public C2725l(InterfaceC2717d interfaceC2717d) {
        EnumC2975a enumC2975a = EnumC2975a.f10725n;
        this.f9708m = interfaceC2717d;
        this.result = enumC2975a;
    }
}
