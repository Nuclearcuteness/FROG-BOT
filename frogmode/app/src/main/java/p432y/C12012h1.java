package p432y;

import com.google.android.gms.internal.cast.AbstractC6581D;
import p009B0.C0283N;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p186V6.InterfaceC5045f;
import p293h7.InterfaceC7631D;

/* renamed from: y.h1 */
/* loaded from: classes3.dex */
public final class C12012h1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f50703q;

    /* renamed from: r */
    public /* synthetic */ Object f50704r;

    /* renamed from: s */
    public final /* synthetic */ C0283N f50705s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5045f f50706t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5042c f50707u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5042c f50708v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5042c f50709w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12012h1(C0283N c0283n, InterfaceC2717d interfaceC2717d, InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2, InterfaceC5042c interfaceC5042c3, InterfaceC5045f interfaceC5045f) {
        super(2, interfaceC2717d);
        this.f50705s = c0283n;
        this.f50706t = interfaceC5045f;
        this.f50707u = interfaceC5042c;
        this.f50708v = interfaceC5042c2;
        this.f50709w = interfaceC5042c3;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C12012h1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        InterfaceC5042c interfaceC5042c = this.f50708v;
        InterfaceC5042c interfaceC5042c2 = this.f50709w;
        C12012h1 c12012h1 = new C12012h1(this.f50705s, interfaceC2717d, this.f50707u, interfaceC5042c, interfaceC5042c2, this.f50706t);
        c12012h1.f50704r = obj;
        return c12012h1;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f50703q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f50704r;
            C0283N c0283n = this.f50705s;
            C12008g0 c12008g0 = new C12008g0(c0283n);
            InterfaceC5042c interfaceC5042c = this.f50709w;
            C12009g1 c12009g1 = new C12009g1(interfaceC7631D, this.f50706t, this.f50707u, this.f50708v, interfaceC5042c, c12008g0, null);
            this.f50703q = 1;
            if (AbstractC6581D.m11788m(c0283n, c12009g1, this) == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        return C0900B.f3255a;
    }
}
