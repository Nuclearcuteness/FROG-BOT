package p320k5;

import java.util.List;
import java.util.Map;
import java.util.Set;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.C5453t;
import p293h7.C7703r;
import p293h7.InterfaceC7631D;
import p322k7.C9528m0;
import p340m7.C10207e;

/* renamed from: k5.Q4 */
/* loaded from: classes3.dex */
public final class C9143Q4 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ C5453t f38419A;

    /* renamed from: B */
    public final /* synthetic */ Long f38420B;

    /* renamed from: C */
    public final /* synthetic */ C10207e f38421C;

    /* renamed from: q */
    public int f38422q;

    /* renamed from: r */
    public final /* synthetic */ C7703r f38423r;

    /* renamed from: s */
    public final /* synthetic */ List f38424s;

    /* renamed from: t */
    public final /* synthetic */ boolean f38425t;

    /* renamed from: u */
    public final /* synthetic */ C9245b7 f38426u;

    /* renamed from: v */
    public final /* synthetic */ C9528m0 f38427v;

    /* renamed from: w */
    public final /* synthetic */ C9196W4 f38428w;

    /* renamed from: x */
    public final /* synthetic */ C9080J4 f38429x;

    /* renamed from: y */
    public final /* synthetic */ Map f38430y;

    /* renamed from: z */
    public final /* synthetic */ Set f38431z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9143Q4(C7703r c7703r, List list, boolean z8, C9245b7 c9245b7, C9528m0 c9528m0, C9196W4 c9196w4, C9080J4 c9080j4, Map map, Set set, C5453t c5453t, Long l8, C10207e c10207e, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f38423r = c7703r;
        this.f38424s = list;
        this.f38425t = z8;
        this.f38426u = c9245b7;
        this.f38427v = c9528m0;
        this.f38428w = c9196w4;
        this.f38429x = c9080j4;
        this.f38430y = map;
        this.f38431z = set;
        this.f38419A = c5453t;
        this.f38420B = l8;
        this.f38421C = c10207e;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9143Q4) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9143Q4(this.f38423r, this.f38424s, this.f38425t, this.f38426u, this.f38427v, this.f38428w, this.f38429x, this.f38430y, this.f38431z, this.f38419A, this.f38420B, this.f38421C, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f38422q;
        C7703r c7703r = this.f38423r;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            this.f38422q = 1;
            if (c7703r.m13329C(this) == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
                return C0900B.f3255a;
            }
            AbstractC4759u.m7881Y(obj);
        }
        this.f38422q = 2;
        if (C9187V4.m15328s(this.f38425t, this.f38426u, c7703r, this.f38427v, this.f38428w, this.f38429x, this.f38430y, this.f38431z, this.f38419A, this.f38420B, this.f38421C, this.f38424s, 75000L, 76000L, this) == enumC2975a) {
            return enumC2975a;
        }
        return C0900B.f3255a;
    }
}
