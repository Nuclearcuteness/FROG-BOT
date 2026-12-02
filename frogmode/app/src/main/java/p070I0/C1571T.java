package p070I0;

import android.view.PointerIcon;
import android.view.View;
import p009B0.C0284a;
import p009B0.InterfaceC0301r;
import p195W6.AbstractC5444k;

/* renamed from: I0.T */
/* loaded from: classes3.dex */
public final class C1571T {

    /* renamed from: a */
    public static final C1571T f5527a = new C1571T();

    /* renamed from: a */
    public final void m3410a(View view, InterfaceC0301r interfaceC0301r) {
        PointerIcon pointerIcon;
        PointerIcon systemIcon = interfaceC0301r instanceof C0284a ? PointerIcon.getSystemIcon(view.getContext(), ((C0284a) interfaceC0301r).f929b) : PointerIcon.getSystemIcon(view.getContext(), 1000);
        pointerIcon = view.getPointerIcon();
        if (AbstractC5444k.m9023c(pointerIcon, systemIcon)) {
            return;
        }
        view.setPointerIcon(systemIcon);
    }
}
