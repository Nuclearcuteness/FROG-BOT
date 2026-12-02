package p070I0;

import android.content.Context;
import android.view.accessibility.AccessibilityManager;
import p195W6.AbstractC5444k;

/* renamed from: I0.g */
/* loaded from: classes.dex */
public final class C1603g implements InterfaceC1600f {

    /* renamed from: a */
    public final AccessibilityManager f5633a;

    public C1603g(Context context) {
        Object systemService = context.getSystemService("accessibility");
        AbstractC5444k.m9026f(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        this.f5633a = (AccessibilityManager) systemService;
    }
}
