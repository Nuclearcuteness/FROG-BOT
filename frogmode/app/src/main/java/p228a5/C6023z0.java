package p228a5;

import android.content.Context;
import android.widget.Toast;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.AbstractC1125G;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p117N4.EnumC3170a;
import p140Q3.AbstractC3656a;
import p150R4.AbstractC3780G1;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p446z4.EnumC12436d;

/* renamed from: a5.z0 */
/* loaded from: classes3.dex */
public final class C6023z0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f24016q;

    /* renamed from: r */
    public final /* synthetic */ C5949O0 f24017r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5040a f24018s;

    /* renamed from: t */
    public final /* synthetic */ EnumC12436d f24019t;

    /* renamed from: u */
    public final /* synthetic */ Context f24020u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6023z0(C5949O0 c5949o0, InterfaceC5040a interfaceC5040a, EnumC12436d enumC12436d, Context context, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f24017r = c5949o0;
        this.f24018s = interfaceC5040a;
        this.f24019t = enumC12436d;
        this.f24020u = context;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C6023z0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C6023z0(this.f24017r, this.f24018s, this.f24019t, this.f24020u, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m7014b0;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f24016q;
        C5949O0 c5949o0 = this.f24017r;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            int i9 = c5949o0.f23535a;
            this.f24016q = 1;
            m7014b0 = AbstractC3780G1.m7014b0(i9, this, "my_library_card");
            if (m7014b0 == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            m7014b0 = ((C0914m) obj).f3271m;
        }
        if (!(m7014b0 instanceof C0913l)) {
            ((Boolean) m7014b0).getClass();
            this.f24018s.mo15a();
        }
        Throwable m1988a = C0914m.m1988a(m7014b0);
        if (m1988a != null) {
            EnumC3170a enumC3170a = EnumC3170a.f11359A0;
            EnumC12436d enumC12436d = this.f24019t;
            Toast.makeText(this.f24020u, AbstractC3656a.m6793R(m1988a, enumC3170a, new Object[]{enumC12436d.f52431m}, AbstractC1125G.m2226e0(new C0911j("from", "my_library_card"), new C0911j("service", enumC12436d.name()), new C0911j("anilistId", new Integer(c5949o0.f23535a)))).m5556e(null), 1).show();
        }
        return new C0914m(m7014b0);
    }
}
