package p411v3;

import android.media.metrics.EditingSession;

/* renamed from: v3.C */
/* loaded from: classes3.dex */
public final class C11467C implements AutoCloseable {

    /* renamed from: m */
    public EditingSession f48699m;

    /* renamed from: n */
    public boolean f48700n;

    @Override // java.lang.AutoCloseable
    public final void close() {
        EditingSession editingSession = this.f48699m;
        if (editingSession != null) {
            editingSession.close();
            this.f48699m = null;
        }
    }
}
