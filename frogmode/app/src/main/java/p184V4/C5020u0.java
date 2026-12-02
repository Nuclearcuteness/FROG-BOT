package p184V4;

import android.content.Context;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3024U;
import p109M4.C3069t0;
import p109M4.EnumC3025V;
import p109M4.InterfaceC3009E;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.InterfaceC7631D;
import p359p0.C10505M;

/* renamed from: V4.u0 */
/* loaded from: classes3.dex */
public final class C5020u0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public InterfaceC5122Z f20354q;

    /* renamed from: r */
    public int f20355r;

    /* renamed from: s */
    public final /* synthetic */ Context f20356s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f20357t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5020u0(Context context, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f20356s = context;
        this.f20357t = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5020u0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C5020u0(this.f20356s, this.f20357t, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m5427c;
        InterfaceC5122Z interfaceC5122Z;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f20355r;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C10505M c10505m = AbstractC4912E0.f19679a;
            InterfaceC5122Z interfaceC5122Z2 = this.f20357t;
            interfaceC5122Z2.setValue("Preparing diagnostics…");
            C3069t0 c3069t0 = C3069t0.f11055a;
            EnumC3025V enumC3025V = EnumC3025V.f10905p;
            this.f20354q = interfaceC5122Z2;
            this.f20355r = 1;
            m5427c = C3069t0.f11055a.m5427c(this.f20356s, enumC3025V, new C3024U(), this);
            if (m5427c == enumC2975a) {
                return enumC2975a;
            }
            interfaceC5122Z = interfaceC5122Z2;
            obj = m5427c;
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC5122Z = this.f20354q;
            AbstractC4759u.m7881Y(obj);
        }
        String mo5297a = ((InterfaceC3009E) obj).mo5297a();
        C10505M c10505m2 = AbstractC4912E0.f19679a;
        interfaceC5122Z.setValue(mo5297a);
        return C0900B.f3255a;
    }
}
