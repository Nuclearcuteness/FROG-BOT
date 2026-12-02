package p166T3;

import android.os.Build;

/* renamed from: T3.w */
/* loaded from: classes.dex */
public final class C4522w extends AbstractC4496L {
    @Override // p166T3.AbstractC4496L
    /* renamed from: c */
    public final AbstractC4497M mo7545c() {
        if (this.f17408a && Build.VERSION.SDK_INT >= 23 && this.f17410c.f26283j.f17439d) {
            throw new IllegalArgumentException("Cannot set backoff criteria on an idle mode job");
        }
        return new C4523x(this.f17409b, this.f17410c, this.f17411d);
    }

    @Override // p166T3.AbstractC4496L
    /* renamed from: d */
    public final AbstractC4496L mo7546d() {
        return this;
    }
}
