package p394t1;

import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import p009B0.C0307x;
import p316k1.AbstractC8970b;

/* renamed from: t1.r0 */
/* loaded from: classes.dex */
public class C10965r0 extends AbstractC8970b {

    /* renamed from: f */
    public final WindowInsetsController f46598f;

    /* renamed from: g */
    public final Window f46599g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10965r0(Window window, C0307x c0307x) {
        super(11);
        WindowInsetsController insetsController;
        insetsController = window.getInsetsController();
        this.f46598f = insetsController;
        this.f46599g = window;
    }

    @Override // p316k1.AbstractC8970b
    /* renamed from: B */
    public final void mo15042B(int i8) {
        this.f46598f.hide(i8 & (-9));
    }

    @Override // p316k1.AbstractC8970b
    /* renamed from: N */
    public final void mo15043N(boolean z8) {
        Window window = this.f46599g;
        if (z8) {
            if (window != null) {
                m17886U(16);
            }
            this.f46598f.setSystemBarsAppearance(16, 16);
        } else {
            if (window != null) {
                m17887V(16);
            }
            this.f46598f.setSystemBarsAppearance(0, 16);
        }
    }

    @Override // p316k1.AbstractC8970b
    /* renamed from: O */
    public final void mo15044O(boolean z8) {
        Window window = this.f46599g;
        if (z8) {
            if (window != null) {
                m17886U(8192);
            }
            this.f46598f.setSystemBarsAppearance(8, 8);
        } else {
            if (window != null) {
                m17887V(8192);
            }
            this.f46598f.setSystemBarsAppearance(0, 8);
        }
    }

    @Override // p316k1.AbstractC8970b
    /* renamed from: P */
    public void mo15045P() {
        Window window = this.f46599g;
        if (window == null) {
            this.f46598f.setSystemBarsBehavior(2);
            return;
        }
        window.getDecorView().setTag(356039078, 2);
        m17887V(2048);
        m17886U(4096);
    }

    @Override // p316k1.AbstractC8970b
    /* renamed from: R */
    public final void mo15046R(int i8) {
        this.f46598f.show(i8 & (-9));
    }

    /* renamed from: U */
    public final void m17886U(int i8) {
        View decorView = this.f46599g.getDecorView();
        decorView.setSystemUiVisibility(i8 | decorView.getSystemUiVisibility());
    }

    /* renamed from: V */
    public final void m17887V(int i8) {
        View decorView = this.f46599g.getDecorView();
        decorView.setSystemUiVisibility((~i8) & decorView.getSystemUiVisibility());
    }
}
