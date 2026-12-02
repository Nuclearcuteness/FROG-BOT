package p170U;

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
import p195W6.AbstractC5444k;
import p293h7.C7625A;
import p293h7.InterfaceC7631D;
import p293h7.InterfaceC7692l0;
import p375q7.C10725c;
import p375q7.InterfaceC10723a;
import p415w.EnumC11677k0;

/* renamed from: U.z */
/* loaded from: classes3.dex */
public final class C4639z extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public InterfaceC10723a f17990q;

    /* renamed from: r */
    public Object f17991r;

    /* renamed from: s */
    public C4589A f17992s;

    /* renamed from: t */
    public int f17993t;

    /* renamed from: u */
    public /* synthetic */ Object f17994u;

    /* renamed from: v */
    public final /* synthetic */ EnumC11677k0 f17995v;

    /* renamed from: w */
    public final /* synthetic */ C4589A f17996w;

    /* renamed from: x */
    public final /* synthetic */ AbstractC3103i f17997x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C4639z(EnumC11677k0 enumC11677k0, C4589A c4589a, InterfaceC5042c interfaceC5042c, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f17995v = enumC11677k0;
        this.f17996w = c4589a;
        this.f17997x = (AbstractC3103i) interfaceC5042c;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4639z) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [M6.i, V6.c] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C4639z c4639z = new C4639z(this.f17995v, this.f17996w, this.f17997x, interfaceC2717d);
        c4639z.f17994u = obj;
        return c4639z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [V6.c] */
    /* JADX WARN: Type inference failed for: r5v6, types: [q7.a] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        C4589A c4589a;
        ?? r42;
        C4638y c4638y;
        C10725c c10725c;
        InterfaceC10723a interfaceC10723a;
        C4589A c4589a2;
        Throwable th;
        C4638y c4638y2;
        AtomicReference atomicReference;
        AtomicReference atomicReference2;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        ?? r12 = this.f17993t;
        try {
            try {
                if (r12 == 0) {
                    AbstractC4759u.m7881Y(obj);
                    InterfaceC2721h mo3363z = ((InterfaceC7631D) this.f17994u).mo3532l().mo3363z(C7625A.f31439n);
                    AbstractC5444k.m9025e(mo3363z);
                    C4638y c4638y3 = new C4638y(this.f17995v, (InterfaceC7692l0) mo3363z);
                    while (true) {
                        c4589a = this.f17996w;
                        AtomicReference atomicReference3 = c4589a.f17816a;
                        C4638y c4638y4 = (C4638y) atomicReference3.get();
                        if (c4638y4 != null && c4638y3.f17988a.compareTo(c4638y4.f17988a) < 0) {
                            throw new CancellationException("Current mutation had a higher priority");
                        }
                        while (!atomicReference3.compareAndSet(c4638y4, c4638y3)) {
                            if (atomicReference3.get() != c4638y4) {
                                break;
                            }
                        }
                        if (c4638y4 != null) {
                            c4638y4.f17989b.mo13203c(null);
                        }
                        this.f17994u = c4638y3;
                        C10725c c10725c2 = c4589a.f17817b;
                        this.f17990q = c10725c2;
                        AbstractC3103i abstractC3103i = this.f17997x;
                        this.f17991r = abstractC3103i;
                        this.f17992s = c4589a;
                        this.f17993t = 1;
                        if (c10725c2.m17199d(this) != enumC2975a) {
                            r42 = abstractC3103i;
                            c4638y = c4638y3;
                            c10725c = c10725c2;
                        }
                    }
                } else {
                    if (r12 != 1) {
                        if (r12 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c4589a2 = (C4589A) this.f17991r;
                        interfaceC10723a = this.f17990q;
                        c4638y2 = (C4638y) this.f17994u;
                        try {
                            AbstractC4759u.m7881Y(obj);
                            atomicReference2 = c4589a2.f17816a;
                            while (!atomicReference2.compareAndSet(c4638y2, null) && atomicReference2.get() == c4638y2) {
                            }
                            ((C10725c) interfaceC10723a).m17201f(null);
                            return obj;
                        } catch (Throwable th2) {
                            th = th2;
                            atomicReference = c4589a2.f17816a;
                            while (!atomicReference.compareAndSet(c4638y2, null)) {
                            }
                            throw th;
                        }
                    }
                    C4589A c4589a3 = this.f17992s;
                    InterfaceC5042c interfaceC5042c = (InterfaceC5042c) this.f17991r;
                    ?? r52 = this.f17990q;
                    c4638y = (C4638y) this.f17994u;
                    AbstractC4759u.m7881Y(obj);
                    c4589a = c4589a3;
                    r42 = interfaceC5042c;
                    c10725c = r52;
                }
                this.f17994u = c4638y;
                this.f17990q = interfaceC10723a;
                this.f17991r = c4589a;
                this.f17992s = null;
                this.f17993t = 2;
                Object mo350c = r42.mo350c(this);
                if (mo350c != enumC2975a) {
                    c4589a2 = c4589a;
                    obj = mo350c;
                    c4638y2 = c4638y;
                    atomicReference2 = c4589a2.f17816a;
                    while (!atomicReference2.compareAndSet(c4638y2, null)) {
                    }
                    ((C10725c) interfaceC10723a).m17201f(null);
                    return obj;
                }
                return enumC2975a;
            } catch (Throwable th3) {
                c4589a2 = c4589a;
                th = th3;
                c4638y2 = c4638y;
                atomicReference = c4589a2.f17816a;
                while (!atomicReference.compareAndSet(c4638y2, null) && atomicReference.get() == c4638y2) {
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
