package p349o;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import com.frogmode.skeleton.R;

/* renamed from: o.w */
/* loaded from: classes3.dex */
public class C10327w {

    /* renamed from: a */
    public final Context f44116a;

    /* renamed from: b */
    public final MenuC10317m f44117b;

    /* renamed from: c */
    public final boolean f44118c;

    /* renamed from: d */
    public final int f44119d;

    /* renamed from: e */
    public View f44120e;

    /* renamed from: g */
    public boolean f44122g;

    /* renamed from: h */
    public InterfaceC10328x f44123h;

    /* renamed from: i */
    public AbstractC10325u f44124i;

    /* renamed from: j */
    public C10326v f44125j;

    /* renamed from: f */
    public int f44121f = 8388611;

    /* renamed from: k */
    public final C10326v f44126k = new C10326v(this);

    public C10327w(int i8, Context context, View view, MenuC10317m menuC10317m, boolean z8) {
        this.f44116a = context;
        this.f44117b = menuC10317m;
        this.f44120e = view;
        this.f44118c = z8;
        this.f44119d = i8;
    }

    /* renamed from: a */
    public final AbstractC10325u m16518a() {
        AbstractC10325u viewOnKeyListenerC10302D;
        if (this.f44124i == null) {
            Context context = this.f44116a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            if (Math.min(point.x, point.y) >= context.getResources().getDimensionPixelSize(R.dimen.abc_cascading_menus_min_smallest_width)) {
                viewOnKeyListenerC10302D = new ViewOnKeyListenerC10311g(context, this.f44120e, this.f44119d, this.f44118c);
            } else {
                View view = this.f44120e;
                Context context2 = this.f44116a;
                boolean z8 = this.f44118c;
                viewOnKeyListenerC10302D = new ViewOnKeyListenerC10302D(this.f44119d, context2, view, this.f44117b, z8);
            }
            viewOnKeyListenerC10302D.mo16429l(this.f44117b);
            viewOnKeyListenerC10302D.mo16434r(this.f44126k);
            viewOnKeyListenerC10302D.mo16430n(this.f44120e);
            viewOnKeyListenerC10302D.mo16426g(this.f44123h);
            viewOnKeyListenerC10302D.mo16431o(this.f44122g);
            viewOnKeyListenerC10302D.mo16432p(this.f44121f);
            this.f44124i = viewOnKeyListenerC10302D;
        }
        return this.f44124i;
    }

    /* renamed from: b */
    public final boolean m16519b() {
        AbstractC10325u abstractC10325u = this.f44124i;
        return abstractC10325u != null && abstractC10325u.mo16421a();
    }

    /* renamed from: c */
    public void mo16520c() {
        this.f44124i = null;
        C10326v c10326v = this.f44125j;
        if (c10326v != null) {
            c10326v.onDismiss();
        }
    }

    /* renamed from: d */
    public final void m16521d(int i8, int i9, boolean z8, boolean z9) {
        AbstractC10325u m16518a = m16518a();
        m16518a.mo16435s(z9);
        if (z8) {
            if ((Gravity.getAbsoluteGravity(this.f44121f, this.f44120e.getLayoutDirection()) & 7) == 5) {
                i8 -= this.f44120e.getWidth();
            }
            m16518a.mo16433q(i8);
            m16518a.mo16436t(i9);
            int i10 = (int) ((this.f44116a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            m16518a.f44114m = new Rect(i8 - i10, i9 - i10, i8 + i10, i9 + i10);
        }
        m16518a.mo16422c();
    }
}
