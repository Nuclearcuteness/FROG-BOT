package p193W4;

import android.content.Context;
import android.widget.Toast;
import java.util.List;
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
import p375q7.C10725c;

/* renamed from: W4.V0 */
/* loaded from: classes3.dex */
public final class C5310V0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public InterfaceC5122Z f21481q;

    /* renamed from: r */
    public int f21482r;

    /* renamed from: s */
    public final /* synthetic */ Context f21483s;

    /* renamed from: t */
    public final /* synthetic */ List f21484t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f21485u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f21486v;

    /* renamed from: w */
    public final /* synthetic */ C5130d0 f21487w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5122Z f21488x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5310V0(Context context, List list, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, C5130d0 c5130d0, InterfaceC5122Z interfaceC5122Z3, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f21483s = context;
        this.f21484t = list;
        this.f21485u = interfaceC5122Z;
        this.f21486v = interfaceC5122Z2;
        this.f21487w = c5130d0;
        this.f21488x = interfaceC5122Z3;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5310V0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C5310V0(this.f21483s, this.f21484t, this.f21485u, this.f21486v, this.f21487w, this.f21488x, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m13216H;
        InterfaceC5122Z interfaceC5122Z;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f21482r;
        InterfaceC5122Z interfaceC5122Z2 = this.f21485u;
        InterfaceC5122Z interfaceC5122Z3 = this.f21486v;
        C5130d0 c5130d0 = this.f21487w;
        Context context = this.f21483s;
        InterfaceC5122Z interfaceC5122Z4 = this.f21488x;
        try {
            try {
                if (i8 == 0) {
                    AbstractC4759u.m7881Y(obj);
                    interfaceC5122Z2.setValue(Boolean.TRUE);
                    interfaceC5122Z3.setValue(null);
                    C10725c c10725c = C5269H0.f21286a;
                    Context applicationContext = context.getApplicationContext();
                    AbstractC5444k.m9027g(applicationContext, "getApplicationContext(...)");
                    List list = this.f21484t;
                    boolean z8 = c5130d0.m8389f() > 0;
                    C5307U0 c5307u0 = new C5307U0(interfaceC5122Z4, null);
                    this.f21481q = interfaceC5122Z4;
                    this.f21482r = 1;
                    m13216H = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C5266G0(applicationContext, list, z8, c5307u0, null), this);
                    if (m13216H == enumC2975a) {
                        return enumC2975a;
                    }
                    interfaceC5122Z = interfaceC5122Z4;
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC5122Z = this.f21481q;
                    AbstractC4759u.m7881Y(obj);
                    m13216H = obj;
                }
                interfaceC5122Z.setValue((C5319Y0) m13216H);
                if (c5130d0.m8389f() > 0 && ((C5319Y0) interfaceC5122Z4.getValue()).f21528g > System.currentTimeMillis()) {
                    Toast.makeText(context, "Publisher is cooling down. Showing saved dates.", 1).show();
                }
            } catch (Exception e3) {
                if (e3 instanceof CancellationException) {
                    throw e3;
                }
                interfaceC5122Z3.setValue(AbstractC3656a.m6793R(e3, EnumC3170a.f11436w, new Object[0], C1119A.f3913m));
                if (c5130d0.m8389f() > 0 && ((C5319Y0) interfaceC5122Z4.getValue()).f21522a > 0) {
                    Toast.makeText(context, "Could not refresh. Showing saved dates.", 1).show();
                }
            }
            return C0900B.f3255a;
        } finally {
            interfaceC5122Z2.setValue(Boolean.FALSE);
        }
    }
}
