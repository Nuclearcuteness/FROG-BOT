package p407v;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2721h;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.C5110T;
import p195W6.AbstractC5444k;
import p293h7.C7625A;
import p293h7.InterfaceC7631D;
import p293h7.InterfaceC7692l0;
import p375q7.C10725c;
import p375q7.InterfaceC10723a;

/* renamed from: v.P */
/* loaded from: classes.dex */
public final class C11349P extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public InterfaceC10723a f48136q;

    /* renamed from: r */
    public Object f48137r;

    /* renamed from: s */
    public C11350Q f48138s;

    /* renamed from: t */
    public int f48139t;

    /* renamed from: u */
    public /* synthetic */ Object f48140u;

    /* renamed from: v */
    public final /* synthetic */ C11350Q f48141v;

    /* renamed from: w */
    public final /* synthetic */ AbstractC3103i f48142w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C11349P(C11350Q c11350q, InterfaceC5042c interfaceC5042c, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f48141v = c11350q;
        this.f48142w = (AbstractC3103i) interfaceC5042c;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C11349P) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [M6.i, V6.c] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C11349P c11349p = new C11349P(this.f48141v, this.f48142w, interfaceC2717d);
        c11349p.f48140u = obj;
        return c11349p;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [V6.c] */
    /* JADX WARN: Type inference failed for: r5v5, types: [q7.a] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        C11350Q c11350q;
        ?? r22;
        C11348O c11348o;
        C10725c c10725c;
        InterfaceC10723a interfaceC10723a;
        C11350Q c11350q2;
        Throwable th;
        C11348O c11348o2;
        AtomicReference atomicReference;
        AtomicReference atomicReference2;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        ?? r12 = this.f48139t;
        try {
            try {
                if (r12 == 0) {
                    AbstractC4759u.m7881Y(obj);
                    InterfaceC2721h mo3363z = ((InterfaceC7631D) this.f48140u).mo3532l().mo3363z(C7625A.f31439n);
                    AbstractC5444k.m9025e(mo3363z);
                    C11348O c11348o3 = new C11348O((InterfaceC7692l0) mo3363z);
                    while (true) {
                        c11350q = this.f48141v;
                        AtomicReference atomicReference3 = c11350q.f48143a;
                        C11348O c11348o4 = (C11348O) atomicReference3.get();
                        if (c11348o4 != null && 1 - 1 < 0) {
                            throw new CancellationException("Current mutation had a higher priority");
                        }
                        while (!atomicReference3.compareAndSet(c11348o4, c11348o3)) {
                            if (atomicReference3.get() != c11348o4) {
                                break;
                            }
                        }
                        if (c11348o4 != null) {
                            c11348o4.f48135a.mo13203c(new C5110T("Mutation interrupted", 2));
                        }
                        this.f48140u = c11348o3;
                        C10725c c10725c2 = c11350q.f48144b;
                        this.f48136q = c10725c2;
                        AbstractC3103i abstractC3103i = this.f48142w;
                        this.f48137r = abstractC3103i;
                        this.f48138s = c11350q;
                        this.f48139t = 1;
                        if (c10725c2.m17199d(this) != enumC2975a) {
                            r22 = abstractC3103i;
                            c11348o = c11348o3;
                            c10725c = c10725c2;
                        }
                    }
                } else {
                    if (r12 != 1) {
                        if (r12 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c11350q2 = (C11350Q) this.f48137r;
                        interfaceC10723a = this.f48136q;
                        c11348o2 = (C11348O) this.f48140u;
                        try {
                            AbstractC4759u.m7881Y(obj);
                            atomicReference2 = c11350q2.f48143a;
                            while (!atomicReference2.compareAndSet(c11348o2, null) && atomicReference2.get() == c11348o2) {
                            }
                            ((C10725c) interfaceC10723a).m17201f(null);
                            return obj;
                        } catch (Throwable th2) {
                            th = th2;
                            atomicReference = c11350q2.f48143a;
                            while (!atomicReference.compareAndSet(c11348o2, null)) {
                            }
                            throw th;
                        }
                    }
                    C11350Q c11350q3 = this.f48138s;
                    InterfaceC5042c interfaceC5042c = (InterfaceC5042c) this.f48137r;
                    ?? r52 = this.f48136q;
                    c11348o = (C11348O) this.f48140u;
                    AbstractC4759u.m7881Y(obj);
                    c11350q = c11350q3;
                    r22 = interfaceC5042c;
                    c10725c = r52;
                }
                this.f48140u = c11348o;
                this.f48136q = interfaceC10723a;
                this.f48137r = c11350q;
                this.f48138s = null;
                this.f48139t = 2;
                Object mo350c = r22.mo350c(this);
                if (mo350c != enumC2975a) {
                    c11350q2 = c11350q;
                    obj = mo350c;
                    c11348o2 = c11348o;
                    atomicReference2 = c11350q2.f48143a;
                    while (!atomicReference2.compareAndSet(c11348o2, null)) {
                    }
                    ((C10725c) interfaceC10723a).m17201f(null);
                    return obj;
                }
                return enumC2975a;
            } catch (Throwable th3) {
                c11350q2 = c11350q;
                th = th3;
                c11348o2 = c11348o;
                atomicReference = c11350q2.f48143a;
                while (!atomicReference.compareAndSet(c11348o2, null) && atomicReference.get() == c11348o2) {
                }
                throw th;
            }
            interfaceC10723a = c10725c;
        } catch (Throwable th4) {
            ((C10725c) r12).m17201f(null);
            throw th4;
        }
    }
}
