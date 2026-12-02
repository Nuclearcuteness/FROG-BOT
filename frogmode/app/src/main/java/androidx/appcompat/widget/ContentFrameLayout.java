package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import p303j.C8867k;
import p303j.LayoutInflaterFactory2C8877u;
import p349o.MenuC10317m;
import p358p.C10438c1;
import p358p.C10445f;
import p358p.C10457j;
import p358p.InterfaceC10455i0;
import p358p.InterfaceC10458j0;
import p394t1.C10920P;

/* loaded from: classes3.dex */
public class ContentFrameLayout extends FrameLayout {

    /* renamed from: m */
    public TypedValue f24231m;

    /* renamed from: n */
    public TypedValue f24232n;

    /* renamed from: o */
    public TypedValue f24233o;

    /* renamed from: p */
    public TypedValue f24234p;

    /* renamed from: q */
    public TypedValue f24235q;

    /* renamed from: r */
    public TypedValue f24236r;

    /* renamed from: s */
    public final Rect f24237s;

    /* renamed from: t */
    public InterfaceC10455i0 f24238t;

    public ContentFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f24237s = new Rect();
    }

    public TypedValue getFixedHeightMajor() {
        if (this.f24235q == null) {
            this.f24235q = new TypedValue();
        }
        return this.f24235q;
    }

    public TypedValue getFixedHeightMinor() {
        if (this.f24236r == null) {
            this.f24236r = new TypedValue();
        }
        return this.f24236r;
    }

    public TypedValue getFixedWidthMajor() {
        if (this.f24233o == null) {
            this.f24233o = new TypedValue();
        }
        return this.f24233o;
    }

    public TypedValue getFixedWidthMinor() {
        if (this.f24234p == null) {
            this.f24234p = new TypedValue();
        }
        return this.f24234p;
    }

    public TypedValue getMinWidthMajor() {
        if (this.f24231m == null) {
            this.f24231m = new TypedValue();
        }
        return this.f24231m;
    }

    public TypedValue getMinWidthMinor() {
        if (this.f24232n == null) {
            this.f24232n = new TypedValue();
        }
        return this.f24232n;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        InterfaceC10455i0 interfaceC10455i0 = this.f24238t;
        if (interfaceC10455i0 != null) {
            interfaceC10455i0.getClass();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        C10457j c10457j;
        super.onDetachedFromWindow();
        InterfaceC10455i0 interfaceC10455i0 = this.f24238t;
        if (interfaceC10455i0 != null) {
            LayoutInflaterFactory2C8877u layoutInflaterFactory2C8877u = ((C8867k) interfaceC10455i0).f37076n;
            InterfaceC10458j0 interfaceC10458j0 = layoutInflaterFactory2C8877u.f37153v;
            if (interfaceC10458j0 != null) {
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) interfaceC10458j0;
                actionBarOverlayLayout.m10138k();
                ActionMenuView actionMenuView = ((C10438c1) actionBarOverlayLayout.f24206q).f44423a.f24271m;
                if (actionMenuView != null && (c10457j = actionMenuView.f24220F) != null) {
                    c10457j.m16755c();
                    C10445f c10445f = c10457j.f44487F;
                    if (c10445f != null && c10445f.m16519b()) {
                        c10445f.f44124i.dismiss();
                    }
                }
            }
            if (layoutInflaterFactory2C8877u.f37109A != null) {
                layoutInflaterFactory2C8877u.f37149r.getDecorView().removeCallbacks(layoutInflaterFactory2C8877u.f37110B);
                if (layoutInflaterFactory2C8877u.f37109A.isShowing()) {
                    try {
                        layoutInflaterFactory2C8877u.f37109A.dismiss();
                    } catch (IllegalArgumentException unused) {
                    }
                }
                layoutInflaterFactory2C8877u.f37109A = null;
            }
            C10920P c10920p = layoutInflaterFactory2C8877u.f37111C;
            if (c10920p != null) {
                c10920p.m17780b();
            }
            MenuC10317m menuC10317m = layoutInflaterFactory2C8877u.m14731o(0).f37097h;
            if (menuC10317m != null) {
                menuC10317m.m16499c(true);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ac A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00b3  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i8, int i9) {
        int i10;
        boolean z8;
        int i11;
        int measuredWidth;
        TypedValue typedValue;
        int i12;
        int i13;
        float fraction;
        int i14;
        int i15;
        float fraction2;
        int i16;
        int i17;
        float fraction3;
        DisplayMetrics displayMetrics = getContext().getResources().getDisplayMetrics();
        boolean z9 = true;
        boolean z10 = displayMetrics.widthPixels < displayMetrics.heightPixels;
        int mode = View.MeasureSpec.getMode(i8);
        int mode2 = View.MeasureSpec.getMode(i9);
        Rect rect = this.f24237s;
        if (mode == Integer.MIN_VALUE) {
            TypedValue typedValue2 = z10 ? this.f24234p : this.f24233o;
            if (typedValue2 != null && (i16 = typedValue2.type) != 0) {
                if (i16 == 5) {
                    fraction3 = typedValue2.getDimension(displayMetrics);
                } else if (i16 == 6) {
                    int i18 = displayMetrics.widthPixels;
                    fraction3 = typedValue2.getFraction(i18, i18);
                } else {
                    i17 = 0;
                    if (i17 > 0) {
                        i10 = View.MeasureSpec.makeMeasureSpec(Math.min(i17 - (rect.left + rect.right), View.MeasureSpec.getSize(i8)), 1073741824);
                        z8 = true;
                        if (mode2 == Integer.MIN_VALUE) {
                            TypedValue typedValue3 = z10 ? this.f24235q : this.f24236r;
                            if (typedValue3 != null && (i14 = typedValue3.type) != 0) {
                                if (i14 == 5) {
                                    fraction2 = typedValue3.getDimension(displayMetrics);
                                } else if (i14 == 6) {
                                    int i19 = displayMetrics.heightPixels;
                                    fraction2 = typedValue3.getFraction(i19, i19);
                                } else {
                                    i15 = 0;
                                    if (i15 > 0) {
                                        i11 = View.MeasureSpec.makeMeasureSpec(Math.min(i15 - (rect.top + rect.bottom), View.MeasureSpec.getSize(i9)), 1073741824);
                                        super.onMeasure(i10, i11);
                                        measuredWidth = getMeasuredWidth();
                                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
                                        if (!z8 && mode == Integer.MIN_VALUE) {
                                            typedValue = !z10 ? this.f24232n : this.f24231m;
                                            if (typedValue != null && (i12 = typedValue.type) != 0) {
                                                if (i12 != 5) {
                                                    fraction = typedValue.getDimension(displayMetrics);
                                                } else if (i12 == 6) {
                                                    int i20 = displayMetrics.widthPixels;
                                                    fraction = typedValue.getFraction(i20, i20);
                                                } else {
                                                    i13 = 0;
                                                    if (i13 > 0) {
                                                        i13 -= rect.left + rect.right;
                                                    }
                                                    if (measuredWidth < i13) {
                                                        makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i13, 1073741824);
                                                        if (z9) {
                                                            return;
                                                        }
                                                        super.onMeasure(makeMeasureSpec, i11);
                                                        return;
                                                    }
                                                }
                                                i13 = (int) fraction;
                                                if (i13 > 0) {
                                                }
                                                if (measuredWidth < i13) {
                                                }
                                            }
                                        }
                                        z9 = false;
                                        if (z9) {
                                        }
                                    }
                                }
                                i15 = (int) fraction2;
                                if (i15 > 0) {
                                }
                            }
                        }
                        i11 = i9;
                        super.onMeasure(i10, i11);
                        measuredWidth = getMeasuredWidth();
                        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
                        if (!z8) {
                            if (!z10) {
                            }
                            if (typedValue != null) {
                                if (i12 != 5) {
                                }
                                i13 = (int) fraction;
                                if (i13 > 0) {
                                }
                                if (measuredWidth < i13) {
                                }
                            }
                        }
                        z9 = false;
                        if (z9) {
                        }
                    }
                }
                i17 = (int) fraction3;
                if (i17 > 0) {
                }
            }
        }
        i10 = i8;
        z8 = false;
        if (mode2 == Integer.MIN_VALUE) {
        }
        i11 = i9;
        super.onMeasure(i10, i11);
        measuredWidth = getMeasuredWidth();
        int makeMeasureSpec22 = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
        if (!z8) {
        }
        z9 = false;
        if (z9) {
        }
    }

    public void setAttachListener(InterfaceC10455i0 interfaceC10455i0) {
        this.f24238t = interfaceC10455i0;
    }
}
