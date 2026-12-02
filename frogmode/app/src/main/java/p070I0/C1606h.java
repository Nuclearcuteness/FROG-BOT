package p070I0;

import android.content.ClipboardManager;
import android.content.Context;
import p195W6.AbstractC5444k;

/* renamed from: I0.h */
/* loaded from: classes.dex */
public final class C1606h implements InterfaceC1640s0 {

    /* renamed from: a */
    public final ClipboardManager f5636a;

    public C1606h(Context context) {
        Object systemService = context.getSystemService("clipboard");
        AbstractC5444k.m9026f(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        this.f5636a = (ClipboardManager) systemService;
    }
}
