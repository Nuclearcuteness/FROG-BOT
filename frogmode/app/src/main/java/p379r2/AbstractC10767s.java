package p379r2;

import android.graphics.RenderNode;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.view.SurfaceControl;
import android.view.WindowInsets;
import p396t3.AbstractServiceC11034O0;

/* renamed from: r2.s */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC10767s {
    /* renamed from: b */
    public static /* synthetic */ RenderNode m17302b() {
        return new RenderNode("AndroidEdgeEffectOverscrollEffect");
    }

    /* renamed from: c */
    public static /* synthetic */ MediaSession m17303c(AbstractServiceC11034O0 abstractServiceC11034O0, String str, Bundle bundle) {
        return new MediaSession(abstractServiceC11034O0, str, bundle);
    }

    /* renamed from: d */
    public static /* synthetic */ SurfaceControl.Transaction m17304d() {
        return new SurfaceControl.Transaction();
    }

    /* renamed from: e */
    public static /* synthetic */ WindowInsets.Builder m17305e(WindowInsets windowInsets) {
        return new WindowInsets.Builder(windowInsets);
    }
}
