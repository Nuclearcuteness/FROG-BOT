package p329l5;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5130d0;
import p188W.InterfaceC5122Z;
import p266e7.AbstractC7049p;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p320k5.AbstractC9375p0;
import p320k5.C8994A;
import p320k5.C9132P2;
import p320k5.C9181U7;
import p320k5.C9237b;
import p320k5.C9278f0;

/* renamed from: l5.x */
/* loaded from: classes3.dex */
public final class C10032x extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ InterfaceC5122Z f43019A;

    /* renamed from: q */
    public int f43020q;

    /* renamed from: r */
    public final /* synthetic */ C9132P2 f43021r;

    /* renamed from: s */
    public final /* synthetic */ C9181U7 f43022s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f43023t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f43024u;

    /* renamed from: v */
    public final /* synthetic */ C5130d0 f43025v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5122Z f43026w;

    /* renamed from: x */
    public final /* synthetic */ C5130d0 f43027x;

    /* renamed from: y */
    public final /* synthetic */ InterfaceC5122Z f43028y;

    /* renamed from: z */
    public final /* synthetic */ C5130d0 f43029z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10032x(C9132P2 c9132p2, C9181U7 c9181u7, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, C5130d0 c5130d0, InterfaceC5122Z interfaceC5122Z3, C5130d0 c5130d02, InterfaceC5122Z interfaceC5122Z4, C5130d0 c5130d03, InterfaceC5122Z interfaceC5122Z5, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f43021r = c9132p2;
        this.f43022s = c9181u7;
        this.f43023t = interfaceC5122Z;
        this.f43024u = interfaceC5122Z2;
        this.f43025v = c5130d0;
        this.f43026w = interfaceC5122Z3;
        this.f43027x = c5130d02;
        this.f43028y = interfaceC5122Z4;
        this.f43029z = c5130d03;
        this.f43019A = interfaceC5122Z5;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C10032x) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C10032x(this.f43021r, this.f43022s, this.f43023t, this.f43024u, this.f43025v, this.f43026w, this.f43027x, this.f43028y, this.f43029z, this.f43019A, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f43020q;
        InterfaceC5122Z interfaceC5122Z = this.f43024u;
        InterfaceC5122Z interfaceC5122Z2 = this.f43023t;
        C5130d0 c5130d0 = this.f43025v;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                interfaceC5122Z2.setValue(Boolean.TRUE);
                interfaceC5122Z.setValue(null);
                C9278f0 c9278f0 = C9278f0.f39110a;
                C9132P2 c9132p2 = this.f43021r;
                int m8389f = c5130d0.m8389f();
                this.f43020q = 1;
                obj = AbstractC7635F.m13230k(new C8994A(c9132p2, m8389f, null), this);
                if (obj == enumC2975a) {
                    return enumC2975a;
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
            }
            C9237b c9237b = (C9237b) obj;
            if (c5130d0.m8389f() == 0) {
                InterfaceC5122Z interfaceC5122Z3 = this.f43026w;
                String str = c9237b.f38938a;
                if (AbstractC7049p.m12354c1(str)) {
                    str = (String) interfaceC5122Z3.getValue();
                }
                interfaceC5122Z3.setValue(str);
            }
            C5130d0 c5130d02 = this.f43027x;
            c5130d02.m8390g(Math.max(c5130d02.m8389f(), c9237b.f38941d));
            int m8389f2 = c5130d0.m8389f();
            ArrayList arrayList = c9237b.f38942e;
            InterfaceC5122Z interfaceC5122Z4 = this.f43028y;
            interfaceC5122Z4.setValue(AbstractC9375p0.m15596g(m8389f2 == 0 ? AbstractC1147p.m2317c1(arrayList, (List) interfaceC5122Z4.getValue()) : AbstractC1147p.m2317c1((List) interfaceC5122Z4.getValue(), arrayList)));
            this.f43029z.m8390g(c9237b.f38943f);
            this.f43019A.setValue(Boolean.valueOf(c9237b.f38944g));
            this.f43022s.f38640b.m15342g(arrayList);
        } catch (CancellationException e3) {
            throw e3;
        } catch (Exception e8) {
            String message = e8.getMessage();
            if (message == null) {
                message = "Older creator posts could not be loaded.";
            }
            interfaceC5122Z.setValue(message);
        }
        interfaceC5122Z2.setValue(Boolean.FALSE);
        return C0900B.f3255a;
    }
}
