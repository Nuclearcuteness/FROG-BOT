package p329l5;

import org.chromium.net.UrlRequest;
import p008B.AbstractC0203L;
import p041E6.C0900B;
import p162T.AbstractC4237E3;
import p162T.AbstractC4239F0;
import p181V1.AbstractC4881d;
import p186V6.InterfaceC5044e;
import p188W.C5144k0;
import p188W.C5155q;
import p222a.AbstractC5852a;
import p300i5.AbstractC7972S3;
import p320k5.C9180U6;
import p359p0.C10525d0;
import p359p0.C10548x;
import p408v0.AbstractC11418H;
import p408v0.C11427f;
import p408v0.C11428g;
import p442z0.AbstractC12295c;

/* renamed from: l5.Y1 */
/* loaded from: classes3.dex */
public final class C9805Y1 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f41619m;

    /* renamed from: n */
    public static final C9805Y1 f41606n = new C9805Y1(0);

    /* renamed from: o */
    public static final C9805Y1 f41607o = new C9805Y1(1);

    /* renamed from: p */
    public static final C9805Y1 f41608p = new C9805Y1(2);

    /* renamed from: q */
    public static final C9805Y1 f41609q = new C9805Y1(3);

    /* renamed from: r */
    public static final C9805Y1 f41610r = new C9805Y1(4);

    /* renamed from: s */
    public static final C9805Y1 f41611s = new C9805Y1(5);

    /* renamed from: t */
    public static final C9805Y1 f41612t = new C9805Y1(6);

    /* renamed from: u */
    public static final C9805Y1 f41613u = new C9805Y1(7);

    /* renamed from: v */
    public static final C9805Y1 f41614v = new C9805Y1(8);

    /* renamed from: w */
    public static final C9805Y1 f41615w = new C9805Y1(9);

    /* renamed from: x */
    public static final C9805Y1 f41616x = new C9805Y1(10);

    /* renamed from: y */
    public static final C9805Y1 f41617y = new C9805Y1(11);

    /* renamed from: z */
    public static final C9805Y1 f41618z = new C9805Y1(12);

    /* renamed from: A */
    public static final C9805Y1 f41594A = new C9805Y1(13);

    /* renamed from: B */
    public static final C9805Y1 f41595B = new C9805Y1(14);

    /* renamed from: C */
    public static final C9805Y1 f41596C = new C9805Y1(15);

    /* renamed from: D */
    public static final C9805Y1 f41597D = new C9805Y1(16);

    /* renamed from: E */
    public static final C9805Y1 f41598E = new C9805Y1(17);

    /* renamed from: F */
    public static final C9805Y1 f41599F = new C9805Y1(18);

    /* renamed from: G */
    public static final C9805Y1 f41600G = new C9805Y1(19);

    /* renamed from: H */
    public static final C9805Y1 f41601H = new C9805Y1(20);

    /* renamed from: I */
    public static final C9805Y1 f41602I = new C9805Y1(21);

    /* renamed from: J */
    public static final C9805Y1 f41603J = new C9805Y1(22);

    /* renamed from: K */
    public static final C9805Y1 f41604K = new C9805Y1(23);

    /* renamed from: L */
    public static final C9805Y1 f41605L = new C9805Y1(24);

    public /* synthetic */ C9805Y1(int i8) {
        this.f41619m = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C0900B c0900b = C0900B.f3255a;
        switch (this.f41619m) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q.m8487E()) {
                    AbstractC4237E3.m7395b("End of chapter", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q, 6, 0, 131070);
                    break;
                } else {
                    c5155q.m8500S();
                    break;
                }
                break;
            case 1:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                    break;
                }
                break;
            case 2:
                C5155q c5155q3 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q3.m8487E()) {
                    AbstractC4239F0.m7398b(AbstractC4881d.m8117w(), "Remove track", null, 0L, c5155q3, 48, 12);
                    break;
                } else {
                    c5155q3.m8500S();
                    break;
                }
            case 3:
                C5155q c5155q4 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q4.m8487E()) {
                    AbstractC4237E3.m7395b("Playlist name", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q4, 6, 0, 131070);
                    break;
                } else {
                    c5155q4.m8500S();
                    break;
                }
            case 4:
                C5155q c5155q5 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q5.m8487E()) {
                    AbstractC4237E3.m7395b("Edit playlist", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q5, 6, 0, 131070);
                    break;
                } else {
                    c5155q5.m8500S();
                    break;
                }
            case 5:
                C5155q c5155q6 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q6.m8487E()) {
                    AbstractC4237E3.m7395b("New playlist", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q6, 6, 0, 131070);
                    break;
                } else {
                    c5155q6.m8500S();
                    break;
                }
                break;
            case 6:
                C5155q c5155q7 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q7.m8487E()) {
                    AbstractC4237E3.m7395b("Add to playlist", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q7, 6, 0, 131070);
                    break;
                } else {
                    c5155q7.m8500S();
                    break;
                }
                break;
            case 7:
                C5155q c5155q8 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q8.m8487E()) {
                    AbstractC4239F0.m7398b(AbstractC5852a.m9640C(), "Move down", null, 0L, c5155q8, 48, 12);
                    break;
                } else {
                    c5155q8.m8500S();
                    break;
                }
            case 8:
                C5155q c5155q9 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q9.m8487E()) {
                    AbstractC4237E3.m7395b("New playlist name", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q9, 6, 0, 131070);
                    break;
                } else {
                    c5155q9.m8500S();
                    break;
                }
                break;
            case 9:
                C5155q c5155q10 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q10.m8487E()) {
                    AbstractC4237E3.m7395b("Playlist name", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q10, 6, 0, 131070);
                    break;
                } else {
                    c5155q10.m8500S();
                    break;
                }
                break;
            case 10:
                C5155q c5155q11 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q11.m8487E()) {
                    AbstractC4239F0.m7398b(AbstractC7972S3.m13604s(), "Move up", null, 0L, c5155q11, 48, 12);
                    break;
                } else {
                    c5155q11.m8500S();
                    break;
                }
                break;
            case 11:
                C5155q c5155q12 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q12.m8487E()) {
                    AbstractC4237E3.m7395b("Remove this chapter?", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q12, 6, 0, 131070);
                    break;
                } else {
                    c5155q12.m8500S();
                    break;
                }
                break;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                C5155q c5155q13 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q13.m8487E()) {
                    AbstractC4237E3.m7395b("Remove this download?", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q13, 6, 0, 131070);
                    break;
                } else {
                    c5155q13.m8500S();
                    break;
                }
                break;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                C5155q c5155q14 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q14.m8487E()) {
                    AbstractC4237E3.m7395b("Remove this download?", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q14, 6, 0, 131070);
                    break;
                } else {
                    c5155q14.m8500S();
                    break;
                }
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                C5155q c5155q15 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q15.m8487E()) {
                    AbstractC4237E3.m7395b("Add to end", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q15, 6, 0, 131070);
                    break;
                } else {
                    c5155q15.m8500S();
                    break;
                }
            case AbstractC12295c.f51960e /* 15 */:
                C5155q c5155q16 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q16.m8487E()) {
                    AbstractC4237E3.m7395b("Play next", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q16, 6, 0, 131070);
                    break;
                } else {
                    c5155q16.m8500S();
                    break;
                }
            case 16:
                C5155q c5155q17 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q17.m8487E()) {
                    AbstractC4237E3.m7395b("Playback queue", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q17, 6, 0, 131070);
                    break;
                } else {
                    c5155q17.m8500S();
                    break;
                }
                break;
            case 17:
                C5155q c5155q18 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q18.m8487E()) {
                    AbstractC4239F0.m7398b(AbstractC7972S3.m13604s(), "Move up", null, 0L, c5155q18, 48, 12);
                    break;
                } else {
                    c5155q18.m8500S();
                    break;
                }
            case 18:
                C5155q c5155q19 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q19.m8487E()) {
                    AbstractC4239F0.m7398b(AbstractC4881d.m8117w(), "Remove from queue", null, 0L, c5155q19, 48, 12);
                    break;
                } else {
                    c5155q19.m8500S();
                    break;
                }
            case 19:
                C5155q c5155q20 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q20.m8487E()) {
                    AbstractC4237E3.m7395b("View queue", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q20, 6, 0, 131070);
                    break;
                } else {
                    c5155q20.m8500S();
                    break;
                }
            case 20:
                C5155q c5155q21 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q21.m8487E()) {
                    AbstractC4239F0.m7398b(AbstractC5852a.m9640C(), "Move down", null, 0L, c5155q21, 48, 12);
                    break;
                } else {
                    c5155q21.m8500S();
                    break;
                }
            case 21:
                C5155q c5155q22 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q22.m8487E()) {
                    AbstractC4237E3.m7395b("Remove this download?", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q22, 6, 0, 131070);
                    break;
                } else {
                    c5155q22.m8500S();
                    break;
                }
            case 22:
                C5155q c5155q23 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q23.m8487E()) {
                    AbstractC4237E3.m7395b("Account access token", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q23, 6, 0, 131070);
                    break;
                } else {
                    c5155q23.m8500S();
                    break;
                }
            case 23:
                C5155q c5155q24 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q24.m8487E()) {
                    AbstractC4237E3.m7395b("HTTPS server address", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q24, 6, 0, 131070);
                    break;
                } else {
                    c5155q24.m8500S();
                    break;
                }
            default:
                C5155q c5155q25 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q25.m8487E()) {
                    C11428g c11428g = AbstractC4881d.f19499g;
                    if (c11428g == null) {
                        C11427f c11427f = new C11427f("Filled.Mic", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i8 = AbstractC11418H.f48460a;
                        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
                        C5144k0 m504e = AbstractC0203L.m504e(12.0f, 14.0f);
                        m504e.m8407k(1.66f, 0.0f, 2.99f, -1.34f, 2.99f, -3.0f);
                        m504e.m8411o(15.0f, 5.0f);
                        m504e.m8407k(0.0f, -1.66f, -1.34f, -3.0f, -3.0f, -3.0f);
                        m504e.m8414r(9.0f, 3.34f, 9.0f, 5.0f);
                        m504e.m8421y(6.0f);
                        m504e.m8407k(0.0f, 1.66f, 1.34f, 3.0f, 3.0f, 3.0f);
                        m504e.m8405i();
                        m504e.m8413q(17.3f, 11.0f);
                        m504e.m8407k(0.0f, 3.0f, -2.54f, 5.1f, -5.3f, 5.1f);
                        m504e.m8414r(6.7f, 14.0f, 6.7f, 11.0f);
                        m504e.m8411o(5.0f, 11.0f);
                        m504e.m8407k(0.0f, 3.41f, 2.72f, 6.23f, 6.0f, 6.72f);
                        m504e.m8411o(11.0f, 21.0f);
                        m504e.m8410n(2.0f);
                        m504e.m8421y(-3.28f);
                        m504e.m8407k(3.28f, -0.48f, 6.0f, -3.3f, 6.0f, -6.72f);
                        m504e.m8410n(-1.7f);
                        m504e.m8405i();
                        C11427f.m18650a(c11427f, m504e.f20693a, 0, c10525d0);
                        c11428g = c11427f.m18651b();
                        AbstractC4881d.f19499g = c11428g;
                    }
                    AbstractC4239F0.m7398b(c11428g, "Voice search", null, ((C9180U6) c5155q25.m8530l(AbstractC9778V1.f41423a)).f38631l, c5155q25, 48, 4);
                    break;
                } else {
                    c5155q25.m8500S();
                    break;
                }
        }
        return c0900b;
    }
}
