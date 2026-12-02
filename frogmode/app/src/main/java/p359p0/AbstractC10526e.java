package p359p0;

import android.graphics.Canvas;
import p195W6.AbstractC5444k;

/* renamed from: p0.e */
/* loaded from: classes.dex */
public abstract class AbstractC10526e {

    /* renamed from: a */
    public static final Canvas f44681a = new Canvas();

    /* renamed from: a */
    public static final C10524d m17020a(Canvas canvas) {
        C10524d c10524d = new C10524d();
        c10524d.f44677a = canvas;
        return c10524d;
    }

    /* renamed from: b */
    public static final Canvas m17021b(InterfaceC10545u interfaceC10545u) {
        AbstractC5444k.m9026f(interfaceC10545u, "null cannot be cast to non-null type androidx.compose.ui.graphics.AndroidCanvas");
        return ((C10524d) interfaceC10545u).f44677a;
    }
}
