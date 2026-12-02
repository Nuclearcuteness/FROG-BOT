package p038E3;

import android.view.View;
import android.view.ViewGroup;

/* renamed from: E3.F */
/* loaded from: classes3.dex */
public final class C0745F {

    /* renamed from: a */
    public final /* synthetic */ int f2597a;

    /* renamed from: b */
    public final /* synthetic */ AbstractC0747H f2598b;

    public /* synthetic */ C0745F(AbstractC0747H abstractC0747H, int i8) {
        this.f2597a = i8;
        this.f2598b = abstractC0747H;
    }

    /* renamed from: a */
    public final int m1615a(View view) {
        switch (this.f2597a) {
            case 0:
                C0748I c0748i = (C0748I) view.getLayoutParams();
                this.f2598b.getClass();
                return view.getRight() + ((C0748I) view.getLayoutParams()).f2618b.right + ((ViewGroup.MarginLayoutParams) c0748i).rightMargin;
            default:
                C0748I c0748i2 = (C0748I) view.getLayoutParams();
                this.f2598b.getClass();
                return view.getBottom() + ((C0748I) view.getLayoutParams()).f2618b.bottom + ((ViewGroup.MarginLayoutParams) c0748i2).bottomMargin;
        }
    }

    /* renamed from: b */
    public final int m1616b(View view) {
        switch (this.f2597a) {
            case 0:
                C0748I c0748i = (C0748I) view.getLayoutParams();
                this.f2598b.getClass();
                return (view.getLeft() - ((C0748I) view.getLayoutParams()).f2618b.left) - ((ViewGroup.MarginLayoutParams) c0748i).leftMargin;
            default:
                C0748I c0748i2 = (C0748I) view.getLayoutParams();
                this.f2598b.getClass();
                return (view.getTop() - ((C0748I) view.getLayoutParams()).f2618b.top) - ((ViewGroup.MarginLayoutParams) c0748i2).topMargin;
        }
    }

    /* renamed from: c */
    public final int m1617c() {
        switch (this.f2597a) {
            case 0:
                AbstractC0747H abstractC0747H = this.f2598b;
                return abstractC0747H.f2615m - abstractC0747H.m1626A();
            default:
                AbstractC0747H abstractC0747H2 = this.f2598b;
                return abstractC0747H2.f2616n - abstractC0747H2.m1688y();
        }
    }

    /* renamed from: d */
    public final int m1618d() {
        switch (this.f2597a) {
            case 0:
                return this.f2598b.m1689z();
            default:
                return this.f2598b.m1627B();
        }
    }
}
