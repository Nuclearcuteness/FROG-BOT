package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.ActionMenuItemView;
import org.chromium.net.C10375b;
import p349o.C10319o;
import p349o.InterfaceC10299A;
import p349o.InterfaceC10316l;
import p349o.MenuC10317m;
import p358p.AbstractC10462k1;
import p358p.AbstractC10486w0;
import p358p.C10421V0;
import p358p.C10445f;
import p358p.C10454i;
import p358p.C10457j;
import p358p.C10463l;
import p358p.C10465m;
import p358p.C10484v0;
import p358p.InterfaceC10460k;
import p358p.InterfaceC10467n;

/* loaded from: classes3.dex */
public class ActionMenuView extends AbstractC10486w0 implements InterfaceC10316l, InterfaceC10299A {

    /* renamed from: B */
    public MenuC10317m f24216B;

    /* renamed from: C */
    public Context f24217C;

    /* renamed from: D */
    public int f24218D;

    /* renamed from: E */
    public boolean f24219E;

    /* renamed from: F */
    public C10457j f24220F;

    /* renamed from: G */
    public C10421V0 f24221G;

    /* renamed from: H */
    public boolean f24222H;

    /* renamed from: I */
    public int f24223I;

    /* renamed from: J */
    public final int f24224J;

    /* renamed from: K */
    public final int f24225K;

    /* renamed from: L */
    public InterfaceC10467n f24226L;

    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBaselineAligned(false);
        float f8 = context.getResources().getDisplayMetrics().density;
        this.f24224J = (int) (56.0f * f8);
        this.f24225K = (int) (f8 * 4.0f);
        this.f24217C = context;
        this.f24218D = 0;
    }

    /* renamed from: i */
    public static C10465m m10140i() {
        C10465m c10465m = new C10465m(-2, -2);
        c10465m.f44511a = false;
        ((LinearLayout.LayoutParams) c10465m).gravity = 16;
        return c10465m;
    }

    /* renamed from: j */
    public static C10465m m10141j(ViewGroup.LayoutParams layoutParams) {
        C10465m c10465m;
        if (layoutParams == null) {
            return m10140i();
        }
        if (layoutParams instanceof C10465m) {
            C10465m c10465m2 = (C10465m) layoutParams;
            c10465m = new C10465m(c10465m2);
            c10465m.f44511a = c10465m2.f44511a;
        } else {
            c10465m = new C10465m(layoutParams);
        }
        if (((LinearLayout.LayoutParams) c10465m).gravity <= 0) {
            ((LinearLayout.LayoutParams) c10465m).gravity = 16;
        }
        return c10465m;
    }

    @Override // p349o.InterfaceC10299A
    /* renamed from: a */
    public final void mo10117a(MenuC10317m menuC10317m) {
        this.f24216B = menuC10317m;
    }

    @Override // p349o.InterfaceC10316l
    /* renamed from: b */
    public final boolean mo10118b(C10319o c10319o) {
        return this.f24216B.m16505q(c10319o, null, 0);
    }

    @Override // p358p.AbstractC10486w0, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C10465m;
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    @Override // p358p.AbstractC10486w0
    /* renamed from: e */
    public final /* bridge */ /* synthetic */ C10484v0 generateDefaultLayoutParams() {
        return m10140i();
    }

    @Override // p358p.AbstractC10486w0
    /* renamed from: f */
    public final C10484v0 generateLayoutParams(AttributeSet attributeSet) {
        return new C10465m(getContext(), attributeSet);
    }

    @Override // p358p.AbstractC10486w0
    /* renamed from: g */
    public final /* bridge */ /* synthetic */ C10484v0 generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return m10141j(layoutParams);
    }

    @Override // p358p.AbstractC10486w0, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return m10140i();
    }

    @Override // p358p.AbstractC10486w0, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return m10141j(layoutParams);
    }

    public Menu getMenu() {
        if (this.f24216B == null) {
            Context context = getContext();
            MenuC10317m menuC10317m = new MenuC10317m(context);
            this.f24216B = menuC10317m;
            menuC10317m.f44052e = new C10375b(2, this);
            C10457j c10457j = new C10457j(context);
            this.f24220F = c10457j;
            c10457j.f44502x = true;
            c10457j.f44503y = true;
            c10457j.f44495q = new C10463l(0);
            this.f24216B.m16498b(c10457j, this.f24217C);
            C10457j c10457j2 = this.f24220F;
            c10457j2.f44498t = this;
            this.f24216B = c10457j2.f44493o;
        }
        return this.f24216B;
    }

    public Drawable getOverflowIcon() {
        getMenu();
        C10457j c10457j = this.f24220F;
        C10454i c10454i = c10457j.f44499u;
        if (c10454i != null) {
            return c10454i.getDrawable();
        }
        if (c10457j.f44501w) {
            return c10457j.f44500v;
        }
        return null;
    }

    public int getPopupTheme() {
        return this.f24218D;
    }

    public int getWindowAnimations() {
        return 0;
    }

    /* renamed from: k */
    public final boolean m10145k(int i8) {
        boolean z8 = false;
        if (i8 == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i8 - 1);
        KeyEvent.Callback childAt2 = getChildAt(i8);
        if (i8 < getChildCount() && (childAt instanceof InterfaceC10460k)) {
            z8 = ((InterfaceC10460k) childAt).mo10113b();
        }
        return (i8 <= 0 || !(childAt2 instanceof InterfaceC10460k)) ? z8 : ((InterfaceC10460k) childAt2).mo10114c() | z8;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        C10457j c10457j = this.f24220F;
        if (c10457j != null) {
            c10457j.mo16424b();
            if (this.f24220F.m16756f()) {
                this.f24220F.m16755c();
                this.f24220F.m16757l();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C10457j c10457j = this.f24220F;
        if (c10457j != null) {
            c10457j.m16755c();
            C10445f c10445f = c10457j.f44487F;
            if (c10445f == null || !c10445f.m16519b()) {
                return;
            }
            c10445f.f44124i.dismiss();
        }
    }

    @Override // p358p.AbstractC10486w0, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z8, int i8, int i9, int i10, int i11) {
        int width;
        int i12;
        if (!this.f24222H) {
            super.onLayout(z8, i8, i9, i10, i11);
            return;
        }
        int childCount = getChildCount();
        int i13 = (i11 - i9) / 2;
        int dividerWidth = getDividerWidth();
        int i14 = i10 - i8;
        int paddingRight = (i14 - getPaddingRight()) - getPaddingLeft();
        boolean z9 = AbstractC10462k1.f44505a;
        boolean z10 = getLayoutDirection() == 1;
        int i15 = 0;
        int i16 = 0;
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = getChildAt(i17);
            if (childAt.getVisibility() != 8) {
                C10465m c10465m = (C10465m) childAt.getLayoutParams();
                if (c10465m.f44511a) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (m10145k(i17)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (z10) {
                        i12 = getPaddingLeft() + ((LinearLayout.LayoutParams) c10465m).leftMargin;
                        width = i12 + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - ((LinearLayout.LayoutParams) c10465m).rightMargin;
                        i12 = width - measuredWidth;
                    }
                    int i18 = i13 - (measuredHeight / 2);
                    childAt.layout(i12, i18, width, measuredHeight + i18);
                    paddingRight -= measuredWidth;
                    i15 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((LinearLayout.LayoutParams) c10465m).leftMargin) + ((LinearLayout.LayoutParams) c10465m).rightMargin;
                    m10145k(i17);
                    i16++;
                }
            }
        }
        if (childCount == 1 && i15 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i19 = (i14 / 2) - (measuredWidth2 / 2);
            int i20 = i13 - (measuredHeight2 / 2);
            childAt2.layout(i19, i20, measuredWidth2 + i19, measuredHeight2 + i20);
            return;
        }
        int i21 = i16 - (i15 ^ 1);
        int max = Math.max(0, i21 > 0 ? paddingRight / i21 : 0);
        if (z10) {
            int width2 = getWidth() - getPaddingRight();
            for (int i22 = 0; i22 < childCount; i22++) {
                View childAt3 = getChildAt(i22);
                C10465m c10465m2 = (C10465m) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !c10465m2.f44511a) {
                    int i23 = width2 - ((LinearLayout.LayoutParams) c10465m2).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i24 = i13 - (measuredHeight3 / 2);
                    childAt3.layout(i23 - measuredWidth3, i24, i23, measuredHeight3 + i24);
                    width2 = i23 - ((measuredWidth3 + ((LinearLayout.LayoutParams) c10465m2).leftMargin) + max);
                }
            }
            return;
        }
        int paddingLeft = getPaddingLeft();
        for (int i25 = 0; i25 < childCount; i25++) {
            View childAt4 = getChildAt(i25);
            C10465m c10465m3 = (C10465m) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !c10465m3.f44511a) {
                int i26 = paddingLeft + ((LinearLayout.LayoutParams) c10465m3).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i27 = i13 - (measuredHeight4 / 2);
                childAt4.layout(i26, i27, i26 + measuredWidth4, measuredHeight4 + i27);
                paddingLeft = measuredWidth4 + ((LinearLayout.LayoutParams) c10465m3).rightMargin + max + i26;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v41 */
    @Override // p358p.AbstractC10486w0, android.view.View
    public final void onMeasure(int i8, int i9) {
        int i10;
        int i11;
        ?? r11;
        int i12;
        int i13;
        MenuC10317m menuC10317m;
        boolean z8 = this.f24222H;
        boolean z9 = View.MeasureSpec.getMode(i8) == 1073741824;
        this.f24222H = z9;
        if (z8 != z9) {
            this.f24223I = 0;
        }
        int size = View.MeasureSpec.getSize(i8);
        if (this.f24222H && (menuC10317m = this.f24216B) != null && size != this.f24223I) {
            this.f24223I = size;
            menuC10317m.m16504p(true);
        }
        int childCount = getChildCount();
        if (!this.f24222H || childCount <= 0) {
            for (int i14 = 0; i14 < childCount; i14++) {
                C10465m c10465m = (C10465m) getChildAt(i14).getLayoutParams();
                ((LinearLayout.LayoutParams) c10465m).rightMargin = 0;
                ((LinearLayout.LayoutParams) c10465m).leftMargin = 0;
            }
            super.onMeasure(i8, i9);
            return;
        }
        int mode = View.MeasureSpec.getMode(i9);
        int size2 = View.MeasureSpec.getSize(i8);
        int size3 = View.MeasureSpec.getSize(i9);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i9, paddingBottom, -2);
        int i15 = size2 - paddingRight;
        int i16 = this.f24224J;
        int i17 = i15 / i16;
        int i18 = i15 % i16;
        if (i17 == 0) {
            setMeasuredDimension(i15, 0);
            return;
        }
        int i19 = (i18 / i17) + i16;
        int childCount2 = getChildCount();
        int i20 = 0;
        int i21 = 0;
        int i22 = 0;
        int i23 = 0;
        boolean z10 = false;
        int i24 = 0;
        long j8 = 0;
        while (true) {
            i10 = this.f24225K;
            if (i23 >= childCount2) {
                break;
            }
            View childAt = getChildAt(i23);
            int i25 = size3;
            int i26 = paddingBottom;
            if (childAt.getVisibility() == 8) {
                i12 = i19;
            } else {
                boolean z11 = childAt instanceof ActionMenuItemView;
                i21++;
                if (z11) {
                    childAt.setPadding(i10, 0, i10, 0);
                }
                C10465m c10465m2 = (C10465m) childAt.getLayoutParams();
                c10465m2.f44516f = false;
                c10465m2.f44513c = 0;
                c10465m2.f44512b = 0;
                c10465m2.f44514d = false;
                ((LinearLayout.LayoutParams) c10465m2).leftMargin = 0;
                ((LinearLayout.LayoutParams) c10465m2).rightMargin = 0;
                c10465m2.f44515e = z11 && !TextUtils.isEmpty(((ActionMenuItemView) childAt).getText());
                int i27 = c10465m2.f44511a ? 1 : i17;
                C10465m c10465m3 = (C10465m) childAt.getLayoutParams();
                int i28 = i17;
                i12 = i19;
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(childMeasureSpec) - i26, View.MeasureSpec.getMode(childMeasureSpec));
                ActionMenuItemView actionMenuItemView = z11 ? (ActionMenuItemView) childAt : null;
                boolean z12 = (actionMenuItemView == null || TextUtils.isEmpty(actionMenuItemView.getText())) ? false : true;
                boolean z13 = z12;
                if (i27 <= 0 || (z12 && i27 < 2)) {
                    i13 = 0;
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i12 * i27, Integer.MIN_VALUE), makeMeasureSpec);
                    int measuredWidth = childAt.getMeasuredWidth();
                    i13 = measuredWidth / i12;
                    if (measuredWidth % i12 != 0) {
                        i13++;
                    }
                    if (z13 && i13 < 2) {
                        i13 = 2;
                    }
                }
                c10465m3.f44514d = !c10465m3.f44511a && z13;
                c10465m3.f44512b = i13;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i13 * i12, 1073741824), makeMeasureSpec);
                i22 = Math.max(i22, i13);
                if (c10465m2.f44514d) {
                    i24++;
                }
                if (c10465m2.f44511a) {
                    z10 = true;
                }
                i17 = i28 - i13;
                i20 = Math.max(i20, childAt.getMeasuredHeight());
                if (i13 == 1) {
                    j8 |= 1 << i23;
                }
            }
            i23++;
            size3 = i25;
            paddingBottom = i26;
            i19 = i12;
        }
        int i29 = size3;
        int i30 = i17;
        int i31 = i19;
        boolean z14 = z10 && i21 == 2;
        int i32 = i30;
        boolean z15 = false;
        while (i24 > 0 && i32 > 0) {
            int i33 = Integer.MAX_VALUE;
            long j9 = 0;
            int i34 = 0;
            int i35 = 0;
            while (i35 < childCount2) {
                boolean z16 = z14;
                C10465m c10465m4 = (C10465m) getChildAt(i35).getLayoutParams();
                int i36 = i20;
                if (c10465m4.f44514d) {
                    int i37 = c10465m4.f44512b;
                    if (i37 < i33) {
                        j9 = 1 << i35;
                        i33 = i37;
                        i34 = 1;
                    } else if (i37 == i33) {
                        j9 |= 1 << i35;
                        i34++;
                    }
                }
                i35++;
                i20 = i36;
                z14 = z16;
            }
            boolean z17 = z14;
            i11 = i20;
            j8 |= j9;
            if (i34 > i32) {
                break;
            }
            int i38 = i33 + 1;
            int i39 = 0;
            while (i39 < childCount2) {
                View childAt2 = getChildAt(i39);
                C10465m c10465m5 = (C10465m) childAt2.getLayoutParams();
                boolean z18 = z10;
                long j10 = 1 << i39;
                if ((j9 & j10) != 0) {
                    if (z17 && c10465m5.f44515e) {
                        r11 = 1;
                        r11 = 1;
                        if (i32 == 1) {
                            childAt2.setPadding(i10 + i31, 0, i10, 0);
                        }
                    } else {
                        r11 = 1;
                    }
                    c10465m5.f44512b += r11;
                    c10465m5.f44516f = r11;
                    i32--;
                } else if (c10465m5.f44512b == i38) {
                    j8 |= j10;
                }
                i39++;
                z10 = z18;
            }
            i20 = i11;
            z14 = z17;
            z15 = true;
        }
        i11 = i20;
        boolean z19 = !z10 && i21 == 1;
        if (i32 > 0 && j8 != 0 && (i32 < i21 - 1 || z19 || i22 > 1)) {
            float bitCount = Long.bitCount(j8);
            if (!z19) {
                if ((j8 & 1) != 0 && !((C10465m) getChildAt(0).getLayoutParams()).f44515e) {
                    bitCount -= 0.5f;
                }
                int i40 = childCount2 - 1;
                if ((j8 & (1 << i40)) != 0 && !((C10465m) getChildAt(i40).getLayoutParams()).f44515e) {
                    bitCount -= 0.5f;
                }
            }
            int i41 = bitCount > 0.0f ? (int) ((i32 * i31) / bitCount) : 0;
            boolean z20 = z15;
            for (int i42 = 0; i42 < childCount2; i42++) {
                if ((j8 & (1 << i42)) != 0) {
                    View childAt3 = getChildAt(i42);
                    C10465m c10465m6 = (C10465m) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        c10465m6.f44513c = i41;
                        c10465m6.f44516f = true;
                        if (i42 == 0 && !c10465m6.f44515e) {
                            ((LinearLayout.LayoutParams) c10465m6).leftMargin = (-i41) / 2;
                        }
                        z20 = true;
                    } else if (c10465m6.f44511a) {
                        c10465m6.f44513c = i41;
                        c10465m6.f44516f = true;
                        ((LinearLayout.LayoutParams) c10465m6).rightMargin = (-i41) / 2;
                        z20 = true;
                    } else {
                        if (i42 != 0) {
                            ((LinearLayout.LayoutParams) c10465m6).leftMargin = i41 / 2;
                        }
                        if (i42 != childCount2 - 1) {
                            ((LinearLayout.LayoutParams) c10465m6).rightMargin = i41 / 2;
                        }
                    }
                }
            }
            z15 = z20;
        }
        if (z15) {
            for (int i43 = 0; i43 < childCount2; i43++) {
                View childAt4 = getChildAt(i43);
                C10465m c10465m7 = (C10465m) childAt4.getLayoutParams();
                if (c10465m7.f44516f) {
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((c10465m7.f44512b * i31) + c10465m7.f44513c, 1073741824), childMeasureSpec);
                }
            }
        }
        setMeasuredDimension(i15, mode != 1073741824 ? i11 : i29);
    }

    public void setExpandedActionViewsExclusive(boolean z8) {
        this.f24220F.f44484C = z8;
    }

    public void setOnMenuItemClickListener(InterfaceC10467n interfaceC10467n) {
        this.f24226L = interfaceC10467n;
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        C10457j c10457j = this.f24220F;
        C10454i c10454i = c10457j.f44499u;
        if (c10454i != null) {
            c10454i.setImageDrawable(drawable);
        } else {
            c10457j.f44501w = true;
            c10457j.f44500v = drawable;
        }
    }

    public void setOverflowReserved(boolean z8) {
        this.f24219E = z8;
    }

    public void setPopupTheme(int i8) {
        if (this.f24218D != i8) {
            this.f24218D = i8;
            if (i8 == 0) {
                this.f24217C = getContext();
            } else {
                this.f24217C = new ContextThemeWrapper(getContext(), i8);
            }
        }
    }

    public void setPresenter(C10457j c10457j) {
        this.f24220F = c10457j;
        c10457j.f44498t = this;
        this.f24216B = c10457j.f44493o;
    }

    @Override // p358p.AbstractC10486w0, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C10465m(getContext(), attributeSet);
    }
}
