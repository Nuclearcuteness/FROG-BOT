package p320k5;

import java.util.LinkedHashMap;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p313j7.InterfaceC8960r;
import p375q7.C10730h;

/* renamed from: k5.H5 */
/* loaded from: classes3.dex */
public final class C9063H5 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ C9160S4 f37951A;

    /* renamed from: q */
    public int f37952q;

    /* renamed from: r */
    public final /* synthetic */ LinkedHashMap f37953r;

    /* renamed from: s */
    public final /* synthetic */ LinkedHashMap f37954s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC8960r f37955t;

    /* renamed from: u */
    public final /* synthetic */ C10730h f37956u;

    /* renamed from: v */
    public final /* synthetic */ boolean f37957v;

    /* renamed from: w */
    public final /* synthetic */ C9470z5 f37958w;

    /* renamed from: x */
    public final /* synthetic */ C9245b7 f37959x;

    /* renamed from: y */
    public final /* synthetic */ long f37960y;

    /* renamed from: z */
    public final /* synthetic */ long f37961z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9063H5(LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, InterfaceC8960r interfaceC8960r, C10730h c10730h, boolean z8, C9470z5 c9470z5, C9245b7 c9245b7, long j8, long j9, C9160S4 c9160s4, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f37953r = linkedHashMap;
        this.f37954s = linkedHashMap2;
        this.f37955t = interfaceC8960r;
        this.f37956u = c10730h;
        this.f37957v = z8;
        this.f37958w = c9470z5;
        this.f37959x = c9245b7;
        this.f37960y = j8;
        this.f37961z = j9;
        this.f37951A = c9160s4;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9063H5) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C9160S4 c9160s4 = this.f37951A;
        return new C9063H5(this.f37953r, this.f37954s, this.f37955t, this.f37956u, this.f37957v, this.f37958w, this.f37959x, this.f37960y, this.f37961z, c9160s4, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f37952q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C9160S4 c9160s4 = this.f37951A;
            C9054G5 c9054g5 = new C9054G5(this.f37953r, this.f37954s, this.f37955t, this.f37956u, this.f37957v, this.f37958w, this.f37959x, this.f37960y, this.f37961z, c9160s4, null);
            this.f37952q = 1;
            if (AbstractC7635F.m13230k(c9054g5, this) == enumC2975a) {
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
