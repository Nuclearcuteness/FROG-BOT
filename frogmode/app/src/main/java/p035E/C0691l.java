package p035E;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.C5453t;
import p195W6.C5454u;
import p195W6.C5455v;
import p195W6.C5457x;
import p213Y6.AbstractC5779a;
import p244c1.InterfaceC6447b;
import p407v.AbstractC11365d;
import p407v.C11383m;
import p432y.InterfaceC12023l0;

/* renamed from: E.l */
/* loaded from: classes3.dex */
public final class C0691l extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ InterfaceC6447b f2430A;

    /* renamed from: B */
    public final /* synthetic */ InterfaceC0695n f2431B;

    /* renamed from: C */
    public final /* synthetic */ int f2432C;

    /* renamed from: q */
    public C5453t f2433q;

    /* renamed from: r */
    public C5457x f2434r;

    /* renamed from: s */
    public C5455v f2435s;

    /* renamed from: t */
    public float f2436t;

    /* renamed from: u */
    public float f2437u;

    /* renamed from: v */
    public float f2438v;

    /* renamed from: w */
    public int f2439w;

    /* renamed from: x */
    public int f2440x;

    /* renamed from: y */
    public /* synthetic */ Object f2441y;

    /* renamed from: z */
    public final /* synthetic */ int f2442z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0691l(int i8, InterfaceC6447b interfaceC6447b, InterfaceC0695n interfaceC0695n, int i9, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f2442z = i8;
        this.f2430A = interfaceC6447b;
        this.f2431B = interfaceC0695n;
        this.f2432C = i9;
    }

    /* renamed from: s */
    public static final boolean m1550s(boolean z8, InterfaceC0695n interfaceC0695n, int i8, int i9) {
        if (z8) {
            if (interfaceC0695n.mo733k() > i8) {
                return true;
            }
            return interfaceC0695n.mo733k() == i8 && interfaceC0695n.mo729f() > i9;
        }
        if (interfaceC0695n.mo733k() < i8) {
            return true;
        }
        return interfaceC0695n.mo733k() == i8 && interfaceC0695n.mo729f() < i9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C0691l) mo4m((InterfaceC2717d) obj2, (InterfaceC12023l0) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C0691l c0691l = new C0691l(this.f2442z, this.f2430A, this.f2431B, this.f2432C, interfaceC2717d);
        c0691l.f2441y = obj;
        return c0691l;
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x01c3, code lost:
    
        if (p407v.AbstractC11365d.m18578i(r1, r1, null, !r12, r4, r30, 2) == r7) goto L68;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00a4 A[Catch: i -> 0x00c5, TryCatch #1 {i -> 0x00c5, blocks: (B:17:0x0153, B:19:0x00a0, B:21:0x00a4, B:23:0x00aa, B:25:0x00b8, B:28:0x00cf, B:31:0x00fa, B:34:0x0107, B:39:0x0144), top: B:16:0x0153 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00b8 A[Catch: i -> 0x00c5, TryCatch #1 {i -> 0x00c5, blocks: (B:17:0x0153, B:19:0x00a0, B:21:0x00a4, B:23:0x00aa, B:25:0x00b8, B:28:0x00cf, B:31:0x00fa, B:34:0x0107, B:39:0x0144), top: B:16:0x0153 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ca  */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x014c -> B:16:0x0153). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C5453t c5453t;
        C5457x c5457x;
        float f8;
        InterfaceC12023l0 interfaceC12023l0;
        C5455v c5455v;
        float f9;
        float f10;
        int i8;
        float mo731h;
        float f11;
        C11383m m18581l;
        Float f12;
        C5453t c5453t2;
        boolean z8;
        C0687j c0687j;
        C5457x c5457x2;
        InterfaceC12023l0 interfaceC12023l02;
        float f13;
        float f14;
        InterfaceC6447b interfaceC6447b = this.f2430A;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i9 = this.f2440x;
        int i10 = 30;
        float f15 = 0.0f;
        Object obj2 = 2;
        int i11 = this.f2432C;
        InterfaceC0695n interfaceC0695n = this.f2431B;
        int i12 = this.f2442z;
        try {
        } catch (C0685i e3) {
            e = e3;
        }
        if (i9 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC12023l0 interfaceC12023l03 = (InterfaceC12023l0) this.f2441y;
            if (i12 < 0.0f) {
                throw new IllegalArgumentException(("Index should be non-negative (" + i12 + ')').toString());
            }
            float mo627y = interfaceC6447b.mo627y(AbstractC0693m.f2444a);
            float mo627y2 = interfaceC6447b.mo627y(AbstractC0693m.f2445b);
            float mo627y3 = interfaceC6447b.mo627y(AbstractC0693m.f2446c);
            c5453t = new C5453t();
            c5453t.f22109m = true;
            c5457x = new C5457x();
            c5457x.f22113m = AbstractC11365d.m18571b(0.0f, 0.0f, 30);
            if (AbstractC0693m.m1552b(interfaceC0695n, i12)) {
                throw new C0685i(AbstractC5779a.m9570M(interfaceC0695n.mo731h(i12)), (C11383m) c5457x.f22113m);
            }
            int i13 = i12 > interfaceC0695n.mo733k() ? 1 : 0;
            C5455v c5455v2 = new C5455v();
            c5455v2.f22111m = 1;
            f8 = mo627y2;
            interfaceC12023l0 = interfaceC12023l03;
            c5455v = c5455v2;
            f9 = mo627y3;
            f10 = mo627y;
            i8 = i13;
            if (c5453t.f22109m) {
            }
            return C0900B.f3255a;
        }
        if (i9 != 1) {
            if (i9 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            interfaceC0695n.mo727c(i12, i11);
            return C0900B.f3255a;
        }
        int i14 = this.f2439w;
        float f16 = this.f2438v;
        float f17 = this.f2437u;
        float f18 = this.f2436t;
        C5455v c5455v3 = this.f2435s;
        C5457x c5457x3 = this.f2434r;
        C5453t c5453t3 = this.f2433q;
        InterfaceC12023l0 interfaceC12023l04 = (InterfaceC12023l0) this.f2441y;
        AbstractC4759u.m7881Y(obj);
        f8 = f17;
        C5455v c5455v4 = c5455v3;
        c5457x = c5457x3;
        interfaceC12023l0 = interfaceC12023l04;
        i8 = i14;
        f10 = f18;
        c5453t = c5453t3;
        f9 = f16;
        try {
            c5455v4.f22111m++;
            c5455v = c5455v4;
            i10 = 30;
            f15 = 0.0f;
        } catch (C0685i e8) {
            e = e8;
            obj2 = interfaceC12023l0;
            C11383m m18581l2 = AbstractC11365d.m18581l(e.f2401n, 0.0f, 0.0f, 30);
            float f19 = e.f2400m + i11;
            C5454u c5454u = new C5454u();
            Float f20 = new Float(f19);
            if (((Number) m18581l2.m18605a()).floatValue() != 0.0f) {
            }
            C0689k c0689k = new C0689k(f19, c5454u, obj2, 0);
            this.f2441y = obj2;
            this.f2433q = null;
            this.f2434r = null;
            this.f2435s = null;
            this.f2440x = 2;
        }
        if (c5453t.f22109m && interfaceC0695n.mo725a() > 0) {
            try {
                mo731h = interfaceC0695n.mo731h(i12) + i11;
                if (Math.abs(mo731h) >= f10) {
                    f11 = i8 != 0 ? f10 : -f10;
                } else {
                    f11 = Math.max(Math.abs(mo731h), f9);
                    if (i8 == 0) {
                        f11 = -f11;
                    }
                }
                m18581l = AbstractC11365d.m18581l((C11383m) c5457x.f22113m, f15, f15, i10);
                c5457x.f22113m = m18581l;
                C5454u c5454u2 = new C5454u();
                f12 = new Float(f11);
                c5453t2 = c5453t;
                z8 = ((Number) ((C11383m) c5457x.f22113m).m18605a()).floatValue() == f15;
                c5457x2 = c5457x;
                c0687j = new C0687j(this.f2431B, this.f2442z, f11, c5454u2, interfaceC12023l0, c5453t2, i8 == 0, f8, c5455v, this.f2432C, c5457x2);
                this.f2441y = interfaceC12023l02;
                this.f2433q = c5453t2;
                this.f2434r = c5457x2;
                this.f2435s = c5455v4;
                this.f2436t = f10;
                this.f2437u = f13;
                this.f2438v = f9;
                this.f2439w = i8;
                this.f2440x = 1;
                interfaceC12023l0 = interfaceC12023l02;
                f14 = f10;
            } catch (C0685i e9) {
                e = e9;
                interfaceC12023l0 = interfaceC12023l02;
                obj2 = interfaceC12023l0;
                C11383m m18581l22 = AbstractC11365d.m18581l(e.f2401n, 0.0f, 0.0f, 30);
                float f192 = e.f2400m + i11;
                C5454u c5454u3 = new C5454u();
                Float f202 = new Float(f192);
                boolean z9 = ((Number) m18581l22.m18605a()).floatValue() != 0.0f;
                C0689k c0689k2 = new C0689k(f192, c5454u3, obj2, 0);
                this.f2441y = obj2;
                this.f2433q = null;
                this.f2434r = null;
                this.f2435s = null;
                this.f2440x = 2;
            }
            interfaceC12023l02 = interfaceC12023l0;
            f13 = f8;
            c5455v4 = c5455v;
            if (AbstractC11365d.m18578i(m18581l, f12, null, z8, c0687j, this, 2) != enumC2975a) {
                return enumC2975a;
            }
            f8 = f13;
            c5457x = c5457x2;
            f10 = f14;
            c5453t = c5453t2;
            c5455v4.f22111m++;
            c5455v = c5455v4;
            i10 = 30;
            f15 = 0.0f;
            if (c5453t.f22109m) {
                mo731h = interfaceC0695n.mo731h(i12) + i11;
                if (Math.abs(mo731h) >= f10) {
                }
                m18581l = AbstractC11365d.m18581l((C11383m) c5457x.f22113m, f15, f15, i10);
                c5457x.f22113m = m18581l;
                C5454u c5454u22 = new C5454u();
                f12 = new Float(f11);
                c5453t2 = c5453t;
                if (((Number) ((C11383m) c5457x.f22113m).m18605a()).floatValue() == f15) {
                }
                c5457x2 = c5457x;
                c0687j = new C0687j(this.f2431B, this.f2442z, f11, c5454u22, interfaceC12023l0, c5453t2, i8 == 0, f8, c5455v, this.f2432C, c5457x2);
                interfaceC12023l02 = interfaceC12023l0;
                f13 = f8;
                c5455v4 = c5455v;
                this.f2441y = interfaceC12023l02;
                this.f2433q = c5453t2;
                this.f2434r = c5457x2;
                this.f2435s = c5455v4;
                this.f2436t = f10;
                this.f2437u = f13;
                this.f2438v = f9;
                this.f2439w = i8;
                this.f2440x = 1;
                interfaceC12023l0 = interfaceC12023l02;
                f14 = f10;
                if (AbstractC11365d.m18578i(m18581l, f12, null, z8, c0687j, this, 2) != enumC2975a) {
                }
            }
        }
        return C0900B.f3255a;
    }
}
