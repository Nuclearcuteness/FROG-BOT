package p193W4;

import android.content.Context;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p050F6.C1119A;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p117N4.EnumC3170a;
import p140Q3.AbstractC3656a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5130d0;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.InterfaceC7631D;
import p304j$.time.LocalDate;

/* renamed from: W4.S0 */
/* loaded from: classes3.dex */
public final class C5301S0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public InterfaceC5122Z f21451q;

    /* renamed from: r */
    public int f21452r;

    /* renamed from: s */
    public final /* synthetic */ Context f21453s;

    /* renamed from: t */
    public final /* synthetic */ LocalDate f21454t;

    /* renamed from: u */
    public final /* synthetic */ C5130d0 f21455u;

    /* renamed from: v */
    public final /* synthetic */ C5130d0 f21456v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5122Z f21457w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5122Z f21458x;

    /* renamed from: y */
    public final /* synthetic */ InterfaceC5122Z f21459y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5301S0(Context context, LocalDate localDate, C5130d0 c5130d0, C5130d0 c5130d02, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f21453s = context;
        this.f21454t = localDate;
        this.f21455u = c5130d0;
        this.f21456v = c5130d02;
        this.f21457w = interfaceC5122Z;
        this.f21458x = interfaceC5122Z2;
        this.f21459y = interfaceC5122Z3;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5301S0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C5301S0(this.f21453s, this.f21454t, this.f21455u, this.f21456v, this.f21457w, this.f21458x, this.f21459y, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        InterfaceC5122Z interfaceC5122Z;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f21452r;
        InterfaceC5122Z interfaceC5122Z2 = this.f21457w;
        InterfaceC5122Z interfaceC5122Z3 = this.f21458x;
        try {
            try {
                if (i8 == 0) {
                    AbstractC4759u.m7881Y(obj);
                    C5130d0 c5130d0 = this.f21455u;
                    int m8389f = c5130d0.m8389f();
                    C5130d0 c5130d02 = this.f21456v;
                    boolean z8 = m8389f != c5130d02.m8389f();
                    c5130d02.m8390g(c5130d0.m8389f());
                    interfaceC5122Z2.setValue(Boolean.TRUE);
                    interfaceC5122Z3.setValue(null);
                    InterfaceC5122Z interfaceC5122Z4 = this.f21459y;
                    C5253C c5253c = C5253C.f21161a;
                    Context applicationContext = this.f21453s.getApplicationContext();
                    AbstractC5444k.m9027g(applicationContext, "getApplicationContext(...)");
                    LocalDate localDate = this.f21454t;
                    AbstractC5444k.m9025e(localDate);
                    this.f21451q = interfaceC5122Z4;
                    this.f21452r = 1;
                    obj = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C5250B(applicationContext, localDate, z8, null), this);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                    interfaceC5122Z = interfaceC5122Z4;
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC5122Z = this.f21451q;
                    AbstractC4759u.m7881Y(obj);
                }
                interfaceC5122Z.setValue((C5376n) obj);
            } catch (Exception e3) {
                if (e3 instanceof CancellationException) {
                    throw e3;
                }
                interfaceC5122Z3.setValue(AbstractC3656a.m6793R(e3, EnumC3170a.f11436w, new Object[0], C1119A.f3913m));
            }
            return C0900B.f3255a;
        } finally {
            interfaceC5122Z2.setValue(Boolean.FALSE);
        }
    }
}
