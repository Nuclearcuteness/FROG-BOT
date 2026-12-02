package p038E3;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: E3.w */
/* loaded from: classes3.dex */
public final class C0794w {

    /* renamed from: a */
    public final AbstractC0747H f2853a;

    /* renamed from: b */
    public int f2854b = Integer.MIN_VALUE;

    /* renamed from: c */
    public final Rect f2855c = new Rect();

    /* renamed from: d */
    public final /* synthetic */ int f2856d;

    public C0794w(AbstractC0747H abstractC0747H, int i8) {
        this.f2856d = i8;
        this.f2853a = abstractC0747H;
    }

    /* renamed from: a */
    public static C0794w m1805a(AbstractC0747H abstractC0747H, int i8) {
        if (i8 == 0) {
            return new C0794w(abstractC0747H, 0);
        }
        if (i8 == 1) {
            return new C0794w(abstractC0747H, 1);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    /* renamed from: b */
    public final int m1806b(View view) {
        switch (this.f2856d) {
            case 0:
                C0748I c0748i = (C0748I) view.getLayoutParams();
                this.f2853a.getClass();
                return view.getRight() + ((C0748I) view.getLayoutParams()).f2618b.right + ((ViewGroup.MarginLayoutParams) c0748i).rightMargin;
            default:
                C0748I c0748i2 = (C0748I) view.getLayoutParams();
                this.f2853a.getClass();
                return view.getBottom() + ((C0748I) view.getLayoutParams()).f2618b.bottom + ((ViewGroup.MarginLayoutParams) c0748i2).bottomMargin;
        }
    }

    /* renamed from: c */
    public final int m1807c(View view) {
        switch (this.f2856d) {
            case 0:
                C0748I c0748i = (C0748I) view.getLayoutParams();
                this.f2853a.getClass();
                Rect rect = ((C0748I) view.getLayoutParams()).f2618b;
                return view.getMeasuredWidth() + rect.left + rect.right + ((ViewGroup.MarginLayoutParams) c0748i).leftMargin + ((ViewGroup.MarginLayoutParams) c0748i).rightMargin;
            default:
                C0748I c0748i2 = (C0748I) view.getLayoutParams();
                this.f2853a.getClass();
                Rect rect2 = ((C0748I) view.getLayoutParams()).f2618b;
                return view.getMeasuredHeight() + rect2.top + rect2.bottom + ((ViewGroup.MarginLayoutParams) c0748i2).topMargin + ((ViewGroup.MarginLayoutParams) c0748i2).bottomMargin;
        }
    }

    /* renamed from: d */
    public final int m1808d(View view) {
        switch (this.f2856d) {
            case 0:
                C0748I c0748i = (C0748I) view.getLayoutParams();
                this.f2853a.getClass();
                Rect rect = ((C0748I) view.getLayoutParams()).f2618b;
                return view.getMeasuredHeight() + rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) c0748i).topMargin + ((ViewGroup.MarginLayoutParams) c0748i).bottomMargin;
            default:
                C0748I c0748i2 = (C0748I) view.getLayoutParams();
                this.f2853a.getClass();
                Rect rect2 = ((C0748I) view.getLayoutParams()).f2618b;
                return view.getMeasuredWidth() + rect2.left + rect2.right + ((ViewGroup.MarginLayoutParams) c0748i2).leftMargin + ((ViewGroup.MarginLayoutParams) c0748i2).rightMargin;
        }
    }

    /* renamed from: e */
    public final int m1809e(View view) {
        switch (this.f2856d) {
            case 0:
                C0748I c0748i = (C0748I) view.getLayoutParams();
                this.f2853a.getClass();
                return (view.getLeft() - ((C0748I) view.getLayoutParams()).f2618b.left) - ((ViewGroup.MarginLayoutParams) c0748i).leftMargin;
            default:
                C0748I c0748i2 = (C0748I) view.getLayoutParams();
                this.f2853a.getClass();
                return (view.getTop() - ((C0748I) view.getLayoutParams()).f2618b.top) - ((ViewGroup.MarginLayoutParams) c0748i2).topMargin;
        }
    }

    /* renamed from: f */
    public final int m1810f() {
        switch (this.f2856d) {
            case 0:
                return this.f2853a.f2615m;
            default:
                return this.f2853a.f2616n;
        }
    }

    /* renamed from: g */
    public final int m1811g() {
        switch (this.f2856d) {
            case 0:
                AbstractC0747H abstractC0747H = this.f2853a;
                return abstractC0747H.f2615m - abstractC0747H.m1626A();
            default:
                AbstractC0747H abstractC0747H2 = this.f2853a;
                return abstractC0747H2.f2616n - abstractC0747H2.m1688y();
        }
    }

    /* renamed from: h */
    public final int m1812h() {
        switch (this.f2856d) {
            case 0:
                return this.f2853a.m1626A();
            default:
                return this.f2853a.m1688y();
        }
    }

    /* renamed from: i */
    public final int m1813i() {
        switch (this.f2856d) {
            case 0:
                return this.f2853a.f2613k;
            default:
                return this.f2853a.f2614l;
        }
    }

    /* renamed from: j */
    public final int m1814j() {
        switch (this.f2856d) {
            case 0:
                return this.f2853a.m1689z();
            default:
                return this.f2853a.m1627B();
        }
    }

    /* renamed from: k */
    public final int m1815k() {
        switch (this.f2856d) {
            case 0:
                AbstractC0747H abstractC0747H = this.f2853a;
                return (abstractC0747H.f2615m - abstractC0747H.m1689z()) - abstractC0747H.m1626A();
            default:
                AbstractC0747H abstractC0747H2 = this.f2853a;
                return (abstractC0747H2.f2616n - abstractC0747H2.m1627B()) - abstractC0747H2.m1688y();
        }
    }

    /* renamed from: l */
    public final int m1816l(View view) {
        switch (this.f2856d) {
            case 0:
                AbstractC0747H abstractC0747H = this.f2853a;
                Rect rect = this.f2855c;
                abstractC0747H.m1629F(view, rect);
                return rect.right;
            default:
                AbstractC0747H abstractC0747H2 = this.f2853a;
                Rect rect2 = this.f2855c;
                abstractC0747H2.m1629F(view, rect2);
                return rect2.bottom;
        }
    }

    /* renamed from: m */
    public final int m1817m(View view) {
        switch (this.f2856d) {
            case 0:
                AbstractC0747H abstractC0747H = this.f2853a;
                Rect rect = this.f2855c;
                abstractC0747H.m1629F(view, rect);
                return rect.left;
            default:
                AbstractC0747H abstractC0747H2 = this.f2853a;
                Rect rect2 = this.f2855c;
                abstractC0747H2.m1629F(view, rect2);
                return rect2.top;
        }
    }

    /* renamed from: n */
    public final void m1818n(int i8) {
        switch (this.f2856d) {
            case 0:
                this.f2853a.mo1631J(i8);
                break;
            default:
                this.f2853a.mo1632K(i8);
                break;
        }
    }
}
