package p219Z4;

import android.content.Context;
import android.os.Build;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import p015B6.C0367e;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1149r;
import p050F6.C1119A;
import p057G4.C1266Y;
import p093K6.InterfaceC2717d;
import p095L.C2770w;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p117N4.EnumC3170a;
import p140Q3.AbstractC3656a;
import p174U3.AbstractC4759u;
import p176U5.AbstractC4802a;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p195W6.C5457x;
import p266e7.AbstractC7049p;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.C7628B0;
import p293h7.C7648L0;
import p293h7.InterfaceC7631D;
import p322k7.C9528m0;
import p357o7.ExecutorC10362d;
import p446z4.C12447k;

/* renamed from: Z4.T */
/* loaded from: classes3.dex */
public final class C5815T extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public Object f22950q;

    /* renamed from: r */
    public int f22951r;

    /* renamed from: s */
    public final /* synthetic */ C5816U f22952s;

    /* renamed from: t */
    public final /* synthetic */ Context f22953t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5815T(C5816U c5816u, Context context, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f22952s = c5816u;
        this.f22953t = context;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5815T) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C5815T(this.f22952s, this.f22953t, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x015b, code lost:
    
        if (p293h7.AbstractC7635F.m13216H(r15, r0, r14) != r1) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x01b7, code lost:
    
        if (p293h7.AbstractC7635F.m13216H(r15, r0, r14) == r1) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0185, code lost:
    
        if (p293h7.AbstractC7635F.m13216H(r15, r0, r14) != r1) goto L78;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x01d0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c2 A[Catch: all -> 0x002c, Exception -> 0x0030, CancellationException -> 0x0034, TRY_LEAVE, TryCatch #4 {CancellationException -> 0x0034, Exception -> 0x0030, blocks: (B:13:0x0027, B:14:0x0122, B:15:0x0124, B:16:0x012d, B:17:0x0133, B:18:0x013d, B:19:0x0142, B:25:0x003c, B:26:0x007f, B:27:0x00a3, B:28:0x00a7, B:29:0x00bc, B:31:0x00c2, B:32:0x00c8, B:33:0x00ca, B:34:0x00cc, B:35:0x00ce, B:37:0x00fa, B:38:0x00fc, B:39:0x0105, B:40:0x0107, B:41:0x010a, B:43:0x0119, B:54:0x006b, B:55:0x006d), top: B:2:0x000a, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:62:? A[RETURN, SYNTHETIC] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C7628B0 c7628b0;
        C5813Q c5813q;
        C1266Y c1266y;
        C5812P c5812p;
        C5457x c5457x;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f22951r;
        C5816U c5816u = this.f22952s;
        try {
            try {
                try {
                } catch (Throwable th) {
                    th = th;
                    c7628b0 = C7628B0.f31440n;
                    c5813q = new C5813Q(c5816u, null);
                    this.f22950q = th;
                    this.f22951r = 6;
                    if (AbstractC7635F.m13216H(c7628b0, c5813q, this) != enumC2975a) {
                        return enumC2975a;
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                c7628b0 = C7628B0.f31440n;
                c5813q = new C5813Q(c5816u, null);
                this.f22950q = th;
                this.f22951r = 6;
                if (AbstractC7635F.m13216H(c7628b0, c5813q, this) != enumC2975a) {
                }
            }
        } catch (CancellationException e3) {
            if (!(e3 instanceof C7648L0)) {
                throw e3;
            }
            C9528m0 c9528m0 = c5816u.f22954b;
            C5801E c5801e = new C5801E(AbstractC3656a.m6791P(EnumC3170a.f11395S0, new Object[0], "No phone connected before the pairing window closed. Start again when you're ready.", null, null, 12));
            c9528m0.getClass();
            c9528m0.m15773k(null, c5801e);
            C7628B0 c7628b02 = C7628B0.f31440n;
            C5813Q c5813q2 = new C5813Q(c5816u, null);
            this.f22950q = null;
            this.f22951r = 4;
        } catch (Exception e8) {
            C9528m0 c9528m02 = c5816u.f22954b;
            C5801E c5801e2 = new C5801E(AbstractC3656a.m6793R(e8, EnumC3170a.f11397T0, new Object[0], C1119A.f3913m));
            c9528m02.getClass();
            c9528m02.m15773k(null, c5801e2);
            C7628B0 c7628b03 = C7628B0.f31440n;
            C5813Q c5813q3 = new C5813Q(c5816u, null);
            this.f22950q = null;
            this.f22951r = 5;
        }
        switch (i8) {
            case 0:
                AbstractC4759u.m7881Y(obj);
                c5816u.getClass();
                String str = Build.MODEL;
                if (str == null) {
                    str = "";
                }
                if (AbstractC7049p.m12354c1(str)) {
                    str = "this television";
                }
                c1266y = new C1266Y(str, new C0367e(0, C12447k.f52458a, C12447k.class, "newPkceVerifier", "newPkceVerifier()Ljava/lang/String;", 0, 11));
                c5816u.f22957e = c1266y;
                ExecutorC10362d executorC10362d = AbstractC7655P.f31476b;
                C5814S c5814s = new C5814S(c1266y, null);
                this.f22950q = c1266y;
                this.f22951r = 1;
                obj = AbstractC7635F.m13216H(executorC10362d, c5814s, this);
                if (obj == enumC2975a) {
                    return enumC2975a;
                }
                int intValue = ((Number) obj).intValue();
                Context context = this.f22953t;
                AbstractC5444k.m9025e(context);
                C2770w c2770w = new C2770w(context, 7);
                c2770w.m5041F(intValue, C5816U.m9616f(c5816u), AbstractC1130L.m2244W("anilist", "mal"));
                c5816u.f22958f = c2770w;
                C9528m0 c9528m03 = c5816u.f22954b;
                List<C0911j> m7953x = AbstractC4802a.m7953x();
                ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(m7953x, 10));
                for (C0911j c0911j : m7953x) {
                    String str2 = (String) c0911j.f3268m;
                    arrayList.add(((String) c0911j.f3269n) + ":" + intValue + "  (" + str2 + ")");
                }
                C5805I c5805i = new C5805I(intValue, arrayList);
                c9528m03.getClass();
                c9528m03.m15773k(null, c5805i);
                C5457x c5457x2 = new C5457x();
                c5457x2.f22113m = "";
                c5812p = new C5812P(c1266y, c5816u, c5457x2, null);
                this.f22950q = c5457x2;
                this.f22951r = 2;
                if (AbstractC7635F.m13217I(600000L, c5812p, this) != enumC2975a) {
                    return enumC2975a;
                }
                c5457x = c5457x2;
                C9528m0 c9528m04 = c5816u.f22954b;
                C5802F c5802f = new C5802F((String) c5457x.f22113m);
                c9528m04.getClass();
                c9528m04.m15773k(null, c5802f);
                C3057n0.m5402f(C3057n0.f11008a, "pairing", "pairing.linked", AbstractC1125G.m2225d0(new C0911j("service", c5457x.f22113m)), 8);
                C7628B0 c7628b04 = C7628B0.f31440n;
                C5813Q c5813q4 = new C5813Q(c5816u, null);
                this.f22950q = null;
                this.f22951r = 3;
                break;
            case 1:
                c1266y = (C1266Y) this.f22950q;
                AbstractC4759u.m7881Y(obj);
                int intValue2 = ((Number) obj).intValue();
                Context context2 = this.f22953t;
                AbstractC5444k.m9025e(context2);
                C2770w c2770w2 = new C2770w(context2, 7);
                c2770w2.m5041F(intValue2, C5816U.m9616f(c5816u), AbstractC1130L.m2244W("anilist", "mal"));
                c5816u.f22958f = c2770w2;
                C9528m0 c9528m032 = c5816u.f22954b;
                List<C0911j> m7953x2 = AbstractC4802a.m7953x();
                ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(m7953x2, 10));
                while (r7.hasNext()) {
                }
                C5805I c5805i2 = new C5805I(intValue2, arrayList2);
                c9528m032.getClass();
                c9528m032.m15773k(null, c5805i2);
                C5457x c5457x22 = new C5457x();
                c5457x22.f22113m = "";
                c5812p = new C5812P(c1266y, c5816u, c5457x22, null);
                this.f22950q = c5457x22;
                this.f22951r = 2;
                if (AbstractC7635F.m13217I(600000L, c5812p, this) != enumC2975a) {
                }
                break;
            case 2:
                c5457x = (C5457x) this.f22950q;
                AbstractC4759u.m7881Y(obj);
                C9528m0 c9528m042 = c5816u.f22954b;
                C5802F c5802f2 = new C5802F((String) c5457x.f22113m);
                c9528m042.getClass();
                c9528m042.m15773k(null, c5802f2);
                C3057n0.m5402f(C3057n0.f11008a, "pairing", "pairing.linked", AbstractC1125G.m2225d0(new C0911j("service", c5457x.f22113m)), 8);
                C7628B0 c7628b042 = C7628B0.f31440n;
                C5813Q c5813q42 = new C5813Q(c5816u, null);
                this.f22950q = null;
                this.f22951r = 3;
                break;
            case 3:
            case 4:
            case 5:
                AbstractC4759u.m7881Y(obj);
                return C0900B.f3255a;
            case 6:
                Throwable th3 = (Throwable) this.f22950q;
                AbstractC4759u.m7881Y(obj);
                throw th3;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
