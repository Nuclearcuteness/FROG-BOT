package p432y;

import p008B.C0247o0;
import p017C.C0417q;
import p041E6.C0900B;
import p093K6.InterfaceC2723j;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5157r;
import p195W6.AbstractC5444k;
import p295i0.C7723b;
import p295i0.InterfaceC7740s;
import p329l5.C9631E6;
import p407v.AbstractC11330D0;
import p407v.C11385n;
import p407v.InterfaceC11332E0;
import p407v.InterfaceC11381l;

/* renamed from: y.m1 */
/* loaded from: classes.dex */
public final class C12027m1 {

    /* renamed from: f */
    public static final C11385n f50767f = new C11385n(0.0f);

    /* renamed from: a */
    public final InterfaceC11332E0 f50768a;

    /* renamed from: b */
    public long f50769b = Long.MIN_VALUE;

    /* renamed from: c */
    public C11385n f50770c = f50767f;

    /* renamed from: d */
    public boolean f50771d;

    /* renamed from: e */
    public float f50772e;

    public C12027m1(InterfaceC11381l interfaceC11381l) {
        this.f50768a = interfaceC11381l.mo18541a(AbstractC11330D0.f48070a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x00b3, code lost:
    
        if (r13 != 0.0f) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00de, code lost:
    
        if (p188W.AbstractC5157r.m8557L(r15).mo3548O(r0, r2) == r1) goto L46;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    /* JADX WARN: Type inference failed for: r14v0, types: [C.q] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v18 */
    /* JADX WARN: Type inference failed for: r14v2, types: [y.m1] */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r2v7, types: [V6.c] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00ab -> B:24:0x00ae). Please report as a decompilation issue!!! */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19217a(C0247o0 c0247o0, C0417q c0417q, AbstractC3097c abstractC3097c) {
        C12021k1 c12021k1;
        int i8;
        C12021k1 c12021k12;
        InterfaceC5040a interfaceC5040a;
        C0247o0 c0247o02;
        float f8;
        C12027m1 c12027m1;
        InterfaceC5040a interfaceC5040a2;
        C12027m1 c12027m12;
        try {
            if (abstractC3097c instanceof C12021k1) {
                c12021k1 = (C12021k1) abstractC3097c;
                int i9 = c12021k1.f50753v;
                if ((i9 & Integer.MIN_VALUE) != 0) {
                    c12021k1.f50753v = i9 - Integer.MIN_VALUE;
                    Object obj = c12021k1.f50751t;
                    EnumC2975a enumC2975a = EnumC2975a.f10724m;
                    i8 = c12021k1.f50753v;
                    C11385n c11385n = f50767f;
                    if (i8 != 0) {
                        AbstractC4759u.m7881Y(obj);
                        if (this.f50771d) {
                            throw new IllegalStateException("animateToZero called while previous animation is running");
                        }
                        InterfaceC2723j interfaceC2723j = c12021k1.f11112n;
                        AbstractC5444k.m9025e(interfaceC2723j);
                        InterfaceC7740s interfaceC7740s = (InterfaceC7740s) interfaceC2723j.mo3363z(C7723b.f31598B);
                        float mo3360H = interfaceC7740s != null ? interfaceC7740s.mo3360H() : 1.0f;
                        this.f50771d = true;
                        c12021k12 = c12021k1;
                        interfaceC5040a = c0417q;
                        c0247o02 = c0247o0;
                        f8 = mo3360H;
                        c12027m1 = this;
                        if (Math.abs(c12027m1.f50772e) >= 0.01f) {
                            C12024l1 c12024l1 = new C12024l1(c12027m1, f8, c0247o02);
                            c12021k12.f50747p = c12027m1;
                            c12021k12.f50748q = c0247o02;
                            c12021k12.f50749r = interfaceC5040a;
                            c12021k12.f50750s = f8;
                            c12021k12.f50753v = 1;
                            InterfaceC2723j interfaceC2723j2 = c12021k12.f11112n;
                            AbstractC5444k.m9025e(interfaceC2723j2);
                            if (AbstractC5157r.m8557L(interfaceC2723j2).mo3548O(c12024l1, c12021k12) == enumC2975a) {
                                return enumC2975a;
                            }
                            interfaceC5040a.mo15a();
                        }
                        C12027m1 c12027m13 = c12027m1;
                        C0247o0 c0247o03 = c0247o02;
                        C12027m1 c12027m14 = c12027m13;
                        interfaceC5040a2 = interfaceC5040a;
                        if (Math.abs(c12027m14.f50772e) == 0.0f) {
                            c12027m12 = c12027m14;
                            c12027m12.f50769b = Long.MIN_VALUE;
                            c12027m12.f50770c = c11385n;
                            c12027m12.f50771d = false;
                            return C0900B.f3255a;
                        }
                        C9631E6 c9631e6 = new C9631E6(c12027m14, 27, c0247o03);
                        c12021k12.f50747p = c12027m14;
                        c12021k12.f50748q = interfaceC5040a2;
                        c12021k12.f50749r = null;
                        c12021k12.f50753v = 2;
                        InterfaceC2723j interfaceC2723j3 = c12021k12.f11112n;
                        AbstractC5444k.m9025e(interfaceC2723j3);
                        c0417q = c12027m14;
                    } else {
                        if (i8 != 1) {
                            if (i8 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            interfaceC5040a2 = (InterfaceC5040a) c12021k1.f50748q;
                            C12027m1 c12027m15 = c12021k1.f50747p;
                            AbstractC4759u.m7881Y(obj);
                            c0417q = c12027m15;
                            interfaceC5040a2.mo15a();
                            c12027m12 = c0417q;
                            c12027m12.f50769b = Long.MIN_VALUE;
                            c12027m12.f50770c = c11385n;
                            c12027m12.f50771d = false;
                            return C0900B.f3255a;
                        }
                        f8 = c12021k1.f50750s;
                        InterfaceC5040a interfaceC5040a3 = c12021k1.f50749r;
                        ?? r22 = (InterfaceC5042c) c12021k1.f50748q;
                        C12027m1 c12027m16 = c12021k1.f50747p;
                        try {
                            AbstractC4759u.m7881Y(obj);
                            C12021k1 c12021k13 = c12021k1;
                            interfaceC5040a = interfaceC5040a3;
                            c0247o02 = r22;
                            c12021k12 = c12021k13;
                            c12027m1 = c12027m16;
                        } catch (Throwable th) {
                            th = th;
                            c0417q = c12027m16;
                            c0417q.f50769b = Long.MIN_VALUE;
                            c0417q.f50770c = c11385n;
                            c0417q.f50771d = false;
                            throw th;
                        }
                        try {
                            interfaceC5040a.mo15a();
                        } catch (Throwable th2) {
                            th = th2;
                            c0417q = c12027m1;
                            c0417q.f50769b = Long.MIN_VALUE;
                            c0417q.f50770c = c11385n;
                            c0417q.f50771d = false;
                            throw th;
                        }
                    }
                }
            }
            if (i8 != 0) {
            }
        } catch (Throwable th3) {
            th = th3;
        }
        c12021k1 = new C12021k1(this, abstractC3097c);
        Object obj2 = c12021k1.f50751t;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c12021k1.f50753v;
        C11385n c11385n2 = f50767f;
    }
}
