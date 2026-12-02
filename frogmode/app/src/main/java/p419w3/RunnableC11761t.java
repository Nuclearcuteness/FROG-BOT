package p419w3;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.frogmode.skeleton.R;
import java.util.ArrayList;

/* renamed from: w3.t */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC11761t implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f49856m;

    /* renamed from: n */
    public final /* synthetic */ C11765x f49857n;

    public /* synthetic */ RunnableC11761t(C11765x c11765x, int i8) {
        this.f49856m = i8;
        this.f49857n = c11765x;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00af  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        ViewGroup viewGroup;
        switch (this.f49856m) {
            case 0:
                this.f49857n.m19010k();
                break;
            case 1:
                C11765x c11765x = this.f49857n;
                ViewGroup viewGroup2 = c11765x.f49872e;
                if (viewGroup2 != null) {
                    viewGroup2.setVisibility(c11765x.f49865A ? 0 : 4);
                }
                View view = c11765x.f49877j;
                if (view != null) {
                    int dimensionPixelSize = c11765x.f49868a.getResources().getDimensionPixelSize(R.dimen.exo_styled_progress_margin_bottom);
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                    if (marginLayoutParams != null) {
                        if (c11765x.f49865A) {
                            dimensionPixelSize = 0;
                        }
                        marginLayoutParams.bottomMargin = dimensionPixelSize;
                        view.setLayoutParams(marginLayoutParams);
                    }
                    if (view instanceof C11746e) {
                        C11746e c11746e = (C11746e) view;
                        boolean z8 = c11765x.f49865A;
                        Rect rect = c11746e.f49730m;
                        if (z8) {
                            ValueAnimator valueAnimator = c11746e.f49719Q;
                            if (valueAnimator.isStarted()) {
                                valueAnimator.cancel();
                            }
                            c11746e.f49721S = true;
                            c11746e.f49720R = 0.0f;
                            c11746e.invalidate(rect);
                        } else {
                            int i8 = c11765x.f49893z;
                            if (i8 == 1) {
                                ValueAnimator valueAnimator2 = c11746e.f49719Q;
                                if (valueAnimator2.isStarted()) {
                                    valueAnimator2.cancel();
                                }
                                c11746e.f49721S = false;
                                c11746e.f49720R = 0.0f;
                                c11746e.invalidate(rect);
                            } else if (i8 != 3) {
                                ValueAnimator valueAnimator3 = c11746e.f49719Q;
                                if (valueAnimator3.isStarted()) {
                                    valueAnimator3.cancel();
                                }
                                c11746e.f49721S = false;
                                c11746e.f49720R = 1.0f;
                                c11746e.invalidate(rect);
                            }
                        }
                    }
                }
                ArrayList arrayList = c11765x.f49892y;
                int size = arrayList.size();
                int i9 = 0;
                while (i9 < size) {
                    Object obj = arrayList.get(i9);
                    i9++;
                    View view2 = (View) obj;
                    view2.setVisibility((c11765x.f49865A && C11765x.m19002j(view2)) ? 4 : 0);
                }
                break;
            case 2:
                C11765x c11765x2 = this.f49857n;
                ViewGroup viewGroup3 = c11765x2.f49873f;
                if (viewGroup3 != null && (viewGroup = c11765x2.f49874g) != null) {
                    C11760s c11760s = c11765x2.f49868a;
                    int width = (c11760s.getWidth() - c11760s.getPaddingLeft()) - c11760s.getPaddingRight();
                    while (true) {
                        if (viewGroup.getChildCount() <= 1) {
                            View view3 = c11765x2.f49878k;
                            if (view3 != null) {
                                view3.setVisibility(8);
                            }
                            int m19000c = C11765x.m19000c(c11765x2.f49876i);
                            int childCount = viewGroup3.getChildCount() - 1;
                            for (int i10 = 0; i10 < childCount; i10++) {
                                m19000c += C11765x.m19000c(viewGroup3.getChildAt(i10));
                            }
                            if (m19000c <= width) {
                                ViewGroup viewGroup4 = c11765x2.f49875h;
                                if (viewGroup4 != null && viewGroup4.getVisibility() == 0) {
                                    ValueAnimator valueAnimator4 = c11765x2.f49885r;
                                    if (!valueAnimator4.isStarted()) {
                                        c11765x2.f49884q.cancel();
                                        valueAnimator4.start();
                                        break;
                                    }
                                }
                            } else {
                                if (view3 != null) {
                                    view3.setVisibility(0);
                                    m19000c += C11765x.m19000c(view3);
                                }
                                ArrayList arrayList2 = new ArrayList();
                                for (int i11 = 0; i11 < childCount; i11++) {
                                    View childAt = viewGroup3.getChildAt(i11);
                                    m19000c -= C11765x.m19000c(childAt);
                                    arrayList2.add(childAt);
                                    if (m19000c <= width) {
                                        if (arrayList2.isEmpty()) {
                                            viewGroup3.removeViews(0, arrayList2.size());
                                            for (int i12 = 0; i12 < arrayList2.size(); i12++) {
                                                viewGroup.addView((View) arrayList2.get(i12), viewGroup.getChildCount() - 1);
                                            }
                                            break;
                                        }
                                    }
                                }
                                if (arrayList2.isEmpty()) {
                                }
                            }
                        } else {
                            int childCount2 = viewGroup.getChildCount() - 2;
                            View childAt2 = viewGroup.getChildAt(childCount2);
                            viewGroup.removeViewAt(childCount2);
                            viewGroup3.addView(childAt2, 0);
                        }
                    }
                }
                break;
            case 3:
                this.f49857n.f49881n.start();
                break;
            case 4:
                this.f49857n.f49880m.start();
                break;
            case 5:
                C11765x c11765x3 = this.f49857n;
                c11765x3.f49879l.start();
                c11765x3.m19005e(c11765x3.f49888u, 2000L);
                break;
            default:
                this.f49857n.m19009i(2);
                break;
        }
    }
}
