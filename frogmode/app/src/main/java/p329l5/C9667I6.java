package p329l5;

import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5130d0;
import p188W.InterfaceC5122Z;
import p266e7.AbstractC7049p;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.InterfaceC7631D;
import p320k5.C9207X6;
import p320k5.C9235a7;
import p320k5.EnumC9176U2;

/* renamed from: l5.I6 */
/* loaded from: classes3.dex */
public final class C9667I6 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f40800q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5122Z f40801r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f40802s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f40803t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f40804u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f40805v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5122Z f40806w;

    /* renamed from: x */
    public final /* synthetic */ C5130d0 f40807x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9667I6(InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC5122Z interfaceC5122Z4, InterfaceC5122Z interfaceC5122Z5, InterfaceC5122Z interfaceC5122Z6, C5130d0 c5130d0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f40801r = interfaceC5122Z;
        this.f40802s = interfaceC5122Z2;
        this.f40803t = interfaceC5122Z3;
        this.f40804u = interfaceC5122Z4;
        this.f40805v = interfaceC5122Z5;
        this.f40806w = interfaceC5122Z6;
        this.f40807x = c5130d0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9667I6) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9667I6(this.f40801r, this.f40802s, this.f40803t, this.f40804u, this.f40805v, this.f40806w, this.f40807x, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        String message;
        C5130d0 c5130d0 = this.f40807x;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f40800q;
        InterfaceC5122Z interfaceC5122Z = this.f40805v;
        InterfaceC5122Z interfaceC5122Z2 = this.f40804u;
        InterfaceC5122Z interfaceC5122Z3 = this.f40801r;
        InterfaceC5122Z interfaceC5122Z4 = this.f40802s;
        try {
            try {
                if (i8 == 0) {
                    AbstractC4759u.m7881Y(obj);
                    interfaceC5122Z3.setValue(Boolean.TRUE);
                    interfaceC5122Z4.setValue(null);
                    C9235a7 c9235a7 = C9235a7.f38924a;
                    EnumC9176U2 enumC9176U2 = (EnumC9176U2) this.f40803t.getValue();
                    String str = (String) interfaceC5122Z2.getValue();
                    String obj2 = AbstractC7049p.m12333E1((String) interfaceC5122Z.getValue()).toString();
                    this.f40800q = 1;
                    if (AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C9207X6(str, obj2, enumC9176U2, null), this) == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                interfaceC5122Z.setValue("");
                interfaceC5122Z2.setValue("");
                InterfaceC5122Z interfaceC5122Z5 = this.f40806w;
                Boolean bool = Boolean.FALSE;
                interfaceC5122Z5.setValue(bool);
                c5130d0.m8390g(c5130d0.m8389f() + 1);
                interfaceC5122Z3.setValue(bool);
            } catch (CancellationException e3) {
                throw e3;
            } catch (Exception e8) {
                if (!(e8 instanceof IllegalArgumentException) && !(e8 instanceof IllegalStateException)) {
                    message = "Could not connect. Check the server address and access token.";
                    interfaceC5122Z4.setValue(message);
                    interfaceC5122Z3.setValue(Boolean.FALSE);
                }
                message = e8.getMessage();
                interfaceC5122Z4.setValue(message);
                interfaceC5122Z3.setValue(Boolean.FALSE);
            }
            return C0900B.f3255a;
        } catch (Throwable th) {
            interfaceC5122Z3.setValue(Boolean.FALSE);
            throw th;
        }
    }
}
