package p300i5;

import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import p055G2.RunnableC1218c;
import p419w3.C11760s;
import p419w3.C11765x;
import p419w3.RunnableC11761t;

/* renamed from: i5.a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ViewOnLayoutChangeListenerC8045a4 implements View.OnLayoutChangeListener {

    /* renamed from: a */
    public final /* synthetic */ int f33838a;

    /* renamed from: b */
    public final /* synthetic */ Object f33839b;

    public /* synthetic */ ViewOnLayoutChangeListenerC8045a4(int i8, Object obj) {
        this.f33838a = i8;
        this.f33839b = obj;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15) {
        int height;
        int height2;
        switch (this.f33838a) {
            case 0:
                RunnableC1218c runnableC1218c = (RunnableC1218c) this.f33839b;
                view.removeCallbacks(runnableC1218c);
                view.post(runnableC1218c);
                break;
            case 1:
                C11760s c11760s = (C11760s) this.f33839b;
                c11760s.getClass();
                int i16 = i11 - i9;
                int i17 = i15 - i13;
                if (i10 - i8 != i14 - i12 || i16 != i17) {
                    PopupWindow popupWindow = c11760s.f49778C;
                    if (popupWindow.isShowing()) {
                        c11760s.m18996u();
                        int width = c11760s.getWidth() - popupWindow.getWidth();
                        int i18 = c11760s.f49780D;
                        popupWindow.update(view, width - i18, (-popupWindow.getHeight()) - i18, -1, -1);
                        break;
                    }
                }
                break;
            default:
                C11765x c11765x = (C11765x) this.f33839b;
                C11760s c11760s2 = c11765x.f49868a;
                int width2 = (c11760s2.getWidth() - c11760s2.getPaddingLeft()) - c11760s2.getPaddingRight();
                int height3 = (c11760s2.getHeight() - c11760s2.getPaddingBottom()) - c11760s2.getPaddingTop();
                ViewGroup viewGroup = c11765x.f49870c;
                int m19000c = C11765x.m19000c(viewGroup) - (viewGroup != null ? viewGroup.getPaddingRight() + viewGroup.getPaddingLeft() : 0);
                if (viewGroup == null) {
                    height = 0;
                } else {
                    height = viewGroup.getHeight();
                    ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        height += marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                    }
                }
                int paddingBottom = height - (viewGroup != null ? viewGroup.getPaddingBottom() + viewGroup.getPaddingTop() : 0);
                int max = Math.max(m19000c, C11765x.m19000c(c11765x.f49878k) + C11765x.m19000c(c11765x.f49876i));
                ViewGroup viewGroup2 = c11765x.f49871d;
                if (viewGroup2 == null) {
                    height2 = 0;
                } else {
                    height2 = viewGroup2.getHeight();
                    ViewGroup.LayoutParams layoutParams2 = viewGroup2.getLayoutParams();
                    if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                        height2 += marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin;
                    }
                }
                boolean z8 = width2 <= max || height3 <= (height2 * 2) + paddingBottom;
                if (c11765x.f49865A != z8) {
                    c11765x.f49865A = z8;
                    view.post(new RunnableC11761t(c11765x, 1));
                }
                boolean z9 = i10 - i8 != i14 - i12;
                if (!c11765x.f49865A && z9) {
                    view.post(new RunnableC11761t(c11765x, 2));
                    break;
                }
                break;
        }
    }
}
