package p070I0;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.Trace;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.AnimationUtils;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.compose.p231ui.focus.C6094b;
import androidx.compose.p231ui.input.key.AbstractC6097a;
import androidx.compose.p231ui.input.rotary.AbstractC6099a;
import androidx.compose.p231ui.semantics.EmptySemanticsElement;
import androidx.lifecycle.AbstractC6195S;
import androidx.lifecycle.InterfaceC6211e;
import androidx.lifecycle.InterfaceC6230w;
import com.google.android.gms.internal.cast.AbstractC6577C;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import p001A0.C0020b;
import p003A2.C0047P;
import p004A3.C0137k;
import p004A3.C0143q;
import p008B.C0208P;
import p009B0.AbstractC0277H;
import p009B0.C0274E;
import p009B0.C0283N;
import p009B0.C0287d;
import p009B0.C0288e;
import p009B0.C0292i;
import p009B0.C0307x;
import p009B0.C0308y;
import p009B0.C0309z;
import p009B0.InterfaceC0302s;
import p027D0.C0519a;
import p028D1.C0539k;
import p028D1.RunnableC0550v;
import p034D7.RunnableC0642c;
import p041E6.C0900B;
import p041E6.C0907f;
import p041E6.InterfaceC0904c;
import p044F0.AbstractC1006T;
import p044F0.AbstractC1009W;
import p044F0.C0994G;
import p044F0.C1014a0;
import p050F6.AbstractC1148q;
import p053G0.C1179d;
import p062H0.AbstractC1382g;
import p062H0.AbstractC1383g0;
import p062H0.AbstractC1398o;
import p062H0.C1351G;
import p062H0.C1353I;
import p062H0.C1357M;
import p062H0.C1360P;
import p062H0.C1361Q;
import p062H0.C1366W;
import p062H0.C1367X;
import p062H0.C1373b0;
import p062H0.C1399o0;
import p062H0.C1406s;
import p062H0.C1410u;
import p062H0.C1411u0;
import p062H0.InterfaceC1393l0;
import p062H0.InterfaceC1395m0;
import p062H0.InterfaceC1405r0;
import p062H0.InterfaceC1407s0;
import p073I3.InterfaceC1761g;
import p093K6.InterfaceC2723j;
import p095L.C2753f;
import p095L.C2770w;
import p102L6.EnumC2975a;
import p106M1.AbstractC2997b;
import p111M6.AbstractC3097c;
import p113N0.C3163k;
import p121O0.C3217e;
import p121O0.C3229q;
import p125O4.C3424o0;
import p129P.AbstractC3487a;
import p129P.AbstractC3488b;
import p129P.AbstractC3489c;
import p137Q0.C3616L;
import p174U3.AbstractC4759u;
import p180V0.InterfaceC4858g;
import p180V0.InterfaceC4859h;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5083F;
import p188W.C5112U;
import p188W.C5136g0;
import p189W0.C5176B;
import p189W0.C5177C;
import p189W0.C5179E;
import p189W0.C5180F;
import p189W0.C5200n;
import p189W0.InputConnectionC5210x;
import p195W6.AbstractC5444k;
import p206Y.C5707d;
import p213Y6.AbstractC5779a;
import p244c1.AbstractC6453h;
import p244c1.C6446a;
import p244c1.C6449d;
import p244c1.EnumC6458m;
import p244c1.InterfaceC6447b;
import p247c4.C6491A;
import p247c4.C6505n;
import p277g0.AbstractC7361n;
import p277g0.C7349b;
import p277g0.C7370w;
import p277g0.C7371x;
import p293h7.AbstractC7635F;
import p295i0.AbstractC7737p;
import p295i0.C7735n;
import p295i0.C7741t;
import p295i0.C7742u;
import p295i0.InterfaceC7738q;
import p306j0.C8883a;
import p306j0.C8887e;
import p306j0.C8888f;
import p306j0.InterfaceC8884b;
import p315k0.C8966b;
import p315k0.ViewOnAttachStateChangeListenerC8968d;
import p324l0.InterfaceC9550a;
import p333m0.AbstractC10102f;
import p333m0.AbstractC10108l;
import p342n0.C10243b;
import p342n0.C10247f;
import p342n0.C10263v;
import p342n0.InterfaceC10248g;
import p350o0.C10333c;
import p350o0.C10334d;
import p359p0.C10506N;
import p359p0.C10516Y;
import p359p0.C10524d;
import p359p0.C10530g;
import p359p0.C10546v;
import p359p0.InterfaceC10501I;
import p384s.C10812C;
import p385s0.C10849c;
import p394t1.AbstractC10914J;
import p394t1.AbstractC10915K;
import p407v.AbstractC11375i;
import p409v1.AbstractC11451d;
import p425x0.C11885b;
import p425x0.InterfaceC11884a;
import p433y0.C12054a;
import p433y0.C12056c;
import p433y0.InterfaceC12055b;

/* renamed from: I0.z */
/* loaded from: classes.dex */
public final class C1660z extends ViewGroup implements InterfaceC1395m0, InterfaceC1407s0, InterfaceC6211e {

    /* renamed from: L0 */
    public static Class f5753L0;

    /* renamed from: M0 */
    public static Method f5754M0;

    /* renamed from: A */
    public final C1603g f5755A;

    /* renamed from: A0 */
    public long f5756A0;

    /* renamed from: B */
    public final C10530g f5757B;

    /* renamed from: B0 */
    public final C6505n f5758B0;

    /* renamed from: C */
    public final C8888f f5759C;

    /* renamed from: C0 */
    public final C5707d f5760C0;

    /* renamed from: D */
    public final ArrayList f5761D;

    /* renamed from: D0 */
    public final RunnableC0642c f5762D0;

    /* renamed from: E */
    public ArrayList f5763E;

    /* renamed from: E0 */
    public final RunnableC0550v f5764E0;

    /* renamed from: F */
    public boolean f5765F;

    /* renamed from: F0 */
    public boolean f5766F0;

    /* renamed from: G */
    public boolean f5767G;

    /* renamed from: G0 */
    public final C1654x f5768G0;

    /* renamed from: H */
    public final C0288e f5769H;

    /* renamed from: H0 */
    public final InterfaceC1631p0 f5770H0;

    /* renamed from: I */
    public final C0309z f5771I;

    /* renamed from: I0 */
    public boolean f5772I0;

    /* renamed from: J */
    public InterfaceC5042c f5773J;

    /* renamed from: J0 */
    public final C3163k f5774J0;

    /* renamed from: K */
    public final C8883a f5775K;

    /* renamed from: K0 */
    public final C1648v f5776K0;

    /* renamed from: L */
    public boolean f5777L;

    /* renamed from: M */
    public final C1606h f5778M;

    /* renamed from: N */
    public final C1399o0 f5779N;

    /* renamed from: O */
    public boolean f5780O;

    /* renamed from: P */
    public C1625n0 f5781P;

    /* renamed from: Q */
    public C1534D0 f5782Q;

    /* renamed from: R */
    public C6446a f5783R;

    /* renamed from: S */
    public boolean f5784S;

    /* renamed from: T */
    public final C1367X f5785T;

    /* renamed from: U */
    public final C1619l0 f5786U;

    /* renamed from: V */
    public long f5787V;

    /* renamed from: W */
    public final int[] f5788W;

    /* renamed from: a0 */
    public final float[] f5789a0;

    /* renamed from: b0 */
    public final float[] f5790b0;

    /* renamed from: c0 */
    public final float[] f5791c0;

    /* renamed from: d0 */
    public long f5792d0;

    /* renamed from: e0 */
    public boolean f5793e0;

    /* renamed from: f0 */
    public long f5794f0;

    /* renamed from: g0 */
    public boolean f5795g0;

    /* renamed from: h0 */
    public final C5136g0 f5796h0;

    /* renamed from: i0 */
    public final C5083F f5797i0;

    /* renamed from: j0 */
    public InterfaceC5042c f5798j0;

    /* renamed from: k0 */
    public final ViewTreeObserverOnGlobalLayoutListenerC1612j f5799k0;

    /* renamed from: l0 */
    public final ViewTreeObserverOnScrollChangedListenerC1615k f5800l0;

    /* renamed from: m */
    public long f5801m;

    /* renamed from: m0 */
    public final ViewTreeObserverOnTouchModeChangeListenerC1618l f5802m0;

    /* renamed from: n */
    public final boolean f5803n;

    /* renamed from: n0 */
    public final C5180F f5804n0;

    /* renamed from: o */
    public final C1353I f5805o;

    /* renamed from: o0 */
    public final C5177C f5806o0;

    /* renamed from: p */
    public final C5136g0 f5807p;

    /* renamed from: p0 */
    public final AtomicReference f5808p0;

    /* renamed from: q */
    public final C6094b f5809q;

    /* renamed from: q0 */
    public final C1655x0 f5810q0;

    /* renamed from: r */
    public InterfaceC2723j f5811r;

    /* renamed from: r0 */
    public final C1546H0 f5812r0;

    /* renamed from: s */
    public final ViewOnDragListenerC1531C0 f5813s;

    /* renamed from: s0 */
    public final C5136g0 f5814s0;

    /* renamed from: t */
    public final C1638r1 f5815t;

    /* renamed from: t0 */
    public int f5816t0;

    /* renamed from: u */
    public final C10546v f5817u;

    /* renamed from: u0 */
    public final C5136g0 f5818u0;

    /* renamed from: v */
    public final C1351G f5819v;

    /* renamed from: v0 */
    public final C11885b f5820v0;

    /* renamed from: w */
    public final C1660z f5821w;

    /* renamed from: w0 */
    public final C12056c f5822w0;

    /* renamed from: x */
    public final C3229q f5823x;

    /* renamed from: x0 */
    public final C1179d f5824x0;

    /* renamed from: y */
    public final C1556L f5825y;

    /* renamed from: y0 */
    public final C1595d0 f5826y0;

    /* renamed from: z */
    public ViewOnAttachStateChangeListenerC8968d f5827z;

    /* renamed from: z0 */
    public MotionEvent f5828z0;

    /* JADX WARN: Type inference failed for: r7v10, types: [I0.j] */
    /* JADX WARN: Type inference failed for: r7v11, types: [I0.k] */
    /* JADX WARN: Type inference failed for: r7v12, types: [I0.l] */
    public C1660z(Context context, InterfaceC2723j interfaceC2723j) {
        super(context);
        this.f5801m = 9205357640488583168L;
        this.f5803n = true;
        this.f5805o = new C1353I();
        C6449d m6388c = AbstractC3488b.m6388c(context);
        C5112U c5112u = C5112U.f20649p;
        this.f5807p = AbstractC5157r.m8564S(m6388c, c5112u);
        C3217e c3217e = new C3217e();
        EmptySemanticsElement emptySemanticsElement = new EmptySemanticsElement(c3217e);
        this.f5809q = new C6094b(new C1636r(1, this, C1660z.class, "registerOnEndApplyChangesListener", "registerOnEndApplyChangesListener(Lkotlin/jvm/functions/Function0;)V", 0, 0), new C1639s(2, this, C1660z.class, "onRequestFocusForOwner", "onRequestFocusForOwner-7o62pno(Landroidx/compose/ui/focus/FocusDirection;Landroidx/compose/ui/geometry/Rect;)Z", 0, 0), new C1636r(1, this, C1660z.class, "onMoveFocusInChildren", "onMoveFocusInChildren-3ESFkO8(I)Z", 0, 1), new C1633q(0, this, C1660z.class, "onClearFocusForOwner", "onClearFocusForOwner()V", 0, 1), new C1633q(0, this, C1660z.class, "onFetchFocusRect", "onFetchFocusRect()Landroidx/compose/ui/geometry/Rect;", 0, 2), new C1642t(this, C1660z.class, "layoutDirection", "getLayoutDirection()Landroidx/compose/ui/unit/LayoutDirection;", 0));
        ViewOnDragListenerC1531C0 viewOnDragListenerC1531C0 = new ViewOnDragListenerC1531C0();
        this.f5811r = interfaceC2723j;
        this.f5813s = viewOnDragListenerC1531C0;
        this.f5815t = new C1638r1();
        InterfaceC7738q m10268a = AbstractC6097a.m10268a(C7735n.f31624m, new C1624n(this, 1));
        InterfaceC7738q m10271a = AbstractC6099a.m10271a();
        this.f5817u = new C10546v();
        C1351G c1351g = new C1351G(3);
        c1351g.m2861Y(C1014a0.f3650b);
        c1351g.m2859W(getDensity());
        c1351g.m2862Z(AbstractC5147m.m8434e(emptySemanticsElement, m10271a).mo483j(m10268a).mo483j(((C6094b) getFocusOwner()).f24521i).mo483j(viewOnDragListenerC1531C0.f5384c));
        this.f5819v = c1351g;
        this.f5821w = this;
        this.f5823x = new C3229q(getRoot(), c3217e);
        C1556L c1556l = new C1556L(this);
        this.f5825y = c1556l;
        this.f5827z = new ViewOnAttachStateChangeListenerC8968d(this, new C1633q(0, this, AbstractC1577W.class, "getContentCaptureSessionCompat", "getContentCaptureSessionCompat(Landroid/view/View;)Landroidx/compose/ui/platform/coreshims/ContentCaptureSessionCompat;", 1, 0));
        this.f5755A = new C1603g(context);
        this.f5757B = new C10530g(this);
        this.f5759C = new C8888f();
        this.f5761D = new ArrayList();
        this.f5769H = new C0288e();
        C1351G root = getRoot();
        C0309z c0309z = new C0309z();
        c0309z.f1003b = root;
        c0309z.f1004c = new C6491A((C1410u) root.f4651J.f4808c);
        c0309z.f1005d = new C0307x(0);
        c0309z.f1006e = new C1406s();
        this.f5771I = c0309z;
        this.f5773J = C1630p.f5692o;
        int i8 = Build.VERSION.SDK_INT;
        this.f5775K = i8 >= 26 ? new C8883a(this, getAutofillTree()) : null;
        this.f5778M = new C1606h(context);
        this.f5779N = new C1399o0(new C1624n(this, 2));
        this.f5785T = new C1367X(getRoot());
        this.f5786U = new C1619l0(ViewConfiguration.get(context));
        this.f5787V = AbstractC3489c.m6465j(Integer.MAX_VALUE, Integer.MAX_VALUE);
        this.f5788W = new int[]{0, 0};
        float[] m16871a = C10506N.m16871a();
        this.f5789a0 = m16871a;
        this.f5790b0 = C10506N.m16871a();
        this.f5791c0 = C10506N.m16871a();
        this.f5792d0 = -1L;
        this.f5794f0 = 9187343241974906880L;
        this.f5795g0 = true;
        C5112U c5112u2 = C5112U.f20651r;
        this.f5796h0 = AbstractC5157r.m8564S(null, c5112u2);
        this.f5797i0 = AbstractC5157r.m8552G(new C1654x(this, 1));
        this.f5799k0 = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: I0.j
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                C1660z.this.m3586M();
            }
        };
        this.f5800l0 = new ViewTreeObserver.OnScrollChangedListener() { // from class: I0.k
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                C1660z.this.m3586M();
            }
        };
        this.f5802m0 = new ViewTreeObserver.OnTouchModeChangeListener() { // from class: I0.l
            @Override // android.view.ViewTreeObserver.OnTouchModeChangeListener
            public final void onTouchModeChanged(boolean z8) {
                C12056c c12056c = C1660z.this.f5822w0;
                int i9 = z8 ? 1 : 2;
                c12056c.getClass();
                c12056c.f50850b.setValue(new C12054a(i9));
            }
        };
        C5180F c5180f = new C5180F(getView(), this);
        this.f5804n0 = c5180f;
        this.f5806o0 = new C5177C(c5180f);
        this.f5808p0 = new AtomicReference(null);
        this.f5810q0 = new C1655x0(getTextInputService());
        this.f5812r0 = new C1546H0();
        this.f5814s0 = AbstractC5157r.m8564S(AbstractC3487a.m6306J(context), c5112u);
        this.f5816t0 = i8 >= 31 ? context.getResources().getConfiguration().fontWeightAdjustment : 0;
        int layoutDirection = context.getResources().getConfiguration().getLayoutDirection();
        EnumC6458m enumC6458m = EnumC6458m.f25999m;
        EnumC6458m enumC6458m2 = layoutDirection != 0 ? layoutDirection != 1 ? null : EnumC6458m.f26000n : enumC6458m;
        this.f5818u0 = AbstractC5157r.m8564S(enumC6458m2 != null ? enumC6458m2 : enumC6458m, c5112u2);
        this.f5820v0 = new C11885b(this);
        this.f5822w0 = new C12056c(isInTouchMode() ? 1 : 2, new C1624n(this, 0));
        this.f5824x0 = new C1179d(this);
        this.f5826y0 = new C1595d0(this);
        this.f5758B0 = new C6505n(3);
        this.f5760C0 = new C5707d(new InterfaceC5040a[16]);
        this.f5762D0 = new RunnableC0642c(2, this);
        this.f5764E0 = new RunnableC0550v(1, this);
        this.f5768G0 = new C1654x(this, 0);
        this.f5770H0 = i8 < 29 ? new C1634q0(m16871a) : new C1637r0();
        addOnAttachStateChangeListener(this.f5827z);
        setWillNotDraw(false);
        setFocusable(true);
        if (i8 >= 26) {
            C1575V.f5536a.m3479a(this, 1, false);
        }
        setFocusableInTouchMode(true);
        setClipChildren(false);
        AbstractC10914J.m17774h(this, c1556l);
        setOnDragListener(viewOnDragListenerC1531C0);
        getRoot().m2865b(this);
        if (i8 >= 29) {
            C1564P.f5518a.m3405a(this);
        }
        this.f5774J0 = i8 >= 31 ? new C3163k() : null;
        this.f5776K0 = new C1648v(this);
    }

    /* renamed from: a */
    public static final void m3565a(C1660z c1660z, int i8, AccessibilityNodeInfo accessibilityNodeInfo, String str) {
        int m17410e;
        C1556L c1556l = c1660z.f5825y;
        if (AbstractC5444k.m9023c(str, c1556l.f5462E)) {
            int m17410e2 = c1556l.f5460C.m17410e(i8);
            if (m17410e2 != -1) {
                accessibilityNodeInfo.getExtras().putInt(str, m17410e2);
                return;
            }
            return;
        }
        if (!AbstractC5444k.m9023c(str, c1556l.f5463F) || (m17410e = c1556l.f5461D.m17410e(i8)) == -1) {
            return;
        }
        accessibilityNodeInfo.getExtras().putInt(str, m17410e);
    }

    /* renamed from: g */
    public static final boolean m3568g(C1660z c1660z, C10243b c10243b, C10334d c10334d) {
        Integer m16144w0;
        if (c1660z.isFocused() || c1660z.hasFocus()) {
            return true;
        }
        return super.requestFocus((c10243b == null || (m16144w0 = AbstractC10108l.m16144w0(c10243b.f43688a)) == null) ? 130 : m16144w0.intValue(), c10334d != null ? AbstractC6577C.m11704Q(c10334d) : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C1621m get_viewTreeOwners() {
        return (C1621m) this.f5796h0.getValue();
    }

    /* renamed from: h */
    public static void m3569h(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = viewGroup.getChildAt(i8);
            if (childAt instanceof C1660z) {
                ((C1660z) childAt).m3596z();
            } else if (childAt instanceof ViewGroup) {
                m3569h((ViewGroup) childAt);
            }
        }
    }

    /* renamed from: j */
    public static long m3570j(int i8) {
        int mode = View.MeasureSpec.getMode(i8);
        int size = View.MeasureSpec.getSize(i8);
        if (mode == Integer.MIN_VALUE) {
            return (0 << 32) | size;
        }
        if (mode == 0) {
            return (0 << 32) | Integer.MAX_VALUE;
        }
        if (mode != 1073741824) {
            throw new IllegalStateException();
        }
        long j8 = size;
        return (j8 << 32) | j8;
    }

    /* renamed from: l */
    public static View m3571l(View view, int i8) {
        if (Build.VERSION.SDK_INT < 29) {
            Method declaredMethod = View.class.getDeclaredMethod("getAccessibilityViewId", null);
            declaredMethod.setAccessible(true);
            if (AbstractC5444k.m9023c(declaredMethod.invoke(view, null), Integer.valueOf(i8))) {
                return view;
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i9 = 0; i9 < childCount; i9++) {
                    View m3571l = m3571l(viewGroup.getChildAt(i9), i8);
                    if (m3571l != null) {
                        return m3571l;
                    }
                }
            }
        }
        return null;
    }

    /* renamed from: o */
    public static void m3572o(C1351G c1351g) {
        c1351g.m2841A();
        C5707d m2882v = c1351g.m2882v();
        int i8 = m2882v.f22632o;
        if (i8 > 0) {
            Object[] objArr = m2882v.f22630m;
            int i9 = 0;
            do {
                m3572o((C1351G) objArr[i9]);
                i9++;
            } while (i9 < i8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0082 A[LOOP:0: B:20:0x004c->B:35:0x0082, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0085 A[EDGE_INSN: B:36:0x0085->B:39:0x0085 BREAK  A[LOOP:0: B:20:0x004c->B:35:0x0082], SYNTHETIC] */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m3573r(MotionEvent motionEvent) {
        boolean z8;
        float x4 = motionEvent.getX();
        if (!Float.isInfinite(x4) && !Float.isNaN(x4)) {
            float y8 = motionEvent.getY();
            if (!Float.isInfinite(y8) && !Float.isNaN(y8)) {
                float rawX = motionEvent.getRawX();
                if (!Float.isInfinite(rawX) && !Float.isNaN(rawX)) {
                    float rawY = motionEvent.getRawY();
                    if (!Float.isInfinite(rawY) && !Float.isNaN(rawY)) {
                        z8 = false;
                        if (!z8) {
                            int pointerCount = motionEvent.getPointerCount();
                            for (int i8 = 1; i8 < pointerCount; i8++) {
                                float x8 = motionEvent.getX(i8);
                                if (!Float.isInfinite(x8) && !Float.isNaN(x8)) {
                                    float y9 = motionEvent.getY(i8);
                                    if (!Float.isInfinite(y9) && !Float.isNaN(y9) && (Build.VERSION.SDK_INT < 29 || C1561N0.f5504a.m3365a(motionEvent, i8))) {
                                        z8 = false;
                                        if (!z8) {
                                            break;
                                        }
                                    }
                                }
                                z8 = true;
                                if (!z8) {
                                }
                            }
                        }
                        return z8;
                    }
                }
            }
        }
        z8 = true;
        if (!z8) {
        }
        return z8;
    }

    private void setDensity(InterfaceC6447b interfaceC6447b) {
        this.f5807p.setValue(interfaceC6447b);
    }

    private void setFontFamilyResolver(InterfaceC4859h interfaceC4859h) {
        this.f5814s0.setValue(interfaceC4859h);
    }

    private void setLayoutDirection(EnumC6458m enumC6458m) {
        this.f5818u0.setValue(enumC6458m);
    }

    private final void set_viewTreeOwners(C1621m c1621m) {
        this.f5796h0.setValue(c1621m);
    }

    /* renamed from: A */
    public final C10334d m3574A() {
        if (isFocused()) {
            C10263v m16123b0 = AbstractC10108l.m16123b0(((C6094b) getFocusOwner()).f24518f);
            if (m16123b0 != null) {
                return AbstractC10108l.m16124c0(m16123b0);
            }
            return null;
        }
        View findFocus = findFocus();
        if (findFocus != null) {
            return AbstractC10108l.m16114Q(findFocus);
        }
        return null;
    }

    /* renamed from: B */
    public final void m3575B(C1351G c1351g) {
        C1556L c1556l = this.f5825y;
        c1556l.f5492y = true;
        if (c1556l.m3323x()) {
            c1556l.m3325z(c1351g);
        }
        ViewOnAttachStateChangeListenerC8968d viewOnAttachStateChangeListenerC8968d = this.f5827z;
        viewOnAttachStateChangeListenerC8968d.f37542t = true;
        if (viewOnAttachStateChangeListenerC8968d.m14994f() && viewOnAttachStateChangeListenerC8968d.f37543u.add(c1351g)) {
            viewOnAttachStateChangeListenerC8968d.f37544v.mo14943s(C0900B.f3255a);
        }
    }

    /* renamed from: C */
    public final void m3576C(C1351G c1351g, boolean z8, boolean z9, boolean z10) {
        C1351G m2879s;
        C1351G m2879s2;
        C1357M c1357m;
        C1361Q c1361q;
        C1367X c1367x = this.f5785T;
        if (!z8) {
            if (c1367x.m2969o(c1351g, z9) && z10) {
                m3581H(c1351g);
                return;
            }
            return;
        }
        c1367x.getClass();
        if (c1351g.f4667p == null) {
            AbstractC5779a.m9577U("Error: requestLookaheadRemeasure cannot be called on a node outside LookaheadScope");
            throw null;
        }
        C1360P c1360p = c1351g.f4652K;
        int m18602c = AbstractC11375i.m18602c(c1360p.f4742c);
        if (m18602c != 0) {
            if (m18602c == 1) {
                return;
            }
            if (m18602c != 2 && m18602c != 3) {
                if (m18602c != 4) {
                    throw new C0907f();
                }
                if (!c1360p.f4746g || z9) {
                    c1360p.f4746g = true;
                    c1360p.f4743d = true;
                    if (c1351g.f4661T) {
                        return;
                    }
                    boolean m9023c = AbstractC5444k.m9023c(c1351g.m2847G(), Boolean.TRUE);
                    C6505n c6505n = c1367x.f4783b;
                    if ((m9023c || (c1360p.f4746g && (c1351g.m2877q() == 1 || !((c1357m = c1360p.f4758s) == null || (c1361q = c1357m.f4691D) == null || !c1361q.m2975f())))) && ((m2879s = c1351g.m2879s()) == null || !m2879s.f4652K.f4746g)) {
                        c6505n.m11355d(c1351g, true);
                    } else if ((c1351g.m2846F() || (c1360p.f4743d && C1367X.m2957h(c1351g))) && ((m2879s2 = c1351g.m2879s()) == null || !m2879s2.f4652K.f4743d)) {
                        c6505n.m11355d(c1351g, false);
                    }
                    if (c1367x.f4785d || !z10) {
                        return;
                    }
                    m3581H(c1351g);
                    return;
                }
                return;
            }
        }
        c1367x.f4789h.m9502b(new C1366W(c1351g, true, z9));
    }

    /* renamed from: D */
    public final void m3577D(C1351G c1351g, boolean z8, boolean z9) {
        C1367X c1367x = this.f5785T;
        if (!z8) {
            c1367x.getClass();
            int m18602c = AbstractC11375i.m18602c(c1351g.f4652K.f4742c);
            if (m18602c == 0 || m18602c == 1 || m18602c == 2 || m18602c == 3) {
                return;
            }
            if (m18602c != 4) {
                throw new C0907f();
            }
            C1360P c1360p = c1351g.f4652K;
            if (!z9 && c1351g.m2846F() == c1360p.f4757r.f4713F && (c1360p.f4743d || c1360p.f4744e)) {
                return;
            }
            c1360p.f4744e = true;
            c1360p.f4745f = true;
            if (!c1351g.f4661T && c1360p.f4757r.f4713F) {
                C1351G m2879s = c1351g.m2879s();
                if ((m2879s == null || !m2879s.f4652K.f4744e) && (m2879s == null || !m2879s.f4652K.f4743d)) {
                    c1367x.f4783b.m11355d(c1351g, false);
                }
                if (c1367x.f4785d) {
                    return;
                }
                m3581H(null);
                return;
            }
            return;
        }
        c1367x.getClass();
        int m18602c2 = AbstractC11375i.m18602c(c1351g.f4652K.f4742c);
        if (m18602c2 != 0) {
            if (m18602c2 == 1) {
                return;
            }
            if (m18602c2 != 2) {
                if (m18602c2 == 3) {
                    return;
                }
                if (m18602c2 != 4) {
                    throw new C0907f();
                }
            }
        }
        C1360P c1360p2 = c1351g.f4652K;
        if ((c1360p2.f4746g || c1360p2.f4747h) && !z9) {
            return;
        }
        c1360p2.f4747h = true;
        c1360p2.f4748i = true;
        c1360p2.f4744e = true;
        c1360p2.f4745f = true;
        if (c1351g.f4661T) {
            return;
        }
        C1351G m2879s2 = c1351g.m2879s();
        boolean m9023c = AbstractC5444k.m9023c(c1351g.m2847G(), Boolean.TRUE);
        C6505n c6505n = c1367x.f4783b;
        if (m9023c && ((m2879s2 == null || !m2879s2.f4652K.f4746g) && (m2879s2 == null || !m2879s2.f4652K.f4747h))) {
            c6505n.m11355d(c1351g, true);
        } else if (c1351g.m2846F() && ((m2879s2 == null || !m2879s2.f4652K.f4744e) && (m2879s2 == null || !m2879s2.f4652K.f4743d))) {
            c6505n.m11355d(c1351g, false);
        }
        if (c1367x.f4785d) {
            return;
        }
        m3581H(null);
    }

    /* renamed from: E */
    public final void m3578E() {
        C1556L c1556l = this.f5825y;
        c1556l.f5492y = true;
        if (c1556l.m3323x() && !c1556l.f5467J) {
            c1556l.f5467J = true;
            c1556l.f5479l.post(c1556l.f5468K);
        }
        ViewOnAttachStateChangeListenerC8968d viewOnAttachStateChangeListenerC8968d = this.f5827z;
        viewOnAttachStateChangeListenerC8968d.f37542t = true;
        if (!viewOnAttachStateChangeListenerC8968d.m14994f() || viewOnAttachStateChangeListenerC8968d.f37533B) {
            return;
        }
        viewOnAttachStateChangeListenerC8968d.f37533B = true;
        viewOnAttachStateChangeListenerC8968d.f37545w.post(viewOnAttachStateChangeListenerC8968d.f37534C);
    }

    /* renamed from: F */
    public final void m3579F() {
        if (this.f5793e0) {
            return;
        }
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        if (currentAnimationTimeMillis != this.f5792d0) {
            this.f5792d0 = currentAnimationTimeMillis;
            InterfaceC1631p0 interfaceC1631p0 = this.f5770H0;
            float[] fArr = this.f5790b0;
            interfaceC1631p0.mo3557a(this, fArr);
            AbstractC1577W.m3491v(fArr, this.f5791c0);
            ViewParent parent = getParent();
            View view = this;
            while (parent instanceof ViewGroup) {
                view = (View) parent;
                parent = ((ViewGroup) view).getParent();
            }
            int[] iArr = this.f5788W;
            view.getLocationOnScreen(iArr);
            float f8 = iArr[0];
            float f9 = iArr[1];
            view.getLocationInWindow(iArr);
            this.f5794f0 = AbstractC10102f.m16042I(f8 - iArr[0], f9 - iArr[1]);
        }
    }

    /* renamed from: G */
    public final boolean m3580G(InterfaceC1393l0 interfaceC1393l0) {
        C6505n c6505n;
        Reference poll;
        C5707d c5707d;
        boolean z8 = this.f5782Q == null || C1623m1.f5667F || Build.VERSION.SDK_INT >= 23;
        if (z8) {
            do {
                c6505n = this.f5758B0;
                poll = ((ReferenceQueue) c6505n.f26246n).poll();
                c5707d = (C5707d) c6505n.f26245m;
                if (poll != null) {
                    c5707d.m9513m(poll);
                }
            } while (poll != null);
            c5707d.m9502b(new WeakReference(interfaceC1393l0, (ReferenceQueue) c6505n.f26246n));
        }
        return z8;
    }

    /* renamed from: H */
    public final void m3581H(C1351G c1351g) {
        if (isLayoutRequested() || !isAttachedToWindow()) {
            return;
        }
        if (c1351g != null) {
            while (c1351g != null && c1351g.f4652K.f4757r.f4733w == 1) {
                if (!this.f5784S) {
                    C1351G m2879s = c1351g.m2879s();
                    if (m2879s == null) {
                        break;
                    }
                    long j8 = ((C1410u) m2879s.f4651J.f4808c).f3641p;
                    if (C6446a.m11059f(j8) && C6446a.m11058e(j8)) {
                        break;
                    }
                }
                c1351g = c1351g.m2879s();
            }
            if (c1351g == getRoot()) {
                requestLayout();
                return;
            }
        }
        if (getWidth() == 0 || getHeight() == 0) {
            requestLayout();
        } else {
            invalidate();
        }
    }

    /* renamed from: I */
    public final long m3582I(long j8) {
        m3579F();
        float m16533f = C10333c.m16533f(j8) - C10333c.m16533f(this.f5794f0);
        float m16534g = C10333c.m16534g(j8) - C10333c.m16534g(this.f5794f0);
        return C10506N.m16872b(AbstractC10102f.m16042I(m16533f, m16534g), this.f5791c0);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004c  */
    /* renamed from: J */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int m3583J(MotionEvent motionEvent) {
        Object obj;
        C0308y c0308y;
        int actionMasked;
        if (this.f5772I0) {
            this.f5772I0 = false;
            int metaState = motionEvent.getMetaState();
            this.f5815t.getClass();
            C1638r1.f5703b.setValue(new C0274E(metaState));
        }
        C0288e c0288e = this.f5769H;
        C2770w m647a = c0288e.m647a(motionEvent, this);
        C0309z c0309z = this.f5771I;
        if (m647a == null) {
            c0309z.m773n();
            return AbstractC0277H.m596a(false, false);
        }
        ArrayList arrayList = (ArrayList) m647a.m5061u();
        int size = arrayList.size() - 1;
        if (size >= 0) {
            while (true) {
                int i8 = size - 1;
                obj = arrayList.get(size);
                if (((C0308y) obj).m749b()) {
                    break;
                }
                if (i8 < 0) {
                    break;
                }
                size = i8;
            }
            c0308y = (C0308y) obj;
            if (c0308y != null) {
                this.f5801m = c0308y.m753f();
            }
            int m772m = c0309z.m772m(m647a, this, m3590s(motionEvent));
            actionMasked = motionEvent.getActionMasked();
            if ((actionMasked != 0 || actionMasked == 5) && !AbstractC0277H.m602g(m772m)) {
                int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
                c0288e.f939c.delete(pointerId);
                c0288e.f938b.delete(pointerId);
            }
            return m772m;
        }
        obj = null;
        c0308y = (C0308y) obj;
        if (c0308y != null) {
        }
        int m772m2 = c0309z.m772m(m647a, this, m3590s(motionEvent));
        actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
        }
        int pointerId2 = motionEvent.getPointerId(motionEvent.getActionIndex());
        c0288e.f939c.delete(pointerId2);
        c0288e.f938b.delete(pointerId2);
        return m772m2;
    }

    /* renamed from: K */
    public final void m3584K(MotionEvent motionEvent, int i8, long j8, boolean z8) {
        int actionMasked = motionEvent.getActionMasked();
        int i9 = -1;
        if (actionMasked != 1) {
            if (actionMasked == 6) {
                i9 = motionEvent.getActionIndex();
            }
        } else if (i8 != 9 && i8 != 10) {
            i9 = 0;
        }
        int pointerCount = motionEvent.getPointerCount() - (i9 >= 0 ? 1 : 0);
        if (pointerCount == 0) {
            return;
        }
        MotionEvent.PointerProperties[] pointerPropertiesArr = new MotionEvent.PointerProperties[pointerCount];
        for (int i10 = 0; i10 < pointerCount; i10++) {
            pointerPropertiesArr[i10] = new MotionEvent.PointerProperties();
        }
        MotionEvent.PointerCoords[] pointerCoordsArr = new MotionEvent.PointerCoords[pointerCount];
        for (int i11 = 0; i11 < pointerCount; i11++) {
            pointerCoordsArr[i11] = new MotionEvent.PointerCoords();
        }
        int i12 = 0;
        while (i12 < pointerCount) {
            int i13 = ((i9 < 0 || i12 < i9) ? 0 : 1) + i12;
            motionEvent.getPointerProperties(i13, pointerPropertiesArr[i12]);
            MotionEvent.PointerCoords pointerCoords = pointerCoordsArr[i12];
            motionEvent.getPointerCoords(i13, pointerCoords);
            long m3592v = m3592v(AbstractC10102f.m16042I(pointerCoords.x, pointerCoords.y));
            pointerCoords.x = C10333c.m16533f(m3592v);
            pointerCoords.y = C10333c.m16534g(m3592v);
            i12++;
        }
        MotionEvent obtain = MotionEvent.obtain(motionEvent.getDownTime() == motionEvent.getEventTime() ? j8 : motionEvent.getDownTime(), j8, i8, pointerCount, pointerPropertiesArr, pointerCoordsArr, motionEvent.getMetaState(), z8 ? 0 : motionEvent.getButtonState(), motionEvent.getXPrecision(), motionEvent.getYPrecision(), motionEvent.getDeviceId(), motionEvent.getEdgeFlags(), motionEvent.getSource(), motionEvent.getFlags());
        C2770w m647a = this.f5769H.m647a(obtain, this);
        AbstractC5444k.m9025e(m647a);
        this.f5771I.m772m(m647a, this, true);
        obtain.recycle();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: L */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m3585L(C2753f c2753f, AbstractC3097c abstractC3097c) {
        C1657y c1657y;
        int i8;
        if (abstractC3097c instanceof C1657y) {
            c1657y = (C1657y) abstractC3097c;
            int i9 = c1657y.f5749r;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c1657y.f5749r = i9 - Integer.MIN_VALUE;
                Object obj = c1657y.f5747p;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c1657y.f5749r;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    AtomicReference atomicReference = this.f5808p0;
                    C0208P c0208p = new C0208P(7, this);
                    c1657y.f5749r = 1;
                    if (AbstractC7635F.m13230k(new C7742u(c0208p, atomicReference, c2753f, null), c1657y) == enumC2975a) {
                        return;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                throw new C0907f();
            }
        }
        c1657y = new C1657y(this, abstractC3097c);
        Object obj2 = c1657y.f5747p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c1657y.f5749r;
        if (i8 != 0) {
        }
        throw new C0907f();
    }

    /* renamed from: M */
    public final void m3586M() {
        int[] iArr = this.f5788W;
        getLocationOnScreen(iArr);
        long j8 = this.f5787V;
        int i8 = (int) (j8 >> 32);
        int i9 = (int) (j8 & 4294967295L);
        boolean z8 = false;
        int i10 = iArr[0];
        if (i8 != i10 || i9 != iArr[1]) {
            this.f5787V = AbstractC3489c.m6465j(i10, iArr[1]);
            if (i8 != Integer.MAX_VALUE && i9 != Integer.MAX_VALUE) {
                getRoot().f4652K.f4757r.m2927q0();
                z8 = true;
            }
        }
        this.f5785T.m2958a(z8);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        addView(view, -1);
    }

    @Override // android.view.View
    public final void autofill(SparseArray sparseArray) {
        C8883a c8883a;
        if (Build.VERSION.SDK_INT < 26 || (c8883a = this.f5775K) == null) {
            return;
        }
        AbstractC6453h.m11072A(c8883a, sparseArray);
    }

    @Override // androidx.lifecycle.InterfaceC6211e
    /* renamed from: b */
    public final void mo1348b(InterfaceC6230w interfaceC6230w) {
        setShowLayoutBounds(C1546H0.m3285a());
    }

    @Override // androidx.lifecycle.InterfaceC6211e
    /* renamed from: c */
    public final /* synthetic */ void mo1349c(InterfaceC6230w interfaceC6230w) {
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i8) {
        return this.f5825y.m3314m(i8, this.f5801m, false);
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i8) {
        return this.f5825y.m3314m(i8, this.f5801m, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z8;
        if (!isAttachedToWindow()) {
            m3572o(getRoot());
        }
        m3593w(true);
        synchronized (AbstractC7361n.f30185b) {
            C10812C c10812c = ((C7349b) AbstractC7361n.f30192i.get()).f30151h;
            if (c10812c != null) {
                z8 = c10812c.m17358h();
            }
        }
        if (z8) {
            AbstractC7361n.m12711a();
        }
        this.f5765F = true;
        C10546v c10546v = this.f5817u;
        C10524d c10524d = c10546v.f44712a;
        Canvas canvas2 = c10524d.f44677a;
        c10524d.f44677a = canvas;
        getRoot().m2870j(c10524d, null);
        c10546v.f44712a.f44677a = canvas2;
        if (!this.f5761D.isEmpty()) {
            int size = this.f5761D.size();
            for (int i8 = 0; i8 < size; i8++) {
                ((InterfaceC1393l0) this.f5761D.get(i8)).mo3082j();
            }
        }
        if (C1623m1.f5667F) {
            int save = canvas.save();
            canvas.clipRect(0.0f, 0.0f, 0.0f, 0.0f);
            super.dispatchDraw(canvas);
            canvas.restoreToCount(save);
        }
        this.f5761D.clear();
        this.f5765F = false;
        ArrayList arrayList = this.f5763E;
        if (arrayList != null) {
            this.f5761D.addAll(arrayList);
            arrayList.clear();
        }
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        C0519a c0519a;
        int size;
        C1373b0 c1373b0;
        AbstractC7737p abstractC7737p;
        C1373b0 c1373b02;
        if (this.f5766F0) {
            RunnableC0550v runnableC0550v = this.f5764E0;
            removeCallbacks(runnableC0550v);
            if (motionEvent.getActionMasked() == 8) {
                this.f5766F0 = false;
            } else {
                runnableC0550v.run();
            }
        }
        if (motionEvent.getActionMasked() != 8) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        if (m3573r(motionEvent) || !isAttachedToWindow()) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        if (!motionEvent.isFromSource(4194304)) {
            return AbstractC0277H.m602g(m3588n(motionEvent));
        }
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        motionEvent.getAxisValue(26);
        AbstractC10915K.m17778c(viewConfiguration, getContext());
        AbstractC10915K.m17777b(viewConfiguration, getContext());
        motionEvent.getEventTime();
        motionEvent.getDeviceId();
        C6094b c6094b = (C6094b) getFocusOwner();
        if (c6094b.f24519g.m16363a()) {
            throw new IllegalStateException("Dispatching rotary event while focus system is invalidated.");
        }
        C10263v m16123b0 = AbstractC10108l.m16123b0(c6094b.f24518f);
        if (m16123b0 != null) {
            AbstractC7737p abstractC7737p2 = m16123b0.f31625m;
            if (!abstractC7737p2.f31637y) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            C1351G m3016q = AbstractC1382g.m3016q(m16123b0);
            loop0: while (true) {
                if (m3016q == null) {
                    abstractC7737p = null;
                    break;
                }
                if ((((AbstractC7737p) m3016q.f4651J.f4811f).f31628p & 16384) != 0) {
                    while (abstractC7737p2 != null) {
                        if ((abstractC7737p2.f31627o & 16384) != 0) {
                            C5707d c5707d = null;
                            abstractC7737p = abstractC7737p2;
                            while (abstractC7737p != null) {
                                if (abstractC7737p instanceof C0519a) {
                                    break loop0;
                                }
                                if ((abstractC7737p.f31627o & 16384) != 0 && (abstractC7737p instanceof AbstractC1398o)) {
                                    int i8 = 0;
                                    for (AbstractC7737p abstractC7737p3 = ((AbstractC1398o) abstractC7737p).f4900A; abstractC7737p3 != null; abstractC7737p3 = abstractC7737p3.f31630r) {
                                        if ((abstractC7737p3.f31627o & 16384) != 0) {
                                            i8++;
                                            if (i8 == 1) {
                                                abstractC7737p = abstractC7737p3;
                                            } else {
                                                if (c5707d == null) {
                                                    c5707d = new C5707d(new AbstractC7737p[16]);
                                                }
                                                if (abstractC7737p != null) {
                                                    c5707d.m9502b(abstractC7737p);
                                                    abstractC7737p = null;
                                                }
                                                c5707d.m9502b(abstractC7737p3);
                                            }
                                        }
                                    }
                                    if (i8 == 1) {
                                    }
                                }
                                abstractC7737p = AbstractC1382g.m3003d(c5707d);
                            }
                        }
                        abstractC7737p2 = abstractC7737p2.f31629q;
                    }
                }
                m3016q = m3016q.m2879s();
                abstractC7737p2 = (m3016q == null || (c1373b02 = m3016q.f4651J) == null) ? null : (C1411u0) c1373b02.f4810e;
            }
            c0519a = (C0519a) abstractC7737p;
        } else {
            c0519a = null;
        }
        if (c0519a != null) {
            C0519a c0519a2 = c0519a;
            AbstractC7737p abstractC7737p4 = c0519a2.f31625m;
            if (!abstractC7737p4.f31637y) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            AbstractC7737p abstractC7737p5 = abstractC7737p4.f31629q;
            C1351G m3016q2 = AbstractC1382g.m3016q(c0519a);
            ArrayList arrayList = null;
            while (m3016q2 != null) {
                if ((((AbstractC7737p) m3016q2.f4651J.f4811f).f31628p & 16384) != 0) {
                    while (abstractC7737p5 != null) {
                        if ((abstractC7737p5.f31627o & 16384) != 0) {
                            AbstractC7737p abstractC7737p6 = abstractC7737p5;
                            C5707d c5707d2 = null;
                            while (abstractC7737p6 != null) {
                                if (abstractC7737p6 instanceof C0519a) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(abstractC7737p6);
                                } else if ((abstractC7737p6.f31627o & 16384) != 0 && (abstractC7737p6 instanceof AbstractC1398o)) {
                                    int i9 = 0;
                                    for (AbstractC7737p abstractC7737p7 = ((AbstractC1398o) abstractC7737p6).f4900A; abstractC7737p7 != null; abstractC7737p7 = abstractC7737p7.f31630r) {
                                        if ((abstractC7737p7.f31627o & 16384) != 0) {
                                            i9++;
                                            if (i9 == 1) {
                                                abstractC7737p6 = abstractC7737p7;
                                            } else {
                                                if (c5707d2 == null) {
                                                    c5707d2 = new C5707d(new AbstractC7737p[16]);
                                                }
                                                if (abstractC7737p6 != null) {
                                                    c5707d2.m9502b(abstractC7737p6);
                                                    abstractC7737p6 = null;
                                                }
                                                c5707d2.m9502b(abstractC7737p7);
                                            }
                                        }
                                    }
                                    if (i9 == 1) {
                                    }
                                }
                                abstractC7737p6 = AbstractC1382g.m3003d(c5707d2);
                            }
                        }
                        abstractC7737p5 = abstractC7737p5.f31629q;
                    }
                }
                m3016q2 = m3016q2.m2879s();
                abstractC7737p5 = (m3016q2 == null || (c1373b0 = m3016q2.f4651J) == null) ? null : (C1411u0) c1373b0.f4810e;
            }
            if (arrayList != null && arrayList.size() - 1 >= 0) {
                while (true) {
                    int i10 = size - 1;
                    ((C0519a) arrayList.get(size)).getClass();
                    if (i10 < 0) {
                        break;
                    }
                    size = i10;
                }
            }
            AbstractC7737p abstractC7737p8 = c0519a2.f31625m;
            C5707d c5707d3 = null;
            while (abstractC7737p8 != null) {
                if (abstractC7737p8 instanceof C0519a) {
                } else if ((abstractC7737p8.f31627o & 16384) != 0 && (abstractC7737p8 instanceof AbstractC1398o)) {
                    int i11 = 0;
                    for (AbstractC7737p abstractC7737p9 = ((AbstractC1398o) abstractC7737p8).f4900A; abstractC7737p9 != null; abstractC7737p9 = abstractC7737p9.f31630r) {
                        if ((abstractC7737p9.f31627o & 16384) != 0) {
                            i11++;
                            if (i11 == 1) {
                                abstractC7737p8 = abstractC7737p9;
                            } else {
                                if (c5707d3 == null) {
                                    c5707d3 = new C5707d(new AbstractC7737p[16]);
                                }
                                if (abstractC7737p8 != null) {
                                    c5707d3.m9502b(abstractC7737p8);
                                    abstractC7737p8 = null;
                                }
                                c5707d3.m9502b(abstractC7737p9);
                            }
                        }
                    }
                    if (i11 == 1) {
                    }
                }
                abstractC7737p8 = AbstractC1382g.m3003d(c5707d3);
            }
            AbstractC7737p abstractC7737p10 = c0519a2.f31625m;
            C5707d c5707d4 = null;
            while (abstractC7737p10 != null) {
                if (abstractC7737p10 instanceof C0519a) {
                } else if ((abstractC7737p10.f31627o & 16384) != 0 && (abstractC7737p10 instanceof AbstractC1398o)) {
                    int i12 = 0;
                    for (AbstractC7737p abstractC7737p11 = ((AbstractC1398o) abstractC7737p10).f4900A; abstractC7737p11 != null; abstractC7737p11 = abstractC7737p11.f31630r) {
                        if ((abstractC7737p11.f31627o & 16384) != 0) {
                            i12++;
                            if (i12 == 1) {
                                abstractC7737p10 = abstractC7737p11;
                            } else {
                                if (c5707d4 == null) {
                                    c5707d4 = new C5707d(new AbstractC7737p[16]);
                                }
                                if (abstractC7737p10 != null) {
                                    c5707d4.m9502b(abstractC7737p10);
                                    abstractC7737p10 = null;
                                }
                                c5707d4.m9502b(abstractC7737p11);
                            }
                        }
                    }
                    if (i12 == 1) {
                    }
                }
                abstractC7737p10 = AbstractC1382g.m3003d(c5707d4);
            }
            if (arrayList != null) {
                int size2 = arrayList.size();
                for (int i13 = 0; i13 < size2; i13++) {
                    C1630p c1630p = ((C0519a) arrayList.get(i13)).f1870z;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x013a, code lost:
    
        if (m3591u(r24) == false) goto L68;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        int i8;
        boolean z8 = this.f5766F0;
        RunnableC0550v runnableC0550v = this.f5764E0;
        if (z8) {
            removeCallbacks(runnableC0550v);
            runnableC0550v.run();
        }
        if (!m3573r(motionEvent) && isAttachedToWindow()) {
            C1556L c1556l = this.f5825y;
            AccessibilityManager accessibilityManager = c1556l.f5474g;
            if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
                int action = motionEvent.getAction();
                C1660z c1660z = c1556l.f5471d;
                if (action == 7 || action == 9) {
                    float x4 = motionEvent.getX();
                    float y8 = motionEvent.getY();
                    c1660z.m3593w(true);
                    C1406s c1406s = new C1406s();
                    C1351G root = c1660z.getRoot();
                    long m16042I = AbstractC10102f.m16042I(x4, y8);
                    C1373b0 c1373b0 = root.f4651J;
                    AbstractC1383g0 abstractC1383g0 = (AbstractC1383g0) c1373b0.f4809d;
                    C10516Y c10516y = AbstractC1383g0.f4852R;
                    ((AbstractC1383g0) c1373b0.f4809d).m3033O0(AbstractC1383g0.f4856V, abstractC1383g0.m3028H0(m16042I), c1406s, true, true);
                    int m2344g0 = AbstractC1148q.m2344g0(c1406s);
                    for (int i9 = -1; i9 < m2344g0; i9 = -1) {
                        Object obj = c1406s.f4915m[m2344g0];
                        AbstractC5444k.m9026f(obj, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
                        C1351G m3016q = AbstractC1382g.m3016q((AbstractC7737p) obj);
                        if (c1660z.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().get(m3016q) != null) {
                            break;
                        }
                        if (m3016q.f4651J.m2986f(8)) {
                            int m3299D = c1556l.m3299D(m3016q.f4665n);
                            if (AbstractC1577W.m3492w(AbstractC5779a.m9587e(m3016q, false))) {
                                i8 = m3299D;
                                break;
                            }
                        }
                        m2344g0--;
                    }
                    i8 = Integer.MIN_VALUE;
                    c1660z.getAndroidViewsHandler$ui_release().dispatchGenericMotionEvent(motionEvent);
                    int i10 = c1556l.f5472e;
                    if (i10 != i8) {
                        c1556l.f5472e = i8;
                        C1556L.m3295H(c1556l, i8, 128, null, 12);
                        C1556L.m3295H(c1556l, i10, 256, null, 12);
                    }
                } else if (action == 10) {
                    int i11 = c1556l.f5472e;
                    if (i11 == Integer.MIN_VALUE) {
                        c1660z.getAndroidViewsHandler$ui_release().dispatchGenericMotionEvent(motionEvent);
                    } else if (i11 != Integer.MIN_VALUE) {
                        c1556l.f5472e = Integer.MIN_VALUE;
                        C1556L.m3295H(c1556l, Integer.MIN_VALUE, 128, null, 12);
                        C1556L.m3295H(c1556l, i11, 256, null, 12);
                    }
                }
            }
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 7) {
                if (actionMasked == 10 && m3590s(motionEvent)) {
                    if (motionEvent.getToolType(0) != 3 || motionEvent.getButtonState() == 0) {
                        MotionEvent motionEvent2 = this.f5828z0;
                        if (motionEvent2 != null) {
                            motionEvent2.recycle();
                        }
                        this.f5828z0 = MotionEvent.obtainNoHistory(motionEvent);
                        this.f5766F0 = true;
                        postDelayed(runnableC0550v, 8L);
                        return false;
                    }
                }
                return AbstractC0277H.m602g(m3588n(motionEvent));
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!isFocused()) {
            return ((C6094b) getFocusOwner()).m10260b(keyEvent, new C0137k(this, 3, keyEvent));
        }
        int metaState = keyEvent.getMetaState();
        this.f5815t.getClass();
        C1638r1.f5703b.setValue(new C0274E(metaState));
        return ((C6094b) getFocusOwner()).m10260b(keyEvent, C10247f.f43696o) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        C1373b0 c1373b0;
        if (isFocused()) {
            C6094b c6094b = (C6094b) getFocusOwner();
            if (c6094b.f24519g.m16363a()) {
                System.out.println((Object) "FocusRelatedWarning: Dispatching intercepted soft keyboard event while the focus system is invalidated.");
            } else {
                C10263v m16123b0 = AbstractC10108l.m16123b0(c6094b.f24518f);
                if (m16123b0 != null) {
                    AbstractC7737p abstractC7737p = m16123b0.f31625m;
                    if (!abstractC7737p.f31637y) {
                        throw new IllegalStateException("visitAncestors called on an unattached node");
                    }
                    C1351G m3016q = AbstractC1382g.m3016q(m16123b0);
                    while (m3016q != null) {
                        if ((((AbstractC7737p) m3016q.f4651J.f4811f).f31628p & 131072) != 0) {
                            while (abstractC7737p != null) {
                                if ((abstractC7737p.f31627o & 131072) != 0) {
                                    AbstractC7737p abstractC7737p2 = abstractC7737p;
                                    C5707d c5707d = null;
                                    while (abstractC7737p2 != null) {
                                        if ((abstractC7737p2.f31627o & 131072) != 0 && (abstractC7737p2 instanceof AbstractC1398o)) {
                                            int i8 = 0;
                                            for (AbstractC7737p abstractC7737p3 = ((AbstractC1398o) abstractC7737p2).f4900A; abstractC7737p3 != null; abstractC7737p3 = abstractC7737p3.f31630r) {
                                                if ((abstractC7737p3.f31627o & 131072) != 0) {
                                                    i8++;
                                                    if (i8 == 1) {
                                                        abstractC7737p2 = abstractC7737p3;
                                                    } else {
                                                        if (c5707d == null) {
                                                            c5707d = new C5707d(new AbstractC7737p[16]);
                                                        }
                                                        if (abstractC7737p2 != null) {
                                                            c5707d.m9502b(abstractC7737p2);
                                                            abstractC7737p2 = null;
                                                        }
                                                        c5707d.m9502b(abstractC7737p3);
                                                    }
                                                }
                                            }
                                            if (i8 == 1) {
                                            }
                                        }
                                        abstractC7737p2 = AbstractC1382g.m3003d(c5707d);
                                    }
                                }
                                abstractC7737p = abstractC7737p.f31629q;
                            }
                        }
                        m3016q = m3016q.m2879s();
                        abstractC7737p = (m3016q == null || (c1373b0 = m3016q.f4651J) == null) ? null : (C1411u0) c1373b0.f4810e;
                    }
                }
            }
        }
        return super.dispatchKeyEventPreIme(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchProvideStructure(ViewStructure viewStructure) {
        int i8 = Build.VERSION.SDK_INT;
        if (23 > i8 || i8 >= 28) {
            super.dispatchProvideStructure(viewStructure);
        } else {
            C1560N.f5503a.m3364a(viewStructure, getView());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.f5766F0) {
            RunnableC0550v runnableC0550v = this.f5764E0;
            removeCallbacks(runnableC0550v);
            MotionEvent motionEvent2 = this.f5828z0;
            AbstractC5444k.m9025e(motionEvent2);
            if (motionEvent.getActionMasked() == 0 && motionEvent2.getSource() == motionEvent.getSource() && motionEvent2.getToolType(0) == motionEvent.getToolType(0)) {
                this.f5766F0 = false;
            } else {
                runnableC0550v.run();
            }
        }
        if (m3573r(motionEvent) || !isAttachedToWindow() || (motionEvent.getActionMasked() == 2 && !m3591u(motionEvent))) {
            return false;
        }
        int m3588n = m3588n(motionEvent);
        if (AbstractC0277H.m601f(m3588n)) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        return AbstractC0277H.m602g(m3588n);
    }

    @Override // androidx.lifecycle.InterfaceC6211e
    /* renamed from: e */
    public final /* synthetic */ void mo1350e(InterfaceC6230w interfaceC6230w) {
        AbstractC5147m.m8432c(interfaceC6230w);
    }

    public final View findViewByAccessibilityIdTraversal(int i8) {
        try {
            if (Build.VERSION.SDK_INT < 29) {
                return m3571l(this, i8);
            }
            Method declaredMethod = View.class.getDeclaredMethod("findViewByAccessibilityIdTraversal", Integer.TYPE);
            declaredMethod.setAccessible(true);
            Object invoke = declaredMethod.invoke(this, Integer.valueOf(i8));
            if (invoke instanceof View) {
                return (View) invoke;
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final View focusSearch(View view, int i8) {
        if (view != null) {
            C10334d m16114Q = AbstractC10108l.m16114Q(view);
            C10243b m16145x0 = AbstractC10108l.m16145x0(i8);
            if (AbstractC5444k.m9023c(((C6094b) getFocusOwner()).m10261c(m16145x0 != null ? m16145x0.f43688a : 6, m16114Q, C1645u.f5712n), Boolean.TRUE)) {
                return this;
            }
        }
        return super.focusSearch(view, i8);
    }

    public final C1625n0 getAndroidViewsHandler$ui_release() {
        if (this.f5781P == null) {
            C1625n0 c1625n0 = new C1625n0(getContext());
            this.f5781P = c1625n0;
            addView(c1625n0, -1);
            requestLayout();
        }
        C1625n0 c1625n02 = this.f5781P;
        AbstractC5444k.m9025e(c1625n02);
        return c1625n02;
    }

    public InterfaceC8884b getAutofill() {
        return this.f5775K;
    }

    public C8888f getAutofillTree() {
        return this.f5759C;
    }

    public final InterfaceC5042c getConfigurationChangeObserver() {
        return this.f5773J;
    }

    public final ViewOnAttachStateChangeListenerC8968d getContentCaptureManager$ui_release() {
        return this.f5827z;
    }

    public InterfaceC2723j getCoroutineContext() {
        return this.f5811r;
    }

    public InterfaceC6447b getDensity() {
        return (InterfaceC6447b) this.f5807p.getValue();
    }

    public InterfaceC9550a getDragAndDropManager() {
        return this.f5813s;
    }

    public InterfaceC10248g getFocusOwner() {
        return this.f5809q;
    }

    @Override // android.view.View
    public final void getFocusedRect(Rect rect) {
        C0900B c0900b;
        C10334d m3574A = m3574A();
        if (m3574A != null) {
            rect.left = Math.round(m3574A.f44135a);
            rect.top = Math.round(m3574A.f44136b);
            rect.right = Math.round(m3574A.f44137c);
            rect.bottom = Math.round(m3574A.f44138d);
            c0900b = C0900B.f3255a;
        } else {
            c0900b = null;
        }
        if (c0900b == null) {
            super.getFocusedRect(rect);
        }
    }

    public InterfaceC4859h getFontFamilyResolver() {
        return (InterfaceC4859h) this.f5814s0.getValue();
    }

    public InterfaceC4858g getFontLoader() {
        return this.f5812r0;
    }

    public InterfaceC10501I getGraphicsContext() {
        return this.f5757B;
    }

    public InterfaceC11884a getHapticFeedBack() {
        return this.f5820v0;
    }

    public boolean getHasPendingMeasureOrLayout() {
        return this.f5785T.f4783b.m11358i();
    }

    public InterfaceC12055b getInputModeManager() {
        return this.f5822w0;
    }

    public final long getLastMatrixRecalculationAnimationTime$ui_release() {
        return this.f5792d0;
    }

    @Override // android.view.View, android.view.ViewParent
    public EnumC6458m getLayoutDirection() {
        return (EnumC6458m) this.f5818u0.getValue();
    }

    public long getMeasureIteration() {
        C1367X c1367x = this.f5785T;
        if (c1367x.f4784c) {
            return c1367x.f4788g;
        }
        AbstractC5779a.m9576T("measureIteration should be only used during the measure/layout pass");
        throw null;
    }

    public C1179d getModifierLocalManager() {
        return this.f5824x0;
    }

    public AbstractC1006T getPlacementScope() {
        int i8 = AbstractC1009W.f3645b;
        return new C0994G(1, this);
    }

    public InterfaceC0302s getPointerIconService() {
        return this.f5776K0;
    }

    public C1351G getRoot() {
        return this.f5819v;
    }

    public InterfaceC1407s0 getRootForTest() {
        return this.f5821w;
    }

    public final boolean getScrollCaptureInProgress$ui_release() {
        C3163k c3163k;
        if (Build.VERSION.SDK_INT < 31 || (c3163k = this.f5774J0) == null) {
            return false;
        }
        return ((Boolean) c3163k.f11333a.getValue()).booleanValue();
    }

    public C3229q getSemanticsOwner() {
        return this.f5823x;
    }

    public C1353I getSharedDrawScope() {
        return this.f5805o;
    }

    public boolean getShowLayoutBounds() {
        return this.f5780O;
    }

    public C1399o0 getSnapshotObserver() {
        return this.f5779N;
    }

    public InterfaceC1599e1 getSoftwareKeyboardController() {
        return this.f5810q0;
    }

    public C5177C getTextInputService() {
        return this.f5806o0;
    }

    public InterfaceC1602f1 getTextToolbar() {
        return this.f5826y0;
    }

    public InterfaceC1614j1 getViewConfiguration() {
        return this.f5786U;
    }

    public final C1621m getViewTreeOwners() {
        return (C1621m) this.f5797i0.getValue();
    }

    public InterfaceC1635q1 getWindowInfo() {
        return this.f5815t;
    }

    /* renamed from: k */
    public final InterfaceC1393l0 m3587k(C0143q c0143q, C0020b c0020b, C10849c c10849c) {
        Reference poll;
        C5707d c5707d;
        Object obj;
        int i8;
        if (c10849c != null) {
            return new C1543G0(c10849c, null, this, c0143q, c0020b);
        }
        do {
            C6505n c6505n = this.f5758B0;
            poll = ((ReferenceQueue) c6505n.f26246n).poll();
            c5707d = (C5707d) c6505n.f26245m;
            if (poll != null) {
                c5707d.m9513m(poll);
            }
        } while (poll != null);
        while (true) {
            if (!c5707d.m9512l()) {
                obj = null;
                break;
            }
            obj = ((Reference) c5707d.m9514n(c5707d.f22632o - 1)).get();
            if (obj != null) {
                break;
            }
        }
        InterfaceC1393l0 interfaceC1393l0 = (InterfaceC1393l0) obj;
        if (interfaceC1393l0 != null) {
            interfaceC1393l0.mo3073a(c0143q, c0020b);
            return interfaceC1393l0;
        }
        if (isHardwareAccelerated() && (i8 = Build.VERSION.SDK_INT) >= 23 && i8 != 28) {
            return new C1543G0(getGraphicsContext().mo16869b(), getGraphicsContext(), this, c0143q, c0020b);
        }
        if (isHardwareAccelerated() && Build.VERSION.SDK_INT >= 23 && this.f5795g0) {
            try {
                return new C1580X0(this, c0143q, c0020b);
            } catch (Throwable unused) {
                this.f5795g0 = false;
            }
        }
        if (this.f5782Q == null) {
            if (!C1623m1.f5666E) {
                AbstractC1577W.m3482B(new View(getContext()));
            }
            C1534D0 c1534d0 = C1623m1.f5667F ? new C1534D0(getContext()) : new C1626n1(getContext());
            this.f5782Q = c1534d0;
            addView(c1534d0, -1);
        }
        C1534D0 c1534d02 = this.f5782Q;
        AbstractC5444k.m9025e(c1534d02);
        return new C1623m1(this, c1534d02, c0143q, c0020b);
    }

    @Override // androidx.lifecycle.InterfaceC6211e
    /* renamed from: m */
    public final /* synthetic */ void mo1351m(InterfaceC6230w interfaceC6230w) {
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00e3 A[Catch: all -> 0x0062, TryCatch #1 {all -> 0x0062, blocks: (B:5:0x004f, B:7:0x0058, B:25:0x00db, B:27:0x00e3, B:28:0x00e6, B:30:0x00ea, B:32:0x00f0, B:34:0x00f4, B:35:0x00fa, B:38:0x0102, B:41:0x010a, B:42:0x0115, B:44:0x011b, B:46:0x0121, B:48:0x0127, B:49:0x012e, B:51:0x0132, B:52:0x0136, B:57:0x0149, B:59:0x014d, B:60:0x0154, B:66:0x0164, B:67:0x016e, B:73:0x017b), top: B:4:0x004f }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00f4 A[Catch: all -> 0x0062, TryCatch #1 {all -> 0x0062, blocks: (B:5:0x004f, B:7:0x0058, B:25:0x00db, B:27:0x00e3, B:28:0x00e6, B:30:0x00ea, B:32:0x00f0, B:34:0x00f4, B:35:0x00fa, B:38:0x0102, B:41:0x010a, B:42:0x0115, B:44:0x011b, B:46:0x0121, B:48:0x0127, B:49:0x012e, B:51:0x0132, B:52:0x0136, B:57:0x0149, B:59:0x014d, B:60:0x0154, B:66:0x0164, B:67:0x016e, B:73:0x017b), top: B:4:0x004f }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0127 A[Catch: all -> 0x0062, TryCatch #1 {all -> 0x0062, blocks: (B:5:0x004f, B:7:0x0058, B:25:0x00db, B:27:0x00e3, B:28:0x00e6, B:30:0x00ea, B:32:0x00f0, B:34:0x00f4, B:35:0x00fa, B:38:0x0102, B:41:0x010a, B:42:0x0115, B:44:0x011b, B:46:0x0121, B:48:0x0127, B:49:0x012e, B:51:0x0132, B:52:0x0136, B:57:0x0149, B:59:0x014d, B:60:0x0154, B:66:0x0164, B:67:0x016e, B:73:0x017b), top: B:4:0x004f }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0132 A[Catch: all -> 0x0062, TryCatch #1 {all -> 0x0062, blocks: (B:5:0x004f, B:7:0x0058, B:25:0x00db, B:27:0x00e3, B:28:0x00e6, B:30:0x00ea, B:32:0x00f0, B:34:0x00f4, B:35:0x00fa, B:38:0x0102, B:41:0x010a, B:42:0x0115, B:44:0x011b, B:46:0x0121, B:48:0x0127, B:49:0x012e, B:51:0x0132, B:52:0x0136, B:57:0x0149, B:59:0x014d, B:60:0x0154, B:66:0x0164, B:67:0x016e, B:73:0x017b), top: B:4:0x004f }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x014d A[Catch: all -> 0x0062, TryCatch #1 {all -> 0x0062, blocks: (B:5:0x004f, B:7:0x0058, B:25:0x00db, B:27:0x00e3, B:28:0x00e6, B:30:0x00ea, B:32:0x00f0, B:34:0x00f4, B:35:0x00fa, B:38:0x0102, B:41:0x010a, B:42:0x0115, B:44:0x011b, B:46:0x0121, B:48:0x0127, B:49:0x012e, B:51:0x0132, B:52:0x0136, B:57:0x0149, B:59:0x014d, B:60:0x0154, B:66:0x0164, B:67:0x016e, B:73:0x017b), top: B:4:0x004f }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0164 A[Catch: all -> 0x0062, TryCatch #1 {all -> 0x0062, blocks: (B:5:0x004f, B:7:0x0058, B:25:0x00db, B:27:0x00e3, B:28:0x00e6, B:30:0x00ea, B:32:0x00f0, B:34:0x00f4, B:35:0x00fa, B:38:0x0102, B:41:0x010a, B:42:0x0115, B:44:0x011b, B:46:0x0121, B:48:0x0127, B:49:0x012e, B:51:0x0132, B:52:0x0136, B:57:0x0149, B:59:0x014d, B:60:0x0154, B:66:0x0164, B:67:0x016e, B:73:0x017b), top: B:4:0x004f }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0085 A[Catch: all -> 0x00b1, TryCatch #0 {all -> 0x00b1, blocks: (B:88:0x006b, B:90:0x0075, B:95:0x0085, B:98:0x00b5, B:13:0x00b8, B:21:0x00cb, B:23:0x00d1, B:99:0x008d, B:105:0x0099, B:108:0x00a1), top: B:87:0x006b }] */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int m3588n(MotionEvent motionEvent) {
        boolean z8;
        int actionMasked;
        MotionEvent motionEvent2;
        C1660z c1660z;
        MotionEvent motionEvent3;
        int pointerId;
        int action;
        boolean z9;
        MotionEvent motionEvent4;
        float[] fArr = this.f5790b0;
        removeCallbacks(this.f5762D0);
        try {
            this.f5792d0 = AnimationUtils.currentAnimationTimeMillis();
            this.f5770H0.mo3557a(this, fArr);
            AbstractC1577W.m3491v(fArr, this.f5791c0);
            long m16872b = C10506N.m16872b(AbstractC10102f.m16042I(motionEvent.getX(), motionEvent.getY()), fArr);
            this.f5794f0 = AbstractC10102f.m16042I(motionEvent.getRawX() - C10333c.m16533f(m16872b), motionEvent.getRawY() - C10333c.m16534g(m16872b));
            boolean z10 = true;
            this.f5793e0 = true;
            m3593w(false);
            Trace.beginSection("AndroidOwner:onTouch");
            try {
                int actionMasked2 = motionEvent.getActionMasked();
                MotionEvent motionEvent5 = this.f5828z0;
                boolean z11 = motionEvent5 != null && motionEvent5.getToolType(0) == 3;
                C0309z c0309z = this.f5771I;
                if (motionEvent5 != null) {
                    try {
                        if (motionEvent5.getSource() == motionEvent.getSource() && motionEvent5.getToolType(0) == motionEvent.getToolType(0)) {
                            z8 = false;
                            if (z8) {
                                if (motionEvent5.getButtonState() != 0 || (actionMasked = motionEvent5.getActionMasked()) == 0 || actionMasked == 2 || actionMasked == 6) {
                                    motionEvent2 = motionEvent5;
                                    c0309z.m773n();
                                } else if (motionEvent5.getActionMasked() != 10 && z11) {
                                    m3584K(motionEvent5, 10, motionEvent5.getEventTime(), true);
                                    motionEvent2 = motionEvent5;
                                }
                                boolean z12 = motionEvent.getToolType(0) != 3;
                                if (z11 && z12 && actionMasked2 != 3 && actionMasked2 != 9 && m3590s(motionEvent)) {
                                    c1660z = this;
                                    c1660z.m3584K(motionEvent, 9, motionEvent.getEventTime(), true);
                                } else {
                                    c1660z = this;
                                }
                                if (motionEvent2 != null) {
                                    motionEvent2.recycle();
                                }
                                motionEvent3 = c1660z.f5828z0;
                                if (motionEvent3 != null && motionEvent3.getAction() == 10) {
                                    MotionEvent motionEvent6 = c1660z.f5828z0;
                                    pointerId = motionEvent6 == null ? motionEvent6.getPointerId(0) : -1;
                                    action = motionEvent.getAction();
                                    C0288e c0288e = c1660z.f5769H;
                                    if (action == 9 || motionEvent.getHistorySize() != 0) {
                                        if (motionEvent.getAction() == 0 && motionEvent.getHistorySize() == 0) {
                                            MotionEvent motionEvent7 = c1660z.f5828z0;
                                            float x4 = motionEvent7 == null ? motionEvent7.getX() : Float.NaN;
                                            MotionEvent motionEvent8 = c1660z.f5828z0;
                                            z9 = x4 == motionEvent.getX() || (motionEvent8 != null ? motionEvent8.getY() : Float.NaN) != motionEvent.getY();
                                            motionEvent4 = c1660z.f5828z0;
                                            if ((motionEvent4 == null ? motionEvent4.getEventTime() : -1L) != motionEvent.getEventTime()) {
                                                z10 = false;
                                            }
                                            if (!z9 || z10) {
                                                if (pointerId >= 0) {
                                                    c0288e.f939c.delete(pointerId);
                                                    c0288e.f938b.delete(pointerId);
                                                }
                                                ((C0292i) ((C6491A) c0309z.f1004c).f26215o).f952a.m9507g();
                                            }
                                        }
                                    } else if (pointerId >= 0) {
                                        c0288e.f939c.delete(pointerId);
                                        c0288e.f938b.delete(pointerId);
                                    }
                                }
                                c1660z.f5828z0 = MotionEvent.obtainNoHistory(motionEvent);
                                int m3583J = m3583J(motionEvent);
                                Trace.endSection();
                                c1660z.f5793e0 = false;
                                return m3583J;
                            }
                        }
                        z8 = true;
                        if (z8) {
                        }
                    } catch (Throwable th) {
                        th = th;
                        Trace.endSection();
                        throw th;
                    }
                }
                motionEvent2 = motionEvent5;
                if (motionEvent.getToolType(0) != 3) {
                }
                if (z11) {
                }
                c1660z = this;
                if (motionEvent2 != null) {
                }
                motionEvent3 = c1660z.f5828z0;
                if (motionEvent3 != null) {
                    MotionEvent motionEvent62 = c1660z.f5828z0;
                    if (motionEvent62 == null) {
                    }
                    action = motionEvent.getAction();
                    C0288e c0288e2 = c1660z.f5769H;
                    if (action == 9) {
                    }
                    if (motionEvent.getAction() == 0) {
                        MotionEvent motionEvent72 = c1660z.f5828z0;
                        if (motionEvent72 == null) {
                        }
                        MotionEvent motionEvent82 = c1660z.f5828z0;
                        if (motionEvent82 != null) {
                        }
                        if (x4 == motionEvent.getX()) {
                        }
                        motionEvent4 = c1660z.f5828z0;
                        if ((motionEvent4 == null ? motionEvent4.getEventTime() : -1L) != motionEvent.getEventTime()) {
                        }
                        if (!z9) {
                        }
                        if (pointerId >= 0) {
                        }
                        ((C0292i) ((C6491A) c0309z.f1004c).f26215o).f952a.m9507g();
                    }
                }
                c1660z.f5828z0 = MotionEvent.obtainNoHistory(motionEvent);
                int m3583J2 = m3583J(motionEvent);
                Trace.endSection();
                c1660z.f5793e0 = false;
                return m3583J2;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            this.f5793e0 = false;
            throw th3;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        AbstractC2997b mo3697h;
        InterfaceC6230w interfaceC6230w;
        C8883a c8883a;
        super.onAttachedToWindow();
        this.f5815t.f5704a.setValue(Boolean.valueOf(hasWindowFocus()));
        m3589p(getRoot());
        m3572o(getRoot());
        getSnapshotObserver().f4902a.m12759e();
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 26 && (c8883a = this.f5775K) != null) {
            C8887e.f37182a.m14759a(c8883a);
        }
        InterfaceC6230w m10577f = AbstractC6195S.m10577f(this);
        InterfaceC1761g m9600s = AbstractC5779a.m9600s(this);
        C1621m viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners == null || (m10577f != null && m9600s != null && (m10577f != (interfaceC6230w = viewTreeOwners.f5660a) || m9600s != interfaceC6230w))) {
            if (m10577f == null) {
                throw new IllegalStateException("Composed into the View which doesn't propagate ViewTreeLifecycleOwner!");
            }
            if (m9600s == null) {
                throw new IllegalStateException("Composed into the View which doesn't propagateViewTreeSavedStateRegistryOwner!");
            }
            if (viewTreeOwners != null && (mo3697h = viewTreeOwners.f5660a.mo3697h()) != null) {
                mo3697h.mo5286e(this);
            }
            m10577f.mo3697h().mo5282a(this);
            C1621m c1621m = new C1621m(m10577f, m9600s);
            set_viewTreeOwners(c1621m);
            InterfaceC5042c interfaceC5042c = this.f5798j0;
            if (interfaceC5042c != null) {
                interfaceC5042c.mo350c(c1621m);
            }
            this.f5798j0 = null;
        }
        int i9 = isInTouchMode() ? 1 : 2;
        C12056c c12056c = this.f5822w0;
        c12056c.getClass();
        c12056c.f50850b.setValue(new C12054a(i9));
        C1621m viewTreeOwners2 = getViewTreeOwners();
        AbstractC2997b mo3697h2 = viewTreeOwners2 != null ? viewTreeOwners2.f5660a.mo3697h() : null;
        if (mo3697h2 == null) {
            AbstractC5779a.m9578V("No lifecycle owner exists");
            throw null;
        }
        mo3697h2.mo5282a(this);
        mo3697h2.mo5282a(this.f5827z);
        getViewTreeObserver().addOnGlobalLayoutListener(this.f5799k0);
        getViewTreeObserver().addOnScrollChangedListener(this.f5800l0);
        getViewTreeObserver().addOnTouchModeChangeListener(this.f5802m0);
        if (i8 >= 31) {
            C1569S.f5525a.m3407b(this);
        }
    }

    @Override // android.view.View
    public final boolean onCheckIsTextEditor() {
        C7741t c7741t = (C7741t) this.f5808p0.get();
        C1592c0 c1592c0 = (C1592c0) (c7741t != null ? c7741t.f31640b : null);
        if (c1592c0 == null) {
            return this.f5804n0.f20882d;
        }
        C7741t c7741t2 = (C7741t) c1592c0.f5619p.get();
        C1549I0 c1549i0 = (C1549I0) (c7741t2 != null ? c7741t2.f31640b : null);
        return c1549i0 != null && c1549i0.m3289b();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        setDensity(AbstractC3488b.m6388c(getContext()));
        int i8 = Build.VERSION.SDK_INT;
        if ((i8 >= 31 ? configuration.fontWeightAdjustment : 0) != this.f5816t0) {
            this.f5816t0 = i8 >= 31 ? configuration.fontWeightAdjustment : 0;
            setFontFamilyResolver(AbstractC3487a.m6306J(getContext()));
        }
        this.f5773J.mo350c(configuration);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x005a  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        int i8;
        int i9;
        int i10;
        C7741t c7741t = (C7741t) this.f5808p0.get();
        C1592c0 c1592c0 = (C1592c0) (c7741t != null ? c7741t.f31640b : null);
        if (c1592c0 == null) {
            C5180F c5180f = this.f5804n0;
            if (c5180f.f20882d) {
                C5200n c5200n = c5180f.f20886h;
                C5176B c5176b = c5180f.f20885g;
                int i11 = c5200n.f20945e;
                boolean z8 = c5200n.f20941a;
                if (i11 != 1) {
                    if (i11 == 0) {
                        i8 = 1;
                    } else if (i11 == 2) {
                        i8 = 2;
                    } else if (i11 == 6) {
                        i8 = 5;
                    } else if (i11 == 5) {
                        i8 = 7;
                    } else if (i11 == 3) {
                        i8 = 3;
                    } else if (i11 == 4) {
                        i8 = 4;
                    } else {
                        if (i11 != 7) {
                            throw new IllegalStateException("invalid ImeAction");
                        }
                        i8 = 6;
                    }
                    editorInfo.imeOptions = i8;
                    i9 = c5200n.f20944d;
                    if (i9 == 1) {
                    }
                    if (!z8) {
                    }
                    i10 = editorInfo.inputType;
                    if ((i10 & 1) == 1) {
                    }
                    long j8 = c5176b.f20868b;
                    int i12 = C3616L.f13120c;
                    editorInfo.initialSelStart = (int) (j8 >> 32);
                    editorInfo.initialSelEnd = (int) (j8 & 4294967295L);
                    AbstractC11451d.m18683a(editorInfo, c5176b.f20867a.f13147m);
                    editorInfo.imeOptions |= 33554432;
                    if (C0539k.m1336c()) {
                    }
                    InputConnectionC5210x inputConnectionC5210x = new InputConnectionC5210x(c5180f.f20885g, new C5179E(0, c5180f), c5180f.f20886h.f20943c);
                    c5180f.f20887i.add(new WeakReference(inputConnectionC5210x));
                    return inputConnectionC5210x;
                }
                if (!z8) {
                    i8 = 0;
                    editorInfo.imeOptions = i8;
                    i9 = c5200n.f20944d;
                    if (i9 == 1) {
                        editorInfo.inputType = 1;
                    } else if (i9 == 2) {
                        editorInfo.inputType = 1;
                        editorInfo.imeOptions = Integer.MIN_VALUE | i8;
                    } else if (i9 == 3) {
                        editorInfo.inputType = 2;
                    } else if (i9 == 4) {
                        editorInfo.inputType = 3;
                    } else if (i9 == 5) {
                        editorInfo.inputType = 17;
                    } else if (i9 == 6) {
                        editorInfo.inputType = 33;
                    } else if (i9 == 7) {
                        editorInfo.inputType = 129;
                    } else if (i9 == 8) {
                        editorInfo.inputType = 18;
                    } else {
                        if (i9 != 9) {
                            throw new IllegalStateException("Invalid Keyboard Type");
                        }
                        editorInfo.inputType = 8194;
                    }
                    if (!z8) {
                        int i13 = editorInfo.inputType;
                        if ((i13 & 1) == 1) {
                            editorInfo.inputType = i13 | 131072;
                            if (i11 == 1) {
                                editorInfo.imeOptions |= 1073741824;
                            }
                        }
                    }
                    i10 = editorInfo.inputType;
                    if ((i10 & 1) == 1) {
                        int i14 = c5200n.f20942b;
                        if (i14 == 1) {
                            editorInfo.inputType = i10 | 4096;
                        } else if (i14 == 2) {
                            editorInfo.inputType = i10 | 8192;
                        } else if (i14 == 3) {
                            editorInfo.inputType = i10 | 16384;
                        }
                        if (c5200n.f20943c) {
                            editorInfo.inputType |= 32768;
                        }
                    }
                    long j82 = c5176b.f20868b;
                    int i122 = C3616L.f13120c;
                    editorInfo.initialSelStart = (int) (j82 >> 32);
                    editorInfo.initialSelEnd = (int) (j82 & 4294967295L);
                    AbstractC11451d.m18683a(editorInfo, c5176b.f20867a.f13147m);
                    editorInfo.imeOptions |= 33554432;
                    if (C0539k.m1336c()) {
                        C0539k.m1335a().m1342h(editorInfo);
                    }
                    InputConnectionC5210x inputConnectionC5210x2 = new InputConnectionC5210x(c5180f.f20885g, new C5179E(0, c5180f), c5180f.f20886h.f20943c);
                    c5180f.f20887i.add(new WeakReference(inputConnectionC5210x2));
                    return inputConnectionC5210x2;
                }
                i8 = 6;
                editorInfo.imeOptions = i8;
                i9 = c5200n.f20944d;
                if (i9 == 1) {
                }
                if (!z8) {
                }
                i10 = editorInfo.inputType;
                if ((i10 & 1) == 1) {
                }
                long j822 = c5176b.f20868b;
                int i1222 = C3616L.f13120c;
                editorInfo.initialSelStart = (int) (j822 >> 32);
                editorInfo.initialSelEnd = (int) (j822 & 4294967295L);
                AbstractC11451d.m18683a(editorInfo, c5176b.f20867a.f13147m);
                editorInfo.imeOptions |= 33554432;
                if (C0539k.m1336c()) {
                }
                InputConnectionC5210x inputConnectionC5210x22 = new InputConnectionC5210x(c5180f.f20885g, new C5179E(0, c5180f), c5180f.f20886h.f20943c);
                c5180f.f20887i.add(new WeakReference(inputConnectionC5210x22));
                return inputConnectionC5210x22;
            }
        } else {
            C7741t c7741t2 = (C7741t) c1592c0.f5619p.get();
            C1549I0 c1549i0 = (C1549I0) (c7741t2 != null ? c7741t2.f31640b : null);
            if (c1549i0 != null) {
                return c1549i0.m3288a(editorInfo);
            }
        }
        return null;
    }

    @Override // android.view.View
    public final void onCreateVirtualViewTranslationRequests(long[] jArr, int[] iArr, Consumer consumer) {
        ViewOnAttachStateChangeListenerC8968d viewOnAttachStateChangeListenerC8968d = this.f5827z;
        viewOnAttachStateChangeListenerC8968d.getClass();
        C8966b.f37526a.m14990b(viewOnAttachStateChangeListenerC8968d, jArr, iArr, consumer);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        C8883a c8883a;
        super.onDetachedFromWindow();
        C7371x c7371x = getSnapshotObserver().f4902a;
        C3424o0 c3424o0 = c7371x.f30227g;
        if (c3424o0 != null) {
            c3424o0.m6107b();
        }
        c7371x.m12756b();
        C1621m viewTreeOwners = getViewTreeOwners();
        AbstractC2997b mo3697h = viewTreeOwners != null ? viewTreeOwners.f5660a.mo3697h() : null;
        if (mo3697h == null) {
            AbstractC5779a.m9578V("No lifecycle owner exists");
            throw null;
        }
        mo3697h.mo5286e(this.f5827z);
        mo3697h.mo5286e(this);
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 26 && (c8883a = this.f5775K) != null) {
            C8887e.f37182a.m14760b(c8883a);
        }
        getViewTreeObserver().removeOnGlobalLayoutListener(this.f5799k0);
        getViewTreeObserver().removeOnScrollChangedListener(this.f5800l0);
        getViewTreeObserver().removeOnTouchModeChangeListener(this.f5802m0);
        if (i8 >= 31) {
            C1569S.f5525a.m3406a(this);
        }
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z8, int i8, Rect rect) {
        super.onFocusChanged(z8, i8, rect);
        if (z8 || hasFocus()) {
            return;
        }
        C6094b c6094b = (C6094b) getFocusOwner();
        C0287d c0287d = c6094b.f24520h;
        boolean z9 = c0287d.f934a;
        C10263v c10263v = c6094b.f24518f;
        if (z9) {
            AbstractC10102f.m16046M(c10263v, true);
            return;
        }
        try {
            c0287d.f934a = true;
            AbstractC10102f.m16046M(c10263v, true);
        } finally {
            C0287d.m641b(c0287d);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z8, int i8, int i9, int i10, int i11) {
        this.f5785T.m2963i(this.f5768G0);
        this.f5783R = null;
        m3586M();
        if (this.f5781P != null) {
            getAndroidViewsHandler$ui_release().layout(0, 0, i10 - i8, i11 - i9);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i8, int i9) {
        C1367X c1367x = this.f5785T;
        Trace.beginSection("AndroidOwner:onMeasure");
        try {
            if (!isAttachedToWindow()) {
                m3589p(getRoot());
            }
            long m3570j = m3570j(i8);
            int i10 = (int) (m3570j >>> 32);
            int i11 = (int) (m3570j & 4294967295L);
            long m3570j2 = m3570j(i9);
            int i12 = (int) (4294967295L & m3570j2);
            int min = Math.min((int) (m3570j2 >>> 32), 262142);
            int i13 = Integer.MAX_VALUE;
            int min2 = i12 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i12, 262142);
            int m6475o = AbstractC3489c.m6475o(min2 == Integer.MAX_VALUE ? min : min2);
            if (i11 != Integer.MAX_VALUE) {
                i13 = Math.min(m6475o, i11);
            }
            long m6449b = AbstractC3489c.m6449b(Math.min(m6475o, i10), i13, min, min2);
            C6446a c6446a = this.f5783R;
            if (c6446a == null) {
                this.f5783R = new C6446a(m6449b);
                this.f5784S = false;
            } else if (!C6446a.m11055b(c6446a.f25979a, m6449b)) {
                this.f5784S = true;
            }
            c1367x.m2970p(m6449b);
            c1367x.m2965k();
            setMeasuredDimension(getRoot().f4652K.f4757r.f3638m, getRoot().f4652K.f4757r.f3639n);
            if (this.f5781P != null) {
                getAndroidViewsHandler$ui_release().measure(View.MeasureSpec.makeMeasureSpec(getRoot().f4652K.f4757r.f3638m, 1073741824), View.MeasureSpec.makeMeasureSpec(getRoot().f4652K.f4757r.f3639n, 1073741824));
            }
            Trace.endSection();
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    @Override // android.view.View
    public final void onProvideAutofillVirtualStructure(ViewStructure viewStructure, int i8) {
        C8883a c8883a;
        if (Build.VERSION.SDK_INT < 26 || viewStructure == null || (c8883a = this.f5775K) == null) {
            return;
        }
        AbstractC6453h.m11073B(c8883a, viewStructure);
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i8) {
        if (this.f5803n) {
            EnumC6458m enumC6458m = EnumC6458m.f25999m;
            EnumC6458m enumC6458m2 = i8 != 0 ? i8 != 1 ? null : EnumC6458m.f26000n : enumC6458m;
            if (enumC6458m2 != null) {
                enumC6458m = enumC6458m2;
            }
            setLayoutDirection(enumC6458m);
        }
    }

    @Override // android.view.View
    public final void onScrollCaptureSearch(Rect rect, Point point, Consumer consumer) {
        C3163k c3163k;
        if (Build.VERSION.SDK_INT < 31 || (c3163k = this.f5774J0) == null) {
            return;
        }
        c3163k.m5538a(this, getSemanticsOwner(), getCoroutineContext(), consumer);
    }

    @Override // android.view.View
    public final void onVirtualViewTranslationResponses(LongSparseArray longSparseArray) {
        ViewOnAttachStateChangeListenerC8968d viewOnAttachStateChangeListenerC8968d = this.f5827z;
        viewOnAttachStateChangeListenerC8968d.getClass();
        C8966b.f37526a.m14991c(viewOnAttachStateChangeListenerC8968d, longSparseArray);
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z8) {
        boolean m3285a;
        this.f5815t.f5704a.setValue(Boolean.valueOf(z8));
        this.f5772I0 = true;
        super.onWindowFocusChanged(z8);
        if (!z8 || getShowLayoutBounds() == (m3285a = C1546H0.m3285a())) {
            return;
        }
        setShowLayoutBounds(m3285a);
        m3572o(getRoot());
    }

    /* renamed from: p */
    public final void m3589p(C1351G c1351g) {
        int i8 = 0;
        this.f5785T.m2969o(c1351g, false);
        C5707d m2882v = c1351g.m2882v();
        int i9 = m2882v.f22632o;
        if (i9 > 0) {
            Object[] objArr = m2882v.f22630m;
            do {
                m3589p((C1351G) objArr[i8]);
                i8++;
            } while (i8 < i9);
        }
    }

    @Override // androidx.lifecycle.InterfaceC6211e
    /* renamed from: q */
    public final void mo1352q(InterfaceC6230w interfaceC6230w) {
        AbstractC5444k.m9028h(interfaceC6230w, "owner");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int i8, Rect rect) {
        if (isFocused()) {
            return true;
        }
        if (((C6094b) getFocusOwner()).f24518f.m16374z0().m16367a()) {
            return super.requestFocus(i8, rect);
        }
        C10243b m16145x0 = AbstractC10108l.m16145x0(i8);
        int i9 = m16145x0 != null ? m16145x0.f43688a : 7;
        Boolean m10261c = ((C6094b) getFocusOwner()).m10261c(i9, rect != null ? AbstractC6577C.m11706S(rect) : null, new C1651w(i9));
        if (m10261c != null) {
            return m10261c.booleanValue();
        }
        return false;
    }

    /* renamed from: s */
    public final boolean m3590s(MotionEvent motionEvent) {
        float x4 = motionEvent.getX();
        float y8 = motionEvent.getY();
        return 0.0f <= x4 && x4 <= ((float) getWidth()) && 0.0f <= y8 && y8 <= ((float) getHeight());
    }

    public void setAccessibilityEventBatchIntervalMillis(long j8) {
        this.f5825y.f5475h = j8;
    }

    public final void setConfigurationChangeObserver(InterfaceC5042c interfaceC5042c) {
        this.f5773J = interfaceC5042c;
    }

    public final void setContentCaptureManager$ui_release(ViewOnAttachStateChangeListenerC8968d viewOnAttachStateChangeListenerC8968d) {
        this.f5827z = viewOnAttachStateChangeListenerC8968d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10, types: [i0.p] */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [i0.p] */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [Y.d] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [Y.d] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public void setCoroutineContext(InterfaceC2723j interfaceC2723j) {
        this.f5811r = interfaceC2723j;
        AbstractC7737p abstractC7737p = (AbstractC7737p) getRoot().f4651J.f4811f;
        if (abstractC7737p instanceof C0283N) {
            ((C0283N) abstractC7737p).m628A0();
        }
        AbstractC7737p abstractC7737p2 = abstractC7737p.f31625m;
        if (!abstractC7737p2.f31637y) {
            AbstractC5779a.m9577U("visitSubtree called on an unattached node");
            throw null;
        }
        AbstractC7737p abstractC7737p3 = abstractC7737p2.f31630r;
        C1351G m3016q = AbstractC1382g.m3016q(abstractC7737p);
        C0047P c0047p = new C0047P(4, (byte) 0);
        while (m3016q != null) {
            if (abstractC7737p3 == null) {
                abstractC7737p3 = (AbstractC7737p) m3016q.f4651J.f4811f;
            }
            if ((abstractC7737p3.f31628p & 16) != 0) {
                while (abstractC7737p3 != null) {
                    if ((abstractC7737p3.f31627o & 16) != 0) {
                        AbstractC1398o abstractC1398o = abstractC7737p3;
                        ?? r52 = 0;
                        while (abstractC1398o != 0) {
                            if (abstractC1398o instanceof InterfaceC1405r0) {
                                InterfaceC1405r0 interfaceC1405r0 = (InterfaceC1405r0) abstractC1398o;
                                if (interfaceC1405r0 instanceof C0283N) {
                                    ((C0283N) interfaceC1405r0).m628A0();
                                }
                            } else if ((abstractC1398o.f31627o & 16) != 0 && (abstractC1398o instanceof AbstractC1398o)) {
                                AbstractC7737p abstractC7737p4 = abstractC1398o.f4900A;
                                int i8 = 0;
                                abstractC1398o = abstractC1398o;
                                r52 = r52;
                                while (abstractC7737p4 != null) {
                                    if ((abstractC7737p4.f31627o & 16) != 0) {
                                        i8++;
                                        r52 = r52;
                                        if (i8 == 1) {
                                            abstractC1398o = abstractC7737p4;
                                        } else {
                                            if (r52 == 0) {
                                                r52 = new C5707d(new AbstractC7737p[16]);
                                            }
                                            if (abstractC1398o != 0) {
                                                r52.m9502b(abstractC1398o);
                                                abstractC1398o = 0;
                                            }
                                            r52.m9502b(abstractC7737p4);
                                        }
                                    }
                                    abstractC7737p4 = abstractC7737p4.f31630r;
                                    abstractC1398o = abstractC1398o;
                                    r52 = r52;
                                }
                                if (i8 == 1) {
                                }
                            }
                            abstractC1398o = AbstractC1382g.m3003d(r52);
                        }
                    }
                    abstractC7737p3 = abstractC7737p3.f31630r;
                }
            }
            c0047p.m95B(m3016q.m2882v());
            m3016q = c0047p.m114l() ? (C1351G) c0047p.m94A() : null;
            abstractC7737p3 = null;
        }
    }

    public final void setLastMatrixRecalculationAnimationTime$ui_release(long j8) {
        this.f5792d0 = j8;
    }

    public final void setOnViewTreeOwnersAvailable(InterfaceC5042c interfaceC5042c) {
        C1621m viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners != null) {
            interfaceC5042c.mo350c(viewTreeOwners);
        }
        if (isAttachedToWindow()) {
            return;
        }
        this.f5798j0 = interfaceC5042c;
    }

    public void setShowLayoutBounds(boolean z8) {
        this.f5780O = z8;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // androidx.lifecycle.InterfaceC6211e
    /* renamed from: t */
    public final /* synthetic */ void mo1353t(InterfaceC6230w interfaceC6230w) {
    }

    /* renamed from: u */
    public final boolean m3591u(MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        return (motionEvent.getPointerCount() == 1 && (motionEvent2 = this.f5828z0) != null && motionEvent2.getPointerCount() == motionEvent.getPointerCount() && motionEvent.getRawX() == motionEvent2.getRawX() && motionEvent.getRawY() == motionEvent2.getRawY()) ? false : true;
    }

    /* renamed from: v */
    public final long m3592v(long j8) {
        m3579F();
        long m16872b = C10506N.m16872b(j8, this.f5790b0);
        return AbstractC10102f.m16042I(C10333c.m16533f(this.f5794f0) + C10333c.m16533f(m16872b), C10333c.m16534g(this.f5794f0) + C10333c.m16534g(m16872b));
    }

    /* renamed from: w */
    public final void m3593w(boolean z8) {
        C1654x c1654x;
        C1367X c1367x = this.f5785T;
        if (c1367x.f4783b.m11358i() || ((C5707d) c1367x.f4786e.f26225n).m9512l()) {
            Trace.beginSection("AndroidOwner:measureAndLayout");
            if (z8) {
                try {
                    c1654x = this.f5768G0;
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
            } else {
                c1654x = null;
            }
            if (c1367x.m2963i(c1654x)) {
                requestLayout();
            }
            c1367x.m2958a(false);
            if (this.f5767G) {
                getViewTreeObserver().dispatchOnGlobalLayout();
                this.f5767G = false;
            }
            Trace.endSection();
        }
    }

    /* renamed from: x */
    public final void m3594x(C1351G c1351g, long j8) {
        C1367X c1367x = this.f5785T;
        Trace.beginSection("AndroidOwner:measureAndLayout");
        try {
            c1367x.m2964j(c1351g, j8);
            if (!c1367x.f4783b.m11358i()) {
                c1367x.m2958a(false);
                if (this.f5767G) {
                    getViewTreeObserver().dispatchOnGlobalLayout();
                    this.f5767G = false;
                }
            }
        } finally {
            Trace.endSection();
        }
    }

    /* renamed from: y */
    public final void m3595y(InterfaceC1393l0 interfaceC1393l0, boolean z8) {
        ArrayList arrayList = this.f5761D;
        if (!z8) {
            if (this.f5765F) {
                return;
            }
            arrayList.remove(interfaceC1393l0);
            ArrayList arrayList2 = this.f5763E;
            if (arrayList2 != null) {
                arrayList2.remove(interfaceC1393l0);
                return;
            }
            return;
        }
        if (!this.f5765F) {
            arrayList.add(interfaceC1393l0);
            return;
        }
        ArrayList arrayList3 = this.f5763E;
        if (arrayList3 == null) {
            arrayList3 = new ArrayList();
            this.f5763E = arrayList3;
        }
        arrayList3.add(interfaceC1393l0);
    }

    /* renamed from: z */
    public final void m3596z() {
        if (this.f5777L) {
            C7371x c7371x = getSnapshotObserver().f4902a;
            synchronized (c7371x.f30226f) {
                try {
                    C5707d c5707d = c7371x.f30226f;
                    int i8 = c5707d.f22632o;
                    int i9 = 0;
                    for (int i10 = 0; i10 < i8; i10++) {
                        C7370w c7370w = (C7370w) c5707d.f22630m[i10];
                        c7370w.m12754e();
                        if (!(c7370w.f30214f.f46122e != 0)) {
                            i9++;
                        } else if (i9 > 0) {
                            Object[] objArr = c5707d.f22630m;
                            objArr[i10 - i9] = objArr[i10];
                        }
                    }
                    int i11 = i8 - i9;
                    Arrays.fill(c5707d.f22630m, i11, i8, (Object) null);
                    c5707d.f22632o = i11;
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.f5777L = false;
        }
        C1625n0 c1625n0 = this.f5781P;
        if (c1625n0 != null) {
            m3569h(c1625n0);
        }
        while (this.f5760C0.m9512l()) {
            int i12 = this.f5760C0.f22632o;
            for (int i13 = 0; i13 < i12; i13++) {
                Object[] objArr2 = this.f5760C0.f22630m;
                InterfaceC5040a interfaceC5040a = (InterfaceC5040a) objArr2[i13];
                objArr2[i13] = null;
                if (interfaceC5040a != null) {
                    interfaceC5040a.mo15a();
                }
            }
            this.f5760C0.m9515o(0, i12);
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i8) {
        AbstractC5444k.m9025e(view);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = generateDefaultLayoutParams();
        }
        addViewInLayout(view, i8, layoutParams, true);
    }

    public C1603g getAccessibilityManager() {
        return this.f5755A;
    }

    /* renamed from: getClipboardManager, reason: merged with bridge method [inline-methods] */
    public C1606h m19799getClipboardManager() {
        return this.f5778M;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i8, int i9) {
        ViewGroup.LayoutParams generateDefaultLayoutParams = generateDefaultLayoutParams();
        generateDefaultLayoutParams.width = i8;
        generateDefaultLayoutParams.height = i9;
        addViewInLayout(view, -1, generateDefaultLayoutParams, true);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i8, ViewGroup.LayoutParams layoutParams) {
        addViewInLayout(view, i8, layoutParams, true);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        addViewInLayout(view, -1, layoutParams, true);
    }

    @InterfaceC0904c
    public static /* synthetic */ void getFontLoader$annotations() {
    }

    public static /* synthetic */ void getLastMatrixRecalculationAnimationTime$ui_release$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }

    public View getView() {
        return this;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }
}
