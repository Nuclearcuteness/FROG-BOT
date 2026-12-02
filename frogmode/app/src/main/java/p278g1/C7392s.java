package p278g1;

import android.graphics.Rect;
import android.os.Build;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import androidx.lifecycle.AbstractC6195S;
import com.frogmode.skeleton.R;
import java.util.UUID;
import p008B.C0236j;
import p017C.C0399L;
import p041E6.C0907f;
import p044F0.InterfaceC1041r;
import p070I0.AbstractC1585a;
import p125O4.C3424o0;
import p129P.AbstractC3487a;
import p129P.AbstractC3489c;
import p162T.C4318X0;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.AbstractC5161t;
import p188W.C5083F;
import p188W.C5112U;
import p188W.C5136g0;
import p188W.C5154p0;
import p188W.C5155q;
import p195W6.AbstractC5444k;
import p195W6.C5456w;
import p213Y6.AbstractC5779a;
import p244c1.C6455j;
import p244c1.C6457l;
import p244c1.EnumC6458m;
import p244c1.InterfaceC6447b;
import p277g0.C7371x;
import p350o0.C10333c;

/* renamed from: g1.s */
/* loaded from: classes3.dex */
public final class C7392s extends AbstractC1585a {

    /* renamed from: A */
    public final WindowManager.LayoutParams f30290A;

    /* renamed from: B */
    public InterfaceC7395v f30291B;

    /* renamed from: C */
    public EnumC6458m f30292C;

    /* renamed from: D */
    public final C5136g0 f30293D;

    /* renamed from: E */
    public final C5136g0 f30294E;

    /* renamed from: F */
    public C6455j f30295F;

    /* renamed from: G */
    public final C5083F f30296G;

    /* renamed from: H */
    public final Rect f30297H;

    /* renamed from: I */
    public final C7371x f30298I;

    /* renamed from: J */
    public Object f30299J;

    /* renamed from: K */
    public final C5136g0 f30300K;

    /* renamed from: L */
    public boolean f30301L;

    /* renamed from: M */
    public final int[] f30302M;

    /* renamed from: u */
    public InterfaceC5040a f30303u;

    /* renamed from: v */
    public C7396w f30304v;

    /* renamed from: w */
    public String f30305w;

    /* renamed from: x */
    public final View f30306x;

    /* renamed from: y */
    public final C7394u f30307y;

    /* renamed from: z */
    public final WindowManager f30308z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7392s(InterfaceC5040a interfaceC5040a, C7396w c7396w, String str, View view, InterfaceC6447b interfaceC6447b, InterfaceC7395v interfaceC7395v, UUID uuid) {
        super(view.getContext());
        C7394u c7393t = Build.VERSION.SDK_INT >= 29 ? new C7393t() : new C7394u();
        this.f30303u = interfaceC5040a;
        this.f30304v = c7396w;
        this.f30305w = str;
        this.f30306x = view;
        this.f30307y = c7393t;
        Object systemService = view.getContext().getSystemService("window");
        AbstractC5444k.m9026f(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        this.f30308z = (WindowManager) systemService;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.gravity = 8388659;
        C7396w c7396w2 = this.f30304v;
        boolean m12762b = AbstractC7382i.m12762b(view);
        boolean z8 = c7396w2.f30310b;
        int i8 = c7396w2.f30309a;
        if (z8 && m12762b) {
            i8 |= 8192;
        } else if (z8 && !m12762b) {
            i8 &= -8193;
        }
        layoutParams.flags = i8;
        layoutParams.type = 1002;
        layoutParams.token = view.getApplicationWindowToken();
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.setTitle(view.getContext().getResources().getString(R.string.default_popup_window_title));
        this.f30290A = layoutParams;
        this.f30291B = interfaceC7395v;
        this.f30292C = EnumC6458m.f25999m;
        C5112U c5112u = C5112U.f20651r;
        this.f30293D = AbstractC5157r.m8564S(null, c5112u);
        this.f30294E = AbstractC5157r.m8564S(null, c5112u);
        this.f30296G = AbstractC5157r.m8552G(new C0399L(20, this));
        this.f30297H = new Rect();
        this.f30298I = new C7371x(new C7381h(this, 2));
        setId(android.R.id.content);
        AbstractC6195S.m10582k(this, AbstractC6195S.m10577f(view));
        setTag(R.id.view_tree_view_model_store_owner, AbstractC6195S.m10578g(view));
        AbstractC5779a.m9572O(this, AbstractC5779a.m9600s(view));
        setTag(R.id.compose_view_saveable_id_tag, "Popup:" + uuid);
        setClipChildren(false);
        setElevation(interfaceC6447b.mo627y((float) 8));
        setOutlineProvider(new C4318X0(2));
        this.f30300K = AbstractC5157r.m8564S(AbstractC7386m.f30270a, c5112u);
        this.f30302M = new int[2];
    }

    private final InterfaceC5044e getContent() {
        return (InterfaceC5044e) this.f30300K.getValue();
    }

    private final int getDisplayHeight() {
        return Math.round(getContext().getResources().getConfiguration().screenHeightDp * getContext().getResources().getDisplayMetrics().density);
    }

    private final int getDisplayWidth() {
        return Math.round(getContext().getResources().getConfiguration().screenWidthDp * getContext().getResources().getDisplayMetrics().density);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC1041r getParentLayoutCoordinates() {
        return (InterfaceC1041r) this.f30294E.getValue();
    }

    private final void setContent(InterfaceC5044e interfaceC5044e) {
        this.f30300K.setValue(interfaceC5044e);
    }

    private final void setParentLayoutCoordinates(InterfaceC1041r interfaceC1041r) {
        this.f30294E.setValue(interfaceC1041r);
    }

    @Override // p070I0.AbstractC1585a
    /* renamed from: b */
    public final void mo3499b(int i8, C5155q c5155q) {
        c5155q.m8509a0(-857613600);
        if ((((c5155q.m8524i(this) ? 4 : 2) | i8) & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            getContent().mo3i(c5155q, 0);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C0236j(this, i8, 12);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        KeyEvent.DispatcherState keyDispatcherState;
        if (keyEvent.getKeyCode() == 4 && this.f30304v.f30311c) {
            if (getKeyDispatcherState() == null) {
                return super.dispatchKeyEvent(keyEvent);
            }
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                if (keyDispatcherState2 != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && (keyDispatcherState = getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent) && !keyEvent.isCanceled()) {
                InterfaceC5040a interfaceC5040a = this.f30303u;
                if (interfaceC5040a != null) {
                    interfaceC5040a.mo15a();
                }
            }
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // p070I0.AbstractC1585a
    /* renamed from: g */
    public final void mo3504g(int i8, int i9, int i10, boolean z8, int i11) {
        super.mo3504g(i8, i9, i10, z8, i11);
        this.f30304v.getClass();
        View childAt = getChildAt(0);
        if (childAt == null) {
            return;
        }
        WindowManager.LayoutParams layoutParams = this.f30290A;
        layoutParams.width = childAt.getMeasuredWidth();
        layoutParams.height = childAt.getMeasuredHeight();
        this.f30307y.getClass();
        this.f30308z.updateViewLayout(this, layoutParams);
    }

    public final boolean getCanCalculatePosition() {
        return ((Boolean) this.f30296G.getValue()).booleanValue();
    }

    public final WindowManager.LayoutParams getParams$ui_release() {
        return this.f30290A;
    }

    public final EnumC6458m getParentLayoutDirection() {
        return this.f30292C;
    }

    /* renamed from: getPopupContentSize-bOM6tXw, reason: not valid java name */
    public final C6457l m19801getPopupContentSizebOM6tXw() {
        return (C6457l) this.f30293D.getValue();
    }

    public final InterfaceC7395v getPositionProvider() {
        return this.f30291B;
    }

    @Override // p070I0.AbstractC1585a
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.f30301L;
    }

    public final String getTestTag() {
        return this.f30305w;
    }

    public /* bridge */ /* synthetic */ View getViewRoot() {
        return null;
    }

    @Override // p070I0.AbstractC1585a
    /* renamed from: h */
    public final void mo3505h(int i8, int i9) {
        this.f30304v.getClass();
        super.mo3505h(View.MeasureSpec.makeMeasureSpec(getDisplayWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getDisplayHeight(), Integer.MIN_VALUE));
    }

    /* renamed from: k */
    public final void m12769k(AbstractC5161t abstractC5161t, InterfaceC5044e interfaceC5044e) {
        setParentCompositionContext(abstractC5161t);
        setContent(interfaceC5044e);
        this.f30301L = true;
    }

    /* renamed from: l */
    public final void m12770l(InterfaceC5040a interfaceC5040a, C7396w c7396w, String str, EnumC6458m enumC6458m) {
        int i8;
        this.f30303u = interfaceC5040a;
        this.f30305w = str;
        if (!AbstractC5444k.m9023c(this.f30304v, c7396w)) {
            c7396w.getClass();
            WindowManager.LayoutParams layoutParams = this.f30290A;
            this.f30304v = c7396w;
            boolean m12762b = AbstractC7382i.m12762b(this.f30306x);
            boolean z8 = c7396w.f30310b;
            int i9 = c7396w.f30309a;
            if (z8 && m12762b) {
                i9 |= 8192;
            } else if (z8 && !m12762b) {
                i9 &= -8193;
            }
            layoutParams.flags = i9;
            this.f30307y.getClass();
            this.f30308z.updateViewLayout(this, layoutParams);
        }
        int ordinal = enumC6458m.ordinal();
        if (ordinal != 0) {
            i8 = 1;
            if (ordinal != 1) {
                throw new C0907f();
            }
        } else {
            i8 = 0;
        }
        super.setLayoutDirection(i8);
    }

    /* renamed from: m */
    public final void m12771m() {
        InterfaceC1041r parentLayoutCoordinates = getParentLayoutCoordinates();
        if (parentLayoutCoordinates != null) {
            if (!parentLayoutCoordinates.mo2095u()) {
                parentLayoutCoordinates = null;
            }
            if (parentLayoutCoordinates == null) {
                return;
            }
            long mo2084K = parentLayoutCoordinates.mo2084K();
            long mo2090g = parentLayoutCoordinates.mo2090g(0L);
            long m6465j = AbstractC3489c.m6465j(Math.round(C10333c.m16533f(mo2090g)), Math.round(C10333c.m16534g(mo2090g)));
            int i8 = (int) (m6465j >> 32);
            int i9 = (int) (m6465j & 4294967295L);
            C6455j c6455j = new C6455j(i8, i9, ((int) (mo2084K >> 32)) + i8, ((int) (mo2084K & 4294967295L)) + i9);
            if (c6455j.equals(this.f30295F)) {
                return;
            }
            this.f30295F = c6455j;
            m12773o();
        }
    }

    /* renamed from: n */
    public final void m12772n(InterfaceC1041r interfaceC1041r) {
        setParentLayoutCoordinates(interfaceC1041r);
        m12771m();
    }

    /* renamed from: o */
    public final void m12773o() {
        C6457l m19801getPopupContentSizebOM6tXw;
        C6455j c6455j = this.f30295F;
        if (c6455j == null || (m19801getPopupContentSizebOM6tXw = m19801getPopupContentSizebOM6tXw()) == null) {
            return;
        }
        C7394u c7394u = this.f30307y;
        c7394u.getClass();
        View view = this.f30306x;
        Rect rect = this.f30297H;
        view.getWindowVisibleDisplayFrame(rect);
        long m6332g = AbstractC3487a.m6332g(rect.right - rect.left, rect.bottom - rect.top);
        C5456w c5456w = new C5456w();
        c5456w.f22112m = 0L;
        this.f30298I.m12758d(this, C7375b.f30246t, new C7391r(c5456w, this, c6455j, m6332g, m19801getPopupContentSizebOM6tXw.f25998a));
        WindowManager.LayoutParams layoutParams = this.f30290A;
        long j8 = c5456w.f22112m;
        layoutParams.x = (int) (j8 >> 32);
        layoutParams.y = (int) (j8 & 4294967295L);
        if (this.f30304v.f30313e) {
            c7394u.mo12774a(this, (int) (m6332g >> 32), (int) (m6332g & 4294967295L));
        }
        this.f30308z.updateViewLayout(this, layoutParams);
    }

    @Override // p070I0.AbstractC1585a, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f30298I.m12759e();
        if (!this.f30304v.f30311c || Build.VERSION.SDK_INT < 33) {
            return;
        }
        if (this.f30299J == null) {
            this.f30299J = AbstractC7383j.m12763a(this.f30303u);
        }
        AbstractC7383j.m12764b(this, this.f30299J);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C7371x c7371x = this.f30298I;
        C3424o0 c3424o0 = c7371x.f30227g;
        if (c3424o0 != null) {
            c3424o0.m6107b();
        }
        c7371x.m12756b();
        if (Build.VERSION.SDK_INT >= 33) {
            AbstractC7383j.m12765c(this, this.f30299J);
        }
        this.f30299J = null;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f30304v.f30312d) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && (motionEvent.getX() < 0.0f || motionEvent.getX() >= getWidth() || motionEvent.getY() < 0.0f || motionEvent.getY() >= getHeight())) {
            InterfaceC5040a interfaceC5040a = this.f30303u;
            if (interfaceC5040a != null) {
                interfaceC5040a.mo15a();
                return true;
            }
        } else {
            if (motionEvent == null || motionEvent.getAction() != 4) {
                return super.onTouchEvent(motionEvent);
            }
            InterfaceC5040a interfaceC5040a2 = this.f30303u;
            if (interfaceC5040a2 != null) {
                interfaceC5040a2.mo15a();
            }
        }
        return true;
    }

    public final void setParentLayoutDirection(EnumC6458m enumC6458m) {
        this.f30292C = enumC6458m;
    }

    /* renamed from: setPopupContentSize-fhxjrPA, reason: not valid java name */
    public final void m19802setPopupContentSizefhxjrPA(C6457l c6457l) {
        this.f30293D.setValue(c6457l);
    }

    public final void setPositionProvider(InterfaceC7395v interfaceC7395v) {
        this.f30291B = interfaceC7395v;
    }

    public final void setTestTag(String str) {
        this.f30305w = str;
    }

    public static /* synthetic */ void getParams$ui_release$annotations() {
    }

    public AbstractC1585a getSubCompositionView() {
        return this;
    }

    @Override // android.view.View
    public void setLayoutDirection(int i8) {
    }
}
