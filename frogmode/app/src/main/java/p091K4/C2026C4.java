package p091K4;

import p041E6.C0900B;
import p050F6.AbstractC1154w;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p375q7.C10725c;
import p375q7.InterfaceC10723a;

/* renamed from: K4.C4 */
/* loaded from: classes3.dex */
public final class C2026C4 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public InterfaceC10723a f7347q;

    /* renamed from: r */
    public C2040D4 f7348r;

    /* renamed from: s */
    public String f7349s;

    /* renamed from: t */
    public int f7350t;

    /* renamed from: u */
    public final /* synthetic */ C2040D4 f7351u;

    /* renamed from: v */
    public final /* synthetic */ String f7352v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2026C4(C2040D4 c2040d4, String str, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f7351u = c2040d4;
        this.f7352v = str;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2026C4) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C2026C4(this.f7351u, this.f7352v, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0068, code lost:
    
        if (r11 == r0) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005c A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:7:0x0013, B:8:0x006b, B:14:0x0070, B:15:0x0056, B:17:0x005c, B:24:0x0044), top: B:2:0x0007 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0068 -> B:8:0x006b). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C2040D4 c2040d4;
        String str;
        InterfaceC10723a interfaceC10723a;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f7350t;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                c2040d4 = this.f7351u;
                C10725c c10725c = c2040d4.f7400h;
                this.f7347q = c10725c;
                this.f7348r = c2040d4;
                str = this.f7352v;
                this.f7349s = str;
                this.f7350t = 1;
                if (c10725c.m17199d(this) != enumC2975a) {
                    interfaceC10723a = c10725c;
                }
                return enumC2975a;
            }
            if (i8 != 1) {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = this.f7349s;
                c2040d4 = this.f7348r;
                interfaceC10723a = this.f7347q;
                AbstractC4759u.m7881Y(obj);
                C2606s4 c2606s4 = (C2606s4) obj;
                if (c2606s4 == null) {
                    ((C10725c) interfaceC10723a).m17201f(null);
                    return C0900B.f3255a;
                }
                c2040d4.f7399g.addLast(c2606s4);
                if (c2040d4.f7399g.f3951o < 1) {
                    this.f7347q = interfaceC10723a;
                    this.f7348r = c2040d4;
                    this.f7349s = str;
                    this.f7350t = 2;
                    obj = c2040d4.m4212d(str, this);
                }
                ((C10725c) interfaceC10723a).m17201f(null);
                return C0900B.f3255a;
            }
            str = this.f7349s;
            c2040d4 = this.f7348r;
            interfaceC10723a = this.f7347q;
            AbstractC4759u.m7881Y(obj);
            c2040d4.getClass();
            AbstractC1154w.m2364y0(new C2620t4(0, System.currentTimeMillis()), c2040d4.f7399g);
            if (c2040d4.f7399g.f3951o < 1) {
            }
            ((C10725c) interfaceC10723a).m17201f(null);
            return C0900B.f3255a;
        } catch (Throwable th) {
            ((C10725c) interfaceC10723a).m17201f(null);
            throw th;
        }
    }
}
