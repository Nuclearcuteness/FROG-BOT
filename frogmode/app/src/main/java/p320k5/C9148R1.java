package p320k5;

import android.content.Context;
import android.os.SystemClock;
import java.util.List;
import java.util.concurrent.CancellationException;
import org.chromium.net.UrlRequest;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2723j;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.C7628B0;
import p293h7.C7636F0;
import p293h7.InterfaceC7631D;
import p302i7.C8383e;
import p340m7.AbstractC10217o;
import p357o7.C10363e;

/* renamed from: k5.R1 */
/* loaded from: classes3.dex */
public final class C9148R1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public Object f38444q;

    /* renamed from: r */
    public List f38445r;

    /* renamed from: s */
    public int f38446s;

    /* renamed from: t */
    public final /* synthetic */ C9193W1 f38447t;

    /* renamed from: u */
    public final /* synthetic */ boolean f38448u;

    /* renamed from: v */
    public final /* synthetic */ int f38449v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9148R1(C9193W1 c9193w1, boolean z8, int i8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f38447t = c9193w1;
        this.f38448u = z8;
        this.f38449v = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9148R1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9148R1(this.f38447t, this.f38448u, this.f38449v, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:108:0x01f3, code lost:
    
        if (p293h7.AbstractC7635F.m13216H(r1, r4, r13) != r0) goto L104;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0213 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0235 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x019c A[Catch: all -> 0x002e, Exception -> 0x0042, CancellationException -> 0x0045, TRY_ENTER, TryCatch #3 {CancellationException -> 0x0045, Exception -> 0x0042, blocks: (B:18:0x003d, B:19:0x0192, B:22:0x019c, B:23:0x01a4, B:25:0x01a8, B:27:0x01b1, B:31:0x0048, B:32:0x015e, B:34:0x0161, B:36:0x0167, B:38:0x0176, B:41:0x0173, B:42:0x004d, B:43:0x014d, B:44:0x0052, B:45:0x0130, B:47:0x0136, B:50:0x0151, B:53:0x0057, B:54:0x0117, B:56:0x0123, B:61:0x0064, B:63:0x00b4, B:65:0x00c0, B:67:0x00c8, B:72:0x00f5, B:74:0x00fb, B:76:0x0105, B:79:0x0068, B:80:0x009e, B:82:0x00a4, B:84:0x00a8, B:88:0x006f, B:90:0x0077, B:92:0x007d, B:94:0x008a), top: B:2:0x0010, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x01a8 A[Catch: all -> 0x002e, Exception -> 0x0042, CancellationException -> 0x0045, TryCatch #3 {CancellationException -> 0x0045, Exception -> 0x0042, blocks: (B:18:0x003d, B:19:0x0192, B:22:0x019c, B:23:0x01a4, B:25:0x01a8, B:27:0x01b1, B:31:0x0048, B:32:0x015e, B:34:0x0161, B:36:0x0167, B:38:0x0176, B:41:0x0173, B:42:0x004d, B:43:0x014d, B:44:0x0052, B:45:0x0130, B:47:0x0136, B:50:0x0151, B:53:0x0057, B:54:0x0117, B:56:0x0123, B:61:0x0064, B:63:0x00b4, B:65:0x00c0, B:67:0x00c8, B:72:0x00f5, B:74:0x00fb, B:76:0x0105, B:79:0x0068, B:80:0x009e, B:82:0x00a4, B:84:0x00a8, B:88:0x006f, B:90:0x0077, B:92:0x007d, B:94:0x008a), top: B:2:0x0010, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0167 A[Catch: all -> 0x002e, Exception -> 0x0042, CancellationException -> 0x0045, TryCatch #3 {CancellationException -> 0x0045, Exception -> 0x0042, blocks: (B:18:0x003d, B:19:0x0192, B:22:0x019c, B:23:0x01a4, B:25:0x01a8, B:27:0x01b1, B:31:0x0048, B:32:0x015e, B:34:0x0161, B:36:0x0167, B:38:0x0176, B:41:0x0173, B:42:0x004d, B:43:0x014d, B:44:0x0052, B:45:0x0130, B:47:0x0136, B:50:0x0151, B:53:0x0057, B:54:0x0117, B:56:0x0123, B:61:0x0064, B:63:0x00b4, B:65:0x00c0, B:67:0x00c8, B:72:0x00f5, B:74:0x00fb, B:76:0x0105, B:79:0x0068, B:80:0x009e, B:82:0x00a4, B:84:0x00a8, B:88:0x006f, B:90:0x0077, B:92:0x007d, B:94:0x008a), top: B:2:0x0010, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0173 A[Catch: all -> 0x002e, Exception -> 0x0042, CancellationException -> 0x0045, TryCatch #3 {CancellationException -> 0x0045, Exception -> 0x0042, blocks: (B:18:0x003d, B:19:0x0192, B:22:0x019c, B:23:0x01a4, B:25:0x01a8, B:27:0x01b1, B:31:0x0048, B:32:0x015e, B:34:0x0161, B:36:0x0167, B:38:0x0176, B:41:0x0173, B:42:0x004d, B:43:0x014d, B:44:0x0052, B:45:0x0130, B:47:0x0136, B:50:0x0151, B:53:0x0057, B:54:0x0117, B:56:0x0123, B:61:0x0064, B:63:0x00b4, B:65:0x00c0, B:67:0x00c8, B:72:0x00f5, B:74:0x00fb, B:76:0x0105, B:79:0x0068, B:80:0x009e, B:82:0x00a4, B:84:0x00a8, B:88:0x006f, B:90:0x0077, B:92:0x007d, B:94:0x008a), top: B:2:0x0010, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0136 A[Catch: all -> 0x002e, Exception -> 0x0042, CancellationException -> 0x0045, TryCatch #3 {CancellationException -> 0x0045, Exception -> 0x0042, blocks: (B:18:0x003d, B:19:0x0192, B:22:0x019c, B:23:0x01a4, B:25:0x01a8, B:27:0x01b1, B:31:0x0048, B:32:0x015e, B:34:0x0161, B:36:0x0167, B:38:0x0176, B:41:0x0173, B:42:0x004d, B:43:0x014d, B:44:0x0052, B:45:0x0130, B:47:0x0136, B:50:0x0151, B:53:0x0057, B:54:0x0117, B:56:0x0123, B:61:0x0064, B:63:0x00b4, B:65:0x00c0, B:67:0x00c8, B:72:0x00f5, B:74:0x00fb, B:76:0x0105, B:79:0x0068, B:80:0x009e, B:82:0x00a4, B:84:0x00a8, B:88:0x006f, B:90:0x0077, B:92:0x007d, B:94:0x008a), top: B:2:0x0010, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0151 A[Catch: all -> 0x002e, Exception -> 0x0042, CancellationException -> 0x0045, TryCatch #3 {CancellationException -> 0x0045, Exception -> 0x0042, blocks: (B:18:0x003d, B:19:0x0192, B:22:0x019c, B:23:0x01a4, B:25:0x01a8, B:27:0x01b1, B:31:0x0048, B:32:0x015e, B:34:0x0161, B:36:0x0167, B:38:0x0176, B:41:0x0173, B:42:0x004d, B:43:0x014d, B:44:0x0052, B:45:0x0130, B:47:0x0136, B:50:0x0151, B:53:0x0057, B:54:0x0117, B:56:0x0123, B:61:0x0064, B:63:0x00b4, B:65:0x00c0, B:67:0x00c8, B:72:0x00f5, B:74:0x00fb, B:76:0x0105, B:79:0x0068, B:80:0x009e, B:82:0x00a4, B:84:0x00a8, B:88:0x006f, B:90:0x0077, B:92:0x007d, B:94:0x008a), top: B:2:0x0010, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0123 A[Catch: all -> 0x002e, Exception -> 0x0042, CancellationException -> 0x0045, TryCatch #3 {CancellationException -> 0x0045, Exception -> 0x0042, blocks: (B:18:0x003d, B:19:0x0192, B:22:0x019c, B:23:0x01a4, B:25:0x01a8, B:27:0x01b1, B:31:0x0048, B:32:0x015e, B:34:0x0161, B:36:0x0167, B:38:0x0176, B:41:0x0173, B:42:0x004d, B:43:0x014d, B:44:0x0052, B:45:0x0130, B:47:0x0136, B:50:0x0151, B:53:0x0057, B:54:0x0117, B:56:0x0123, B:61:0x0064, B:63:0x00b4, B:65:0x00c0, B:67:0x00c8, B:72:0x00f5, B:74:0x00fb, B:76:0x0105, B:79:0x0068, B:80:0x009e, B:82:0x00a4, B:84:0x00a8, B:88:0x006f, B:90:0x0077, B:92:0x007d, B:94:0x008a), top: B:2:0x0010, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00fb A[Catch: all -> 0x002e, Exception -> 0x0042, CancellationException -> 0x0045, TryCatch #3 {CancellationException -> 0x0045, Exception -> 0x0042, blocks: (B:18:0x003d, B:19:0x0192, B:22:0x019c, B:23:0x01a4, B:25:0x01a8, B:27:0x01b1, B:31:0x0048, B:32:0x015e, B:34:0x0161, B:36:0x0167, B:38:0x0176, B:41:0x0173, B:42:0x004d, B:43:0x014d, B:44:0x0052, B:45:0x0130, B:47:0x0136, B:50:0x0151, B:53:0x0057, B:54:0x0117, B:56:0x0123, B:61:0x0064, B:63:0x00b4, B:65:0x00c0, B:67:0x00c8, B:72:0x00f5, B:74:0x00fb, B:76:0x0105, B:79:0x0068, B:80:0x009e, B:82:0x00a4, B:84:0x00a8, B:88:0x006f, B:90:0x0077, B:92:0x007d, B:94:0x008a), top: B:2:0x0010, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00a4 A[Catch: all -> 0x002e, Exception -> 0x0042, CancellationException -> 0x0045, TryCatch #3 {CancellationException -> 0x0045, Exception -> 0x0042, blocks: (B:18:0x003d, B:19:0x0192, B:22:0x019c, B:23:0x01a4, B:25:0x01a8, B:27:0x01b1, B:31:0x0048, B:32:0x015e, B:34:0x0161, B:36:0x0167, B:38:0x0176, B:41:0x0173, B:42:0x004d, B:43:0x014d, B:44:0x0052, B:45:0x0130, B:47:0x0136, B:50:0x0151, B:53:0x0057, B:54:0x0117, B:56:0x0123, B:61:0x0064, B:63:0x00b4, B:65:0x00c0, B:67:0x00c8, B:72:0x00f5, B:74:0x00fb, B:76:0x0105, B:79:0x0068, B:80:0x009e, B:82:0x00a4, B:84:0x00a8, B:88:0x006f, B:90:0x0077, B:92:0x007d, B:94:0x008a), top: B:2:0x0010, outer: #2 }] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C9199W7 c9199w7;
        EnumC9062H4 enumC9062H4;
        C9199W7 c9199w72;
        C9199W7 c9199w73;
        List m15331b;
        C8383e c8383e;
        C9104M1 c9104m1;
        boolean m15199b;
        EnumC9062H4 enumC9062H42;
        InterfaceC2723j m7874R;
        C9122O1 c9122o1;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f38446s;
        C0900B c0900b = C0900B.f3255a;
        boolean z8 = this.f38448u;
        int i9 = this.f38449v;
        C9193W1 c9193w1 = this.f38447t;
        try {
            try {
            } catch (CancellationException e3) {
                throw e3;
            } catch (Exception e8) {
                C10363e c10363e = AbstractC7655P.f31475a;
                C8383e c8383e2 = AbstractC10217o.f43607a;
                C9113N1 c9113n1 = new C9113N1(c9193w1, e8, null);
                this.f38444q = null;
                this.f38445r = null;
                this.f38446s = 10;
            }
        } catch (Throwable th) {
            C7628B0 c7628b0 = C7628B0.f31440n;
            C10363e c10363e2 = AbstractC7655P.f31475a;
            C8383e c8383e3 = AbstractC10217o.f43607a;
            c7628b0.getClass();
            InterfaceC2723j m7874R2 = AbstractC4759u.m7874R(c7628b0, c8383e3);
            C9122O1 c9122o12 = new C9122O1(i9, c9193w1, null);
            this.f38444q = th;
            this.f38445r = null;
            this.f38446s = 12;
            if (AbstractC7635F.m13216H(m7874R2, c9122o12, this) != enumC2975a) {
                throw th;
            }
        }
        switch (i8) {
            case 0:
                AbstractC4759u.m7881Y(obj);
                if (c9193w1.f38727a.m15199b() && c9193w1.m15347o() == null) {
                    Context context = c9193w1.f38728b;
                    AbstractC5444k.m9027g(context, "access$getAppContext$p(...)");
                    C9199W7 m15189t = AbstractC9053G4.m15189t(context, c9193w1.f38727a);
                    if (m15189t != null) {
                        C10363e c10363e3 = AbstractC7655P.f31475a;
                        C8383e c8383e4 = AbstractC10217o.f43607a;
                        C9095L1 c9095l1 = new C9095L1(c9193w1, m15189t, null);
                        this.f38446s = 1;
                        if (AbstractC7635F.m13216H(c8383e4, c9095l1, this) == enumC2975a) {
                        }
                    }
                }
                if (c9193w1.f38727a == EnumC9062H4.f37942w) {
                    C7636F0 c7636f0 = c9193w1.f38735i;
                    if (c7636f0 != null) {
                        this.f38446s = 2;
                        if (c7636f0.mo13201F(this) == enumC2975a) {
                        }
                    }
                    if (!z8 && !c9193w1.m15346n().isEmpty() && c9193w1.f38737k > 0 && SystemClock.elapsedRealtime() - c9193w1.f38737k < 900000) {
                        C7628B0 c7628b02 = C7628B0.f31440n;
                        C10363e c10363e4 = AbstractC7655P.f31475a;
                        C8383e c8383e5 = AbstractC10217o.f43607a;
                        c7628b02.getClass();
                        InterfaceC2723j m7874R3 = AbstractC4759u.m7874R(c7628b02, c8383e5);
                        C9122O1 c9122o13 = new C9122O1(i9, c9193w1, null);
                        this.f38444q = c0900b;
                        this.f38446s = 3;
                        return AbstractC7635F.m13216H(m7874R3, c9122o13, this) != enumC2975a ? enumC2975a : c0900b;
                    }
                }
                if (c9193w1.f38727a == EnumC9062H4.f37942w && c9193w1.m15346n().isEmpty()) {
                    C9278f0 c9278f0 = C9278f0.f39110a;
                    this.f38446s = 4;
                    obj = AbstractC7635F.m13230k(new C9218Z(2, null), this);
                    if (obj == enumC2975a) {
                    }
                    c9199w7 = (C9199W7) obj;
                    if (!c9199w7.f38779e.isEmpty()) {
                        List list = c9199w7.f38779e;
                        this.f38446s = 5;
                        if (C9193W1.m15332c(c9193w1, list, this) == enumC2975a) {
                        }
                    }
                }
                enumC9062H4 = c9193w1.f38727a;
                if (enumC9062H4 == EnumC9062H4.f37944y) {
                    C9466z1 c9466z1 = C9466z1.f39967a;
                    C9140Q1 c9140q1 = new C9140Q1(c9193w1, null);
                    this.f38446s = 6;
                    obj = AbstractC7635F.m13212D(new C9329k1(enumC9062H4, c9140q1, null), this);
                    if (obj == enumC2975a) {
                    }
                    c9199w72 = (C9199W7) obj;
                    c9199w73 = c9199w72;
                    m15331b = c9193w1.f38727a != EnumC9062H4.f37942w ? C9193W1.m15331b(c9193w1, c9193w1.m15346n(), c9199w73.f38779e) : c9199w73.f38779e;
                    C10363e c10363e5 = AbstractC7655P.f31475a;
                    c8383e = AbstractC10217o.f43607a;
                    c9104m1 = new C9104M1(c9193w1, m15331b, c9199w73, null);
                    this.f38444q = c9199w73;
                    this.f38445r = m15331b;
                    this.f38446s = 8;
                    if (AbstractC7635F.m13216H(c8383e, c9104m1, this) == enumC2975a) {
                    }
                    m15199b = c9193w1.f38727a.m15199b();
                    enumC9062H42 = c9193w1.f38727a;
                    if (m15199b) {
                        Context context2 = c9193w1.f38728b;
                        AbstractC5444k.m9027g(context2, "access$getAppContext$p(...)");
                        AbstractC9053G4.m15195z(context2, enumC9062H42, c9199w73);
                    }
                    if (enumC9062H42 == EnumC9062H4.f37942w && !m15331b.isEmpty()) {
                        c9193w1.f38737k = SystemClock.elapsedRealtime();
                        C9193W1.m15334e(c9193w1, m15331b);
                        C9193W1.m15333d(c9193w1, m15331b);
                    }
                    C7628B0 c7628b03 = C7628B0.f31440n;
                    C10363e c10363e6 = AbstractC7655P.f31475a;
                    C8383e c8383e6 = AbstractC10217o.f43607a;
                    c7628b03.getClass();
                    m7874R = AbstractC4759u.m7874R(c7628b03, c8383e6);
                    c9122o1 = new C9122O1(i9, c9193w1, null);
                    this.f38444q = null;
                    this.f38445r = null;
                    this.f38446s = 9;
                    if (AbstractC7635F.m13216H(m7874R, c9122o1, this) == enumC2975a) {
                    }
                } else {
                    C9256c8 c9256c8 = C9256c8.f39014a;
                    this.f38446s = 7;
                    obj = c9256c8.m15403g(enumC9062H4, z8, this);
                    if (obj == enumC2975a) {
                    }
                    c9199w72 = (C9199W7) obj;
                    c9199w73 = c9199w72;
                    m15331b = c9193w1.f38727a != EnumC9062H4.f37942w ? C9193W1.m15331b(c9193w1, c9193w1.m15346n(), c9199w73.f38779e) : c9199w73.f38779e;
                    C10363e c10363e52 = AbstractC7655P.f31475a;
                    c8383e = AbstractC10217o.f43607a;
                    c9104m1 = new C9104M1(c9193w1, m15331b, c9199w73, null);
                    this.f38444q = c9199w73;
                    this.f38445r = m15331b;
                    this.f38446s = 8;
                    if (AbstractC7635F.m13216H(c8383e, c9104m1, this) == enumC2975a) {
                    }
                    m15199b = c9193w1.f38727a.m15199b();
                    enumC9062H42 = c9193w1.f38727a;
                    if (m15199b) {
                    }
                    if (enumC9062H42 == EnumC9062H4.f37942w) {
                        c9193w1.f38737k = SystemClock.elapsedRealtime();
                        C9193W1.m15334e(c9193w1, m15331b);
                        C9193W1.m15333d(c9193w1, m15331b);
                    }
                    C7628B0 c7628b032 = C7628B0.f31440n;
                    C10363e c10363e62 = AbstractC7655P.f31475a;
                    C8383e c8383e62 = AbstractC10217o.f43607a;
                    c7628b032.getClass();
                    m7874R = AbstractC4759u.m7874R(c7628b032, c8383e62);
                    c9122o1 = new C9122O1(i9, c9193w1, null);
                    this.f38444q = null;
                    this.f38445r = null;
                    this.f38446s = 9;
                    if (AbstractC7635F.m13216H(m7874R, c9122o1, this) == enumC2975a) {
                    }
                }
            case 1:
                AbstractC4759u.m7881Y(obj);
                if (c9193w1.f38727a == EnumC9062H4.f37942w) {
                }
                if (c9193w1.f38727a == EnumC9062H4.f37942w) {
                    C9278f0 c9278f02 = C9278f0.f39110a;
                    this.f38446s = 4;
                    obj = AbstractC7635F.m13230k(new C9218Z(2, null), this);
                    if (obj == enumC2975a) {
                    }
                    c9199w7 = (C9199W7) obj;
                    if (!c9199w7.f38779e.isEmpty()) {
                    }
                    break;
                }
                enumC9062H4 = c9193w1.f38727a;
                if (enumC9062H4 == EnumC9062H4.f37944y) {
                }
            case 2:
                AbstractC4759u.m7881Y(obj);
                if (!z8) {
                    C7628B0 c7628b022 = C7628B0.f31440n;
                    C10363e c10363e42 = AbstractC7655P.f31475a;
                    C8383e c8383e52 = AbstractC10217o.f43607a;
                    c7628b022.getClass();
                    InterfaceC2723j m7874R32 = AbstractC4759u.m7874R(c7628b022, c8383e52);
                    C9122O1 c9122o132 = new C9122O1(i9, c9193w1, null);
                    this.f38444q = c0900b;
                    this.f38446s = 3;
                    if (AbstractC7635F.m13216H(m7874R32, c9122o132, this) != enumC2975a) {
                    }
                    break;
                }
                if (c9193w1.f38727a == EnumC9062H4.f37942w) {
                }
                enumC9062H4 = c9193w1.f38727a;
                if (enumC9062H4 == EnumC9062H4.f37944y) {
                }
            case 3:
                C0900B c0900b2 = (C0900B) this.f38444q;
                AbstractC4759u.m7881Y(obj);
                return c0900b2;
            case 4:
                AbstractC4759u.m7881Y(obj);
                c9199w7 = (C9199W7) obj;
                if (!c9199w7.f38779e.isEmpty()) {
                }
                enumC9062H4 = c9193w1.f38727a;
                if (enumC9062H4 == EnumC9062H4.f37944y) {
                }
            case 5:
                AbstractC4759u.m7881Y(obj);
                enumC9062H4 = c9193w1.f38727a;
                if (enumC9062H4 == EnumC9062H4.f37944y) {
                }
            case 6:
                AbstractC4759u.m7881Y(obj);
                c9199w72 = (C9199W7) obj;
                c9199w73 = c9199w72;
                m15331b = c9193w1.f38727a != EnumC9062H4.f37942w ? C9193W1.m15331b(c9193w1, c9193w1.m15346n(), c9199w73.f38779e) : c9199w73.f38779e;
                C10363e c10363e522 = AbstractC7655P.f31475a;
                c8383e = AbstractC10217o.f43607a;
                c9104m1 = new C9104M1(c9193w1, m15331b, c9199w73, null);
                this.f38444q = c9199w73;
                this.f38445r = m15331b;
                this.f38446s = 8;
                if (AbstractC7635F.m13216H(c8383e, c9104m1, this) == enumC2975a) {
                }
                m15199b = c9193w1.f38727a.m15199b();
                enumC9062H42 = c9193w1.f38727a;
                if (m15199b) {
                }
                if (enumC9062H42 == EnumC9062H4.f37942w) {
                }
                C7628B0 c7628b0322 = C7628B0.f31440n;
                C10363e c10363e622 = AbstractC7655P.f31475a;
                C8383e c8383e622 = AbstractC10217o.f43607a;
                c7628b0322.getClass();
                m7874R = AbstractC4759u.m7874R(c7628b0322, c8383e622);
                c9122o1 = new C9122O1(i9, c9193w1, null);
                this.f38444q = null;
                this.f38445r = null;
                this.f38446s = 9;
                if (AbstractC7635F.m13216H(m7874R, c9122o1, this) == enumC2975a) {
                }
                break;
            case 7:
                AbstractC4759u.m7881Y(obj);
                c9199w72 = (C9199W7) obj;
                c9199w73 = c9199w72;
                m15331b = c9193w1.f38727a != EnumC9062H4.f37942w ? C9193W1.m15331b(c9193w1, c9193w1.m15346n(), c9199w73.f38779e) : c9199w73.f38779e;
                C10363e c10363e5222 = AbstractC7655P.f31475a;
                c8383e = AbstractC10217o.f43607a;
                c9104m1 = new C9104M1(c9193w1, m15331b, c9199w73, null);
                this.f38444q = c9199w73;
                this.f38445r = m15331b;
                this.f38446s = 8;
                if (AbstractC7635F.m13216H(c8383e, c9104m1, this) == enumC2975a) {
                }
                m15199b = c9193w1.f38727a.m15199b();
                enumC9062H42 = c9193w1.f38727a;
                if (m15199b) {
                }
                if (enumC9062H42 == EnumC9062H4.f37942w) {
                }
                C7628B0 c7628b03222 = C7628B0.f31440n;
                C10363e c10363e6222 = AbstractC7655P.f31475a;
                C8383e c8383e6222 = AbstractC10217o.f43607a;
                c7628b03222.getClass();
                m7874R = AbstractC4759u.m7874R(c7628b03222, c8383e6222);
                c9122o1 = new C9122O1(i9, c9193w1, null);
                this.f38444q = null;
                this.f38445r = null;
                this.f38446s = 9;
                if (AbstractC7635F.m13216H(m7874R, c9122o1, this) == enumC2975a) {
                }
                break;
            case 8:
                m15331b = this.f38445r;
                c9199w73 = (C9199W7) this.f38444q;
                AbstractC4759u.m7881Y(obj);
                m15199b = c9193w1.f38727a.m15199b();
                enumC9062H42 = c9193w1.f38727a;
                if (m15199b) {
                }
                if (enumC9062H42 == EnumC9062H4.f37942w) {
                }
                C7628B0 c7628b032222 = C7628B0.f31440n;
                C10363e c10363e62222 = AbstractC7655P.f31475a;
                C8383e c8383e62222 = AbstractC10217o.f43607a;
                c7628b032222.getClass();
                m7874R = AbstractC4759u.m7874R(c7628b032222, c8383e62222);
                c9122o1 = new C9122O1(i9, c9193w1, null);
                this.f38444q = null;
                this.f38445r = null;
                this.f38446s = 9;
                if (AbstractC7635F.m13216H(m7874R, c9122o1, this) == enumC2975a) {
                }
                break;
            case 9:
                AbstractC4759u.m7881Y(obj);
                return c0900b;
            case 10:
                AbstractC4759u.m7881Y(obj);
                C7628B0 c7628b04 = C7628B0.f31440n;
                C10363e c10363e7 = AbstractC7655P.f31475a;
                C8383e c8383e7 = AbstractC10217o.f43607a;
                c7628b04.getClass();
                InterfaceC2723j m7874R4 = AbstractC4759u.m7874R(c7628b04, c8383e7);
                C9122O1 c9122o14 = new C9122O1(i9, c9193w1, null);
                this.f38446s = 11;
                if (AbstractC7635F.m13216H(m7874R4, c9122o14, this) == enumC2975a) {
                }
                break;
            case 11:
                AbstractC4759u.m7881Y(obj);
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                Throwable th2 = (Throwable) this.f38444q;
                AbstractC4759u.m7881Y(obj);
                throw th2;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
