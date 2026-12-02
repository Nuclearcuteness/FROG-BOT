package p193W4;

import android.content.Context;
import java.util.List;
import p017C.C0396I;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p159S4.C4067E;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p293h7.InterfaceC7631D;
import p322k7.AbstractC9502Z;
import p322k7.InterfaceC9517h;

/* renamed from: W4.v1 */
/* loaded from: classes3.dex */
public final class C5410v1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f22009q;

    /* renamed from: r */
    public final /* synthetic */ boolean f22010r;

    /* renamed from: s */
    public final /* synthetic */ boolean f22011s;

    /* renamed from: t */
    public final /* synthetic */ List f22012t;

    /* renamed from: u */
    public final /* synthetic */ C0396I f22013u;

    /* renamed from: v */
    public final /* synthetic */ Context f22014v;

    /* renamed from: w */
    public final /* synthetic */ int f22015w;

    /* renamed from: x */
    public final /* synthetic */ boolean f22016x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5410v1(boolean z8, boolean z9, List list, C0396I c0396i, Context context, int i8, boolean z10, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f22010r = z8;
        this.f22011s = z9;
        this.f22012t = list;
        this.f22013u = c0396i;
        this.f22014v = context;
        this.f22015w = i8;
        this.f22016x = z10;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5410v1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C5410v1(this.f22010r, this.f22011s, this.f22012t, this.f22013u, this.f22014v, this.f22015w, this.f22016x, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f22009q;
        C0900B c0900b = C0900B.f3255a;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return c0900b;
        }
        AbstractC4759u.m7881Y(obj);
        if (!this.f22010r && !this.f22011s && !this.f22012t.isEmpty()) {
            InterfaceC9517h m15754h = AbstractC9502Z.m15754h(AbstractC5157r.m8581e0(new C4067E(this.f22013u, 5)));
            C5406u1 c5406u1 = new C5406u1(this.f22012t, this.f22014v, this.f22015w, this.f22016x, null);
            this.f22009q = 1;
            if (AbstractC9502Z.m15753g(m15754h, c5406u1, this) == enumC2975a) {
                return enumC2975a;
            }
        }
        return c0900b;
    }
}
