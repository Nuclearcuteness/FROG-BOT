package p300i5;

import java.util.ArrayList;
import org.chromium.net.UrlRequest;
import p041E6.C0900B;
import p058G5.AbstractC1302e;
import p085J7.AbstractC1965l;
import p129P.AbstractC3487a;
import p162T.AbstractC4237E3;
import p162T.AbstractC4239F0;
import p169T7.AbstractC4587d;
import p174U3.AbstractC4759u;
import p176U5.AbstractC4802a;
import p181V1.AbstractC4881d;
import p186V6.InterfaceC5044e;
import p188W.C5144k0;
import p188W.C5155q;
import p359p0.C10525d0;
import p359p0.C10548x;
import p408v0.AbstractC11418H;
import p408v0.C11427f;
import p408v0.C11428g;
import p408v0.C11432k;
import p408v0.C11436o;
import p408v0.C11443v;
import p442z0.AbstractC12295c;

/* renamed from: i5.p */
/* loaded from: classes3.dex */
public final class C8190p implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f34978m;

    /* renamed from: n */
    public static final C8190p f34965n = new C8190p(0);

    /* renamed from: o */
    public static final C8190p f34966o = new C8190p(1);

    /* renamed from: p */
    public static final C8190p f34967p = new C8190p(2);

    /* renamed from: q */
    public static final C8190p f34968q = new C8190p(3);

    /* renamed from: r */
    public static final C8190p f34969r = new C8190p(4);

    /* renamed from: s */
    public static final C8190p f34970s = new C8190p(5);

    /* renamed from: t */
    public static final C8190p f34971t = new C8190p(6);

    /* renamed from: u */
    public static final C8190p f34972u = new C8190p(7);

    /* renamed from: v */
    public static final C8190p f34973v = new C8190p(8);

    /* renamed from: w */
    public static final C8190p f34974w = new C8190p(9);

    /* renamed from: x */
    public static final C8190p f34975x = new C8190p(10);

    /* renamed from: y */
    public static final C8190p f34976y = new C8190p(11);

    /* renamed from: z */
    public static final C8190p f34977z = new C8190p(12);

    /* renamed from: A */
    public static final C8190p f34961A = new C8190p(13);

    /* renamed from: B */
    public static final C8190p f34962B = new C8190p(14);

    /* renamed from: C */
    public static final C8190p f34963C = new C8190p(15);

    /* renamed from: D */
    public static final C8190p f34964D = new C8190p(16);

    public /* synthetic */ C8190p(int i8) {
        this.f34978m = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C0900B c0900b = C0900B.f3255a;
        switch (this.f34978m) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
                    c5155q.m8500S();
                    break;
                }
                break;
            case 1:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q2.m8487E()) {
                    AbstractC4237E3.m7395b("Codes: en, es, fr", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q2, 6, 0, 131070);
                    break;
                } else {
                    c5155q2.m8500S();
                    break;
                }
                break;
            case 2:
                C5155q c5155q3 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q3.m8487E()) {
                    AbstractC4237E3.m7395b("Anime or movie title", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q3, 6, 0, 131070);
                    break;
                } else {
                    c5155q3.m8500S();
                    break;
                }
            case 3:
                C5155q c5155q4 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q4.m8487E()) {
                    AbstractC4237E3.m7395b("Episode", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q4, 6, 0, 131070);
                    break;
                } else {
                    c5155q4.m8500S();
                    break;
                }
            case 4:
                C5155q c5155q5 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q5.m8487E()) {
                    AbstractC4237E3.m7395b("Season", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q5, 6, 0, 131070);
                    break;
                } else {
                    c5155q5.m8500S();
                    break;
                }
            case 5:
                C5155q c5155q6 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q6.m8487E()) {
                    AbstractC4237E3.m7395b("Languages", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q6, 6, 0, 131070);
                    break;
                } else {
                    c5155q6.m8500S();
                    break;
                }
                break;
            case 6:
                C5155q c5155q7 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q7.m8487E()) {
                    c5155q7.m8500S();
                    break;
                }
                break;
            case 7:
                C5155q c5155q8 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q8.m8487E()) {
                    AbstractC4237E3.m7395b("Any", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q8, 6, 0, 131070);
                    break;
                } else {
                    c5155q8.m8500S();
                    break;
                }
            case 8:
                C5155q c5155q9 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q9.m8487E()) {
                    AbstractC4239F0.m7398b(AbstractC4587d.m7658t(), null, null, 0L, c5155q9, 48, 12);
                    break;
                } else {
                    c5155q9.m8500S();
                    break;
                }
            case 9:
                C5155q c5155q10 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q10.m8487E()) {
                    C11428g c11428g = AbstractC7972S3.f33316d;
                    if (c11428g == null) {
                        C11427f c11427f = new C11427f("Filled.Dns", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i8 = AbstractC11418H.f48460a;
                        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
                        C5144k0 c5144k0 = new C5144k0(3);
                        c5144k0.m8413q(20.0f, 13.0f);
                        c5144k0.m8409m(4.0f);
                        c5144k0.m8407k(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
                        c5144k0.m8421y(6.0f);
                        c5144k0.m8407k(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
                        c5144k0.m8410n(16.0f);
                        c5144k0.m8407k(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
                        c5144k0.m8421y(-6.0f);
                        c5144k0.m8407k(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
                        c5144k0.m8405i();
                        c5144k0.m8413q(7.0f, 19.0f);
                        c5144k0.m8407k(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
                        c5144k0.m8415s(0.9f, -2.0f, 2.0f, -2.0f);
                        c5144k0.m8415s(2.0f, 0.9f, 2.0f, 2.0f);
                        c5144k0.m8415s(-0.9f, 2.0f, -2.0f, 2.0f);
                        c5144k0.m8405i();
                        c5144k0.m8413q(20.0f, 3.0f);
                        c5144k0.m8409m(4.0f);
                        c5144k0.m8407k(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
                        c5144k0.m8421y(6.0f);
                        c5144k0.m8407k(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
                        c5144k0.m8410n(16.0f);
                        c5144k0.m8407k(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
                        c5144k0.m8420x(4.0f);
                        c5144k0.m8407k(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
                        c5144k0.m8405i();
                        c5144k0.m8413q(7.0f, 9.0f);
                        c5144k0.m8407k(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
                        c5144k0.m8415s(0.9f, -2.0f, 2.0f, -2.0f);
                        c5144k0.m8415s(2.0f, 0.9f, 2.0f, 2.0f);
                        c5144k0.m8415s(-0.9f, 2.0f, -2.0f, 2.0f);
                        c5144k0.m8405i();
                        C11427f.m18650a(c11427f, c5144k0.f20693a, 0, c10525d0);
                        c11428g = c11427f.m18651b();
                        AbstractC7972S3.f33316d = c11428g;
                    }
                    AbstractC4239F0.m7398b(c11428g, null, null, 0L, c5155q10, 48, 12);
                    break;
                } else {
                    c5155q10.m8500S();
                    break;
                }
            case 10:
                C5155q c5155q11 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q11.m8487E()) {
                    AbstractC4239F0.m7398b(AbstractC4759u.m7868J(), null, null, 0L, c5155q11, 48, 12);
                    break;
                } else {
                    c5155q11.m8500S();
                    break;
                }
                break;
            case 11:
                C5155q c5155q12 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q12.m8487E()) {
                    AbstractC4239F0.m7398b(AbstractC4802a.m7949t(), null, null, 0L, c5155q12, 48, 12);
                    break;
                } else {
                    c5155q12.m8500S();
                    break;
                }
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                C5155q c5155q13 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q13.m8487E()) {
                    AbstractC4239F0.m7398b(AbstractC4802a.m7946q(), null, null, 0L, c5155q13, 48, 12);
                    break;
                } else {
                    c5155q13.m8500S();
                    break;
                }
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                C5155q c5155q14 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q14.m8487E()) {
                    AbstractC4239F0.m7398b(AbstractC1965l.m4100B(), null, null, 0L, c5155q14, 48, 12);
                    break;
                } else {
                    c5155q14.m8500S();
                    break;
                }
                break;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                C5155q c5155q15 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q15.m8487E()) {
                    AbstractC4239F0.m7398b(AbstractC4881d.m8120z(), null, null, 0L, c5155q15, 48, 12);
                    break;
                } else {
                    c5155q15.m8500S();
                    break;
                }
                break;
            case AbstractC12295c.f51960e /* 15 */:
                C5155q c5155q16 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q16.m8487E()) {
                    AbstractC4239F0.m7398b(AbstractC3487a.m6313R(), null, null, 0L, c5155q16, 48, 12);
                    break;
                } else {
                    c5155q16.m8500S();
                    break;
                }
            default:
                C5155q c5155q17 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q17.m8487E()) {
                    C11428g c11428g2 = AbstractC1302e.f4465r;
                    if (c11428g2 == null) {
                        C11427f c11427f2 = new C11427f("Filled.KeyboardDoubleArrowRight", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i9 = AbstractC11418H.f48460a;
                        long j8 = C10548x.f44714b;
                        C10525d0 c10525d02 = new C10525d0(j8);
                        ArrayList arrayList = new ArrayList(32);
                        arrayList.add(new C11436o(6.41f, 6.0f));
                        arrayList.add(new C11443v(-1.41f, 1.41f));
                        arrayList.add(new C11443v(4.58f, 4.59f));
                        arrayList.add(new C11443v(-4.58f, 4.59f));
                        arrayList.add(new C11443v(1.41f, 1.41f));
                        arrayList.add(new C11443v(6.0f, -6.0f));
                        C11432k c11432k = C11432k.f48571c;
                        arrayList.add(c11432k);
                        C11427f.m18650a(c11427f2, arrayList, 0, c10525d02);
                        C10525d0 c10525d03 = new C10525d0(j8);
                        ArrayList arrayList2 = new ArrayList(32);
                        arrayList2.add(new C11436o(13.0f, 6.0f));
                        arrayList2.add(new C11443v(-1.41f, 1.41f));
                        arrayList2.add(new C11443v(4.58f, 4.59f));
                        arrayList2.add(new C11443v(-4.58f, 4.59f));
                        arrayList2.add(new C11443v(1.41f, 1.41f));
                        arrayList2.add(new C11443v(6.0f, -6.0f));
                        arrayList2.add(c11432k);
                        C11427f.m18650a(c11427f2, arrayList2, 0, c10525d03);
                        c11428g2 = c11427f2.m18651b();
                        AbstractC1302e.f4465r = c11428g2;
                    }
                    AbstractC4239F0.m7398b(c11428g2, null, null, 0L, c5155q17, 48, 12);
                    break;
                } else {
                    c5155q17.m8500S();
                    break;
                }
        }
        return c0900b;
    }
}
