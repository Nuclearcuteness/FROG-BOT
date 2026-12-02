package p091K4;

import com.anilili.data.model.Media;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.C7643J;
import p293h7.InterfaceC7631D;
import p293h7.InterfaceC7641I;

/* renamed from: K4.x3 */
/* loaded from: classes3.dex */
public final class C2675x3 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C2315X4 f9573q;

    /* renamed from: r */
    public int f9574r;

    /* renamed from: s */
    public int f9575s;

    /* renamed from: t */
    public /* synthetic */ Object f9576t;

    /* renamed from: u */
    public final /* synthetic */ C2382c4 f9577u;

    /* renamed from: v */
    public final /* synthetic */ int f9578v;

    /* renamed from: w */
    public final /* synthetic */ Media f9579w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2675x3(int i8, C2382c4 c2382c4, InterfaceC2717d interfaceC2717d, Media media) {
        super(2, interfaceC2717d);
        this.f9577u = c2382c4;
        this.f9578v = i8;
        this.f9579w = media;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2675x3) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C2675x3 c2675x3 = new C2675x3(this.f9578v, this.f9577u, interfaceC2717d, this.f9579w);
        c2675x3.f9576t = obj;
        return c2675x3;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        InterfaceC7641I interfaceC7641I;
        C2315X4 c2315x4;
        int i8;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i9 = this.f9575s;
        if (i9 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f9576t;
            C2382c4 c2382c4 = this.f9577u;
            int i10 = this.f9578v;
            Media media = this.f9579w;
            C7643J m13224e = AbstractC7635F.m13224e(interfaceC7631D, null, null, new C2661w3(i10, c2382c4, null, media), 3);
            C7643J m13224e2 = AbstractC7635F.m13224e(interfaceC7631D, null, null, new C2633u3(i10, c2382c4, null, media), 3);
            C2315X4 c2315x42 = C2328Y4.f8403c;
            this.f9576t = m13224e2;
            this.f9573q = c2315x42;
            this.f9575s = 1;
            Object m13329C = m13224e.m13329C(this);
            if (m13329C != enumC2975a) {
                interfaceC7641I = m13224e2;
                obj = m13329C;
                c2315x4 = c2315x42;
            }
            return enumC2975a;
        }
        if (i9 != 1) {
            if (i9 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i8 = this.f9574r;
            c2315x4 = (C2315X4) this.f9576t;
            AbstractC4759u.m7881Y(obj);
            int intValue = ((Number) obj).intValue();
            c2315x4.getClass();
            return C2315X4.m4448a(i8, intValue);
        }
        c2315x4 = this.f9573q;
        interfaceC7641I = (InterfaceC7641I) this.f9576t;
        AbstractC4759u.m7881Y(obj);
        int intValue2 = ((Number) obj).intValue();
        this.f9576t = c2315x4;
        this.f9573q = null;
        this.f9574r = intValue2;
        this.f9575s = 2;
        Object mo13253A = interfaceC7641I.mo13253A(this);
        if (mo13253A != enumC2975a) {
            i8 = intValue2;
            obj = mo13253A;
            int intValue3 = ((Number) obj).intValue();
            c2315x4.getClass();
            return C2315X4.m4448a(i8, intValue3);
        }
        return enumC2975a;
    }
}
