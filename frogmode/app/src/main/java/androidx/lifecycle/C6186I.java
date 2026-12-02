package androidx.lifecycle;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p375q7.C10725c;
import p375q7.InterfaceC10723a;

/* renamed from: androidx.lifecycle.I */
/* loaded from: classes3.dex */
public final class C6186I extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public InterfaceC10723a f24797q;

    /* renamed from: r */
    public AbstractC3103i f24798r;

    /* renamed from: s */
    public int f24799s;

    /* renamed from: t */
    public final /* synthetic */ C10725c f24800t;

    /* renamed from: u */
    public final /* synthetic */ AbstractC3103i f24801u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C6186I(C10725c c10725c, InterfaceC5044e interfaceC5044e, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f24800t = c10725c;
        this.f24801u = (AbstractC3103i) interfaceC5044e;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C6186I) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [M6.i, V6.e] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C6186I(this.f24800t, this.f24801u, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0039, code lost:
    
        if (r7.m17199d(r6) == r0) goto L19;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [V6.e] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r3v3, types: [q7.a] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C10725c c10725c;
        ?? r12;
        InterfaceC10723a interfaceC10723a;
        Throwable th;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f24799s;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                c10725c = this.f24800t;
                this.f24797q = c10725c;
                AbstractC3103i abstractC3103i = this.f24801u;
                this.f24798r = abstractC3103i;
                this.f24799s = 1;
                r12 = abstractC3103i;
            } else {
                if (i8 != 1) {
                    if (i8 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC10723a = this.f24797q;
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
                InterfaceC5044e interfaceC5044e = (InterfaceC5044e) this.f24798r;
                ?? r3 = this.f24797q;
                AbstractC4759u.m7881Y(obj);
                c10725c = r3;
                r12 = interfaceC5044e;
            }
            C6185H c6185h = new C6185H(r12, null);
            this.f24797q = c10725c;
            this.f24798r = null;
            this.f24799s = 2;
            if (AbstractC7635F.m13230k(c6185h, this) != enumC2975a) {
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
