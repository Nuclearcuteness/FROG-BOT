package p415w;

import java.util.concurrent.atomic.AtomicReference;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2721h;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.C7625A;
import p293h7.InterfaceC7631D;
import p293h7.InterfaceC7692l0;
import p375q7.C10725c;
import p375q7.InterfaceC10723a;

/* renamed from: w.n0 */
/* loaded from: classes.dex */
public final class C11683n0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public InterfaceC10723a f49468q;

    /* renamed from: r */
    public Object f49469r;

    /* renamed from: s */
    public Object f49470s;

    /* renamed from: t */
    public C11685o0 f49471t;

    /* renamed from: u */
    public int f49472u;

    /* renamed from: v */
    public /* synthetic */ Object f49473v;

    /* renamed from: w */
    public final /* synthetic */ EnumC11677k0 f49474w;

    /* renamed from: x */
    public final /* synthetic */ C11685o0 f49475x;

    /* renamed from: y */
    public final /* synthetic */ AbstractC3103i f49476y;

    /* renamed from: z */
    public final /* synthetic */ Object f49477z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C11683n0(EnumC11677k0 enumC11677k0, C11685o0 c11685o0, InterfaceC5044e interfaceC5044e, Object obj, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f49474w = enumC11677k0;
        this.f49475x = c11685o0;
        this.f49476y = (AbstractC3103i) interfaceC5044e;
        this.f49477z = obj;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C11683n0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [M6.i, V6.e] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C11683n0 c11683n0 = new C11683n0(this.f49474w, this.f49475x, this.f49476y, this.f49477z, interfaceC2717d);
        c11683n0.f49473v = obj;
        return c11683n0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [V6.e] */
    /* JADX WARN: Type inference failed for: r5v7 */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        C11685o0 c11685o0;
        Object obj2;
        C11679l0 c11679l0;
        InterfaceC10723a interfaceC10723a;
        ?? r52;
        C11685o0 c11685o02;
        Throwable th;
        C11679l0 c11679l02;
        AtomicReference atomicReference;
        AtomicReference atomicReference2;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        ?? r12 = this.f49472u;
        try {
            try {
                if (r12 == 0) {
                    AbstractC4759u.m7881Y(obj);
                    InterfaceC2721h mo3363z = ((InterfaceC7631D) this.f49473v).mo3532l().mo3363z(C7625A.f31439n);
                    AbstractC5444k.m9025e(mo3363z);
                    C11679l0 c11679l03 = new C11679l0(this.f49474w, (InterfaceC7692l0) mo3363z);
                    c11685o0 = this.f49475x;
                    C11685o0.m18909a(c11685o0, c11679l03);
                    this.f49473v = c11679l03;
                    C10725c c10725c = c11685o0.f49487b;
                    this.f49468q = c10725c;
                    AbstractC3103i abstractC3103i = this.f49476y;
                    this.f49469r = abstractC3103i;
                    Object obj3 = this.f49477z;
                    this.f49470s = obj3;
                    this.f49471t = c11685o0;
                    this.f49472u = 1;
                    if (c10725c.m17199d(this) != enumC2975a) {
                        obj2 = obj3;
                        c11679l0 = c11679l03;
                        interfaceC10723a = c10725c;
                        r52 = abstractC3103i;
                    }
                    return enumC2975a;
                }
                if (r12 != 1) {
                    if (r12 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c11685o02 = (C11685o0) this.f49469r;
                    interfaceC10723a = this.f49468q;
                    c11679l02 = (C11679l0) this.f49473v;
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
                C11685o0 c11685o03 = this.f49471t;
                obj2 = this.f49470s;
                InterfaceC5044e interfaceC5044e = (InterfaceC5044e) this.f49469r;
                InterfaceC10723a interfaceC10723a2 = this.f49468q;
                c11679l0 = (C11679l0) this.f49473v;
                AbstractC4759u.m7881Y(obj);
                c11685o0 = c11685o03;
                interfaceC10723a = interfaceC10723a2;
                r52 = interfaceC5044e;
                this.f49473v = c11679l0;
                this.f49468q = interfaceC10723a;
                this.f49469r = c11685o0;
                this.f49470s = null;
                this.f49471t = null;
                this.f49472u = 2;
                Object mo3i = r52.mo3i(obj2, this);
                if (mo3i != enumC2975a) {
                    c11685o02 = c11685o0;
                    obj = mo3i;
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
        } catch (Throwable th4) {
            ((C10725c) r12).m17201f(null);
            throw th4;
        }
    }
}
