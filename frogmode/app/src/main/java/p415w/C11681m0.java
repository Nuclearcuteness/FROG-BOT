package p415w;

import java.util.concurrent.atomic.AtomicReference;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2721h;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p145R.C3717e;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.C7625A;
import p293h7.InterfaceC7631D;
import p293h7.InterfaceC7692l0;
import p375q7.C10725c;
import p375q7.InterfaceC10723a;

/* renamed from: w.m0 */
/* loaded from: classes3.dex */
public final class C11681m0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public InterfaceC10723a f49457q;

    /* renamed from: r */
    public Object f49458r;

    /* renamed from: s */
    public C11685o0 f49459s;

    /* renamed from: t */
    public int f49460t;

    /* renamed from: u */
    public /* synthetic */ Object f49461u;

    /* renamed from: v */
    public final /* synthetic */ EnumC11677k0 f49462v;

    /* renamed from: w */
    public final /* synthetic */ C11685o0 f49463w;

    /* renamed from: x */
    public final /* synthetic */ C3717e f49464x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11681m0(EnumC11677k0 enumC11677k0, C11685o0 c11685o0, C3717e c3717e, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f49462v = enumC11677k0;
        this.f49463w = c11685o0;
        this.f49464x = c3717e;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C11681m0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C11681m0 c11681m0 = new C11681m0(this.f49462v, this.f49463w, this.f49464x, interfaceC2717d);
        c11681m0.f49461u = obj;
        return c11681m0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r5v4, types: [q7.a] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        C11685o0 c11685o0;
        InterfaceC5042c interfaceC5042c;
        C11679l0 c11679l0;
        C10725c c10725c;
        InterfaceC10723a interfaceC10723a;
        C11685o0 c11685o02;
        Throwable th;
        C11679l0 c11679l02;
        AtomicReference atomicReference;
        AtomicReference atomicReference2;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        ?? r12 = this.f49460t;
        try {
            try {
                if (r12 == 0) {
                    AbstractC4759u.m7881Y(obj);
                    InterfaceC2721h mo3363z = ((InterfaceC7631D) this.f49461u).mo3532l().mo3363z(C7625A.f31439n);
                    AbstractC5444k.m9025e(mo3363z);
                    C11679l0 c11679l03 = new C11679l0(this.f49462v, (InterfaceC7692l0) mo3363z);
                    c11685o0 = this.f49463w;
                    C11685o0.m18909a(c11685o0, c11679l03);
                    this.f49461u = c11679l03;
                    C10725c c10725c2 = c11685o0.f49487b;
                    this.f49457q = c10725c2;
                    C3717e c3717e = this.f49464x;
                    this.f49458r = c3717e;
                    this.f49459s = c11685o0;
                    this.f49460t = 1;
                    if (c10725c2.m17199d(this) != enumC2975a) {
                        interfaceC5042c = c3717e;
                        c11679l0 = c11679l03;
                        c10725c = c10725c2;
                    }
                    return enumC2975a;
                }
                if (r12 != 1) {
                    if (r12 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c11685o02 = (C11685o0) this.f49458r;
                    interfaceC10723a = this.f49457q;
                    c11679l02 = (C11679l0) this.f49461u;
                    try {
                        AbstractC4759u.m7881Y(obj);
                        atomicReference2 = c11685o02.f49486a;
                        while (!atomicReference2.compareAndSet(c11679l02, null) && atomicReference2.get() == c11679l02) {
                        }
                        ((C10725c) interfaceC10723a).m17201f(null);
                        return obj;
                    } catch (Throwable th2) {
                        th = th2;
                        atomicReference = c11685o02.f49486a;
                        while (!atomicReference.compareAndSet(c11679l02, null)) {
                        }
                        throw th;
                    }
                }
                C11685o0 c11685o03 = this.f49459s;
                interfaceC5042c = (InterfaceC5042c) this.f49458r;
                ?? r52 = this.f49457q;
                c11679l0 = (C11679l0) this.f49461u;
                AbstractC4759u.m7881Y(obj);
                c11685o0 = c11685o03;
                c10725c = r52;
                this.f49461u = c11679l0;
                this.f49457q = interfaceC10723a;
                this.f49458r = c11685o0;
                this.f49459s = null;
                this.f49460t = 2;
                Object mo350c = interfaceC5042c.mo350c(this);
                if (mo350c != enumC2975a) {
                    c11685o02 = c11685o0;
                    obj = mo350c;
                    c11679l02 = c11679l0;
                    atomicReference2 = c11685o02.f49486a;
                    while (!atomicReference2.compareAndSet(c11679l02, null)) {
                    }
                    ((C10725c) interfaceC10723a).m17201f(null);
                    return obj;
                }
                return enumC2975a;
            } catch (Throwable th3) {
                c11685o02 = c11685o0;
                th = th3;
                c11679l02 = c11679l0;
                atomicReference = c11685o02.f49486a;
                while (!atomicReference.compareAndSet(c11679l02, null) && atomicReference.get() == c11679l02) {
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
