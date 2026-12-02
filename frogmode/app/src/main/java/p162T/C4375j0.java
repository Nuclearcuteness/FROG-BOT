package p162T;

import org.chromium.net.UrlRequest;
import p041E6.C0900B;
import p179V.AbstractC4819E;
import p179V.AbstractC4823d;
import p186V6.InterfaceC5040a;
import p188W.C5115V0;
import p195W6.AbstractC5445l;
import p244c1.C6450e;
import p359p0.C10548x;

/* renamed from: T.j0 */
/* loaded from: classes.dex */
public final class C4375j0 extends AbstractC5445l implements InterfaceC5040a {

    /* renamed from: o */
    public static final C4375j0 f16817o = new C4375j0(0, 0);

    /* renamed from: p */
    public static final C4375j0 f16818p = new C4375j0(0, 1);

    /* renamed from: q */
    public static final C4375j0 f16819q = new C4375j0(0, 2);

    /* renamed from: r */
    public static final C4375j0 f16820r = new C4375j0(0, 3);

    /* renamed from: s */
    public static final C4375j0 f16821s = new C4375j0(0, 4);

    /* renamed from: t */
    public static final C4375j0 f16822t = new C4375j0(0, 5);

    /* renamed from: u */
    public static final C4375j0 f16823u = new C4375j0(0, 6);

    /* renamed from: v */
    public static final C4375j0 f16824v = new C4375j0(0, 7);

    /* renamed from: w */
    public static final C4375j0 f16825w = new C4375j0(0, 8);

    /* renamed from: x */
    public static final C4375j0 f16826x = new C4375j0(0, 9);

    /* renamed from: y */
    public static final C4375j0 f16827y = new C4375j0(0, 10);

    /* renamed from: z */
    public static final C4375j0 f16828z = new C4375j0(0, 11);

    /* renamed from: n */
    public final /* synthetic */ int f16829n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4375j0(int i8, int i9) {
        super(i8);
        this.f16829n = i9;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f16829n) {
            case 0:
                C5115V0 c5115v0 = AbstractC4380k0.f16860a;
                long m8010t = AbstractC4823d.m8010t();
                return new C4370i0(m8010t, AbstractC4823d.m8000j(), AbstractC4823d.m8011u(), AbstractC4823d.m8001k(), AbstractC4823d.m7995e(), AbstractC4823d.m8013w(), AbstractC4823d.m8002l(), AbstractC4823d.m8014x(), AbstractC4823d.m8003m(), AbstractC4823d.m7989H(), AbstractC4823d.m8006p(), AbstractC4823d.m7990I(), AbstractC4823d.m8007q(), AbstractC4823d.m7991a(), AbstractC4823d.m7997g(), AbstractC4823d.m8015y(), AbstractC4823d.m8004n(), AbstractC4823d.m7988G(), AbstractC4823d.m8005o(), m8010t, AbstractC4823d.m7996f(), AbstractC4823d.m7994d(), AbstractC4823d.m7992b(), AbstractC4823d.m7998h(), AbstractC4823d.m7993c(), AbstractC4823d.m7999i(), AbstractC4823d.m8008r(), AbstractC4823d.m8009s(), AbstractC4823d.m8012v(), AbstractC4823d.m8016z(), AbstractC4823d.m7987F(), AbstractC4823d.m7982A(), AbstractC4823d.m7983B(), AbstractC4823d.m7984C(), AbstractC4823d.m7985D(), AbstractC4823d.m7986E());
            case 1:
                return Boolean.TRUE;
            case 2:
                return new C10548x(C10548x.f44714b);
            case 3:
                return Boolean.TRUE;
            case 4:
                return new C6450e(48);
            case 5:
                return Boolean.FALSE;
            case 6:
                return new C4357f2();
            case 7:
                return Boolean.FALSE;
            case 8:
                return new C4442w2();
            case 9:
                return new C6450e(0);
            case 10:
                return AbstractC4819E.f19176a;
            case 11:
                return new C4272L3(null, null, null, null, null, 32767);
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                return C0900B.f3255a;
            default:
                return Float.valueOf(0.0f);
        }
    }
}
