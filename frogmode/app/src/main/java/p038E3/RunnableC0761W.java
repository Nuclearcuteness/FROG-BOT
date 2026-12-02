package p038E3;

import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;
import java.util.WeakHashMap;
import p394t1.AbstractC10914J;

/* renamed from: E3.W */
/* loaded from: classes3.dex */
public final class RunnableC0761W implements Runnable {

    /* renamed from: m */
    public int f2652m;

    /* renamed from: n */
    public int f2653n;

    /* renamed from: o */
    public OverScroller f2654o;

    /* renamed from: p */
    public Interpolator f2655p;

    /* renamed from: q */
    public boolean f2656q;

    /* renamed from: r */
    public boolean f2657r;

    /* renamed from: s */
    public final /* synthetic */ RecyclerView f2658s;

    public RunnableC0761W(RecyclerView recyclerView) {
        this.f2658s = recyclerView;
        InterpolatorC0795x interpolatorC0795x = RecyclerView.f25286N0;
        this.f2655p = interpolatorC0795x;
        this.f2656q = false;
        this.f2657r = false;
        this.f2654o = new OverScroller(recyclerView.getContext(), interpolatorC0795x);
    }

    /* renamed from: a */
    public final void m1707a(int i8, int i9) {
        RecyclerView recyclerView = this.f2658s;
        recyclerView.setScrollState(2);
        this.f2653n = 0;
        this.f2652m = 0;
        Interpolator interpolator = this.f2655p;
        InterpolatorC0795x interpolatorC0795x = RecyclerView.f25286N0;
        if (interpolator != interpolatorC0795x) {
            this.f2655p = interpolatorC0795x;
            this.f2654o = new OverScroller(recyclerView.getContext(), interpolatorC0795x);
        }
        this.f2654o.fling(0, 0, i8, i9, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
        if (this.f2656q) {
            this.f2657r = true;
            return;
        }
        recyclerView.removeCallbacks(this);
        WeakHashMap weakHashMap = AbstractC10914J.f46500a;
        recyclerView.postOnAnimation(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i8;
        int i9;
        int i10;
        int i11;
        boolean awakenScrollBars;
        RecyclerView recyclerView = this.f2658s;
        if (recyclerView.f25355y == null) {
            recyclerView.removeCallbacks(this);
            this.f2654o.abortAnimation();
            return;
        }
        this.f2657r = false;
        this.f2656q = true;
        recyclerView.m10761k();
        OverScroller overScroller = this.f2654o;
        if (overScroller.computeScrollOffset()) {
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            int i12 = currX - this.f2652m;
            int i13 = currY - this.f2653n;
            this.f2652m = currX;
            this.f2653n = currY;
            int m10730j = RecyclerView.m10730j(i12, recyclerView.f25313R, recyclerView.f25315T, recyclerView.getWidth());
            int m10730j2 = RecyclerView.m10730j(i13, recyclerView.f25314S, recyclerView.f25316U, recyclerView.getHeight());
            int[] iArr = recyclerView.f25291B0;
            iArr[0] = 0;
            iArr[1] = 0;
            boolean m10766p = recyclerView.m10766p(m10730j, m10730j2, 1, iArr, null);
            int[] iArr2 = recyclerView.f25291B0;
            if (m10766p) {
                m10730j -= iArr2[0];
                m10730j2 -= iArr2[1];
            }
            if (recyclerView.getOverScrollMode() != 2) {
                recyclerView.m10760i(m10730j, m10730j2);
            }
            if (recyclerView.f25353x != null) {
                iArr2[0] = 0;
                iArr2[1] = 0;
                recyclerView.m10751W(m10730j, m10730j2, iArr2);
                int i14 = iArr2[0];
                int i15 = iArr2[1];
                recyclerView.f25355y.getClass();
                i8 = m10730j - i14;
                i10 = i14;
                i9 = m10730j2 - i15;
                i11 = i15;
            } else {
                i8 = m10730j;
                i9 = m10730j2;
                i10 = 0;
                i11 = 0;
            }
            if (!recyclerView.f25288A.isEmpty()) {
                recyclerView.invalidate();
            }
            int[] iArr3 = recyclerView.f25291B0;
            iArr3[0] = 0;
            iArr3[1] = 0;
            recyclerView.m10767q(i10, i11, i8, i9, null, 1, iArr3);
            int i16 = i8 - iArr2[0];
            int i17 = i9 - iArr2[1];
            if (i10 != 0 || i11 != 0) {
                recyclerView.m10768r(i10, i11);
            }
            awakenScrollBars = recyclerView.awakenScrollBars();
            if (!awakenScrollBars) {
                recyclerView.invalidate();
            }
            boolean z8 = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i16 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i17 != 0));
            recyclerView.f25355y.getClass();
            if (z8) {
                if (recyclerView.getOverScrollMode() != 2) {
                    int currVelocity = (int) overScroller.getCurrVelocity();
                    int i18 = i16 < 0 ? -currVelocity : i16 > 0 ? currVelocity : 0;
                    if (i17 < 0) {
                        currVelocity = -currVelocity;
                    } else if (i17 <= 0) {
                        currVelocity = 0;
                    }
                    if (i18 < 0) {
                        recyclerView.m10770t();
                        if (recyclerView.f25313R.isFinished()) {
                            recyclerView.f25313R.onAbsorb(-i18);
                        }
                    } else if (i18 > 0) {
                        recyclerView.m10771u();
                        if (recyclerView.f25315T.isFinished()) {
                            recyclerView.f25315T.onAbsorb(i18);
                        }
                    }
                    if (currVelocity < 0) {
                        recyclerView.m10772v();
                        if (recyclerView.f25314S.isFinished()) {
                            recyclerView.f25314S.onAbsorb(-currVelocity);
                        }
                    } else if (currVelocity > 0) {
                        recyclerView.m10769s();
                        if (recyclerView.f25316U.isFinished()) {
                            recyclerView.f25316U.onAbsorb(currVelocity);
                        }
                    }
                    if (i18 != 0 || currVelocity != 0) {
                        WeakHashMap weakHashMap = AbstractC10914J.f46500a;
                        recyclerView.postInvalidateOnAnimation();
                    }
                }
                if (RecyclerView.f25284L0) {
                    C0785n c0785n = recyclerView.f25336o0;
                    int[] iArr4 = c0785n.f2802a;
                    if (iArr4 != null) {
                        Arrays.fill(iArr4, -1);
                    }
                    c0785n.f2805d = 0;
                }
            } else {
                if (this.f2656q) {
                    this.f2657r = true;
                } else {
                    recyclerView.removeCallbacks(this);
                    WeakHashMap weakHashMap2 = AbstractC10914J.f46500a;
                    recyclerView.postOnAnimation(this);
                }
                RunnableC0787p runnableC0787p = recyclerView.f25334n0;
                if (runnableC0787p != null) {
                    runnableC0787p.m1793a(recyclerView, i10, i11);
                }
            }
        }
        recyclerView.f25355y.getClass();
        this.f2656q = false;
        if (!this.f2657r) {
            recyclerView.setScrollState(0);
            recyclerView.m10756b0(1);
        } else {
            recyclerView.removeCallbacks(this);
            WeakHashMap weakHashMap3 = AbstractC10914J.f46500a;
            recyclerView.postOnAnimation(this);
        }
    }
}
