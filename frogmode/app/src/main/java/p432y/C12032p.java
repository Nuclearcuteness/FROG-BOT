package p432y;

/* renamed from: y.p */
/* loaded from: classes.dex */
public final class C12032p implements InterfaceC12023l0 {

    /* renamed from: a */
    public final /* synthetic */ C12034q f50781a;

    public C12032p(C12034q c12034q) {
        this.f50781a = c12034q;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [V6.c, W6.l] */
    @Override // p432y.InterfaceC12023l0
    /* renamed from: a */
    public final float mo19180a(float f8) {
        if (Float.isNaN(f8)) {
            return 0.0f;
        }
        C12034q c12034q = this.f50781a;
        float floatValue = ((Number) c12034q.f50782a.mo350c(Float.valueOf(f8))).floatValue();
        c12034q.f50786e.setValue(Boolean.valueOf(floatValue > 0.0f));
        c12034q.f50787f.setValue(Boolean.valueOf(floatValue < 0.0f));
        return floatValue;
    }
}
