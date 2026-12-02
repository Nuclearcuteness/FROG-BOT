package p407v;

import p017C.C0399L;
import p035E.C0661S;
import p041E6.C0900B;
import p070I0.C1546H0;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.InterfaceC5122Z;
import p195W6.C5454u;
import p210Y3.C5755l;
import p293h7.InterfaceC7631D;

/* renamed from: v.I */
/* loaded from: classes.dex */
public final class C11339I extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C5454u f48101q;

    /* renamed from: r */
    public int f48102r;

    /* renamed from: s */
    public /* synthetic */ Object f48103s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f48104t;

    /* renamed from: u */
    public final /* synthetic */ C11341J f48105u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11339I(InterfaceC5122Z interfaceC5122Z, C11341J c11341j, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f48104t = interfaceC5122Z;
        this.f48105u = c11341j;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        ((C11339I) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
        return EnumC2975a.f10724m;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C11339I c11339i = new C11339I(this.f48104t, this.f48105u, interfaceC2717d);
        c11339i.f48103s = obj;
        return c11339i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x008a, code lost:
    
        if (p322k7.AbstractC9502Z.m15757k(r12, r1, r11) == r0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x008c, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0066, code lost:
    
        if (p188W.AbstractC5157r.m8557L(mo620h()).mo3548O(r5, r11) == r0) goto L20;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x006e -> B:6:0x003e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x008a -> B:6:0x003e). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        InterfaceC7631D interfaceC7631D;
        C5454u c5454u;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f48102r;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D2 = (InterfaceC7631D) this.f48103s;
            C5454u c5454u2 = new C5454u();
            c5454u2.f22110m = 1.0f;
            interfaceC7631D = interfaceC7631D2;
            c5454u = c5454u2;
        } else if (i8 == 1) {
            C5454u c5454u3 = this.f48101q;
            InterfaceC7631D interfaceC7631D3 = (InterfaceC7631D) this.f48103s;
            AbstractC4759u.m7881Y(obj);
            c5454u = c5454u3;
            interfaceC7631D = interfaceC7631D3;
            if (c5454u.f22110m == 0.0f) {
                C5755l m8581e0 = AbstractC5157r.m8581e0(new C0399L(24, interfaceC7631D));
                C11337H c11337h = new C11337H();
                this.f48103s = interfaceC7631D;
                this.f48101q = c5454u;
                this.f48102r = 2;
            }
        } else {
            if (i8 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C5454u c5454u4 = this.f48101q;
            InterfaceC7631D interfaceC7631D4 = (InterfaceC7631D) this.f48103s;
            AbstractC4759u.m7881Y(obj);
            c5454u = c5454u4;
            interfaceC7631D = interfaceC7631D4;
        }
        C0661S c0661s = new C0661S(this.f48104t, this.f48105u, c5454u, interfaceC7631D, 3);
        this.f48103s = interfaceC7631D;
        this.f48101q = c5454u;
        this.f48102r = 1;
        if (mo620h().mo3363z(C1546H0.f5432m) != null) {
            throw new ClassCastException();
        }
    }
}
