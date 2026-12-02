package p443z1;

import java.util.concurrent.atomic.AtomicInteger;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p210Y3.C5755l;
import p375q7.C10725c;
import p375q7.InterfaceC10723a;

/* renamed from: z1.e0 */
/* loaded from: classes.dex */
public final class C12332e0 {

    /* renamed from: a */
    public final C10725c f52092a = new C10725c();

    /* renamed from: b */
    public final C12325b f52093b = new C12325b(0);

    /* renamed from: c */
    public final C5755l f52094c = new C5755l(new C12330d0(2, null));

    public C12332e0(String str) {
    }

    /* renamed from: a */
    public final Integer m19567a() {
        return new Integer(((AtomicInteger) this.f52093b.f52079a).get());
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0054, code lost:
    
        if (r9.m17199d(r0) == r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19568b(InterfaceC5042c interfaceC5042c, AbstractC3097c abstractC3097c) {
        C12326b0 c12326b0;
        EnumC2975a enumC2975a;
        int i8;
        C10725c c10725c;
        Throwable th;
        InterfaceC10723a interfaceC10723a;
        Object mo350c;
        try {
            if (abstractC3097c instanceof C12326b0) {
                c12326b0 = (C12326b0) abstractC3097c;
                int i9 = c12326b0.f52084t;
                if ((i9 & Integer.MIN_VALUE) != 0) {
                    c12326b0.f52084t = i9 - Integer.MIN_VALUE;
                    Object obj = c12326b0.f52082r;
                    enumC2975a = EnumC2975a.f10724m;
                    i8 = c12326b0.f52084t;
                    if (i8 != 0) {
                        AbstractC4759u.m7881Y(obj);
                        c12326b0.f52080p = interfaceC5042c;
                        c10725c = this.f52092a;
                        c12326b0.f52081q = c10725c;
                        c12326b0.f52084t = 1;
                    } else {
                        if (i8 != 1) {
                            if (i8 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            interfaceC10723a = (InterfaceC10723a) c12326b0.f52080p;
                            try {
                                AbstractC4759u.m7881Y(obj);
                                ((C10725c) interfaceC10723a).m17201f(null);
                                return obj;
                            } catch (Throwable th2) {
                                th = th2;
                                ((C10725c) interfaceC10723a).m17201f(null);
                                throw th;
                            }
                        }
                        C10725c c10725c2 = c12326b0.f52081q;
                        InterfaceC5042c interfaceC5042c2 = (InterfaceC5042c) c12326b0.f52080p;
                        AbstractC4759u.m7881Y(obj);
                        c10725c = c10725c2;
                        interfaceC5042c = interfaceC5042c2;
                    }
                    c12326b0.f52080p = c10725c;
                    c12326b0.f52081q = null;
                    c12326b0.f52084t = 2;
                    mo350c = interfaceC5042c.mo350c(c12326b0);
                    if (mo350c != enumC2975a) {
                        C10725c c10725c3 = c10725c;
                        obj = mo350c;
                        interfaceC10723a = c10725c3;
                        ((C10725c) interfaceC10723a).m17201f(null);
                        return obj;
                    }
                    return enumC2975a;
                }
            }
            c12326b0.f52080p = c10725c;
            c12326b0.f52081q = null;
            c12326b0.f52084t = 2;
            mo350c = interfaceC5042c.mo350c(c12326b0);
            if (mo350c != enumC2975a) {
            }
            return enumC2975a;
        } catch (Throwable th3) {
            C10725c c10725c4 = c10725c;
            th = th3;
            interfaceC10723a = c10725c4;
            ((C10725c) interfaceC10723a).m17201f(null);
            throw th;
        }
        c12326b0 = new C12326b0(this, abstractC3097c);
        Object obj2 = c12326b0.f52082r;
        enumC2975a = EnumC2975a.f10724m;
        i8 = c12326b0.f52084t;
        if (i8 != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19569c(InterfaceC5044e interfaceC5044e, AbstractC3097c abstractC3097c) {
        C12328c0 c12328c0;
        int i8;
        C10725c c10725c;
        Throwable th;
        boolean z8;
        if (abstractC3097c instanceof C12328c0) {
            c12328c0 = (C12328c0) abstractC3097c;
            int i9 = c12328c0.f52089t;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c12328c0.f52089t = i9 - Integer.MIN_VALUE;
                Object obj = c12328c0.f52087r;
                Object obj2 = EnumC2975a.f10724m;
                i8 = c12328c0.f52089t;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C10725c c10725c2 = this.f52092a;
                    boolean m17200e = c10725c2.m17200e();
                    try {
                        Object valueOf = Boolean.valueOf(m17200e);
                        c12328c0.f52085p = c10725c2;
                        c12328c0.f52086q = m17200e;
                        c12328c0.f52089t = 1;
                        Object mo3i = interfaceC5044e.mo3i(valueOf, c12328c0);
                        if (mo3i == obj2) {
                            return obj2;
                        }
                        c10725c = c10725c2;
                        obj = mo3i;
                        z8 = m17200e;
                    } catch (Throwable th2) {
                        c10725c = c10725c2;
                        th = th2;
                        z8 = m17200e;
                        if (z8) {
                            c10725c.m17201f(null);
                        }
                        throw th;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    z8 = c12328c0.f52086q;
                    c10725c = c12328c0.f52085p;
                    try {
                        AbstractC4759u.m7881Y(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        if (z8) {
                        }
                        throw th;
                    }
                }
                if (z8) {
                    c10725c.m17201f(null);
                }
                return obj;
            }
        }
        c12328c0 = new C12328c0(this, abstractC3097c);
        Object obj3 = c12328c0.f52087r;
        Object obj22 = EnumC2975a.f10724m;
        i8 = c12328c0.f52089t;
        if (i8 != 0) {
        }
        if (z8) {
        }
        return obj3;
    }
}
