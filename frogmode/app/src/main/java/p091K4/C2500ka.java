package p091K4;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.InterfaceC7631D;
import p302i7.C8383e;
import p340m7.AbstractC10217o;
import p357o7.C10363e;
import p375q7.C10725c;
import p375q7.InterfaceC10723a;

/* renamed from: K4.ka */
/* loaded from: classes3.dex */
public final class C2500ka extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public InterfaceC10723a f9029q;

    /* renamed from: r */
    public int f9030r;

    public C2500ka() {
        super(2, null);
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2500ka) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C2500ka(2, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0031, code lost:
    
        if (r7.m17199d(r6) == r0) goto L19;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [q7.a] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C10725c c10725c;
        InterfaceC10723a interfaceC10723a;
        Throwable th;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f9030r;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                c10725c = C2542na.f9172g;
                this.f9029q = c10725c;
                this.f9030r = 1;
            } else {
                if (i8 != 1) {
                    if (i8 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC10723a = this.f9029q;
                    try {
                        AbstractC4759u.m7881Y(obj);
                        ((C10725c) interfaceC10723a).m17201f(null);
                        return C0900B.f3255a;
                    } catch (Throwable th2) {
                        th = th2;
                        ((C10725c) interfaceC10723a).m17201f(null);
                        throw th;
                    }
                }
                ?? r12 = this.f9029q;
                AbstractC4759u.m7881Y(obj);
                c10725c = r12;
            }
            C10363e c10363e = AbstractC7655P.f31475a;
            C8383e c8383e = AbstractC10217o.f43607a;
            C2486ja c2486ja = new C2486ja(2, null);
            this.f9029q = c10725c;
            this.f9030r = 2;
            if (AbstractC7635F.m13216H(c8383e, c2486ja, this) != enumC2975a) {
                interfaceC10723a = c10725c;
                ((C10725c) interfaceC10723a).m17201f(null);
                return C0900B.f3255a;
            }
            return enumC2975a;
        } catch (Throwable th3) {
            interfaceC10723a = c10725c;
            th = th3;
            ((C10725c) interfaceC10723a).m17201f(null);
            throw th;
        }
    }
}
