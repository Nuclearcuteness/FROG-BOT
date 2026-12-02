package p415w;

import android.content.Context;
import android.widget.EdgeEffect;
import p129P.AbstractC3488b;

/* renamed from: w.T */
/* loaded from: classes3.dex */
public final class C11649T extends EdgeEffect {

    /* renamed from: a */
    public final float f49356a;

    /* renamed from: b */
    public float f49357b;

    public C11649T(Context context) {
        super(context);
        this.f49356a = AbstractC3488b.m6388c(context).f25982m * 1;
    }

    @Override // android.widget.EdgeEffect
    public final void onAbsorb(int i8) {
        this.f49357b = 0.0f;
        super.onAbsorb(i8);
    }

    @Override // android.widget.EdgeEffect
    public final void onPull(float f8, float f9) {
        this.f49357b = 0.0f;
        super.onPull(f8, f9);
    }

    @Override // android.widget.EdgeEffect
    public final void onRelease() {
        this.f49357b = 0.0f;
        super.onRelease();
    }

    @Override // android.widget.EdgeEffect
    public final void onPull(float f8) {
        this.f49357b = 0.0f;
        super.onPull(f8);
    }
}
