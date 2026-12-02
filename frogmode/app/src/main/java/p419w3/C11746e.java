package p419w3;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.Formatter;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArraySet;
import p129P.AbstractC3489c;
import p172U1.InterfaceC4684e0;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p335m2.RunnableC10124e;

/* renamed from: w3.e */
/* loaded from: classes3.dex */
public final class C11746e extends View implements InterfaceC11736K {

    /* renamed from: A */
    public final int f49703A;

    /* renamed from: B */
    public final int f49704B;

    /* renamed from: C */
    public final int f49705C;

    /* renamed from: D */
    public final int f49706D;

    /* renamed from: E */
    public final int f49707E;

    /* renamed from: F */
    public final int f49708F;

    /* renamed from: G */
    public final StringBuilder f49709G;

    /* renamed from: H */
    public final Formatter f49710H;

    /* renamed from: I */
    public final RunnableC10124e f49711I;

    /* renamed from: J */
    public final CopyOnWriteArraySet f49712J;

    /* renamed from: K */
    public final Point f49713K;

    /* renamed from: L */
    public final float f49714L;

    /* renamed from: M */
    public int f49715M;

    /* renamed from: N */
    public long f49716N;

    /* renamed from: O */
    public int f49717O;

    /* renamed from: P */
    public Rect f49718P;

    /* renamed from: Q */
    public final ValueAnimator f49719Q;

    /* renamed from: R */
    public float f49720R;

    /* renamed from: S */
    public boolean f49721S;

    /* renamed from: T */
    public boolean f49722T;

    /* renamed from: U */
    public long f49723U;

    /* renamed from: V */
    public long f49724V;

    /* renamed from: W */
    public long f49725W;

    /* renamed from: a0 */
    public long f49726a0;

    /* renamed from: b0 */
    public int f49727b0;

    /* renamed from: c0 */
    public long[] f49728c0;

    /* renamed from: d0 */
    public boolean[] f49729d0;

    /* renamed from: m */
    public final Rect f49730m;

    /* renamed from: n */
    public final Rect f49731n;

    /* renamed from: o */
    public final Rect f49732o;

    /* renamed from: p */
    public final Rect f49733p;

    /* renamed from: q */
    public final Paint f49734q;

    /* renamed from: r */
    public final Paint f49735r;

    /* renamed from: s */
    public final Paint f49736s;

    /* renamed from: t */
    public final Paint f49737t;

    /* renamed from: u */
    public final Paint f49738u;

    /* renamed from: v */
    public final Paint f49739v;

    /* renamed from: w */
    public final Drawable f49740w;

    /* renamed from: x */
    public final int f49741x;

    /* renamed from: y */
    public final int f49742y;

    /* renamed from: z */
    public final int f49743z;

    public C11746e(Context context) {
        super(context, null, 0);
        this.f49730m = new Rect();
        this.f49731n = new Rect();
        this.f49732o = new Rect();
        this.f49733p = new Rect();
        Paint paint = new Paint();
        this.f49734q = paint;
        Paint paint2 = new Paint();
        this.f49735r = paint2;
        Paint paint3 = new Paint();
        this.f49736s = paint3;
        Paint paint4 = new Paint();
        this.f49737t = paint4;
        Paint paint5 = new Paint();
        this.f49738u = paint5;
        Paint paint6 = new Paint();
        this.f49739v = paint6;
        paint6.setAntiAlias(true);
        this.f49712J = new CopyOnWriteArraySet();
        this.f49713K = new Point();
        float f8 = context.getResources().getDisplayMetrics().density;
        this.f49714L = f8;
        this.f49708F = m18960a(-50, f8);
        int m18960a = m18960a(4, f8);
        int m18960a2 = m18960a(26, f8);
        int m18960a3 = m18960a(4, f8);
        int m18960a4 = m18960a(12, f8);
        int m18960a5 = m18960a(0, f8);
        int m18960a6 = m18960a(16, f8);
        this.f49741x = m18960a;
        this.f49742y = m18960a2;
        this.f49743z = 0;
        this.f49703A = m18960a3;
        this.f49704B = m18960a4;
        this.f49705C = m18960a5;
        this.f49706D = m18960a6;
        paint.setColor(-1);
        paint6.setColor(-1);
        paint2.setColor(-855638017);
        paint3.setColor(872415231);
        paint4.setColor(-1291845888);
        paint5.setColor(872414976);
        this.f49740w = null;
        StringBuilder sb = new StringBuilder();
        this.f49709G = sb;
        this.f49710H = new Formatter(sb, Locale.getDefault());
        this.f49711I = new RunnableC10124e(14, this);
        this.f49707E = (Math.max(m18960a5, Math.max(m18960a4, m18960a6)) + 1) / 2;
        this.f49720R = 1.0f;
        ValueAnimator valueAnimator = new ValueAnimator();
        this.f49719Q = valueAnimator;
        valueAnimator.addUpdateListener(new C11762u(4, this));
        this.f49724V = -9223372036854775807L;
        this.f49716N = -9223372036854775807L;
        this.f49715M = 20;
        setFocusable(true);
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
    }

    /* renamed from: a */
    public static int m18960a(int i8, float f8) {
        return (int) ((i8 * f8) + 0.5f);
    }

    private long getPositionIncrement() {
        long j8 = this.f49716N;
        if (j8 != -9223372036854775807L) {
            return j8;
        }
        long j9 = this.f49724V;
        if (j9 == -9223372036854775807L) {
            return 0L;
        }
        return j9 / this.f49715M;
    }

    private String getProgressText() {
        return AbstractC5617G.m9264I(this.f49709G, this.f49710H, this.f49725W);
    }

    private long getScrubberPosition() {
        if (this.f49731n.width() <= 0 || this.f49724V == -9223372036854775807L) {
            return 0L;
        }
        return (this.f49733p.width() * this.f49724V) / r0.width();
    }

    /* renamed from: b */
    public final boolean m18961b(long j8) {
        long j9 = this.f49724V;
        if (j9 <= 0) {
            return false;
        }
        long j10 = this.f49722T ? this.f49723U : this.f49725W;
        long m9300j = AbstractC5617G.m9300j(j10 + j8, 0L, j9);
        if (m9300j == j10) {
            return false;
        }
        if (this.f49722T) {
            m18965f(m9300j);
        } else {
            m18962c(m9300j);
        }
        m18964e();
        return true;
    }

    /* renamed from: c */
    public final void m18962c(long j8) {
        this.f49723U = j8;
        this.f49722T = true;
        setPressed(true);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        Iterator it = this.f49712J.iterator();
        while (it.hasNext()) {
            C11760s c11760s = ((ViewOnClickListenerC11749h) it.next()).f49749m;
            c11760s.f49791I0 = true;
            TextView textView = c11760s.f49814V;
            if (textView != null) {
                textView.setText(AbstractC5617G.m9264I(c11760s.f49816a0, c11760s.f49817b0, j8));
            }
            c11760s.f49828m.m19006f();
            InterfaceC4684e0 interfaceC4684e0 = c11760s.f49777B0;
            if (interfaceC4684e0 != null && c11760s.f49795K0) {
                if (c11760s.m18984i(interfaceC4684e0)) {
                    try {
                        Method method = c11760s.f49836q;
                        method.getClass();
                        method.invoke(c11760s.f49777B0, Boolean.TRUE);
                    } catch (IllegalAccessException | InvocationTargetException e3) {
                        throw new RuntimeException(e3);
                    }
                } else if (c11760s.m18983h(c11760s.f49777B0)) {
                    try {
                        Method method2 = c11760s.f49842t;
                        method2.getClass();
                        method2.invoke(c11760s.f49777B0, Boolean.TRUE);
                    } catch (IllegalAccessException | InvocationTargetException e8) {
                        throw new RuntimeException(e8);
                    }
                } else {
                    StringBuilder sb = new StringBuilder("Time bar scrubbing is enabled, but player is not an ExoPlayer or CompositionPlayer instance, so ignoring (because we can't enable scrubbing mode). player.class=");
                    InterfaceC4684e0 interfaceC4684e02 = c11760s.f49777B0;
                    interfaceC4684e02.getClass();
                    sb.append(interfaceC4684e02.getClass());
                    AbstractC5622e.m9364k("PlayerControlView", sb.toString());
                }
            }
        }
    }

    /* renamed from: d */
    public final void m18963d(boolean z8) {
        removeCallbacks(this.f49711I);
        this.f49722T = false;
        setPressed(false);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
        invalidate();
        Iterator it = this.f49712J.iterator();
        while (it.hasNext()) {
            ViewOnClickListenerC11749h viewOnClickListenerC11749h = (ViewOnClickListenerC11749h) it.next();
            long j8 = this.f49723U;
            C11760s c11760s = viewOnClickListenerC11749h.f49749m;
            c11760s.f49791I0 = false;
            InterfaceC4684e0 interfaceC4684e0 = c11760s.f49777B0;
            if (interfaceC4684e0 != null) {
                if (!z8) {
                    C11760s.m18976a(c11760s, interfaceC4684e0, j8);
                }
                if (c11760s.m18984i(c11760s.f49777B0)) {
                    try {
                        Method method = c11760s.f49836q;
                        method.getClass();
                        method.invoke(c11760s.f49777B0, Boolean.FALSE);
                    } catch (IllegalAccessException | InvocationTargetException e3) {
                        throw new RuntimeException(e3);
                    }
                } else if (c11760s.m18983h(c11760s.f49777B0)) {
                    try {
                        Method method2 = c11760s.f49842t;
                        method2.getClass();
                        method2.invoke(c11760s.f49777B0, Boolean.FALSE);
                    } catch (IllegalAccessException | InvocationTargetException e8) {
                        throw new RuntimeException(e8);
                    }
                } else {
                    continue;
                }
            }
            c11760s.f49828m.m19007g();
        }
    }

    @Override // android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f49740w;
        if (drawable != null && drawable.isStateful() && drawable.setState(getDrawableState())) {
            invalidate();
        }
    }

    /* renamed from: e */
    public final void m18964e() {
        Rect rect = this.f49732o;
        Rect rect2 = this.f49731n;
        rect.set(rect2);
        Rect rect3 = this.f49733p;
        rect3.set(rect2);
        long j8 = this.f49722T ? this.f49723U : this.f49725W;
        if (this.f49724V > 0) {
            rect.right = Math.min(rect2.left + ((int) ((rect2.width() * this.f49726a0) / this.f49724V)), rect2.right);
            rect3.right = Math.min(rect2.left + ((int) ((rect2.width() * j8) / this.f49724V)), rect2.right);
        } else {
            int i8 = rect2.left;
            rect.right = i8;
            rect3.right = i8;
        }
        invalidate(this.f49730m);
    }

    /* renamed from: f */
    public final void m18965f(long j8) {
        if (this.f49723U == j8) {
            return;
        }
        this.f49723U = j8;
        Iterator it = this.f49712J.iterator();
        while (it.hasNext()) {
            C11760s c11760s = ((ViewOnClickListenerC11749h) it.next()).f49749m;
            TextView textView = c11760s.f49814V;
            if (textView != null) {
                textView.setText(AbstractC5617G.m9264I(c11760s.f49816a0, c11760s.f49817b0, j8));
            }
            if (c11760s.m18986k(c11760s.f49777B0)) {
                C11760s.m18976a(c11760s, c11760s.f49777B0, j8);
            }
        }
    }

    public long getPreferredUpdateDelay() {
        int width = (int) (this.f49731n.width() / this.f49714L);
        if (width == 0) {
            return Long.MAX_VALUE;
        }
        long j8 = this.f49724V;
        if (j8 == 0 || j8 == -9223372036854775807L) {
            return Long.MAX_VALUE;
        }
        return j8 / width;
    }

    @Override // android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f49740w;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        canvas.save();
        Rect rect = this.f49731n;
        int height = rect.height();
        int centerY = rect.centerY() - (height / 2);
        int i8 = centerY + height;
        long j8 = this.f49724V;
        Paint paint = this.f49736s;
        Rect rect2 = this.f49733p;
        if (j8 <= 0) {
            canvas2 = canvas;
            canvas2.drawRect(rect.left, centerY, rect.right, i8, paint);
        } else {
            Rect rect3 = this.f49732o;
            int i9 = rect3.left;
            int i10 = rect3.right;
            int max = Math.max(Math.max(rect.left, i10), rect2.right);
            int i11 = rect.right;
            if (max < i11) {
                canvas.drawRect(max, centerY, i11, i8, paint);
            }
            int max2 = Math.max(i9, rect2.right);
            if (i10 > max2) {
                canvas.drawRect(max2, centerY, i10, i8, this.f49735r);
            }
            if (rect2.width() > 0) {
                canvas.drawRect(rect2.left, centerY, rect2.right, i8, this.f49734q);
            }
            if (this.f49727b0 != 0) {
                long[] jArr = this.f49728c0;
                jArr.getClass();
                boolean[] zArr = this.f49729d0;
                zArr.getClass();
                int i12 = this.f49703A;
                int i13 = i12 / 2;
                int i14 = 0;
                int i15 = 0;
                while (i15 < this.f49727b0) {
                    int i16 = i15;
                    canvas.drawRect(Math.min(rect.width() - i12, Math.max(i14, ((int) ((rect.width() * AbstractC5617G.m9300j(jArr[i15], 0L, this.f49724V)) / this.f49724V)) - i13)) + rect.left, centerY, r3 + i12, i8, zArr[i15] ? this.f49738u : this.f49737t);
                    i15 = i16 + 1;
                    i14 = 0;
                }
            }
            canvas2 = canvas;
        }
        if (this.f49724V > 0) {
            int m9298i = AbstractC5617G.m9298i(rect2.right, rect2.left, rect.right);
            int centerY2 = rect2.centerY();
            Drawable drawable = this.f49740w;
            if (drawable == null) {
                canvas2.drawCircle(m9298i, centerY2, (int) ((((this.f49722T || isFocused()) ? this.f49706D : isEnabled() ? this.f49704B : this.f49705C) * this.f49720R) / 2.0f), this.f49739v);
            } else {
                int intrinsicWidth = ((int) (drawable.getIntrinsicWidth() * this.f49720R)) / 2;
                int intrinsicHeight = ((int) (drawable.getIntrinsicHeight() * this.f49720R)) / 2;
                drawable.setBounds(m9298i - intrinsicWidth, centerY2 - intrinsicHeight, m9298i + intrinsicWidth, centerY2 + intrinsicHeight);
                drawable.draw(canvas2);
            }
        }
        canvas2.restore();
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z8, int i8, Rect rect) {
        super.onFocusChanged(z8, i8, rect);
        if (!this.f49722T || z8) {
            return;
        }
        m18963d(false);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (accessibilityEvent.getEventType() == 4) {
            accessibilityEvent.getText().add(getProgressText());
        }
        accessibilityEvent.setClassName("android.widget.SeekBar");
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.SeekBar");
        accessibilityNodeInfo.setContentDescription(getProgressText());
        if (this.f49724V <= 0) {
            return;
        }
        accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD);
        accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_BACKWARD);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001a  */
    @Override // android.view.View, android.view.KeyEvent.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onKeyDown(int i8, KeyEvent keyEvent) {
        if (isEnabled()) {
            long positionIncrement = getPositionIncrement();
            if (i8 != 66) {
                switch (i8) {
                    case 21:
                        positionIncrement = -positionIncrement;
                        if (m18961b(positionIncrement)) {
                            RunnableC10124e runnableC10124e = this.f49711I;
                            removeCallbacks(runnableC10124e);
                            postDelayed(runnableC10124e, 1000L);
                            break;
                        }
                        break;
                    case 22:
                        if (m18961b(positionIncrement)) {
                        }
                        break;
                }
                return true;
            }
            if (this.f49722T) {
                m18963d(false);
                return true;
            }
        }
        return super.onKeyDown(i8, keyEvent);
    }

    @Override // android.view.View
    public final void onLayout(boolean z8, int i8, int i9, int i10, int i11) {
        int i12;
        int i13;
        Rect rect;
        int i14 = i10 - i8;
        int i15 = i11 - i9;
        int paddingLeft = getPaddingLeft();
        int paddingRight = i14 - getPaddingRight();
        int i16 = this.f49721S ? 0 : this.f49707E;
        int i17 = this.f49743z;
        int i18 = this.f49741x;
        int i19 = this.f49742y;
        if (i17 == 1) {
            i12 = (i15 - getPaddingBottom()) - i19;
            i13 = ((i15 - getPaddingBottom()) - i18) - Math.max(i16 - (i18 / 2), 0);
        } else {
            i12 = (i15 - i19) / 2;
            i13 = (i15 - i18) / 2;
        }
        Rect rect2 = this.f49730m;
        rect2.set(paddingLeft, i12, paddingRight, i19 + i12);
        this.f49731n.set(rect2.left + i16, i13, rect2.right - i16, i18 + i13);
        if (Build.VERSION.SDK_INT >= 29 && ((rect = this.f49718P) == null || rect.width() != i14 || this.f49718P.height() != i15)) {
            Rect rect3 = new Rect(0, 0, i14, i15);
            this.f49718P = rect3;
            setSystemGestureExclusionRects(Collections.singletonList(rect3));
        }
        m18964e();
    }

    @Override // android.view.View
    public final void onMeasure(int i8, int i9) {
        int mode = View.MeasureSpec.getMode(i9);
        int size = View.MeasureSpec.getSize(i9);
        int i10 = this.f49742y;
        if (mode == 0) {
            size = i10;
        } else if (mode != 1073741824) {
            size = Math.min(i10, size);
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i8), size);
        Drawable drawable = this.f49740w;
        if (drawable != null && drawable.isStateful() && drawable.setState(getDrawableState())) {
            invalidate();
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i8) {
        boolean layoutDirection;
        Drawable drawable = this.f49740w;
        if (drawable == null || Build.VERSION.SDK_INT < 23) {
            return;
        }
        layoutDirection = drawable.setLayoutDirection(i8);
        if (layoutDirection) {
            invalidate();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0035, code lost:
    
        if (r3 != 3) goto L34;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (isEnabled() && this.f49724V > 0) {
            Point point = this.f49713K;
            point.set((int) motionEvent.getX(), (int) motionEvent.getY());
            int i8 = point.x;
            int i9 = point.y;
            int action = motionEvent.getAction();
            Rect rect = this.f49733p;
            Rect rect2 = this.f49731n;
            if (action != 0) {
                if (action != 1) {
                    if (action == 2) {
                        if (this.f49722T) {
                            if (i9 < this.f49708F) {
                                int i10 = this.f49717O;
                                rect.right = AbstractC5617G.m9298i(((i8 - i10) / 3) + i10, rect2.left, rect2.right);
                            } else {
                                this.f49717O = i8;
                                rect.right = AbstractC5617G.m9298i(i8, rect2.left, rect2.right);
                            }
                            m18965f(getScrubberPosition());
                            m18964e();
                            invalidate();
                            return true;
                        }
                    }
                }
                if (this.f49722T) {
                    m18963d(motionEvent.getAction() == 3);
                    return true;
                }
            } else {
                int i11 = i8;
                if (this.f49730m.contains(i11, i9)) {
                    rect.right = AbstractC5617G.m9298i(i11, rect2.left, rect2.right);
                    m18962c(getScrubberPosition());
                    m18964e();
                    invalidate();
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i8, Bundle bundle) {
        if (super.performAccessibilityAction(i8, bundle)) {
            return true;
        }
        if (this.f49724V <= 0) {
            return false;
        }
        if (i8 == 8192) {
            if (m18961b(-getPositionIncrement())) {
                m18963d(false);
            }
        } else {
            if (i8 != 4096) {
                return false;
            }
            if (m18961b(getPositionIncrement())) {
                m18963d(false);
            }
        }
        sendAccessibilityEvent(4);
        return true;
    }

    public void setAdMarkerColor(int i8) {
        this.f49737t.setColor(i8);
        invalidate(this.f49730m);
    }

    public void setBufferedColor(int i8) {
        this.f49735r.setColor(i8);
        invalidate(this.f49730m);
    }

    public void setBufferedPosition(long j8) {
        if (this.f49726a0 == j8) {
            return;
        }
        this.f49726a0 = j8;
        m18964e();
    }

    public void setDuration(long j8) {
        if (this.f49724V == j8) {
            return;
        }
        this.f49724V = j8;
        if (this.f49722T && j8 == -9223372036854775807L) {
            m18963d(true);
        }
        m18964e();
    }

    @Override // android.view.View
    public void setEnabled(boolean z8) {
        super.setEnabled(z8);
        if (!this.f49722T || z8) {
            return;
        }
        m18963d(true);
    }

    public void setKeyCountIncrement(int i8) {
        AbstractC3489c.m6489z(i8 > 0);
        this.f49715M = i8;
        this.f49716N = -9223372036854775807L;
    }

    public void setKeyTimeIncrement(long j8) {
        AbstractC3489c.m6489z(j8 > 0);
        this.f49715M = -1;
        this.f49716N = j8;
    }

    public void setPlayedAdMarkerColor(int i8) {
        this.f49738u.setColor(i8);
        invalidate(this.f49730m);
    }

    public void setPlayedColor(int i8) {
        this.f49734q.setColor(i8);
        invalidate(this.f49730m);
    }

    public void setPosition(long j8) {
        if (this.f49725W == j8) {
            return;
        }
        this.f49725W = j8;
        setContentDescription(getProgressText());
        m18964e();
    }

    public void setScrubberColor(int i8) {
        this.f49739v.setColor(i8);
        invalidate(this.f49730m);
    }

    public void setUnplayedColor(int i8) {
        this.f49736s.setColor(i8);
        invalidate(this.f49730m);
    }
}
