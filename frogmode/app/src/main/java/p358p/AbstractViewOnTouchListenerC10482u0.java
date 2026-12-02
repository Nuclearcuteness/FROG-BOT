package p358p;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import p349o.InterfaceC10301C;

/* renamed from: p.u0 */
/* loaded from: classes3.dex */
public abstract class AbstractViewOnTouchListenerC10482u0 implements View.OnTouchListener, View.OnAttachStateChangeListener {

    /* renamed from: m */
    public final float f44563m;

    /* renamed from: n */
    public final int f44564n;

    /* renamed from: o */
    public final int f44565o;

    /* renamed from: p */
    public final View f44566p;

    /* renamed from: q */
    public RunnableC10480t0 f44567q;

    /* renamed from: r */
    public RunnableC10480t0 f44568r;

    /* renamed from: s */
    public boolean f44569s;

    /* renamed from: t */
    public int f44570t;

    /* renamed from: u */
    public final int[] f44571u = new int[2];

    public AbstractViewOnTouchListenerC10482u0(View view) {
        this.f44566p = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.f44563m = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.f44564n = tapTimeout;
        this.f44565o = (ViewConfiguration.getLongPressTimeout() + tapTimeout) / 2;
    }

    /* renamed from: a */
    public final void m16794a() {
        RunnableC10480t0 runnableC10480t0 = this.f44568r;
        View view = this.f44566p;
        if (runnableC10480t0 != null) {
            view.removeCallbacks(runnableC10480t0);
        }
        RunnableC10480t0 runnableC10480t02 = this.f44567q;
        if (runnableC10480t02 != null) {
            view.removeCallbacks(runnableC10480t02);
        }
    }

    /* renamed from: b */
    public abstract InterfaceC10301C mo16484b();

    /* renamed from: c */
    public abstract boolean mo16485c();

    /* renamed from: d */
    public boolean mo16486d() {
        InterfaceC10301C mo16484b = mo16484b();
        if (mo16484b == null || !mo16484b.mo16421a()) {
            return true;
        }
        mo16484b.dismiss();
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0059, code lost:
    
        if (r14 != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x007b, code lost:
    
        if (r4 != 3) goto L58;
     */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0100  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z8;
        C10476r0 mo16423f;
        boolean z9 = this.f44569s;
        View view2 = this.f44566p;
        if (z9) {
            InterfaceC10301C mo16484b = mo16484b();
            if (mo16484b != null && mo16484b.mo16421a() && (mo16423f = mo16484b.mo16423f()) != null && mo16423f.isShown()) {
                MotionEvent obtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
                int[] iArr = this.f44571u;
                view2.getLocationOnScreen(iArr);
                obtainNoHistory.offsetLocation(iArr[0], iArr[1]);
                mo16423f.getLocationOnScreen(iArr);
                obtainNoHistory.offsetLocation(-iArr[0], -iArr[1]);
                boolean m16786b = mo16423f.m16786b(obtainNoHistory, this.f44570t);
                obtainNoHistory.recycle();
                int actionMasked = motionEvent.getActionMasked();
                boolean z10 = (actionMasked == 1 || actionMasked == 3) ? false : true;
                if (m16786b) {
                }
            }
            if (mo16486d()) {
                z8 = false;
            }
            z8 = true;
        } else {
            if (view2.isEnabled()) {
                int actionMasked2 = motionEvent.getActionMasked();
                if (actionMasked2 != 0) {
                    if (actionMasked2 != 1) {
                        if (actionMasked2 == 2) {
                            int findPointerIndex = motionEvent.findPointerIndex(this.f44570t);
                            if (findPointerIndex >= 0) {
                                float x4 = motionEvent.getX(findPointerIndex);
                                float y8 = motionEvent.getY(findPointerIndex);
                                float f8 = this.f44563m;
                                float f9 = -f8;
                                if (x4 < f9 || y8 < f9 || x4 >= (view2.getRight() - view2.getLeft()) + f8 || y8 >= (view2.getBottom() - view2.getTop()) + f8) {
                                    m16794a();
                                    view2.getParent().requestDisallowInterceptTouchEvent(true);
                                    if (mo16485c()) {
                                        z8 = true;
                                        if (z8) {
                                            long uptimeMillis = SystemClock.uptimeMillis();
                                            MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                                            view2.onTouchEvent(obtain);
                                            obtain.recycle();
                                        }
                                    }
                                }
                            }
                        }
                    }
                    m16794a();
                } else {
                    this.f44570t = motionEvent.getPointerId(0);
                    if (this.f44567q == null) {
                        this.f44567q = new RunnableC10480t0(this, 0);
                    }
                    view2.postDelayed(this.f44567q, this.f44564n);
                    if (this.f44568r == null) {
                        this.f44568r = new RunnableC10480t0(this, 1);
                    }
                    view2.postDelayed(this.f44568r, this.f44565o);
                }
            }
            z8 = false;
            if (z8) {
            }
        }
        this.f44569s = z8;
        return z8 || z9;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.f44569s = false;
        this.f44570t = -1;
        RunnableC10480t0 runnableC10480t0 = this.f44567q;
        if (runnableC10480t0 != null) {
            this.f44566p.removeCallbacks(runnableC10480t0);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
