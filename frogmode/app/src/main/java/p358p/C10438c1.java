package p358p;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.Toolbar;

/* renamed from: p.c1 */
/* loaded from: classes3.dex */
public final class C10438c1 implements InterfaceC10461k0 {

    /* renamed from: a */
    public Toolbar f44423a;

    /* renamed from: b */
    public int f44424b;

    /* renamed from: c */
    public View f44425c;

    /* renamed from: d */
    public Drawable f44426d;

    /* renamed from: e */
    public Drawable f44427e;

    /* renamed from: f */
    public Drawable f44428f;

    /* renamed from: g */
    public boolean f44429g;

    /* renamed from: h */
    public CharSequence f44430h;

    /* renamed from: i */
    public CharSequence f44431i;

    /* renamed from: j */
    public CharSequence f44432j;

    /* renamed from: k */
    public Window.Callback f44433k;

    /* renamed from: l */
    public boolean f44434l;

    /* renamed from: m */
    public C10457j f44435m;

    /* renamed from: n */
    public int f44436n;

    /* renamed from: o */
    public Drawable f44437o;

    /* renamed from: a */
    public final void m16728a(int i8) {
        View view;
        int i9 = this.f44424b ^ i8;
        this.f44424b = i8;
        if (i9 != 0) {
            if ((i9 & 4) != 0) {
                if ((i8 & 4) != 0) {
                    m16729b();
                }
                int i10 = this.f44424b & 4;
                Toolbar toolbar = this.f44423a;
                if (i10 != 0) {
                    Drawable drawable = this.f44428f;
                    if (drawable == null) {
                        drawable = this.f44437o;
                    }
                    toolbar.setNavigationIcon(drawable);
                } else {
                    toolbar.setNavigationIcon((Drawable) null);
                }
            }
            if ((i9 & 3) != 0) {
                m16730c();
            }
            int i11 = i9 & 8;
            Toolbar toolbar2 = this.f44423a;
            if (i11 != 0) {
                if ((i8 & 8) != 0) {
                    toolbar2.setTitle(this.f44430h);
                    toolbar2.setSubtitle(this.f44431i);
                } else {
                    toolbar2.setTitle((CharSequence) null);
                    toolbar2.setSubtitle((CharSequence) null);
                }
            }
            if ((i9 & 16) == 0 || (view = this.f44425c) == null) {
                return;
            }
            if ((i8 & 16) != 0) {
                toolbar2.addView(view);
            } else {
                toolbar2.removeView(view);
            }
        }
    }

    /* renamed from: b */
    public final void m16729b() {
        if ((this.f44424b & 4) != 0) {
            boolean isEmpty = TextUtils.isEmpty(this.f44432j);
            Toolbar toolbar = this.f44423a;
            if (isEmpty) {
                toolbar.setNavigationContentDescription(this.f44436n);
            } else {
                toolbar.setNavigationContentDescription(this.f44432j);
            }
        }
    }

    /* renamed from: c */
    public final void m16730c() {
        Drawable drawable;
        int i8 = this.f44424b;
        if ((i8 & 2) == 0) {
            drawable = null;
        } else if ((i8 & 1) != 0) {
            drawable = this.f44427e;
            if (drawable == null) {
                drawable = this.f44426d;
            }
        } else {
            drawable = this.f44426d;
        }
        this.f44423a.setLogo(drawable);
    }
}
