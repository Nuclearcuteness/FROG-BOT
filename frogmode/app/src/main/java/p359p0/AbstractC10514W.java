package p359p0;

import android.graphics.RenderEffect;

/* renamed from: p0.W */
/* loaded from: classes.dex */
public abstract class AbstractC10514W {

    /* renamed from: a */
    public RenderEffect f44634a;

    /* renamed from: a */
    public final RenderEffect m16917a() {
        RenderEffect renderEffect = this.f44634a;
        if (renderEffect != null) {
            return renderEffect;
        }
        RenderEffect mo16918b = mo16918b();
        this.f44634a = mo16918b;
        return mo16918b;
    }

    /* renamed from: b */
    public abstract RenderEffect mo16918b();
}
