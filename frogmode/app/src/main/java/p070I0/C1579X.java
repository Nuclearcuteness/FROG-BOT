package p070I0;

import android.os.Looper;
import android.view.Choreographer;
import androidx.compose.p231ui.platform.AndroidCompositionLocals_androidKt;
import org.chromium.net.UrlRequest;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5445l;
import p244c1.AbstractC6463r;
import p293h7.AbstractC7655P;
import p333m0.AbstractC10102f;
import p340m7.AbstractC10217o;
import p357o7.C10363e;
import p442z0.AbstractC12295c;

/* renamed from: I0.X */
/* loaded from: classes.dex */
public final class C1579X extends AbstractC5445l implements InterfaceC5040a {

    /* renamed from: n */
    public final /* synthetic */ int f5569n;

    /* renamed from: o */
    public static final C1579X f5557o = new C1579X(0, 0);

    /* renamed from: p */
    public static final C1579X f5558p = new C1579X(0, 1);

    /* renamed from: q */
    public static final C1579X f5559q = new C1579X(0, 2);

    /* renamed from: r */
    public static final C1579X f5560r = new C1579X(0, 3);

    /* renamed from: s */
    public static final C1579X f5561s = new C1579X(0, 4);

    /* renamed from: t */
    public static final C1579X f5562t = new C1579X(0, 5);

    /* renamed from: u */
    public static final C1579X f5563u = new C1579X(0, 6);

    /* renamed from: v */
    public static final C1579X f5564v = new C1579X(0, 7);

    /* renamed from: w */
    public static final C1579X f5565w = new C1579X(0, 8);

    /* renamed from: x */
    public static final C1579X f5566x = new C1579X(0, 9);

    /* renamed from: y */
    public static final C1579X f5567y = new C1579X(0, 10);

    /* renamed from: z */
    public static final C1579X f5568z = new C1579X(0, 11);

    /* renamed from: A */
    public static final C1579X f5541A = new C1579X(0, 12);

    /* renamed from: B */
    public static final C1579X f5542B = new C1579X(0, 13);

    /* renamed from: C */
    public static final C1579X f5543C = new C1579X(0, 14);

    /* renamed from: D */
    public static final C1579X f5544D = new C1579X(0, 15);

    /* renamed from: E */
    public static final C1579X f5545E = new C1579X(0, 16);

    /* renamed from: F */
    public static final C1579X f5546F = new C1579X(0, 17);

    /* renamed from: G */
    public static final C1579X f5547G = new C1579X(0, 18);

    /* renamed from: H */
    public static final C1579X f5548H = new C1579X(0, 19);

    /* renamed from: I */
    public static final C1579X f5549I = new C1579X(0, 20);

    /* renamed from: J */
    public static final C1579X f5550J = new C1579X(0, 21);

    /* renamed from: K */
    public static final C1579X f5551K = new C1579X(0, 22);

    /* renamed from: L */
    public static final C1579X f5552L = new C1579X(0, 23);

    /* renamed from: M */
    public static final C1579X f5553M = new C1579X(0, 24);

    /* renamed from: N */
    public static final C1579X f5554N = new C1579X(0, 25);

    /* renamed from: O */
    public static final C1579X f5555O = new C1579X(0, 26);

    /* renamed from: P */
    public static final C1579X f5556P = new C1579X(0, 27);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1579X(int i8, int i9) {
        super(i8);
        this.f5569n = i9;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        Choreographer choreographer;
        switch (this.f5569n) {
            case 0:
                AndroidCompositionLocals_androidKt.m10278b("LocalConfiguration");
                throw null;
            case 1:
                AndroidCompositionLocals_androidKt.m10278b("LocalContext");
                throw null;
            case 2:
                AndroidCompositionLocals_androidKt.m10278b("LocalImageVectorCache");
                throw null;
            case 3:
                AndroidCompositionLocals_androidKt.m10278b("LocalResourceIdCache");
                throw null;
            case 4:
                AndroidCompositionLocals_androidKt.m10278b("LocalSavedStateRegistryOwner");
                throw null;
            case 5:
                AndroidCompositionLocals_androidKt.m10278b("LocalView");
                throw null;
            case 6:
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    choreographer = Choreographer.getInstance();
                } else {
                    C10363e c10363e = AbstractC7655P.f31475a;
                    choreographer = (Choreographer) AbstractC6463r.m11170D(AbstractC10217o.f43607a, new C1598e0());
                }
                C1607h0 c1607h0 = new C1607h0(choreographer, AbstractC10102f.m16049P(Looper.getMainLooper()));
                return AbstractC4759u.m7874R(c1607h0, c1607h0.f5648x);
            case 7:
            case 8:
                return null;
            case 9:
                AbstractC1652w0.m3562b("LocalAutofillTree");
                throw null;
            case 10:
                AbstractC1652w0.m3562b("LocalClipboardManager");
                throw null;
            case 11:
                AbstractC1652w0.m3562b("LocalDensity");
                throw null;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                AbstractC1652w0.m3562b("LocalFocusManager");
                throw null;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                AbstractC1652w0.m3562b("LocalFontFamilyResolver");
                throw null;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                AbstractC1652w0.m3562b("LocalFontLoader");
                throw null;
            case AbstractC12295c.f51960e /* 15 */:
                AbstractC1652w0.m3562b("LocalGraphicsContext");
                throw null;
            case 16:
                AbstractC1652w0.m3562b("LocalHapticFeedback");
                throw null;
            case 17:
                AbstractC1652w0.m3562b("LocalInputManager");
                throw null;
            case 18:
                AbstractC1652w0.m3562b("LocalLayoutDirection");
                throw null;
            case 19:
                return null;
            case 20:
                return Boolean.FALSE;
            case 21:
            case 22:
                return null;
            case 23:
                AbstractC1652w0.m3562b("LocalTextToolbar");
                throw null;
            case 24:
                AbstractC1652w0.m3562b("LocalUriHandler");
                throw null;
            case 25:
                AbstractC1652w0.m3562b("LocalViewConfiguration");
                throw null;
            case 26:
                AbstractC1652w0.m3562b("LocalWindowInfo");
                throw null;
            default:
                return Boolean.FALSE;
        }
    }
}
