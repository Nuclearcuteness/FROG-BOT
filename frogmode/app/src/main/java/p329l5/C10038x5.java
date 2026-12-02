package p329l5;

import android.content.Context;
import java.util.List;
import java.util.Map;
import p017C.C0396I;
import p041E6.C0900B;
import p043F.C0966e;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.InterfaceC5122Z;
import p293h7.InterfaceC7631D;
import p320k5.EnumC9469z4;
import p322k7.AbstractC9502Z;
import p322k7.InterfaceC9517h;

/* renamed from: l5.x5 */
/* loaded from: classes3.dex */
public final class C10038x5 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f43077q;

    /* renamed from: r */
    public final /* synthetic */ EnumC9469z4 f43078r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f43079s;

    /* renamed from: t */
    public final /* synthetic */ C0396I f43080t;

    /* renamed from: u */
    public final /* synthetic */ C0396I f43081u;

    /* renamed from: v */
    public final /* synthetic */ C0966e f43082v;

    /* renamed from: w */
    public final /* synthetic */ List f43083w;

    /* renamed from: x */
    public final /* synthetic */ Context f43084x;

    /* renamed from: y */
    public final /* synthetic */ Object f43085y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10038x5(EnumC9469z4 enumC9469z4, InterfaceC5122Z interfaceC5122Z, C0396I c0396i, C0396I c0396i2, C0966e c0966e, List list, Context context, Map map, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f43078r = enumC9469z4;
        this.f43079s = interfaceC5122Z;
        this.f43080t = c0396i;
        this.f43081u = c0396i2;
        this.f43082v = c0966e;
        this.f43083w = list;
        this.f43084x = context;
        this.f43085y = map;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C10038x5) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.Object, java.util.Map] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        ?? r8 = this.f43085y;
        return new C10038x5(this.f43078r, this.f43079s, this.f43080t, this.f43081u, this.f43082v, this.f43083w, this.f43084x, r8, interfaceC2717d);
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, java.util.Map] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f43077q;
        C0900B c0900b = C0900B.f3255a;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return c0900b;
        }
        AbstractC4759u.m7881Y(obj);
        InterfaceC5122Z interfaceC5122Z = this.f43079s;
        if (this.f43078r == ((EnumC9469z4) interfaceC5122Z.getValue())) {
            InterfaceC9517h m15754h = AbstractC9502Z.m15754h(AbstractC5157r.m8581e0(new C9984r5(this.f43080t, this.f43081u, this.f43082v, interfaceC5122Z, 1)));
            C10029w5 c10029w5 = new C10029w5(this.f43083w, this.f43084x, this.f43085y, null);
            this.f43077q = 1;
            if (AbstractC9502Z.m15753g(m15754h, c10029w5, this) == enumC2975a) {
                return enumC2975a;
            }
        }
        return c0900b;
    }
}
