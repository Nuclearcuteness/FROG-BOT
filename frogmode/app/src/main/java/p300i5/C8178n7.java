package p300i5;

import p041E6.C0900B;
import p041E6.C0913l;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p141Q4.C3679c;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p195W6.C5453t;
import p293h7.InterfaceC7631D;
import p342n0.C10257p;

/* renamed from: i5.n7 */
/* loaded from: classes3.dex */
public final class C8178n7 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C5453t f34883q;

    /* renamed from: r */
    public C10257p f34884r;

    /* renamed from: s */
    public int f34885s;

    /* renamed from: t */
    public int f34886t;

    /* renamed from: u */
    public int f34887u;

    /* renamed from: v */
    public /* synthetic */ Object f34888v;

    /* renamed from: w */
    public final /* synthetic */ boolean f34889w;

    /* renamed from: x */
    public final /* synthetic */ C3679c f34890x;

    /* renamed from: y */
    public final /* synthetic */ InterfaceC5122Z f34891y;

    /* renamed from: z */
    public final /* synthetic */ C10257p f34892z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8178n7(boolean z8, C3679c c3679c, InterfaceC5122Z interfaceC5122Z, C10257p c10257p, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f34889w = z8;
        this.f34890x = c3679c;
        this.f34891y = interfaceC5122Z;
        this.f34892z = c10257p;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8178n7) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C8178n7 c8178n7 = new C8178n7(this.f34889w, this.f34890x, this.f34891y, this.f34892z, interfaceC2717d);
        c8178n7.f34888v = obj;
        return c8178n7;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x00a1, code lost:
    
        if (p293h7.AbstractC7635F.m13231l(32, r11) == r1) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x00a3, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0068, code lost:
    
        if (p293h7.AbstractC7635F.m13231l(r5, r11) == r1) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0079  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x008d -> B:6:0x00a4). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x00a1 -> B:6:0x00a4). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:9:0x007b -> B:6:0x00a4). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        InterfaceC7631D interfaceC7631D;
        int i8;
        C10257p c10257p;
        C5453t c5453t;
        InterfaceC7631D interfaceC7631D2;
        int i9;
        Object m7903z;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i10 = this.f34887u;
        Object obj2 = C0900B.f3255a;
        if (i10 == 0) {
            AbstractC4759u.m7881Y(obj);
            interfaceC7631D = (InterfaceC7631D) this.f34888v;
            boolean z8 = this.f34889w;
            InterfaceC5122Z interfaceC5122Z = this.f34891y;
            if (z8) {
                float f8 = AbstractC7985T7.f33415a;
                interfaceC5122Z.setValue(Boolean.TRUE);
                return obj2;
            }
            if (this.f34890x.m6847i()) {
                float f9 = AbstractC7985T7.f33415a;
                long j8 = ((Boolean) interfaceC5122Z.getValue()).booleanValue() ? 180L : 950L;
                this.f34888v = interfaceC7631D;
                this.f34887u = 1;
            }
            return obj2;
        }
        if (i10 == 1) {
            interfaceC7631D = (InterfaceC7631D) this.f34888v;
            AbstractC4759u.m7881Y(obj);
        } else {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i9 = this.f34886t;
            i8 = this.f34885s;
            c10257p = this.f34884r;
            c5453t = this.f34883q;
            interfaceC7631D2 = (InterfaceC7631D) this.f34888v;
            AbstractC4759u.m7881Y(obj);
            i9++;
            if (i9 >= i8) {
                C3057n0.f11008a.m5415e(c5453t.f22109m ? "Watch TV selector focus requested" : "Watch TV selector focus unavailable after retries");
                return obj2;
            }
            if (!c5453t.f22109m) {
                try {
                } catch (Throwable th) {
                    m7903z = AbstractC4759u.m7903z(th);
                }
                c10257p.m16366b();
                m7903z = obj2;
                boolean z9 = m7903z instanceof C0913l;
                c5453t.f22109m = !z9;
                if (z9) {
                    this.f34888v = interfaceC7631D2;
                    this.f34883q = c5453t;
                    this.f34884r = c10257p;
                    this.f34885s = i8;
                    this.f34886t = i9;
                    this.f34887u = 2;
                }
            }
            i9++;
            if (i9 >= i8) {
            }
        }
        C5453t c5453t2 = new C5453t();
        i8 = 6;
        c10257p = this.f34892z;
        c5453t = c5453t2;
        interfaceC7631D2 = interfaceC7631D;
        i9 = 0;
        if (i9 >= i8) {
        }
    }
}
