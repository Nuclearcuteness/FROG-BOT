package p096L0;

import android.os.Build;
import android.os.Bundle;
import android.view.ViewStructure;
import p070I0.AbstractC1558M;

/* renamed from: L0.j */
/* loaded from: classes3.dex */
public final class C2783j {

    /* renamed from: a */
    public final Object f9827a;

    public C2783j(ViewStructure viewStructure) {
        this.f9827a = viewStructure;
    }

    /* renamed from: i */
    public static C2783j m5085i(ViewStructure viewStructure) {
        return new C2783j(viewStructure);
    }

    /* renamed from: a */
    public final Bundle m5086a() {
        if (Build.VERSION.SDK_INT >= 23) {
            return AbstractC2782i.m5078a(AbstractC1558M.m3343k(this.f9827a));
        }
        return null;
    }

    /* renamed from: b */
    public final void m5087b(String str) {
        if (Build.VERSION.SDK_INT >= 23) {
            AbstractC2782i.m5079b(AbstractC1558M.m3343k(this.f9827a), str);
        }
    }

    /* renamed from: c */
    public final void m5088c(String str) {
        if (Build.VERSION.SDK_INT >= 23) {
            AbstractC2782i.m5080c(AbstractC1558M.m3343k(this.f9827a), str);
        }
    }

    /* renamed from: d */
    public final void m5089d(int i8, int i9, int i10, int i11) {
        if (Build.VERSION.SDK_INT >= 23) {
            AbstractC2782i.m5081d(AbstractC1558M.m3343k(this.f9827a), i8, i9, 0, 0, i10, i11);
        }
    }

    /* renamed from: e */
    public final void m5090e(int i8, String str) {
        if (Build.VERSION.SDK_INT >= 23) {
            AbstractC2782i.m5082e(AbstractC1558M.m3343k(this.f9827a), i8, str);
        }
    }

    /* renamed from: f */
    public final void m5091f(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 23) {
            AbstractC2782i.m5083f(AbstractC1558M.m3343k(this.f9827a), charSequence);
        }
    }

    /* renamed from: g */
    public final void m5092g(float f8) {
        if (Build.VERSION.SDK_INT >= 23) {
            AbstractC2782i.m5084g(AbstractC1558M.m3343k(this.f9827a), f8, 0, 0, 0);
        }
    }

    /* renamed from: h */
    public final ViewStructure m5093h() {
        return AbstractC1558M.m3343k(this.f9827a);
    }
}
