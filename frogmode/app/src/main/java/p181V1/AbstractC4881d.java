package p181V1;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.os.Build;
import android.os.Looper;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.inputmethod.CursorAnchorInfo;
import android.widget.ProgressBar;
import androidx.compose.p231ui.platform.AndroidCompositionLocals_androidKt;
import com.anilili.data.model.SourcesResult;
import com.anilili.data.model.StreamItem;
import com.anilili.data.model.SubtitleItem;
import com.anilili.data.remote.ListProgressSyncWorker;
import com.frogmode.skeleton.R;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ConnectException;
import java.net.NoRouteToHostException;
import java.net.PortUnreachableException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.URLEncoder;
import java.net.UnknownHostException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLException;
import org.chromium.net.UrlRequest;
import p003A2.C0047P;
import p003A2.C0061c;
import p003A2.RunnableC0045N;
import p004A3.C0150x;
import p005A4.C0153a;
import p008B.AbstractC0203L;
import p008B.C0253r0;
import p008B.InterfaceC0226e;
import p008B.InterfaceC0232h;
import p009B0.AbstractC0277H;
import p009B0.C0281L;
import p009B0.C0293j;
import p009B0.C0305v;
import p009B0.EnumC0294k;
import p020C2.C0445e;
import p026D.AbstractC0491N;
import p026D.C0488K;
import p026D.C0499g;
import p026D.C0501i;
import p026D.C0513u;
import p026D.InterfaceC0497e;
import p039E4.C0844k0;
import p040E5.AbstractC0898z;
import p041E6.C0900B;
import p041E6.C0907f;
import p041E6.C0911j;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.C1120B;
import p050F6.C1157z;
import p057G4.C1259Q;
import p057G4.C1263V;
import p059G6.C1326d;
import p065H3.C1436c;
import p065H3.C1437d;
import p070I0.InterfaceC1614j1;
import p078J.C1860h0;
import p078J.C1874o0;
import p078J.InterfaceC1886u0;
import p085J7.AbstractC1965l;
import p090K3.C1985b;
import p091K4.AbstractC2017B9;
import p091K4.C2104Hc;
import p091K4.C2133K;
import p091K4.C2146Kc;
import p091K4.C2160Lc;
import p091K4.C2394d2;
import p102L6.EnumC2975a;
import p109M4.C3034c;
import p109M4.C3036d;
import p109M4.C3057n0;
import p111M6.AbstractC3095a;
import p112N.C3117N;
import p112N.C3142p;
import p112N.C3145s;
import p112N.C3146t;
import p112N.C3149w;
import p117N4.C3171b;
import p117N4.EnumC3170a;
import p129P.AbstractC3487a;
import p129P.AbstractC3489c;
import p137Q0.C3613I;
import p137Q0.C3616L;
import p148R2.C3752a;
import p166T3.C4486B;
import p166T3.C4503d;
import p166T3.C4522w;
import p166T3.C4523x;
import p172U1.C4667S;
import p174U3.AbstractC4759u;
import p174U3.C4757s;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5144k0;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.C5171y;
import p188W.InterfaceC5122Z;
import p189W0.AbstractC5188b;
import p189W0.AbstractC5189c;
import p189W0.C5176B;
import p189W0.InterfaceC5207u;
import p194W5.AbstractC5427e;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p199X1.AbstractC5619b;
import p199X1.C5625h;
import p202X4.C5655a;
import p202X4.C5660f;
import p202X4.C5661g;
import p202X4.InterfaceC5662h;
import p222a.AbstractC5852a;
import p225a2.InterfaceC5884h;
import p235b1.EnumC6306h;
import p241b7.AbstractC6437i;
import p248c5.AbstractC6537b;
import p256d4.C6841h;
import p259d7.AbstractC6904o;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7055v;
import p266e7.AbstractC7056w;
import p266e7.C7047n;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p316k1.AbstractC8970b;
import p334m1.AbstractC10109a;
import p340m7.C10207e;
import p342n0.C10257p;
import p349o.AbstractC10303E;
import p350o0.AbstractC10331a;
import p350o0.C10333c;
import p350o0.C10334d;
import p350o0.C10335e;
import p359p0.AbstractC10510S;
import p359p0.AbstractC10513V;
import p359p0.C10507O;
import p359p0.C10508P;
import p359p0.C10509Q;
import p359p0.C10525d0;
import p359p0.C10535k;
import p359p0.C10548x;
import p359p0.InterfaceC10511T;
import p395t2.AbstractC10980c;
import p399u.AbstractC11181e0;
import p407v.C11405x;
import p408v0.AbstractC11418H;
import p408v0.C11427f;
import p408v0.C11428g;
import p414v7.C11557A;
import p423w7.AbstractC11841E;
import p423w7.AbstractC11857n;
import p423w7.AbstractC11858o;
import p423w7.C11849f;
import p423w7.C11869z;
import p432y.AbstractC11956J;
import p432y.C12025m;
import p442z0.AbstractC12295c;

/* renamed from: V1.d */
/* loaded from: classes3.dex */
public abstract class AbstractC4881d {

    /* renamed from: a */
    public static AudioManager f19493a;

    /* renamed from: b */
    public static C11428g f19494b;

    /* renamed from: c */
    public static C11428g f19495c;

    /* renamed from: d */
    public static C11428g f19496d;

    /* renamed from: e */
    public static C11428g f19497e;

    /* renamed from: f */
    public static C11428g f19498f;

    /* renamed from: g */
    public static C11428g f19499g;

    /* renamed from: h */
    public static C11428g f19500h;

    /* renamed from: i */
    public static C11428g f19501i;

    /* renamed from: j */
    public static C11428g f19502j;

    /* renamed from: k */
    public static C11428g f19503k;

    /* renamed from: A */
    public static final C11428g m8067A() {
        C11428g c11428g = f19498f;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Filled.History", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        C5144k0 m504e = AbstractC0203L.m504e(13.0f, 3.0f);
        m504e.m8407k(-4.97f, 0.0f, -9.0f, 4.03f, -9.0f, 9.0f);
        m504e.m8411o(1.0f, 12.0f);
        m504e.m8412p(3.89f, 3.89f);
        m504e.m8412p(0.07f, 0.14f);
        m504e.m8411o(9.0f, 12.0f);
        m504e.m8411o(6.0f, 12.0f);
        m504e.m8407k(0.0f, -3.87f, 3.13f, -7.0f, 7.0f, -7.0f);
        m504e.m8415s(7.0f, 3.13f, 7.0f, 7.0f);
        m504e.m8415s(-3.13f, 7.0f, -7.0f, 7.0f);
        m504e.m8407k(-1.93f, 0.0f, -3.68f, -0.79f, -4.94f, -2.06f);
        m504e.m8412p(-1.42f, 1.42f);
        m504e.m8406j(8.27f, 19.99f, 10.51f, 21.0f, 13.0f, 21.0f);
        m504e.m8407k(4.97f, 0.0f, 9.0f, -4.03f, 9.0f, -9.0f);
        m504e.m8415s(-4.03f, -9.0f, -9.0f, -9.0f);
        m504e.m8405i();
        m504e.m8413q(12.0f, 8.0f);
        m504e.m8421y(5.0f);
        m504e.m8412p(4.28f, 2.54f);
        m504e.m8412p(0.72f, -1.21f);
        m504e.m8412p(-3.5f, -2.08f);
        m504e.m8411o(13.5f, 8.0f);
        m504e.m8411o(12.0f, 8.0f);
        m504e.m8405i();
        C11427f.m18650a(c11427f, m504e.f20693a, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f19498f = m18651b;
        return m18651b;
    }

    /* renamed from: B */
    public static Drawable m8068B(Context context, int i8) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(new int[]{i8});
        Drawable m11028R = AbstractC6437i.m11028R(AbstractC6537b.m11485D(context, obtainStyledAttributes.getResourceId(0, 0)));
        if (m8079M(context)) {
            m11028R.setTint(AbstractC8970b.m15037v(context, R.color.mr_dynamic_dialog_icon_light));
        }
        obtainStyledAttributes.recycle();
        return m11028R;
    }

    /* renamed from: C */
    public static String m8069C(int i8) {
        if (i8 == 0) {
            return "Success.";
        }
        if (i8 == 2100) {
            return "The in-progress request failed.";
        }
        if (i8 == 2103) {
            return "The request's progress is no longer being tracked because another request of the same type has been made before the first request completed.";
        }
        if (i8 == 7) {
            return "Network I/O error.";
        }
        if (i8 == 8) {
            return "An internal error has occurred.";
        }
        if (i8 == 2200) {
            return "The Cast Remote Display service could not be created.";
        }
        if (i8 == 2201) {
            return "The Cast Remote Display service was disconnected.";
        }
        switch (i8) {
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                return "An unknown, unexpected error has occurred.";
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                return "A blocking call was interrupted while waiting and did not run to completion.";
            case AbstractC12295c.f51960e /* 15 */:
                return "An operation has timed out.";
            default:
                switch (i8) {
                    case 2000:
                        return "Authentication failure.";
                    case 2001:
                        return "An invalid request was made.";
                    case 2002:
                        return "An in-progress request has been canceled, most likely because another action has preempted it.";
                    case 2003:
                        return "The request was disallowed and could not be completed.";
                    case 2004:
                        return "A requested application could not be found.";
                    case 2005:
                        return "A requested application is not currently running.";
                    case 2006:
                        return "A message could not be sent because it is too large.";
                    case 2007:
                        return "A message could not be sent because there is not enough room in the send buffer at this time.";
                    default:
                        if (i8 >= -999 && i8 <= 999) {
                            return i8 != 0 ? i8 != 7 ? i8 != 14 ? i8 != 15 ? AbstractC0898z.m1983b(i8) : "TIMEOUT" : "INTERRUPTED" : "NETWORK_ERROR" : "SUCCESS";
                        }
                        if (i8 >= 2000 && i8 <= 2049) {
                            if (i8 == 2015) {
                                return "TCP_PROBER_FAIL_TO_VERIFY_DEVICE";
                            }
                            switch (i8) {
                                case 2000:
                                    return "AUTHENTICATION_FAILED";
                                case 2001:
                                    return "INVALID_REQUEST";
                                case 2002:
                                    return "CANCELED";
                                case 2003:
                                    return "NOT_ALLOWED";
                                case 2004:
                                    return "APPLICATION_NOT_FOUND";
                                case 2005:
                                    return "APPLICATION_NOT_RUNNING";
                                case 2006:
                                    return "MESSAGE_TOO_LARGE";
                                case 2007:
                                    return "MESSAGE_SEND_BUFFER_TOO_FULL";
                                default:
                                    Locale locale = Locale.ROOT;
                                    return AbstractC10303E.m16467u(i8, "Common cast status code ");
                            }
                        }
                        if (i8 >= 2050 && i8 <= 2059) {
                            Locale locale2 = Locale.ROOT;
                            return AbstractC10303E.m16467u(i8, "Cast controller status code ");
                        }
                        if (i8 >= 2100 && i8 <= 2109) {
                            Locale locale3 = Locale.ROOT;
                            return AbstractC10303E.m16467u(i8, "Media control channel status code ");
                        }
                        if (i8 >= 2150 && i8 <= 2169) {
                            Locale locale4 = Locale.ROOT;
                            return AbstractC10303E.m16467u(i8, "Cast session status code ");
                        }
                        if (i8 >= 2200 && i8 <= 2219) {
                            Locale locale5 = Locale.ROOT;
                            return AbstractC10303E.m16467u(i8, "Cast remote display status code ");
                        }
                        if (i8 >= 2250 && i8 <= 2299) {
                            Locale locale6 = Locale.ROOT;
                            return AbstractC10303E.m16467u(i8, "Cast socket status code ");
                        }
                        if (i8 >= 2300 && i8 <= 2309) {
                            Locale locale7 = Locale.ROOT;
                            return AbstractC10303E.m16467u(i8, "Cast service status code ");
                        }
                        if (i8 >= 2310 && i8 <= 2319) {
                            Locale locale8 = Locale.ROOT;
                            return AbstractC10303E.m16467u(i8, "Endpoint switch status code ");
                        }
                        if (i8 >= 2350 && i8 <= 2359) {
                            Locale locale9 = Locale.ROOT;
                            return AbstractC10303E.m16467u(i8, "Cast multizone device status code ");
                        }
                        if (i8 >= 2400 && i8 <= 2419) {
                            Locale locale10 = Locale.ROOT;
                            return AbstractC10303E.m16467u(i8, "Cast relay casting status code ");
                        }
                        if (i8 >= 2450 && i8 <= 2469) {
                            Locale locale11 = Locale.ROOT;
                            return AbstractC10303E.m16467u(i8, "Cast nearby casting status code ");
                        }
                        if (i8 >= 2470 && i8 <= 2479) {
                            Locale locale12 = Locale.ROOT;
                            return AbstractC10303E.m16467u(i8, "Cast application status code ");
                        }
                        if (i8 < 2490 || i8 > 2499) {
                            Locale locale13 = Locale.ROOT;
                            return AbstractC10303E.m16467u(i8, "Unknown cast status code ");
                        }
                        Locale locale14 = Locale.ROOT;
                        return AbstractC10303E.m16467u(i8, "Cast media loading status code ");
                }
        }
    }

    /* renamed from: D */
    public static final C11428g m8070D() {
        C11428g c11428g = f19500h;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Filled.RadioButtonUnchecked", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        C5144k0 m504e = AbstractC0203L.m504e(12.0f, 2.0f);
        m504e.m8406j(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        m504e.m8415s(4.48f, 10.0f, 10.0f, 10.0f);
        m504e.m8415s(10.0f, -4.48f, 10.0f, -10.0f);
        m504e.m8414r(17.52f, 2.0f, 12.0f, 2.0f);
        m504e.m8405i();
        m504e.m8413q(12.0f, 20.0f);
        m504e.m8407k(-4.42f, 0.0f, -8.0f, -3.58f, -8.0f, -8.0f);
        m504e.m8415s(3.58f, -8.0f, 8.0f, -8.0f);
        m504e.m8415s(8.0f, 3.58f, 8.0f, 8.0f);
        m504e.m8415s(-3.58f, 8.0f, -8.0f, 8.0f);
        m504e.m8405i();
        C11427f.m18650a(c11427f, m504e.f20693a, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f19500h = m18651b;
        return m18651b;
    }

    /* renamed from: E */
    public static int m8071E(ContextWrapper contextWrapper) {
        return m8079M(contextWrapper) ? m8118x(contextWrapper) == -570425344 ? R.style.Theme_MediaRouter_Light : R.style.Theme_MediaRouter_Light_DarkControlPanel : m8118x(contextWrapper) == -570425344 ? R.style.Theme_MediaRouter_LightControlPanel : R.style.Theme_MediaRouter;
    }

    /* renamed from: F */
    public static int m8072F(Context context, int i8) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i8, typedValue, true);
        return typedValue.resourceId != 0 ? context.getResources().getColor(typedValue.resourceId) : typedValue.data;
    }

    /* renamed from: G */
    public static int m8073G(Context context, int i8) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i8, typedValue, true)) {
            return typedValue.resourceId;
        }
        return 0;
    }

    /* renamed from: H */
    public static final C11428g m8074H() {
        C11428g c11428g = f19502j;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Filled.WbSunny", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        C5144k0 c5144k0 = new C5144k0(3);
        c5144k0.m8413q(6.76f, 4.84f);
        c5144k0.m8412p(-1.8f, -1.79f);
        c5144k0.m8412p(-1.41f, 1.41f);
        c5144k0.m8412p(1.79f, 1.79f);
        c5144k0.m8412p(1.42f, -1.41f);
        c5144k0.m8405i();
        c5144k0.m8413q(4.0f, 10.5f);
        c5144k0.m8411o(1.0f, 10.5f);
        c5144k0.m8421y(2.0f);
        c5144k0.m8410n(3.0f);
        c5144k0.m8421y(-2.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(13.0f, 0.55f);
        c5144k0.m8410n(-2.0f);
        c5144k0.m8411o(11.0f, 3.5f);
        c5144k0.m8410n(2.0f);
        c5144k0.m8411o(13.0f, 0.55f);
        c5144k0.m8405i();
        c5144k0.m8413q(20.45f, 4.46f);
        c5144k0.m8412p(-1.41f, -1.41f);
        c5144k0.m8412p(-1.79f, 1.79f);
        c5144k0.m8412p(1.41f, 1.41f);
        c5144k0.m8412p(1.79f, -1.79f);
        c5144k0.m8405i();
        c5144k0.m8413q(17.24f, 18.16f);
        c5144k0.m8412p(1.79f, 1.8f);
        c5144k0.m8412p(1.41f, -1.41f);
        c5144k0.m8412p(-1.8f, -1.79f);
        c5144k0.m8412p(-1.4f, 1.4f);
        c5144k0.m8405i();
        c5144k0.m8413q(20.0f, 10.5f);
        c5144k0.m8421y(2.0f);
        c5144k0.m8410n(3.0f);
        c5144k0.m8421y(-2.0f);
        c5144k0.m8410n(-3.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(12.0f, 5.5f);
        c5144k0.m8407k(-3.31f, 0.0f, -6.0f, 2.69f, -6.0f, 6.0f);
        c5144k0.m8415s(2.69f, 6.0f, 6.0f, 6.0f);
        c5144k0.m8415s(6.0f, -2.69f, 6.0f, -6.0f);
        c5144k0.m8415s(-2.69f, -6.0f, -6.0f, -6.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(11.0f, 22.45f);
        c5144k0.m8410n(2.0f);
        c5144k0.m8411o(13.0f, 19.5f);
        c5144k0.m8410n(-2.0f);
        c5144k0.m8421y(2.95f);
        c5144k0.m8405i();
        c5144k0.m8413q(3.55f, 18.54f);
        c5144k0.m8412p(1.41f, 1.41f);
        c5144k0.m8412p(1.79f, -1.8f);
        c5144k0.m8412p(-1.41f, -1.41f);
        c5144k0.m8412p(-1.79f, 1.8f);
        c5144k0.m8405i();
        C11427f.m18650a(c11427f, c5144k0.f20693a, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f19502j = m18651b;
        return m18651b;
    }

    /* renamed from: I */
    public static final String m8075I(String str) {
        Integer m12394L0;
        int intValue;
        List m12369r1 = AbstractC7049p.m12369r1(AbstractC10980c.m17932n(str, "address", str), new char[]{'.'}, 0, 6);
        if (m12369r1.size() != 4) {
            return null;
        }
        List<String> list = m12369r1;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            for (String str2 : list) {
                if (str2.length() == 0 || (m12394L0 = AbstractC7056w.m12394L0(str2)) == null || (intValue = m12394L0.intValue()) < 0 || intValue >= 256) {
                    return null;
                }
            }
        }
        return AbstractC1147p.m2306R0(AbstractC1147p.m2326l1(list, 3), ".", null, null, 0, null, null, 62);
    }

    /* renamed from: J */
    public static final boolean m8076J(AbstractC10510S abstractC10510S, float f8, float f9) {
        if (abstractC10510S instanceof C10508P) {
            C10334d c10334d = ((C10508P) abstractC10510S).f44623a;
            return c10334d.f44135a <= f8 && f8 < c10334d.f44137c && c10334d.f44136b <= f9 && f9 < c10334d.f44138d;
        }
        if (!(abstractC10510S instanceof C10509Q)) {
            if (abstractC10510S instanceof C10507O) {
                return m8078L(((C10507O) abstractC10510S).f44622a, f8, f9);
            }
            throw new C0907f();
        }
        C10335e c10335e = ((C10509Q) abstractC10510S).f44624a;
        float f10 = c10335e.f44139a;
        if (f8 < f10) {
            return false;
        }
        float f11 = c10335e.f44141c;
        if (f8 >= f11) {
            return false;
        }
        float f12 = c10335e.f44140b;
        if (f9 < f12) {
            return false;
        }
        float f13 = c10335e.f44142d;
        if (f9 >= f13) {
            return false;
        }
        long j8 = c10335e.f44143e;
        float m16523b = AbstractC10331a.m16523b(j8);
        long j9 = c10335e.f44144f;
        if (AbstractC10331a.m16523b(j9) + m16523b <= c10335e.m16550b()) {
            long j10 = c10335e.f44146h;
            float m16523b2 = AbstractC10331a.m16523b(j10);
            long j11 = c10335e.f44145g;
            if (AbstractC10331a.m16523b(j11) + m16523b2 <= c10335e.m16550b()) {
                if (AbstractC10331a.m16524c(j10) + AbstractC10331a.m16524c(j8) <= c10335e.m16549a()) {
                    if (AbstractC10331a.m16524c(j11) + AbstractC10331a.m16524c(j9) <= c10335e.m16549a()) {
                        float m16523b3 = AbstractC10331a.m16523b(j8) + f10;
                        float m16524c = AbstractC10331a.m16524c(j8) + f12;
                        float m16523b4 = f11 - AbstractC10331a.m16523b(j9);
                        float m16524c2 = AbstractC10331a.m16524c(j9) + f12;
                        float m16523b5 = f11 - AbstractC10331a.m16523b(j11);
                        float m16524c3 = f13 - AbstractC10331a.m16524c(j11);
                        float m16524c4 = f13 - AbstractC10331a.m16524c(j10);
                        float m16523b6 = AbstractC10331a.m16523b(j10) + f10;
                        if (f8 < m16523b3 && f9 < m16524c) {
                            return m8081O(f8, f9, c10335e.f44143e, m16523b3, m16524c);
                        }
                        if (f8 < m16523b6 && f9 > m16524c4) {
                            return m8081O(f8, f9, c10335e.f44146h, m16523b6, m16524c4);
                        }
                        if (f8 > m16523b4 && f9 < m16524c2) {
                            return m8081O(f8, f9, c10335e.f44144f, m16523b4, m16524c2);
                        }
                        if (f8 <= m16523b5 || f9 <= m16524c3) {
                            return true;
                        }
                        return m8081O(f8, f9, c10335e.f44145g, m16523b5, m16524c3);
                    }
                }
            }
        }
        C10535k m16899i = AbstractC10513V.m16899i();
        AbstractC10303E.m16450d(m16899i, c10335e);
        return m8078L(m16899i, f8, f9);
    }

    /* renamed from: L */
    public static final boolean m8078L(InterfaceC10511T interfaceC10511T, float f8, float f9) {
        C10334d c10334d = new C10334d(f8 - 0.005f, f9 - 0.005f, f8 + 0.005f, f9 + 0.005f);
        C10535k m16899i = AbstractC10513V.m16899i();
        AbstractC10303E.m16449c(m16899i, c10334d);
        C10535k m16899i2 = AbstractC10513V.m16899i();
        m16899i2.m17047e(interfaceC10511T, m16899i, 1);
        boolean isEmpty = m16899i2.f44698a.isEmpty();
        m16899i2.m17048f();
        m16899i.m17048f();
        return !isEmpty;
    }

    /* renamed from: M */
    public static boolean m8079M(Context context) {
        TypedValue typedValue = new TypedValue();
        return context.getTheme().resolveAttribute(R.attr.isLightTheme, typedValue, true) && typedValue.data != 0;
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Object, java.util.List] */
    /* renamed from: N */
    public static final boolean m8080N(C0293j c0293j) {
        ?? r52 = c0293j.f953a;
        int size = r52.size();
        for (int i8 = 0; i8 < size; i8++) {
            if (((C0305v) r52.get(i8)).f981i != 2) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: O */
    public static final boolean m8081O(float f8, float f9, long j8, float f10, float f11) {
        float f12 = f8 - f10;
        float f13 = f9 - f11;
        float m16523b = AbstractC10331a.m16523b(j8);
        float m16524c = AbstractC10331a.m16524c(j8);
        return ((f13 * f13) / (m16524c * m16524c)) + ((f12 * f12) / (m16523b * m16523b)) <= 1.0f;
    }

    /* renamed from: P */
    public static final String m8082P(int i8, List list) {
        AbstractC5444k.m9028h(list, "entries");
        List list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return null;
        }
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            if (((C0844k0) it.next()).f3009a == i8) {
                return "Watched";
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00f0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0035 A[SYNTHETIC] */
    /* renamed from: Q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList m8083Q(C11849f c11849f) {
        String m8094a0;
        C2104Hc c2104Hc;
        C1157z c1157z = C1157z.f3959m;
        ArrayList arrayList = new ArrayList();
        Iterator<AbstractC11857n> it = c11849f.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            AbstractC11857n next = it.next();
            C11869z c11869z = next instanceof C11869z ? (C11869z) next : null;
            if (c11869z != null) {
                arrayList.add(c11869z);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            C11869z c11869z2 = (C11869z) obj;
            Object obj2 = c11869z2.get("is_clip");
            AbstractC11841E abstractC11841E = obj2 instanceof AbstractC11841E ? (AbstractC11841E) obj2 : null;
            if (!(abstractC11841E != null ? AbstractC5444k.m9023c(AbstractC11858o.m19047d(abstractC11841E), Boolean.TRUE) : false)) {
                Object obj3 = c11869z2.get("episode_number");
                AbstractC11841E abstractC11841E2 = obj3 instanceof AbstractC11841E ? (AbstractC11841E) obj3 : null;
                if (abstractC11841E2 != null) {
                    C11557A c11557a = AbstractC11858o.f50173a;
                    Double m12381w0 = AbstractC7055v.m12381w0(abstractC11841E2.mo19035a());
                    if (m12381w0 != null) {
                        double doubleValue = m12381w0.doubleValue();
                        if ((doubleValue % 1.0d == 0.0d) && doubleValue >= 1.0d && (m8094a0 = m8094a0("content_id", c11869z2)) != null) {
                            if (AbstractC7049p.m12354c1(m8094a0)) {
                                m8094a0 = null;
                            }
                            if (m8094a0 != null) {
                                int i9 = (int) doubleValue;
                                Object obj4 = c11869z2.get("audio_locales");
                                Iterable<AbstractC11857n> iterable = obj4 instanceof C11849f ? (C11849f) obj4 : null;
                                if (iterable == null) {
                                    iterable = c1157z;
                                }
                                ArrayList arrayList3 = new ArrayList();
                                for (AbstractC11857n abstractC11857n : iterable) {
                                    AbstractC11841E abstractC11841E3 = abstractC11857n instanceof AbstractC11841E ? (AbstractC11841E) abstractC11857n : null;
                                    String m19048e = abstractC11841E3 != null ? AbstractC11858o.m19048e(abstractC11841E3) : null;
                                    if (m19048e != null) {
                                        arrayList3.add(m19048e);
                                    }
                                }
                                c2104Hc = new C2104Hc(i9, m8094a0, AbstractC1147p.m2337w1(arrayList3));
                                if (c2104Hc == null) {
                                    arrayList2.add(c2104Hc);
                                }
                            }
                        }
                    }
                }
            }
            c2104Hc = null;
            if (c2104Hc == null) {
            }
        }
        return arrayList2;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00b9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0051 A[SYNTHETIC] */
    /* renamed from: R */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList m8084R(AbstractC11857n abstractC11857n) {
        C2146Kc c2146Kc;
        C11869z c11869z = abstractC11857n instanceof C11869z ? (C11869z) abstractC11857n : null;
        AbstractC11857n abstractC11857n2 = c11869z != null ? (AbstractC11857n) c11869z.get("series") : null;
        Iterable<AbstractC11857n> iterable = abstractC11857n2 instanceof C11849f ? (C11849f) abstractC11857n2 : null;
        if (iterable == null) {
            iterable = C1157z.f3959m;
        }
        ArrayList arrayList = new ArrayList();
        for (AbstractC11857n abstractC11857n3 : iterable) {
            C11869z c11869z2 = abstractC11857n3 instanceof C11869z ? (C11869z) abstractC11857n3 : null;
            if (c11869z2 != null) {
                arrayList.add(c11869z2);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            C11869z c11869z3 = (C11869z) obj;
            String m8094a0 = m8094a0("content_id", c11869z3);
            if (m8094a0 != null) {
                if (AbstractC7049p.m12354c1(m8094a0)) {
                    m8094a0 = null;
                }
                if (m8094a0 != null) {
                    String m8094a02 = m8094a0("title", c11869z3);
                    if (m8094a02 == null) {
                        m8094a02 = "";
                    }
                    Object obj2 = c11869z3.get("subbed");
                    AbstractC11841E abstractC11841E = obj2 instanceof AbstractC11841E ? (AbstractC11841E) obj2 : null;
                    boolean m9023c = abstractC11841E != null ? AbstractC5444k.m9023c(AbstractC11858o.m19047d(abstractC11841E), Boolean.TRUE) : false;
                    Object obj3 = c11869z3.get("dubbed");
                    AbstractC11841E abstractC11841E2 = obj3 instanceof AbstractC11841E ? (AbstractC11841E) obj3 : null;
                    c2146Kc = new C2146Kc(m8094a0, m8094a02, m9023c, abstractC11841E2 != null ? AbstractC5444k.m9023c(AbstractC11858o.m19047d(abstractC11841E2), Boolean.TRUE) : false);
                    if (c2146Kc == null) {
                        arrayList2.add(c2146Kc);
                    }
                }
            }
            c2146Kc = null;
            if (c2146Kc == null) {
            }
        }
        return arrayList2;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00c1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0050 A[SYNTHETIC] */
    /* renamed from: S */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList m8085S(AbstractC11857n abstractC11857n) {
        C2160Lc c2160Lc;
        C11869z c11869z = abstractC11857n instanceof C11869z ? (C11869z) abstractC11857n : null;
        AbstractC11857n abstractC11857n2 = c11869z != null ? (AbstractC11857n) c11869z.get("seasons") : null;
        Iterable<AbstractC11857n> iterable = abstractC11857n2 instanceof C11849f ? (C11849f) abstractC11857n2 : null;
        if (iterable == null) {
            iterable = C1157z.f3959m;
        }
        ArrayList arrayList = new ArrayList();
        for (AbstractC11857n abstractC11857n3 : iterable) {
            C11869z c11869z2 = abstractC11857n3 instanceof C11869z ? (C11869z) abstractC11857n3 : null;
            if (c11869z2 != null) {
                arrayList.add(c11869z2);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            C11869z c11869z3 = (C11869z) obj;
            String m8094a0 = m8094a0("content_id", c11869z3);
            if (m8094a0 != null) {
                String str = !AbstractC7049p.m12354c1(m8094a0) ? m8094a0 : null;
                if (str != null) {
                    String m8094a02 = m8094a0("title", c11869z3);
                    if (m8094a02 == null) {
                        m8094a02 = "";
                    }
                    String str2 = m8094a02;
                    Object obj2 = c11869z3.get("season_number");
                    AbstractC11841E abstractC11841E = obj2 instanceof AbstractC11841E ? (AbstractC11841E) obj2 : null;
                    Integer m19051h = abstractC11841E != null ? AbstractC11858o.m19051h(abstractC11841E) : null;
                    Object obj3 = c11869z3.get("episode_count");
                    AbstractC11841E abstractC11841E2 = obj3 instanceof AbstractC11841E ? (AbstractC11841E) obj3 : null;
                    Integer m19051h2 = abstractC11841E2 != null ? AbstractC11858o.m19051h(abstractC11841E2) : null;
                    String m8094a03 = m8094a0("mal_id", c11869z3);
                    c2160Lc = new C2160Lc(m19051h, m19051h2, str, str2, (m8094a03 == null || AbstractC7049p.m12354c1(m8094a03)) ? null : m8094a03);
                    if (c2160Lc == null) {
                        arrayList2.add(c2160Lc);
                    }
                }
            }
            c2160Lc = null;
            if (c2160Lc == null) {
            }
        }
        return arrayList2;
    }

    /* renamed from: T */
    public static final List m8086T(Cursor cursor) {
        int columnIndex = cursor.getColumnIndex("id");
        int columnIndex2 = cursor.getColumnIndex("seq");
        int columnIndex3 = cursor.getColumnIndex("from");
        int columnIndex4 = cursor.getColumnIndex("to");
        C1326d m7859A = AbstractC4759u.m7859A();
        while (cursor.moveToNext()) {
            int i8 = cursor.getInt(columnIndex);
            int i9 = cursor.getInt(columnIndex2);
            String string = cursor.getString(columnIndex3);
            AbstractC5444k.m9027g(string, "cursor.getString(fromColumnIndex)");
            String string2 = cursor.getString(columnIndex4);
            AbstractC5444k.m9027g(string2, "cursor.getString(toColumnIndex)");
            m7859A.add(new C1436c(i8, i9, string, string2));
        }
        return AbstractC1147p.m2323i1(AbstractC4759u.m7898t(m7859A));
    }

    /* renamed from: U */
    public static final C1437d m8087U(C1985b c1985b, String str, boolean z8) {
        Cursor m4148z = c1985b.m4148z("PRAGMA index_xinfo(`" + str + "`)");
        try {
            int columnIndex = m4148z.getColumnIndex("seqno");
            int columnIndex2 = m4148z.getColumnIndex("cid");
            int columnIndex3 = m4148z.getColumnIndex("name");
            int columnIndex4 = m4148z.getColumnIndex("desc");
            if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1 && columnIndex4 != -1) {
                TreeMap treeMap = new TreeMap();
                TreeMap treeMap2 = new TreeMap();
                while (m4148z.moveToNext()) {
                    if (m4148z.getInt(columnIndex2) >= 0) {
                        int i8 = m4148z.getInt(columnIndex);
                        String string = m4148z.getString(columnIndex3);
                        String str2 = m4148z.getInt(columnIndex4) > 0 ? "DESC" : "ASC";
                        Integer valueOf = Integer.valueOf(i8);
                        AbstractC5444k.m9027g(string, "columnName");
                        treeMap.put(valueOf, string);
                        treeMap2.put(Integer.valueOf(i8), str2);
                    }
                }
                Collection values = treeMap.values();
                AbstractC5444k.m9027g(values, "columnsMap.values");
                List m2332r1 = AbstractC1147p.m2332r1(values);
                Collection values2 = treeMap2.values();
                AbstractC5444k.m9027g(values2, "ordersMap.values");
                C1437d c1437d = new C1437d(str, z8, m2332r1, AbstractC1147p.m2332r1(values2));
                m4148z.close();
                return c1437d;
            }
            m4148z.close();
            return null;
        } finally {
        }
    }

    /* renamed from: V */
    public static byte[] m8088V(InterfaceC5884h interfaceC5884h) {
        byte[] bArr = new byte[1024];
        int i8 = 0;
        int i9 = 0;
        while (i8 != -1) {
            if (i9 == bArr.length) {
                bArr = Arrays.copyOf(bArr, bArr.length * 2);
            }
            i8 = interfaceC5884h.mo343N(bArr, i9, bArr.length - i9);
            if (i8 != -1) {
                i9 += i8;
            }
        }
        return Arrays.copyOf(bArr, i9);
    }

    /* renamed from: W */
    public static List m8089W(ArrayList arrayList, String str, List list) {
        Object obj;
        boolean isEmpty = arrayList.isEmpty();
        C1157z c1157z = C1157z.f3959m;
        if (!isEmpty) {
            Object obj2 = null;
            if (str != null) {
                int size = arrayList.size();
                int i8 = 0;
                while (true) {
                    if (i8 >= size) {
                        obj = null;
                        break;
                    }
                    obj = arrayList.get(i8);
                    i8++;
                    if (AbstractC5444k.m9023c(((C2160Lc) obj).f7857e, str)) {
                        break;
                    }
                }
                C2160Lc c2160Lc = (C2160Lc) obj;
                if (c2160Lc != null) {
                    return AbstractC4759u.m7871M(c2160Lc);
                }
            }
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                obj2 = it.next();
                if (it.hasNext()) {
                    double m8096b0 = m8096b0((C2160Lc) obj2, list);
                    do {
                        Object next = it.next();
                        double m8096b02 = m8096b0((C2160Lc) next, list);
                        if (Double.compare(m8096b0, m8096b02) < 0) {
                            obj2 = next;
                            m8096b0 = m8096b02;
                        }
                    } while (it.hasNext());
                }
            }
            C2160Lc c2160Lc2 = (C2160Lc) obj2;
            if (c2160Lc2 != null) {
                return m8096b0(c2160Lc2, list) >= 0.5d ? AbstractC4759u.m7871M(c2160Lc2) : arrayList;
            }
        }
        return c1157z;
    }

    /* renamed from: X */
    public static void m8090X(Context context, ProgressBar progressBar) {
        if (progressBar.isIndeterminate()) {
            progressBar.getIndeterminateDrawable().setColorFilter(AbstractC8970b.m15037v(context, m8079M(context) ? R.color.mr_cast_progressbar_progress_and_thumb_light : R.color.mr_cast_progressbar_progress_and_thumb_dark), PorterDuff.Mode.SRC_IN);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:122:0x01cd, code lost:
    
        if (r6 == null) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x010d, code lost:
    
        if (r5 != null) goto L61;
     */
    /* JADX WARN: Removed duplicated region for block: B:132:0x029f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x019e A[SYNTHETIC] */
    /* renamed from: Y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static SourcesResult m8091Y(C11849f c11849f) {
        SubtitleItem subtitleItem;
        String m8092Z;
        String obj;
        String m12338J1;
        int i8 = 0;
        ArrayList arrayList = new ArrayList();
        for (AbstractC11857n abstractC11857n : c11849f.f50146m) {
            C11869z c11869z = abstractC11857n instanceof C11869z ? (C11869z) abstractC11857n : null;
            if (c11869z != null) {
                arrayList.add(c11869z);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i9 = 0;
        while (true) {
            if (i9 >= size) {
                break;
            }
            Object obj2 = arrayList.get(i9);
            i9++;
            String m8092Z2 = m8092Z("name", (C11869z) obj2);
            String str = m8092Z2 != null ? m8092Z2 : "";
            if (!AbstractC7056w.m12391I0(str, "megaplay", true) && !str.equalsIgnoreCase("vidhawk")) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        int i10 = 0;
        while (i10 < size2) {
            Object obj3 = arrayList2.get(i10);
            i10++;
            String m8092Z3 = m8092Z("stream", (C11869z) obj3);
            if (m8092Z3 != null && !AbstractC7049p.m12354c1(m8092Z3)) {
                arrayList3.add(obj3);
            }
        }
        List m2324j1 = AbstractC1147p.m2324j1(arrayList3, new C2133K(2));
        if (m2324j1.isEmpty()) {
            throw new IllegalStateException("AniChan returned no playable server");
        }
        List list = m2324j1;
        ArrayList arrayList4 = new ArrayList(AbstractC1149r.m2354q0(list, 10));
        int i11 = 0;
        for (Object obj4 : list) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                AbstractC1148q.m2353p0();
                throw null;
            }
            C11869z c11869z2 = (C11869z) obj4;
            String m8092Z4 = m8092Z("stream", c11869z2);
            String str2 = m8092Z4 == null ? "" : m8092Z4;
            if (AbstractC7056w.m12391I0(str2, "/", false)) {
                str2 = "https://anichan.to".concat(str2);
            }
            String m12388F0 = AbstractC7056w.m12388F0(str2, " ", "%20", false);
            String m8092Z5 = m8092Z("label", c11869z2);
            if (m8092Z5 != null && (obj = AbstractC7049p.m12333E1(m8092Z5).toString()) != null && (m12338J1 = AbstractC7049p.m12338J1(obj, 9733)) != null && (m8092Z = AbstractC7049p.m12333E1(m12338J1).toString()) != null) {
                if (AbstractC7049p.m12354c1(m8092Z)) {
                    m8092Z = null;
                }
            }
            m8092Z = m8092Z("name", c11869z2);
            if (m8092Z == null) {
                m8092Z = AbstractC10303E.m16467u(i12, "Server ");
            }
            arrayList4.add(new StreamItem(m12388F0, "hls", m8092Z, null, null, i11 == 0, null, null, null, null, false, 0L, null, null, 16128, null));
            i11 = i12;
        }
        Object obj5 = ((C11869z) AbstractC1147p.m2299K0(m2324j1)).get("subtitles");
        Iterable<AbstractC11857n> iterable = obj5 instanceof C11849f ? (C11849f) obj5 : null;
        if (iterable == null) {
            iterable = C1157z.f3959m;
        }
        ArrayList arrayList5 = new ArrayList();
        for (AbstractC11857n abstractC11857n2 : iterable) {
            C11869z c11869z3 = abstractC11857n2 instanceof C11869z ? (C11869z) abstractC11857n2 : null;
            if (c11869z3 != null) {
                arrayList5.add(c11869z3);
            }
        }
        ArrayList arrayList6 = new ArrayList();
        int size3 = arrayList5.size();
        int i13 = 0;
        while (i13 < size3) {
            Object obj6 = arrayList5.get(i13);
            i13++;
            C11869z c11869z4 = (C11869z) obj6;
            String m8092Z6 = m8092Z("url", c11869z4);
            if (m8092Z6 != null) {
                if (AbstractC7049p.m12354c1(m8092Z6)) {
                    m8092Z6 = null;
                }
                if (m8092Z6 != null) {
                    String m8092Z7 = m8092Z("lang", c11869z4);
                    if (m8092Z7 != null) {
                        if (AbstractC7049p.m12354c1(m8092Z7)) {
                            m8092Z7 = null;
                        }
                    }
                    m8092Z7 = "Subtitles";
                    if (AbstractC7056w.m12391I0(m8092Z6, "/", false)) {
                        m8092Z6 = "https://anichan.to".concat(m8092Z6);
                    }
                    subtitleItem = new SubtitleItem(AbstractC7056w.m12388F0(m8092Z6, " ", "%20", false), m8092Z7, AbstractC7056w.m12391I0(m8092Z7, "eng", true) ? "en" : AbstractC7056w.m12391I0(m8092Z7, "spa", true) ? "es" : AbstractC7056w.m12391I0(m8092Z7, "por", true) ? "pt" : (AbstractC7056w.m12391I0(m8092Z7, "fre", true) || AbstractC7056w.m12391I0(m8092Z7, "fra", true)) ? "fr" : (AbstractC7056w.m12391I0(m8092Z7, "ger", true) || AbstractC7056w.m12391I0(m8092Z7, "deu", true)) ? "de" : AbstractC7056w.m12391I0(m8092Z7, "ita", true) ? "it" : AbstractC7056w.m12391I0(m8092Z7, "ara", true) ? "ar" : AbstractC7056w.m12391I0(m8092Z7, "rus", true) ? "ru" : AbstractC7056w.m12391I0(m8092Z7, "ind", true) ? "id" : AbstractC7056w.m12391I0(m8092Z7, "kor", true) ? "ko" : AbstractC7056w.m12391I0(m8092Z7, "jap", true) ? "ja" : (AbstractC7056w.m12391I0(m8092Z7, "chi", true) || AbstractC7056w.m12391I0(m8092Z7, "zho", true)) ? "zh" : "und", (String) null, (String) null, (Map) null, 56, (AbstractC5439f) null);
                    if (subtitleItem == null) {
                        arrayList6.add(subtitleItem);
                    }
                }
            }
            subtitleItem = null;
            if (subtitleItem == null) {
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList7 = new ArrayList();
        int size4 = arrayList6.size();
        while (i8 < size4) {
            Object obj7 = arrayList6.get(i8);
            i8++;
            if (hashSet.add(((SubtitleItem) obj7).getUrl())) {
                arrayList7.add(obj7);
            }
        }
        return new SourcesResult(arrayList4, arrayList7, null, null, 0L, 16, null);
    }

    /* renamed from: Z */
    public static String m8092Z(String str, C11869z c11869z) {
        Object obj = c11869z.get(str);
        AbstractC11841E abstractC11841E = obj instanceof AbstractC11841E ? (AbstractC11841E) obj : null;
        if (abstractC11841E != null) {
            return AbstractC11858o.m19048e(abstractC11841E);
        }
        return null;
    }

    /* renamed from: a */
    public static final void m8093a(String str, InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2, C5155q c5155q, int i8) {
        AbstractC5444k.m9028h(interfaceC5040a, "onAccepted");
        AbstractC5444k.m9028h(interfaceC5040a2, "onDiscard");
        c5155q.m8509a0(-1740708322);
        int i9 = i8 | (c5155q.m8520g(str) ? 4 : 2);
        if ((i9 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            Context context = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
            Object m8497O = c5155q.m8497O();
            Object obj = C5145l.f20694a;
            if (m8497O == obj) {
                m8497O = AbstractC5147m.m8440k(AbstractC5157r.m8548C(c5155q), c5155q);
            }
            C10207e c10207e = ((C5171y) m8497O).f20858m;
            c5155q.m8506Y(1849434622);
            Object m8497O2 = c5155q.m8497O();
            C5112U c5112u = C5112U.f20651r;
            if (m8497O2 == obj) {
                m8497O2 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u);
                c5155q.m8525i0(m8497O2);
            }
            InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O2;
            Object m507h = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h == obj) {
                m507h = AbstractC5157r.m8564S(null, c5112u);
                c5155q.m8525i0(m507h);
            }
            InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) m507h;
            c5155q.m8536q(false);
            boolean booleanValue = ((Boolean) interfaceC5122Z.getValue()).booleanValue();
            String str2 = (String) interfaceC5122Z2.getValue();
            c5155q.m8506Y(-1224400529);
            boolean m8524i = c5155q.m8524i(c10207e) | c5155q.m8524i(context);
            Object m8497O3 = c5155q.m8497O();
            if (m8524i || m8497O3 == obj) {
                Object c3034c = new C3034c(c10207e, interfaceC5122Z, interfaceC5122Z2, context, interfaceC5040a);
                c5155q.m8525i0(c3034c);
                m8497O3 = c3034c;
            }
            c5155q.m8536q(false);
            AbstractC5852a.m9665d("Send crash diagnostics?", "This creates a full crash, device, performance, playback and network timing report and opens Android's share sheet. Passwords, cookies, tokens and sensitive links are removed.", str, false, "Don't send", booleanValue, str2, interfaceC5040a2, (InterfaceC5042c) m8497O3, c5155q, ((i9 << 6) & 896) | 12610566, 0);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3036d(str, interfaceC5040a, interfaceC5040a2, i8, 0);
        }
    }

    /* renamed from: a0 */
    public static String m8094a0(String str, C11869z c11869z) {
        Object obj = c11869z.get(str);
        AbstractC11841E abstractC11841E = obj instanceof AbstractC11841E ? (AbstractC11841E) obj : null;
        if (abstractC11841E != null) {
            return AbstractC11858o.m19048e(abstractC11841E);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0183 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0113 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0050  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m8095b(InterfaceC0497e interfaceC0497e, InterfaceC7738q interfaceC7738q, C0488K c0488k, C0253r0 c0253r0, InterfaceC0232h interfaceC0232h, InterfaceC0226e interfaceC0226e, C12025m c12025m, boolean z8, InterfaceC5042c interfaceC5042c, C5155q c5155q, int i8, int i9) {
        InterfaceC7738q interfaceC7738q2;
        C0488K c0488k2;
        int i10;
        int i11;
        C0253r0 c0253r02;
        InterfaceC0232h interfaceC0232h2;
        int i12;
        int i13;
        C0488K c0488k3;
        C0253r0 c0253r03;
        boolean m8520g;
        Object m8497O;
        C12025m c12025m2;
        C0253r0 c0253r04;
        int i14;
        InterfaceC7738q interfaceC7738q3;
        boolean z9;
        int i15;
        boolean z10;
        Object m8497O2;
        C0488K c0488k4;
        C0253r0 c0253r05;
        boolean z11;
        C12025m c12025m3;
        C5154p0 m8541v;
        c5155q.m8509a0(1485410512);
        int i16 = (c5155q.m8520g(interfaceC0497e) ? 4 : 2) | i8;
        int i17 = i9 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i8 & 48) == 0) {
            interfaceC7738q2 = interfaceC7738q;
            i16 |= c5155q.m8520g(interfaceC7738q2) ? 32 : 16;
            if ((i9 & 4) != 0) {
                c0488k2 = c0488k;
                if (c5155q.m8520g(c0488k2)) {
                    i10 = 256;
                    int i18 = i16 | i10;
                    i11 = i9 & 8;
                    if (i11 != 0) {
                        i18 |= 3072;
                    } else if ((i8 & 3072) == 0) {
                        c0253r02 = c0253r0;
                        i18 |= c5155q.m8520g(c0253r02) ? 2048 : 1024;
                        int i19 = i18 | 24576;
                        if ((i8 & 196608) != 0) {
                            interfaceC0232h2 = interfaceC0232h;
                            i19 |= c5155q.m8520g(interfaceC0232h2) ? 131072 : 65536;
                        } else {
                            interfaceC0232h2 = interfaceC0232h;
                        }
                        if ((1572864 & i8) == 0) {
                            i19 |= c5155q.m8520g(interfaceC0226e) ? 1048576 : 524288;
                        }
                        i12 = i19 | 104857600 | (!c5155q.m8524i(interfaceC5042c) ? 536870912 : 268435456);
                        if ((i12 & 306783379) == 306783378 || !c5155q.m8487E()) {
                            c5155q.m8502U();
                            i13 = i8 & 1;
                            Object obj = C5145l.f20694a;
                            boolean z12 = true;
                            if (i13 != 0 || c5155q.m8485C()) {
                                InterfaceC7738q interfaceC7738q4 = i17 == 0 ? C7735n.f31624m : interfaceC7738q2;
                                if ((i9 & 4) == 0) {
                                    c0488k3 = AbstractC0491N.m1263a(0, 3, c5155q);
                                    i12 &= -897;
                                } else {
                                    c0488k3 = c0488k2;
                                }
                                if (i11 == 0) {
                                    float f8 = 0;
                                    c0253r03 = new C0253r0(f8, f8, f8, f8);
                                } else {
                                    c0253r03 = c0253r02;
                                }
                                C11405x m18411a = AbstractC11181e0.m18411a(c5155q);
                                m8520g = c5155q.m8520g(m18411a);
                                m8497O = c5155q.m8497O();
                                if (!m8520g || m8497O == obj) {
                                    m8497O = new C12025m(m18411a);
                                    c5155q.m8525i0(m8497O);
                                }
                                c12025m2 = (C12025m) m8497O;
                                c0253r04 = c0253r03;
                                i14 = i12 & (-29360129);
                                interfaceC7738q3 = interfaceC7738q4;
                                z9 = true;
                            } else {
                                c5155q.m8500S();
                                if ((i9 & 4) != 0) {
                                    i12 &= -897;
                                }
                                z9 = z8;
                                i14 = i12 & (-29360129);
                                interfaceC7738q3 = interfaceC7738q2;
                                c0488k3 = c0488k2;
                                c0253r04 = c0253r02;
                                c12025m2 = c12025m;
                            }
                            c5155q.m8537r();
                            int i20 = i14 >> 3;
                            i15 = (i20 & 896) | (i14 & 14) | ((i14 >> 15) & 112);
                            boolean z13 = ((((i15 & 14) ^ 6) <= 4 && c5155q.m8520g(interfaceC0497e)) || (i15 & 6) == 4) | ((((i15 & 112) ^ 48) <= 32 && c5155q.m8520g(interfaceC0226e)) || (i15 & 48) == 32);
                            if ((((i15 & 896) ^ 384) > 256 || !c5155q.m8520g(c0253r04)) && (i15 & 384) != 256) {
                                z12 = false;
                            }
                            z10 = z13 | z12;
                            m8497O2 = c5155q.m8497O();
                            if (!z10 || m8497O2 == obj) {
                                m8497O2 = new C0499g(new C0150x(c0253r04, interfaceC0497e, interfaceC0226e, 1));
                                c5155q.m8525i0(m8497O2);
                            }
                            int i21 = (i20 & 14) | 196608 | (i20 & 112) | (i14 & 7168) | 12607488;
                            int i22 = i14 << 9;
                            int i23 = (i14 >> 27) & 14;
                            boolean z14 = z9;
                            c0488k4 = c0488k3;
                            C12025m c12025m4 = c12025m2;
                            AbstractC5427e.m8916b(interfaceC7738q3, c0488k4, (C0499g) m8497O2, c0253r04, c12025m4, z14, interfaceC0232h2, interfaceC0226e, interfaceC5042c, c5155q, i21 | (234881024 & i22) | (i22 & 1879048192), i23);
                            c0253r05 = c0253r04;
                            z11 = z14;
                            c12025m3 = c12025m4;
                        } else {
                            c5155q.m8500S();
                            interfaceC7738q3 = interfaceC7738q2;
                            c0488k4 = c0488k2;
                            c0253r05 = c0253r02;
                            c12025m3 = c12025m;
                            z11 = z8;
                        }
                        m8541v = c5155q.m8541v();
                        if (m8541v == null) {
                            m8541v.f20721d = new C0501i(interfaceC0497e, interfaceC7738q3, c0488k4, c0253r05, interfaceC0232h, interfaceC0226e, c12025m3, z11, interfaceC5042c, i8, i9);
                            return;
                        }
                        return;
                    }
                    c0253r02 = c0253r0;
                    int i192 = i18 | 24576;
                    if ((i8 & 196608) != 0) {
                    }
                    if ((1572864 & i8) == 0) {
                    }
                    i12 = i192 | 104857600 | (!c5155q.m8524i(interfaceC5042c) ? 536870912 : 268435456);
                    if ((i12 & 306783379) == 306783378) {
                    }
                    c5155q.m8502U();
                    i13 = i8 & 1;
                    Object obj2 = C5145l.f20694a;
                    boolean z122 = true;
                    if (i13 != 0) {
                    }
                    if (i17 == 0) {
                    }
                    if ((i9 & 4) == 0) {
                    }
                    if (i11 == 0) {
                    }
                    C11405x m18411a2 = AbstractC11181e0.m18411a(c5155q);
                    m8520g = c5155q.m8520g(m18411a2);
                    m8497O = c5155q.m8497O();
                    if (!m8520g) {
                    }
                    m8497O = new C12025m(m18411a2);
                    c5155q.m8525i0(m8497O);
                    c12025m2 = (C12025m) m8497O;
                    c0253r04 = c0253r03;
                    i14 = i12 & (-29360129);
                    interfaceC7738q3 = interfaceC7738q4;
                    z9 = true;
                    c5155q.m8537r();
                    int i202 = i14 >> 3;
                    i15 = (i202 & 896) | (i14 & 14) | ((i14 >> 15) & 112);
                    boolean z132 = ((((i15 & 14) ^ 6) <= 4 && c5155q.m8520g(interfaceC0497e)) || (i15 & 6) == 4) | ((((i15 & 112) ^ 48) <= 32 && c5155q.m8520g(interfaceC0226e)) || (i15 & 48) == 32);
                    if (((i15 & 896) ^ 384) > 256) {
                    }
                    z122 = false;
                    z10 = z132 | z122;
                    m8497O2 = c5155q.m8497O();
                    if (!z10) {
                    }
                    m8497O2 = new C0499g(new C0150x(c0253r04, interfaceC0497e, interfaceC0226e, 1));
                    c5155q.m8525i0(m8497O2);
                    int i212 = (i202 & 14) | 196608 | (i202 & 112) | (i14 & 7168) | 12607488;
                    int i222 = i14 << 9;
                    int i232 = (i14 >> 27) & 14;
                    boolean z142 = z9;
                    c0488k4 = c0488k3;
                    C12025m c12025m42 = c12025m2;
                    AbstractC5427e.m8916b(interfaceC7738q3, c0488k4, (C0499g) m8497O2, c0253r04, c12025m42, z142, interfaceC0232h2, interfaceC0226e, interfaceC5042c, c5155q, i212 | (234881024 & i222) | (i222 & 1879048192), i232);
                    c0253r05 = c0253r04;
                    z11 = z142;
                    c12025m3 = c12025m42;
                    m8541v = c5155q.m8541v();
                    if (m8541v == null) {
                    }
                }
            } else {
                c0488k2 = c0488k;
            }
            i10 = 128;
            int i182 = i16 | i10;
            i11 = i9 & 8;
            if (i11 != 0) {
            }
            c0253r02 = c0253r0;
            int i1922 = i182 | 24576;
            if ((i8 & 196608) != 0) {
            }
            if ((1572864 & i8) == 0) {
            }
            i12 = i1922 | 104857600 | (!c5155q.m8524i(interfaceC5042c) ? 536870912 : 268435456);
            if ((i12 & 306783379) == 306783378) {
            }
            c5155q.m8502U();
            i13 = i8 & 1;
            Object obj22 = C5145l.f20694a;
            boolean z1222 = true;
            if (i13 != 0) {
            }
            if (i17 == 0) {
            }
            if ((i9 & 4) == 0) {
            }
            if (i11 == 0) {
            }
            C11405x m18411a22 = AbstractC11181e0.m18411a(c5155q);
            m8520g = c5155q.m8520g(m18411a22);
            m8497O = c5155q.m8497O();
            if (!m8520g) {
            }
            m8497O = new C12025m(m18411a22);
            c5155q.m8525i0(m8497O);
            c12025m2 = (C12025m) m8497O;
            c0253r04 = c0253r03;
            i14 = i12 & (-29360129);
            interfaceC7738q3 = interfaceC7738q4;
            z9 = true;
            c5155q.m8537r();
            int i2022 = i14 >> 3;
            i15 = (i2022 & 896) | (i14 & 14) | ((i14 >> 15) & 112);
            boolean z1322 = ((((i15 & 14) ^ 6) <= 4 && c5155q.m8520g(interfaceC0497e)) || (i15 & 6) == 4) | ((((i15 & 112) ^ 48) <= 32 && c5155q.m8520g(interfaceC0226e)) || (i15 & 48) == 32);
            if (((i15 & 896) ^ 384) > 256) {
            }
            z1222 = false;
            z10 = z1322 | z1222;
            m8497O2 = c5155q.m8497O();
            if (!z10) {
            }
            m8497O2 = new C0499g(new C0150x(c0253r04, interfaceC0497e, interfaceC0226e, 1));
            c5155q.m8525i0(m8497O2);
            int i2122 = (i2022 & 14) | 196608 | (i2022 & 112) | (i14 & 7168) | 12607488;
            int i2222 = i14 << 9;
            int i2322 = (i14 >> 27) & 14;
            boolean z1422 = z9;
            c0488k4 = c0488k3;
            C12025m c12025m422 = c12025m2;
            AbstractC5427e.m8916b(interfaceC7738q3, c0488k4, (C0499g) m8497O2, c0253r04, c12025m422, z1422, interfaceC0232h2, interfaceC0226e, interfaceC5042c, c5155q, i2122 | (234881024 & i2222) | (i2222 & 1879048192), i2322);
            c0253r05 = c0253r04;
            z11 = z1422;
            c12025m3 = c12025m422;
            m8541v = c5155q.m8541v();
            if (m8541v == null) {
            }
        }
        interfaceC7738q2 = interfaceC7738q;
        if ((i9 & 4) != 0) {
        }
        i10 = 128;
        int i1822 = i16 | i10;
        i11 = i9 & 8;
        if (i11 != 0) {
        }
        c0253r02 = c0253r0;
        int i19222 = i1822 | 24576;
        if ((i8 & 196608) != 0) {
        }
        if ((1572864 & i8) == 0) {
        }
        i12 = i19222 | 104857600 | (!c5155q.m8524i(interfaceC5042c) ? 536870912 : 268435456);
        if ((i12 & 306783379) == 306783378) {
        }
        c5155q.m8502U();
        i13 = i8 & 1;
        Object obj222 = C5145l.f20694a;
        boolean z12222 = true;
        if (i13 != 0) {
        }
        if (i17 == 0) {
        }
        if ((i9 & 4) == 0) {
        }
        if (i11 == 0) {
        }
        C11405x m18411a222 = AbstractC11181e0.m18411a(c5155q);
        m8520g = c5155q.m8520g(m18411a222);
        m8497O = c5155q.m8497O();
        if (!m8520g) {
        }
        m8497O = new C12025m(m18411a222);
        c5155q.m8525i0(m8497O);
        c12025m2 = (C12025m) m8497O;
        c0253r04 = c0253r03;
        i14 = i12 & (-29360129);
        interfaceC7738q3 = interfaceC7738q4;
        z9 = true;
        c5155q.m8537r();
        int i20222 = i14 >> 3;
        i15 = (i20222 & 896) | (i14 & 14) | ((i14 >> 15) & 112);
        boolean z13222 = ((((i15 & 14) ^ 6) <= 4 && c5155q.m8520g(interfaceC0497e)) || (i15 & 6) == 4) | ((((i15 & 112) ^ 48) <= 32 && c5155q.m8520g(interfaceC0226e)) || (i15 & 48) == 32);
        if (((i15 & 896) ^ 384) > 256) {
        }
        z12222 = false;
        z10 = z13222 | z12222;
        m8497O2 = c5155q.m8497O();
        if (!z10) {
        }
        m8497O2 = new C0499g(new C0150x(c0253r04, interfaceC0497e, interfaceC0226e, 1));
        c5155q.m8525i0(m8497O2);
        int i21222 = (i20222 & 14) | 196608 | (i20222 & 112) | (i14 & 7168) | 12607488;
        int i22222 = i14 << 9;
        int i23222 = (i14 >> 27) & 14;
        boolean z14222 = z9;
        c0488k4 = c0488k3;
        C12025m c12025m4222 = c12025m2;
        AbstractC5427e.m8916b(interfaceC7738q3, c0488k4, (C0499g) m8497O2, c0253r04, c12025m4222, z14222, interfaceC0232h2, interfaceC0226e, interfaceC5042c, c5155q, i21222 | (234881024 & i22222) | (i22222 & 1879048192), i23222);
        c0253r05 = c0253r04;
        z11 = z14222;
        c12025m3 = c12025m4222;
        m8541v = c5155q.m8541v();
        if (m8541v == null) {
        }
    }

    /* renamed from: b0 */
    public static double m8096b0(C2160Lc c2160Lc, List list) {
        Double valueOf;
        Iterator it = list.iterator();
        if (it.hasNext()) {
            String str = (String) it.next();
            C7047n c7047n = AbstractC2017B9.f7277a;
            double m4176p = AbstractC2017B9.m4176p(str, c2160Lc.f7854b);
            while (it.hasNext()) {
                String str2 = (String) it.next();
                C7047n c7047n2 = AbstractC2017B9.f7277a;
                m4176p = Math.max(m4176p, AbstractC2017B9.m4176p(str2, c2160Lc.f7854b));
            }
            valueOf = Double.valueOf(m4176p);
        } else {
            valueOf = null;
        }
        if (valueOf != null) {
            return valueOf.doubleValue();
        }
        return 0.0d;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0040 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x003e -> B:10:0x0041). Please report as a decompilation issue!!! */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m8097c(C0281L c0281l, AbstractC3095a abstractC3095a) {
        C3145s c3145s;
        int i8;
        int size;
        int i9;
        if (abstractC3095a instanceof C3145s) {
            c3145s = (C3145s) abstractC3095a;
            int i10 = c3145s.f11267r;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3145s.f11267r = i10 - Integer.MIN_VALUE;
                Object obj = c3145s.f11266q;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c3145s.f11267r;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    EnumC0294k enumC0294k = EnumC0294k.f958n;
                    c3145s.f11265p = c0281l;
                    c3145s.f11267r = 1;
                    obj = c0281l.m614a(enumC0294k, c3145s);
                    if (obj == enumC2975a) {
                    }
                    C0293j c0293j = (C0293j) obj;
                    ?? r22 = c0293j.f953a;
                    size = r22.size();
                    i9 = 0;
                    while (i9 < size) {
                    }
                    return c0293j;
                }
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c0281l = c3145s.f11265p;
                AbstractC4759u.m7881Y(obj);
                C0293j c0293j2 = (C0293j) obj;
                ?? r222 = c0293j2.f953a;
                size = r222.size();
                i9 = 0;
                while (i9 < size) {
                    if (AbstractC0277H.m597b((C0305v) r222.get(i9))) {
                        i9++;
                    } else {
                        EnumC0294k enumC0294k2 = EnumC0294k.f958n;
                        c3145s.f11265p = c0281l;
                        c3145s.f11267r = 1;
                        obj = c0281l.m614a(enumC0294k2, c3145s);
                        if (obj == enumC2975a) {
                            return enumC2975a;
                        }
                        C0293j c0293j22 = (C0293j) obj;
                        ?? r2222 = c0293j22.f953a;
                        size = r2222.size();
                        i9 = 0;
                        while (i9 < size) {
                        }
                    }
                }
                return c0293j22;
            }
        }
        c3145s = new C3145s(abstractC3095a);
        Object obj2 = c3145s.f11266q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c3145s.f11267r;
        if (i8 != 0) {
        }
    }

    /* renamed from: c0 */
    public static String m8098c0(int i8) {
        if (i8 == 0) {
            return "Blocking";
        }
        if (i8 == 1) {
            return "Optional";
        }
        if (i8 == 2) {
            return "Async";
        }
        return "Invalid(value=" + i8 + ')';
    }

    /* renamed from: d */
    public static final ArrayList m8099d(int i8, int i9, int i10) {
        int i11 = i8 - ((i9 - 1) * i10);
        int i12 = i11 / i9;
        int i13 = i11 % i9;
        ArrayList arrayList = new ArrayList(i9);
        int i14 = 0;
        while (i14 < i9) {
            arrayList.add(Integer.valueOf((i14 < i13 ? 1 : 0) + i12));
            i14++;
        }
        return arrayList;
    }

    /* renamed from: d0 */
    public static String m8100d0(InterfaceC5662h interfaceC5662h) {
        String str;
        if (interfaceC5662h instanceof C5655a) {
            return "anilili://anime/" + ((C5655a) interfaceC5662h).f22567a;
        }
        if (!(interfaceC5662h instanceof C5661g)) {
            if (interfaceC5662h instanceof C5660f) {
                return AbstractC5147m.m8427F("anilili://search?q=", URLEncoder.encode(((C5660f) interfaceC5662h).f22570a, "UTF-8"));
            }
            throw new C0907f();
        }
        C5661g c5661g = (C5661g) interfaceC5662h;
        String m9458b = c5661g.m9458b();
        Double d8 = c5661g.f22573c;
        if (d8 == null || (str = AbstractC10303E.m16468v((long) Math.floor(d8.doubleValue()), "?t=")) == null) {
            str = "";
        }
        return "anilili://watch/" + c5661g.f22571a + "/" + m9458b + str;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002f  */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.Object, java.util.List] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m8101e(C0281L c0281l, C0445e c0445e, C0047P c0047p, C0293j c0293j, AbstractC3095a abstractC3095a) {
        C3146t c3146t;
        int i8;
        C3117N c3117n;
        boolean z8;
        C1860h0 c1860h0;
        C0281L c0281l2 = c0281l;
        C0445e c0445e2 = c0445e;
        int i9 = 0;
        if (abstractC3095a instanceof C3146t) {
            c3146t = (C3146t) abstractC3095a;
            int i10 = c3146t.f11271s;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3146t.f11271s = i10 - Integer.MIN_VALUE;
                C3146t c3146t2 = c3146t;
                Object obj = c3146t2.f11270r;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c3146t2.f11271s;
                if (i8 == 0) {
                    if (i8 == 1) {
                        C0445e c0445e3 = c3146t2.f11269q;
                        C0281L c0281l3 = c3146t2.f11268p;
                        AbstractC4759u.m7881Y(obj);
                        if (((Boolean) obj).booleanValue()) {
                            ?? r12 = c0281l3.f916q.f923E.f953a;
                            int size = r12.size();
                            while (i9 < size) {
                                C0305v c0305v = (C0305v) r12.get(i9);
                                if (AbstractC0277H.m598c(c0305v)) {
                                    c0305v.m695a();
                                }
                                i9++;
                            }
                        }
                        c0445e3.getClass();
                        return C0900B.f3255a;
                    }
                    if (i8 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C0445e c0445e4 = c3146t2.f11269q;
                    C0281L c0281l4 = c3146t2.f11268p;
                    AbstractC4759u.m7881Y(obj);
                    c0445e2 = c0445e4;
                    c0281l2 = c0281l4;
                    if (((Boolean) obj).booleanValue()) {
                        ?? r02 = c0281l2.f916q.f923E.f953a;
                        int size2 = r02.size();
                        while (i9 < size2) {
                            C0305v c0305v2 = (C0305v) r02.get(i9);
                            if (AbstractC0277H.m598c(c0305v2)) {
                                c0305v2.m695a();
                            }
                            i9++;
                        }
                    }
                    c0445e2.getClass();
                    return C0900B.f3255a;
                }
                AbstractC4759u.m7881Y(obj);
                C0305v c0305v3 = (C0305v) c0047p.f107p;
                C0305v c0305v4 = (C0305v) c0293j.f953a.get(0);
                if (c0305v3 != null) {
                    long j8 = c0305v4.f974b - c0305v3.f974b;
                    InterfaceC1614j1 interfaceC1614j1 = (InterfaceC1614j1) c0047p.f106o;
                    if (j8 < interfaceC1614j1.mo2831b()) {
                        float f8 = AbstractC11956J.f50512a;
                        if (C10333c.m16531d(C10333c.m16536i(c0305v3.f975c, c0305v4.f975c)) < (c0305v3.f981i == 2 ? interfaceC1614j1.mo2833d() * AbstractC11956J.f50512a : interfaceC1614j1.mo2833d())) {
                            c0047p.f105n++;
                            c0047p.f107p = c0305v4;
                            C0305v c0305v5 = (C0305v) c0293j.f953a.get(0);
                            int i11 = c0047p.f105n;
                            C0061c c0061c = i11 == 1 ? i11 != 2 ? C3142p.f11255f : C3142p.f11254e : C3142p.f11253d;
                            long j9 = c0305v5.f975c;
                            c3117n = (C3117N) c0445e2.f1553n;
                            if (c3117n.m5518h() || c3117n.m5520j().f20867a.f13147m.length() == 0 || (c1860h0 = c3117n.f11163d) == null || c1860h0.m3921d() == null) {
                                z8 = false;
                            } else {
                                C10257p c10257p = c3117n.f11169j;
                                if (c10257p != null) {
                                    c10257p.m16366b();
                                }
                                c3117n.f11172m = j9;
                                c3117n.f11177r = -1;
                                c3117n.m5516f(true);
                                c0445e2.m1066L(c3117n.m5520j(), c3117n.f11172m, true, c0061c);
                                z8 = true;
                            }
                            if (z8) {
                                C0513u c0513u = new C0513u(c0445e2, 12, c0061c);
                                c3146t2.f11268p = c0281l2;
                                c3146t2.f11269q = c0445e2;
                                c3146t2.f11271s = 2;
                                obj = AbstractC11956J.m19187g(c0281l2, c0305v5.f973a, c0513u, c3146t2);
                                if (obj == enumC2975a) {
                                    return enumC2975a;
                                }
                                if (((Boolean) obj).booleanValue()) {
                                }
                                c0445e2.getClass();
                            }
                            return C0900B.f3255a;
                        }
                    }
                }
                c0047p.f105n = 1;
                c0047p.f107p = c0305v4;
                C0305v c0305v52 = (C0305v) c0293j.f953a.get(0);
                int i112 = c0047p.f105n;
                C0061c c0061c2 = i112 == 1 ? i112 != 2 ? C3142p.f11255f : C3142p.f11254e : C3142p.f11253d;
                long j92 = c0305v52.f975c;
                c3117n = (C3117N) c0445e2.f1553n;
                if (c3117n.m5518h()) {
                }
                z8 = false;
                if (z8) {
                }
                return C0900B.f3255a;
            }
        }
        c3146t = new C3146t(abstractC3095a);
        C3146t c3146t22 = c3146t;
        Object obj2 = c3146t22.f11270r;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c3146t22.f11271s;
        if (i8 == 0) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x00ab, code lost:
    
        if (r14 == r2) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0068 A[Catch: CancellationException -> 0x0030, TryCatch #0 {CancellationException -> 0x0030, blocks: (B:12:0x002b, B:13:0x00ae, B:15:0x00b6, B:17:0x00c2, B:19:0x00ce, B:21:0x00d1, B:24:0x00d3, B:28:0x00d7, B:32:0x0041, B:34:0x0064, B:36:0x0068, B:38:0x0074, B:39:0x0081, B:43:0x0094, B:47:0x007d, B:49:0x004b), top: B:7:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* JADX WARN: Type inference failed for: r11v7, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.lang.Object, java.util.List] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m8102f(C0281L c0281l, InterfaceC1886u0 interfaceC1886u0, C0293j c0293j, AbstractC3095a abstractC3095a) {
        C3149w c3149w;
        int i8;
        C0305v c0305v;
        C0305v c0305v2;
        int i9 = 1;
        try {
            if (abstractC3095a instanceof C3149w) {
                c3149w = (C3149w) abstractC3095a;
                int i10 = c3149w.f11285t;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c3149w.f11285t = i10 - Integer.MIN_VALUE;
                    Object obj = c3149w.f11284s;
                    EnumC2975a enumC2975a = EnumC2975a.f10724m;
                    i8 = c3149w.f11285t;
                    if (i8 != 0) {
                        AbstractC4759u.m7881Y(obj);
                        c0305v = (C0305v) AbstractC1147p.m2299K0(c0293j.f953a);
                        long j8 = c0305v.f973a;
                        c3149w.f11281p = c0281l;
                        c3149w.f11282q = interfaceC1886u0;
                        c3149w.f11283r = c0305v;
                        c3149w.f11285t = 1;
                        obj = AbstractC11956J.m19184d(c0281l, j8, c3149w);
                        if (obj == enumC2975a) {
                            return enumC2975a;
                        }
                    } else {
                        if (i8 != 1) {
                            if (i8 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            interfaceC1886u0 = c3149w.f11282q;
                            c0281l = c3149w.f11281p;
                            AbstractC4759u.m7881Y(obj);
                            if (((Boolean) obj).booleanValue()) {
                                ?? r11 = c0281l.f916q.f923E.f953a;
                                int size = r11.size();
                                for (int i11 = 0; i11 < size; i11++) {
                                    C0305v c0305v3 = (C0305v) r11.get(i11);
                                    if (AbstractC0277H.m598c(c0305v3)) {
                                        c0305v3.m695a();
                                    }
                                }
                                interfaceC1886u0.mo3927a();
                            } else {
                                interfaceC1886u0.onCancel();
                            }
                            return C0900B.f3255a;
                        }
                        C0305v c0305v4 = c3149w.f11283r;
                        interfaceC1886u0 = c3149w.f11282q;
                        C0281L c0281l2 = c3149w.f11281p;
                        AbstractC4759u.m7881Y(obj);
                        c0305v = c0305v4;
                        c0281l = c0281l2;
                    }
                    c0305v2 = (C0305v) obj;
                    if (c0305v2 != null) {
                        long j9 = c0305v2.f975c;
                        InterfaceC1614j1 m618e = c0281l.m618e();
                        int i12 = c0305v.f981i;
                        float f8 = AbstractC11956J.f50512a;
                        if (C10333c.m16531d(C10333c.m16536i(c0305v.f975c, j9)) < (i12 == 2 ? m618e.mo2833d() * AbstractC11956J.f50512a : m618e.mo2833d())) {
                            interfaceC1886u0.mo3929c(j9);
                            long j10 = c0305v2.f973a;
                            C1874o0 c1874o0 = new C1874o0(interfaceC1886u0, i9);
                            c3149w.f11281p = c0281l;
                            c3149w.f11282q = interfaceC1886u0;
                            c3149w.f11283r = null;
                            c3149w.f11285t = 2;
                            obj = AbstractC11956J.m19187g(c0281l, j10, c1874o0, c3149w);
                        }
                    }
                    return C0900B.f3255a;
                }
            }
            if (i8 != 0) {
            }
            c0305v2 = (C0305v) obj;
            if (c0305v2 != null) {
            }
            return C0900B.f3255a;
        } catch (CancellationException e3) {
            interfaceC1886u0.onCancel();
            throw e3;
        }
        c3149w = new C3149w(abstractC3095a);
        Object obj2 = c3149w.f11284s;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c3149w.f11285t;
    }

    /* renamed from: g */
    public static int m8103g(Exception exc) {
        for (Throwable th : AbstractC6904o.m12198A0(AbstractC6904o.m12207t0(exc, new C2394d2(26)), 8)) {
            if ((th instanceof SocketException) || (th instanceof UnknownHostException) || (th instanceof InterruptedIOException) || (th instanceof EOFException) || (th instanceof SSLException)) {
                return 20;
            }
            C3171b c3171b = th instanceof C3171b ? (C3171b) th : null;
            if ((c3171b != null ? c3171b.f11448m.f11449a : null) == EnumC3170a.f11443z0) {
                return 20;
            }
        }
        return 6;
    }

    /* renamed from: h */
    public static final CursorAnchorInfo m8104h(CursorAnchorInfo.Builder builder, C5176B c5176b, InterfaceC5207u interfaceC5207u, C3613I c3613i, Matrix matrix, C10334d c10334d, C10334d c10334d2, boolean z8, boolean z9, boolean z10, boolean z11) {
        builder.reset();
        builder.setMatrix(matrix);
        int m6720e = C3616L.m6720e(c5176b.f20868b);
        builder.setSelectionRange(m6720e, C3616L.m6719d(c5176b.f20868b));
        EnumC6306h enumC6306h = EnumC6306h.f25488n;
        if (z8 && m6720e >= 0) {
            int mo3886e = interfaceC5207u.mo3886e(m6720e);
            C10334d m6700c = c3613i.m6700c(mo3886e);
            float m6300D = AbstractC3487a.m6300D(m6700c.f44135a, 0.0f, (int) (c3613i.f13107c >> 32));
            boolean m8107k = m8107k(c10334d, m6300D, m6700c.f44136b);
            boolean m8107k2 = m8107k(c10334d, m6300D, m6700c.f44138d);
            boolean z12 = c3613i.m6698a(mo3886e) == enumC6306h;
            int i8 = (m8107k || m8107k2) ? 1 : 0;
            if (!m8107k || !m8107k2) {
                i8 |= 2;
            }
            if (z12) {
                i8 |= 4;
            }
            float f8 = m6700c.f44136b;
            float f9 = m6700c.f44138d;
            builder.setInsertionMarkerLocation(m6300D, f8, f9, f9, i8);
        }
        if (z9) {
            C3616L c3616l = c5176b.f20869c;
            int m6720e2 = c3616l != null ? C3616L.m6720e(c3616l.f13121a) : -1;
            int m6719d = c3616l != null ? C3616L.m6719d(c3616l.f13121a) : -1;
            if (m6720e2 >= 0 && m6720e2 < m6719d) {
                builder.setComposingText(m6720e2, c5176b.f20867a.f13147m.subSequence(m6720e2, m6719d));
                int mo3886e2 = interfaceC5207u.mo3886e(m6720e2);
                int mo3886e3 = interfaceC5207u.mo3886e(m6719d);
                float[] fArr = new float[(mo3886e3 - mo3886e2) * 4];
                c3613i.f13106b.m6754a(AbstractC3489c.m6471m(mo3886e2, mo3886e3), fArr);
                for (int i9 = m6720e2; i9 < m6719d; i9++) {
                    int mo3886e4 = interfaceC5207u.mo3886e(i9);
                    int i10 = (mo3886e4 - mo3886e2) * 4;
                    float f10 = fArr[i10];
                    float f11 = fArr[i10 + 1];
                    float f12 = fArr[i10 + 2];
                    float f13 = fArr[i10 + 3];
                    c10334d.getClass();
                    int i11 = (c10334d.f44137c <= f10 || f12 <= c10334d.f44135a || c10334d.f44138d <= f11 || f13 <= c10334d.f44136b) ? 0 : 1;
                    if (!m8107k(c10334d, f10, f11) || !m8107k(c10334d, f12, f13)) {
                        i11 |= 2;
                    }
                    if (c3613i.m6698a(mo3886e4) == enumC6306h) {
                        i11 |= 4;
                    }
                    builder.addCharacterBounds(i9, f10, f11, f12, f13, i11);
                }
            }
        }
        int i12 = Build.VERSION.SDK_INT;
        if (i12 >= 33 && z10) {
            AbstractC5188b.m8673a(builder, c10334d2);
        }
        if (i12 >= 34 && z11) {
            AbstractC5189c.m8674a(builder, c3613i, c10334d);
        }
        return builder.build();
    }

    /* renamed from: i */
    public static void m8105i(InterfaceC5884h interfaceC5884h) {
        if (interfaceC5884h != null) {
            try {
                interfaceC5884h.close();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: j */
    public static Object[] m8106j(Object[] objArr, Object[]... objArr2) {
        int length = objArr.length;
        for (Object[] objArr3 : objArr2) {
            length += objArr3.length;
        }
        Object[] copyOf = Arrays.copyOf(objArr, length);
        int length2 = objArr.length;
        for (Object[] objArr4 : objArr2) {
            System.arraycopy(objArr4, 0, copyOf, length2, objArr4.length);
            length2 += objArr4.length;
        }
        return copyOf;
    }

    /* renamed from: k */
    public static final boolean m8107k(C10334d c10334d, float f8, float f9) {
        return f8 <= c10334d.f44137c && c10334d.f44135a <= f8 && f9 <= c10334d.f44138d && c10334d.f44136b <= f9;
    }

    /* renamed from: l */
    public static ContextThemeWrapper m8108l(Context context, boolean z8) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, m8073G(context, !z8 ? R.attr.dialogTheme : R.attr.alertDialogTheme));
        return m8073G(contextThemeWrapper, R.attr.mediaRouteTheme) != 0 ? new ContextThemeWrapper(contextThemeWrapper, m8071E(contextThemeWrapper)) : contextThemeWrapper;
    }

    /* renamed from: o */
    public static final C1259Q m8109o(Exception exc, String str, Integer num, ArrayList arrayList) {
        String message;
        String m8075I;
        StringBuilder sb = new StringBuilder();
        sb.append(str == null ? "the television" : str);
        sb.append(":");
        sb.append(num.intValue());
        String sb2 = sb.toString();
        String str2 = null;
        if (str != null && (m8075I = m8075I(str)) != null && !arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i8 = 0;
            while (i8 < size) {
                Object obj = arrayList.get(i8);
                i8++;
                String m8075I2 = m8075I((String) obj);
                if (m8075I2 != null) {
                    arrayList2.add(m8075I2);
                }
            }
            if (!arrayList2.isEmpty() && !arrayList2.contains(m8075I)) {
                str2 = AbstractC5147m.m8445p("This phone is on ", AbstractC1147p.m2306R0(arrayList2, " and ", null, null, 0, null, new C0153a(21), 30), " but the television is on ", m8075I, ".x — they are on different networks, so they cannot reach each other. Put both on the same Wi-Fi.");
            }
        }
        if ((exc instanceof ConnectException) || ((message = exc.getMessage()) != null && AbstractC7049p.m12340O0(message, "ECONNREFUSED", true))) {
            return m8110p(EnumC3170a.f11381L0, new Object[]{sb2}, "The television's pairing screen has probably closed or moved on. Open \"Sign in from my phone\" on it again, then retry — and check the port matches the one it is showing, because it changes every time.");
        }
        if (exc instanceof SocketTimeoutException) {
            EnumC3170a enumC3170a = EnumC3170a.f11383M0;
            Object[] objArr = {sb2};
            if (str2 == null) {
                str2 = "The address is right but nothing answered. Most often this is the router refusing to let devices talk to each other — look for \"AP isolation\", \"client isolation\" or a guest network, and make sure both devices are on the main Wi-Fi.";
            }
            return m8110p(enumC3170a, objArr, str2);
        }
        if ((exc instanceof NoRouteToHostException) || (exc instanceof PortUnreachableException)) {
            EnumC3170a enumC3170a2 = EnumC3170a.f11385N0;
            Object[] objArr2 = {sb2};
            if (str2 == null) {
                str2 = "There is no route to that address. Check both devices are on the same network — not one on Wi-Fi and the other on a guest or work network.";
            }
            return m8110p(enumC3170a2, objArr2, str2);
        }
        if (exc instanceof UnknownHostException) {
            return m8110p(EnumC3170a.f11387O0, new Object[0], "\"" + (str == null ? "" : str) + "\" is not an address this phone can look up. Type it exactly as the television shows it, including the port after the colon.");
        }
        if (exc instanceof EOFException) {
            return m8110p(EnumC3170a.f11389P0, new Object[0], "It may have timed out, been cancelled there, or already have taken another connection. Reopen the pairing screen on the television and try again.");
        }
        if (exc instanceof C1263V) {
            EnumC3170a enumC3170a3 = EnumC3170a.f11391Q0;
            Object[] objArr3 = new Object[0];
            String message2 = exc.getMessage();
            if (message2 == null) {
                message2 = "The two devices did not agree on the handshake.";
            }
            return m8110p(enumC3170a3, objArr3, message2.concat(" Start again on both. If the codes never matched, do not continue — something else on the network answered instead of your television."));
        }
        EnumC3170a enumC3170a4 = EnumC3170a.f11397T0;
        Object[] objArr4 = new Object[0];
        String message3 = exc.getMessage();
        if (message3 == null) {
            message3 = exc.getClass().getSimpleName();
        }
        if (str2 == null) {
            str2 = "Reopen the pairing screen on the television and try again.";
        }
        return m8110p(enumC3170a4, objArr4, AbstractC1147p.m2306R0(AbstractC1145n.m2276j0(new String[]{message3, str2}), " ", null, null, 0, null, null, 62));
    }

    /* renamed from: p */
    public static final C1259Q m8110p(EnumC3170a enumC3170a, Object[] objArr, String str) {
        return new C1259Q(AbstractC1965l.m4113g(enumC3170a, Arrays.copyOf(objArr, objArr.length), str, 4));
    }

    /* renamed from: q */
    public static void m8111q(Context context, int i8, int i9, Integer num) {
        C4522w c4522w = new C4522w(ListProgressSyncWorker.class);
        C0911j[] c0911jArr = {new C0911j("anilist_id", Integer.valueOf(i8)), new C0911j("progress", Integer.valueOf(i9)), new C0911j("total_episodes", Integer.valueOf(num != null ? num.intValue() : -1))};
        C4486B c4486b = new C4486B();
        for (int i10 = 0; i10 < 3; i10++) {
            C0911j c0911j = c0911jArr[i10];
            c4486b.m7543b(c0911j.f3269n, (String) c0911j.f3268m);
        }
        c4522w.f17410c.f26278e = c4486b.m7542a();
        C4523x c4523x = (C4523x) ((C4522w) ((C4522w) ((C4522w) c4522w.m7553f(new C4503d(new C6841h(null), 2, false, false, false, false, -1L, -1L, Build.VERSION.SDK_INT >= 24 ? AbstractC1147p.m2337w1(new LinkedHashSet()) : C1120B.f3914m))).m7552e(1, 30L, TimeUnit.SECONDS)).m7550a("list-progress")).m7551b();
        Context applicationContext = context.getApplicationContext();
        AbstractC5444k.m9027g(applicationContext, "getApplicationContext(...)");
        C4757s.m7851g(applicationContext).m7549a("list-progress:" + i8, 4, c4523x);
        C3057n0 c3057n0 = C3057n0.f11008a;
        Object obj = num == null ? "unknown" : num;
        StringBuilder m517r = AbstractC0203L.m517r(i8, i9, "List progress queued id=", " episode=", " total=");
        m517r.append(obj);
        c3057n0.m5415e(m517r.toString());
    }

    /* renamed from: r */
    public static final boolean m8112r(int i8, int i9) {
        return i8 == i9;
    }

    /* renamed from: s */
    public static final boolean m8113s(int i8, int i9) {
        return i8 == i9;
    }

    /* renamed from: t */
    public static final boolean m8114t(int i8, Integer num) {
        if (num != null) {
            if (num.intValue() <= 0) {
                num = null;
            }
            if (num != null && i8 >= num.intValue()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: u */
    public static synchronized AudioManager m8115u(Context context) {
        synchronized (AbstractC4881d.class) {
            try {
                Context applicationContext = context.getApplicationContext();
                if (applicationContext != null) {
                    f19493a = null;
                }
                AudioManager audioManager = f19493a;
                if (audioManager != null) {
                    return audioManager;
                }
                Looper myLooper = Looper.myLooper();
                if (myLooper != null && myLooper != Looper.getMainLooper()) {
                    C5625h c5625h = new C5625h();
                    AbstractC5619b.m9344q().execute(new RunnableC0045N(applicationContext, 15, c5625h));
                    c5625h.m9373c();
                    AudioManager audioManager2 = f19493a;
                    audioManager2.getClass();
                    return audioManager2;
                }
                AudioManager audioManager3 = (AudioManager) applicationContext.getSystemService("audio");
                f19493a = audioManager3;
                audioManager3.getClass();
                return audioManager3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: v */
    public static final C11428g m8116v() {
        C11428g c11428g = f19494b;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("AutoMirrored.Filled.Backspace", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        C5144k0 c5144k0 = new C5144k0(3);
        c5144k0.m8413q(22.0f, 3.0f);
        c5144k0.m8411o(7.0f, 3.0f);
        c5144k0.m8407k(-0.69f, 0.0f, -1.23f, 0.35f, -1.59f, 0.88f);
        c5144k0.m8411o(0.0f, 12.0f);
        c5144k0.m8412p(5.41f, 8.11f);
        c5144k0.m8407k(0.36f, 0.53f, 0.9f, 0.89f, 1.59f, 0.89f);
        c5144k0.m8410n(15.0f);
        c5144k0.m8407k(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        c5144k0.m8411o(24.0f, 5.0f);
        c5144k0.m8407k(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(19.0f, 15.59f);
        c5144k0.m8411o(17.59f, 17.0f);
        c5144k0.m8411o(14.0f, 13.41f);
        c5144k0.m8411o(10.41f, 17.0f);
        c5144k0.m8411o(9.0f, 15.59f);
        c5144k0.m8411o(12.59f, 12.0f);
        c5144k0.m8411o(9.0f, 8.41f);
        c5144k0.m8411o(10.41f, 7.0f);
        c5144k0.m8411o(14.0f, 10.59f);
        c5144k0.m8411o(17.59f, 7.0f);
        c5144k0.m8411o(19.0f, 8.41f);
        c5144k0.m8411o(15.41f, 12.0f);
        c5144k0.m8411o(19.0f, 15.59f);
        c5144k0.m8405i();
        C11427f.m18650a(c11427f, c5144k0.f20693a, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f19494b = m18651b;
        return m18651b;
    }

    /* renamed from: w */
    public static final C11428g m8117w() {
        C11428g c11428g = f19496d;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Filled.Close", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        C5144k0 c5144k0 = new C5144k0(3);
        c5144k0.m8413q(19.0f, 6.41f);
        c5144k0.m8411o(17.59f, 5.0f);
        c5144k0.m8411o(12.0f, 10.59f);
        c5144k0.m8411o(6.41f, 5.0f);
        c5144k0.m8411o(5.0f, 6.41f);
        c5144k0.m8411o(10.59f, 12.0f);
        c5144k0.m8411o(5.0f, 17.59f);
        c5144k0.m8411o(6.41f, 19.0f);
        c5144k0.m8411o(12.0f, 13.41f);
        c5144k0.m8411o(17.59f, 19.0f);
        c5144k0.m8411o(19.0f, 17.59f);
        c5144k0.m8411o(13.41f, 12.0f);
        c5144k0.m8405i();
        C11427f.m18650a(c11427f, c5144k0.f20693a, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f19496d = m18651b;
        return m18651b;
    }

    /* renamed from: x */
    public static int m8118x(Context context) {
        return AbstractC10109a.m16164c(-1, m8072F(context, R.attr.colorPrimary)) >= 3.0d ? -1 : -570425344;
    }

    /* renamed from: y */
    public static float m8119y(Context context) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(android.R.attr.disabledAlpha, typedValue, true)) {
            return typedValue.getFloat();
        }
        return 0.5f;
    }

    /* renamed from: z */
    public static final C11428g m8120z() {
        C11428g c11428g = f19497e;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Filled.FastRewind", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        C5144k0 c5144k0 = new C5144k0(3);
        c5144k0.m8413q(11.0f, 18.0f);
        c5144k0.m8411o(11.0f, 6.0f);
        c5144k0.m8412p(-8.5f, 6.0f);
        c5144k0.m8412p(8.5f, 6.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(11.5f, 12.0f);
        c5144k0.m8412p(8.5f, 6.0f);
        c5144k0.m8411o(20.0f, 6.0f);
        c5144k0.m8412p(-8.5f, 6.0f);
        c5144k0.m8405i();
        C11427f.m18650a(c11427f, c5144k0.f20693a, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f19497e = m18651b;
        return m18651b;
    }

    /* renamed from: m */
    public C4667S m8121m(C3752a c3752a) {
        ByteBuffer byteBuffer = c3752a.f27786q;
        byteBuffer.getClass();
        AbstractC3489c.m6489z(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        return mo7211n(c3752a, byteBuffer);
    }

    /* renamed from: n */
    public abstract C4667S mo7211n(C3752a c3752a, ByteBuffer byteBuffer);
}
