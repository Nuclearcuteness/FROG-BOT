package p394t1;

import android.view.View;
import android.view.Window;
import p009B0.C0307x;
import p316k1.AbstractC8970b;

/* renamed from: t1.n0 */
/* loaded from: classes3.dex */
public class C10957n0 extends AbstractC8970b {

    /* renamed from: f */
    public final Window f46591f;

    /* renamed from: g */
    public final C0307x f46592g;

    public C10957n0(Window window, C0307x c0307x) {
        super(11);
        this.f46591f = window;
        this.f46592g = c0307x;
    }

    @Override // p316k1.AbstractC8970b
    /* renamed from: B */
    public final void mo15042B(int i8) {
        for (int i9 = 1; i9 <= 256; i9 <<= 1) {
            if ((i8 & i9) != 0) {
                if (i9 == 1) {
                    m17877U(4);
                } else if (i9 == 2) {
                    m17877U(2);
                } else if (i9 == 8) {
                    ((C0307x) this.f46592g.f990n).mo712C();
                }
            }
        }
    }

    @Override // p316k1.AbstractC8970b
    /* renamed from: P */
    public final void mo15045P() {
        this.f46591f.getDecorView().setTag(356039078, 2);
        m17878V(2048);
        m17877U(4096);
    }

    @Override // p316k1.AbstractC8970b
    /* renamed from: R */
    public final void mo15046R(int i8) {
        for (int i9 = 1; i9 <= 256; i9 <<= 1) {
            if ((i8 & i9) != 0) {
                if (i9 == 1) {
                    m17878V(4);
                    this.f46591f.clearFlags(1024);
                } else if (i9 == 2) {
                    m17878V(2);
                } else if (i9 == 8) {
                    ((C0307x) this.f46592g.f990n).mo723O();
                }
            }
        }
    }

    /* renamed from: U */
    public final void m17877U(int i8) {
        View decorView = this.f46591f.getDecorView();
        decorView.setSystemUiVisibility(i8 | decorView.getSystemUiVisibility());
    }

    /* renamed from: V */
    public final void m17878V(int i8) {
        View decorView = this.f46591f.getDecorView();
        decorView.setSystemUiVisibility((~i8) & decorView.getSystemUiVisibility());
    }
}
