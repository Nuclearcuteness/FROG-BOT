package p005A4;

import android.R;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.foundation.layout.LayoutWeightElement;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.chromium.net.UrlRequest;
import p026D.C0507o;
import p026D.C0515w;
import p041E6.C0907f;
import p041E6.C0915n;
import p041E6.C0925x;
import p044F0.C1033k;
import p044F0.C1040q;
import p044F0.InterfaceC0996I;
import p044F0.InterfaceC0997J;
import p044F0.InterfaceC1038o;
import p044F0.InterfaceC1044u;
import p062H0.AbstractC1364U;
import p062H0.InterfaceC1405r0;
import p062H0.InterfaceC1418y;
import p071I1.AbstractC1675M;
import p072I2.InterfaceC1724I;
import p109M4.C3057n0;
import p121O0.C3220h;
import p129P.AbstractC3489c;
import p137Q0.C3606B;
import p150R4.C3906j3;
import p186V6.InterfaceC5042c;
import p188W.C5144k0;
import p188W.C5155q;
import p195W6.AbstractC5444k;
import p199X1.C5642y;
import p247c4.C6491A;
import p261e0.C6928a;
import p266e7.AbstractC7049p;
import p295i0.InterfaceC7738q;
import p407v.AbstractC11375i;

/* renamed from: A4.m */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC0165m {
    /* renamed from: A */
    public static String m378A(String str, String str2, String str3, String str4, String str5) {
        AbstractC5444k.m9027g(str, str2);
        return str3 + str4 + str5;
    }

    /* renamed from: B */
    public static String m379B(StringBuilder sb, List list, String str) {
        sb.append(list);
        sb.append(str);
        return sb.toString();
    }

    /* renamed from: C */
    public static void m380C(C5144k0 c5144k0, float f8, float f9, float f10) {
        c5144k0.m8411o(f8, f9);
        c5144k0.m8421y(f10);
        c5144k0.m8405i();
    }

    /* renamed from: D */
    public static void m381D(String str, String str2, String str3, String str4, C3057n0 c3057n0) {
        c3057n0.m5415e(str + str2 + str3 + str4);
    }

    /* renamed from: E */
    public static void m382E(String str, ArrayList arrayList) {
        arrayList.add(AbstractC7049p.m12333E1(str).toString());
    }

    /* renamed from: F */
    public static /* synthetic */ void m383F(AtomicReference atomicReference, Throwable th) {
        while (!atomicReference.compareAndSet(null, th) && atomicReference.get() == null) {
        }
    }

    /* renamed from: G */
    public static /* synthetic */ boolean m384G(C3606B c3606b) {
        return c3606b != null;
    }

    /* renamed from: H */
    public static /* synthetic */ boolean m385H(C6491A c6491a) {
        return c6491a != null;
    }

    /* renamed from: I */
    public static /* synthetic */ boolean m386I(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, C0915n c0915n, Object obj) {
        C0925x c0925x = C0925x.f3290a;
        while (!atomicReferenceFieldUpdater.compareAndSet(c0915n, c0925x, obj)) {
            if (atomicReferenceFieldUpdater.get(c0915n) != c0925x) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: J */
    public static /* synthetic */ String m387J(int i8) {
        switch (i8) {
            case 1:
                return "NO_ERROR";
            case 2:
                return "PROTOCOL_ERROR";
            case 3:
                return "INTERNAL_ERROR";
            case 4:
                return "FLOW_CONTROL_ERROR";
            case 5:
                return "SETTINGS_TIMEOUT";
            case 6:
                return "STREAM_CLOSED";
            case 7:
                return "FRAME_SIZE_ERROR";
            case 8:
                return "REFUSED_STREAM";
            case 9:
                return "CANCEL";
            case 10:
                return "COMPRESSION_ERROR";
            case 11:
                return "CONNECT_ERROR";
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                return "ENHANCE_YOUR_CALM";
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                return "INADEQUATE_SECURITY";
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                return "HTTP_1_1_REQUIRED";
            default:
                return "null";
        }
    }

    /* renamed from: K */
    public static InterfaceC7738q m388K(InterfaceC7738q interfaceC7738q) {
        if (1.0f > 0.0d) {
            return interfaceC7738q.mo483j(new LayoutWeightElement(1.0f, true));
        }
        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero");
    }

    /* renamed from: a */
    public static int m389a(InterfaceC1044u interfaceC1044u, AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        int i9 = 2;
        return interfaceC1044u.mo562g(new C1040q(abstractC1364U, abstractC1364U.getLayoutDirection()), new C1033k(interfaceC0996I, i9, i9, 1), AbstractC3489c.m6451c(0, i8, 0, 13)).mo969d();
    }

    /* renamed from: b */
    public static int m390b(InterfaceC0997J interfaceC0997J, InterfaceC1038o interfaceC1038o, List list, int i8) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i9 = 0; i9 < size; i9++) {
            int i10 = 2;
            arrayList.add(new C1033k((InterfaceC0996I) list.get(i9), i10, i10, 0));
        }
        return interfaceC0997J.mo469i(new C1040q(interfaceC1038o, interfaceC1038o.getLayoutDirection()), arrayList, AbstractC3489c.m6451c(0, i8, 0, 13)).mo969d();
    }

    /* renamed from: c */
    public static int m391c(InterfaceC1418y interfaceC1418y, InterfaceC1038o interfaceC1038o, InterfaceC0996I interfaceC0996I, int i8) {
        int i9 = 2;
        return interfaceC1418y.mo474g(new C1040q(interfaceC1038o, interfaceC1038o.getLayoutDirection()), new C1033k(interfaceC0996I, i9, i9, 2), AbstractC3489c.m6451c(0, i8, 0, 13)).mo969d();
    }

    /* renamed from: d */
    public static int m392d(InterfaceC1044u interfaceC1044u, AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        return interfaceC1044u.mo562g(new C1040q(abstractC1364U, abstractC1364U.getLayoutDirection()), new C1033k(interfaceC0996I, 2, 1, 1), AbstractC3489c.m6451c(0, 0, i8, 7)).mo970k();
    }

    /* renamed from: e */
    public static int m393e(InterfaceC0997J interfaceC0997J, InterfaceC1038o interfaceC1038o, List list, int i8) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i9 = 0; i9 < size; i9++) {
            arrayList.add(new C1033k((InterfaceC0996I) list.get(i9), 2, 1, 0));
        }
        return interfaceC0997J.mo469i(new C1040q(interfaceC1038o, interfaceC1038o.getLayoutDirection()), arrayList, AbstractC3489c.m6451c(0, 0, i8, 7)).mo970k();
    }

    /* renamed from: f */
    public static int m394f(InterfaceC1418y interfaceC1418y, InterfaceC1038o interfaceC1038o, InterfaceC0996I interfaceC0996I, int i8) {
        return interfaceC1418y.mo474g(new C1040q(interfaceC1038o, interfaceC1038o.getLayoutDirection()), new C1033k(interfaceC0996I, 2, 1, 2), AbstractC3489c.m6451c(0, 0, i8, 7)).mo970k();
    }

    /* renamed from: g */
    public static int m395g(InterfaceC1044u interfaceC1044u, AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        return interfaceC1044u.mo562g(new C1040q(abstractC1364U, abstractC1364U.getLayoutDirection()), new C1033k(interfaceC0996I, 1, 2, 1), AbstractC3489c.m6451c(0, i8, 0, 13)).mo969d();
    }

    /* renamed from: h */
    public static int m396h(InterfaceC0997J interfaceC0997J, InterfaceC1038o interfaceC1038o, List list, int i8) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i9 = 0; i9 < size; i9++) {
            arrayList.add(new C1033k((InterfaceC0996I) list.get(i9), 1, 2, 0));
        }
        return interfaceC0997J.mo469i(new C1040q(interfaceC1038o, interfaceC1038o.getLayoutDirection()), arrayList, AbstractC3489c.m6451c(0, i8, 0, 13)).mo969d();
    }

    /* renamed from: i */
    public static int m397i(InterfaceC1418y interfaceC1418y, InterfaceC1038o interfaceC1038o, InterfaceC0996I interfaceC0996I, int i8) {
        return interfaceC1418y.mo474g(new C1040q(interfaceC1038o, interfaceC1038o.getLayoutDirection()), new C1033k(interfaceC0996I, 1, 2, 2), AbstractC3489c.m6451c(0, i8, 0, 13)).mo969d();
    }

    /* renamed from: j */
    public static int m398j(InterfaceC1044u interfaceC1044u, AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        int i9 = 1;
        return interfaceC1044u.mo562g(new C1040q(abstractC1364U, abstractC1364U.getLayoutDirection()), new C1033k(interfaceC0996I, i9, i9, 1), AbstractC3489c.m6451c(0, 0, i8, 7)).mo970k();
    }

    /* renamed from: k */
    public static int m399k(InterfaceC0997J interfaceC0997J, InterfaceC1038o interfaceC1038o, List list, int i8) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i9 = 0; i9 < size; i9++) {
            int i10 = 1;
            arrayList.add(new C1033k((InterfaceC0996I) list.get(i9), i10, i10, 0));
        }
        return interfaceC0997J.mo469i(new C1040q(interfaceC1038o, interfaceC1038o.getLayoutDirection()), arrayList, AbstractC3489c.m6451c(0, 0, i8, 7)).mo970k();
    }

    /* renamed from: l */
    public static int m400l(InterfaceC1418y interfaceC1418y, InterfaceC1038o interfaceC1038o, InterfaceC0996I interfaceC0996I, int i8) {
        int i9 = 1;
        return interfaceC1418y.mo474g(new C1040q(interfaceC1038o, interfaceC1038o.getLayoutDirection()), new C1033k(interfaceC0996I, i9, i9, 2), AbstractC3489c.m6451c(0, 0, i8, 7)).mo970k();
    }

    /* renamed from: m */
    public static void m401m(InterfaceC1405r0 interfaceC1405r0) {
        interfaceC1405r0.mo632W();
    }

    /* renamed from: n */
    public static void m402n(InterfaceC1405r0 interfaceC1405r0) {
        interfaceC1405r0.mo632W();
    }

    /* renamed from: o */
    public static void m403o(InterfaceC1724I interfaceC1724I, C5642y c5642y, int i8) {
        interfaceC1724I.mo295c(c5642y, i8, 0);
    }

    /* renamed from: p */
    public static final void m404p(int i8, View view, ViewGroup viewGroup) {
        AbstractC5444k.m9028h(view, "view");
        AbstractC5444k.m9028h(viewGroup, "container");
        int m18602c = AbstractC11375i.m18602c(i8);
        if (m18602c == 0) {
            ViewParent parent = view.getParent();
            ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup2 != null) {
                if (AbstractC1675M.m3610J(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Removing view " + view + " from container " + viewGroup2);
                }
                viewGroup2.removeView(view);
                return;
            }
            return;
        }
        if (m18602c == 1) {
            if (AbstractC1675M.m3610J(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to VISIBLE");
            }
            ViewParent parent2 = view.getParent();
            if ((parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null) == null) {
                if (AbstractC1675M.m3610J(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Adding view " + view + " to Container " + viewGroup);
                }
                viewGroup.addView(view);
            }
            view.setVisibility(0);
            return;
        }
        if (m18602c == 2) {
            if (AbstractC1675M.m3610J(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to GONE");
            }
            view.setVisibility(8);
            return;
        }
        if (m18602c != 3) {
            return;
        }
        if (AbstractC1675M.m3610J(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to INVISIBLE");
        }
        view.setVisibility(4);
    }

    /* renamed from: q */
    public static final int m405q(int i8) {
        return AbstractC11375i.m18602c(i8);
    }

    /* renamed from: r */
    public static final int m406r(int i8) {
        return AbstractC11375i.m18602c(i8);
    }

    /* renamed from: s */
    public static final int m407s(int i8) {
        int m18602c = AbstractC11375i.m18602c(i8);
        if (m18602c == 0) {
            return R.string.copy;
        }
        if (m18602c == 1) {
            return R.string.paste;
        }
        if (m18602c == 2) {
            return R.string.cut;
        }
        if (m18602c == 3) {
            return R.string.selectAll;
        }
        throw new C0907f();
    }

    /* renamed from: u */
    public static /* synthetic */ void m409u(C0507o c0507o, Object obj, InterfaceC5042c interfaceC5042c, C6928a c6928a, int i8) {
        if ((i8 & 1) != 0) {
            obj = null;
        }
        if ((i8 & 2) != 0) {
            interfaceC5042c = null;
        }
        c0507o.m1268q(obj, interfaceC5042c, null, c6928a);
    }

    /* renamed from: v */
    public static /* synthetic */ void m410v(C0507o c0507o, int i8, C3906j3 c3906j3, C6928a c6928a, int i9) {
        if ((i9 & 2) != 0) {
            c3906j3 = null;
        }
        c0507o.m1269r(i8, c3906j3, C0515w.f1822p, c6928a);
    }

    /* renamed from: w */
    public static C0907f m411w(int i8, C5155q c5155q, boolean z8) {
        c5155q.m8506Y(i8);
        c5155q.m8536q(z8);
        return new C0907f();
    }

    /* renamed from: x */
    public static C3220h m412x(int i8, int i9, C5155q c5155q) {
        C3220h c3220h = new C3220h(i8);
        c5155q.m8506Y(i9);
        return c3220h;
    }

    /* renamed from: y */
    public static Object m413y(int i8, C5155q c5155q) {
        c5155q.m8536q(false);
        c5155q.m8506Y(i8);
        return c5155q.m8497O();
    }

    /* renamed from: z */
    public static String m414z(String str, int i8, String str2) {
        return (str + i8 + str2).toString();
    }
}
