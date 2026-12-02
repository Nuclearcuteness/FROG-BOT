package p257d5;

import java.io.Serializable;
import java.util.List;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p050F6.C1119A;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p322k7.C9528m0;
import p437y4.C12221l1;

/* renamed from: d5.G */
/* loaded from: classes3.dex */
public final class C6861G extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C9528m0 f27453q;

    /* renamed from: r */
    public int f27454r;

    /* renamed from: s */
    public final /* synthetic */ C6862H f27455s;

    /* renamed from: t */
    public final /* synthetic */ List f27456t;

    /* renamed from: u */
    public final /* synthetic */ boolean f27457u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6861G(C6862H c6862h, List list, boolean z8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f27455s = c6862h;
        this.f27456t = list;
        this.f27457u = z8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C6861G) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C6861G(this.f27455s, this.f27456t, this.f27457u, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        C9528m0 c9528m0;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f27454r;
        C6862H c6862h = this.f27455s;
        try {
            try {
                if (i8 == 0) {
                    AbstractC4759u.m7881Y(obj);
                    C9528m0 c9528m02 = c6862h.f27467k;
                    Boolean bool = Boolean.TRUE;
                    c9528m02.getClass();
                    c9528m02.m15773k(null, bool);
                    C9528m0 c9528m03 = c6862h.f27465i;
                    C12221l1 c12221l1 = c6862h.f27458b;
                    List list = this.f27456t;
                    boolean z8 = this.f27457u;
                    this.f27453q = c9528m03;
                    this.f27454r = 1;
                    Serializable m19415T = c12221l1.m19415T(list, z8, this);
                    if (m19415T == enumC2975a) {
                        return enumC2975a;
                    }
                    c9528m0 = c9528m03;
                    obj = m19415T;
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c9528m0 = this.f27453q;
                    AbstractC4759u.m7881Y(obj);
                }
                c9528m0.m15772i(obj);
            } catch (Exception e3) {
                if (e3 instanceof CancellationException) {
                    throw e3;
                }
                C3057n0.f11008a.m5419t("Schedule calendar counts unavailable", e3);
                C9528m0 c9528m04 = c6862h.f27465i;
                C1119A c1119a = C1119A.f3913m;
                c9528m04.getClass();
                c9528m04.m15773k(null, c1119a);
                Boolean bool2 = Boolean.FALSE;
                C9528m0 c9528m05 = c6862h.f27467k;
                c9528m05.getClass();
                c9528m05.m15773k(null, bool2);
            }
            return C0900B.f3255a;
        } finally {
            C9528m0 c9528m06 = c6862h.f27467k;
            Boolean bool3 = Boolean.FALSE;
            c9528m06.getClass();
            c9528m06.m15773k(null, bool3);
        }
    }
}
