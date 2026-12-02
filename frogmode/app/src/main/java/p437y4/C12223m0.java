package p437y4;

import java.util.Map;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0913l;
import p091K4.C2155L7;
import p091K4.C2211P7;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.InterfaceC7631D;
import p375q7.C10730h;
import p375q7.InterfaceC10727e;

/* renamed from: y4.m0 */
/* loaded from: classes3.dex */
public final class C12223m0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C10730h f51607q;

    /* renamed from: r */
    public C12221l1 f51608r;

    /* renamed from: s */
    public int f51609s;

    /* renamed from: t */
    public int f51610t;

    /* renamed from: u */
    public /* synthetic */ Object f51611u;

    /* renamed from: v */
    public final /* synthetic */ C10730h f51612v;

    /* renamed from: w */
    public final /* synthetic */ int f51613w;

    /* renamed from: x */
    public final /* synthetic */ C12221l1 f51614x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12223m0(C10730h c10730h, int i8, C12221l1 c12221l1, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f51612v = c10730h;
        this.f51613w = i8;
        this.f51614x = c12221l1;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C12223m0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C12223m0 c12223m0 = new C12223m0(this.f51612v, this.f51613w, this.f51614x, interfaceC2717d);
        c12223m0.f51611u = obj;
        return c12223m0;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|1|(1:(1:(9:5|6|7|8|9|(1:11)(1:20)|12|13|14)(2:25|26))(1:27))(3:41|(1:43)|36)|28|29|(1:31)|32|(1:34)(1:38)|(7:37|8|9|(0)(0)|12|13|14)|36|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0095, code lost:
    
        r8 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0092, code lost:
    
        r0 = r1;
        r1 = r5;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00a0  */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C10730h c10730h;
        int i8;
        C12221l1 c12221l1;
        int i9;
        InterfaceC10727e interfaceC10727e;
        Object m7903z;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i10 = this.f51610t;
        Object obj2 = null;
        if (i10 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f51611u;
            C10730h c10730h2 = this.f51612v;
            int i11 = this.f51613w;
            C12221l1 c12221l12 = this.f51614x;
            this.f51611u = interfaceC7631D;
            this.f51607q = c10730h2;
            this.f51608r = c12221l12;
            this.f51609s = i11;
            this.f51610t = 1;
            if (c10730h2.m17203a(this) != enumC2975a) {
                c10730h = c10730h2;
                i8 = i11;
                c12221l1 = c12221l12;
            }
            return enumC2975a;
        }
        if (i10 != 1) {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i9 = this.f51609s;
            interfaceC10727e = (InterfaceC10727e) this.f51611u;
            try {
                AbstractC4759u.m7881Y(obj);
                m7903z = (Integer) obj;
            } catch (Throwable th) {
                th = th;
                try {
                    m7903z = AbstractC4759u.m7903z(th);
                    if (m7903z instanceof C0913l) {
                    }
                    return new C0911j(new Integer(i9), (Integer) obj2);
                } finally {
                    ((C10730h) interfaceC10727e).m17205c();
                }
            }
            if (m7903z instanceof C0913l) {
                obj2 = m7903z;
            }
            return new C0911j(new Integer(i9), (Integer) obj2);
        }
        i8 = this.f51609s;
        c12221l1 = this.f51608r;
        c10730h = this.f51607q;
        AbstractC4759u.m7881Y(obj);
        C2211P7 c2211p7 = c12221l1.f51594g;
        this.f51611u = c10730h;
        this.f51607q = null;
        this.f51608r = null;
        this.f51609s = i8;
        this.f51610t = 2;
        Map map = c2211p7.f8041e;
        if (map == null) {
            map = c2211p7.m4376d();
        }
        Integer num = (Integer) map.get(new Integer(i8));
        obj = num != null ? new Integer(num.intValue()) : AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2155L7(i8, c2211p7, null), this);
        if (obj != enumC2975a) {
            i9 = i8;
            interfaceC10727e = c10730h;
            m7903z = (Integer) obj;
            if (m7903z instanceof C0913l) {
            }
            return new C0911j(new Integer(i9), (Integer) obj2);
        }
        return enumC2975a;
    }
}
