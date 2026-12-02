package androidx.compose.p231ui.layout;

import p044F0.C1042s;
import p044F0.InterfaceC0996I;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p295i0.InterfaceC7738q;

/* renamed from: androidx.compose.ui.layout.a */
/* loaded from: classes.dex */
public abstract class AbstractC6100a {
    /* renamed from: a */
    public static final Object m10272a(InterfaceC0996I interfaceC0996I) {
        Object mo2102h = interfaceC0996I.mo2102h();
        C1042s c1042s = mo2102h instanceof C1042s ? (C1042s) mo2102h : null;
        if (c1042s != null) {
            return c1042s.f3697z;
        }
        return null;
    }

    /* renamed from: b */
    public static final InterfaceC7738q m10273b(InterfaceC7738q interfaceC7738q, InterfaceC5045f interfaceC5045f) {
        return interfaceC7738q.mo483j(new LayoutElement(interfaceC5045f));
    }

    /* renamed from: c */
    public static final InterfaceC7738q m10274c(InterfaceC7738q interfaceC7738q, Object obj) {
        return interfaceC7738q.mo483j(new LayoutIdElement(obj));
    }

    /* renamed from: d */
    public static final InterfaceC7738q m10275d(InterfaceC7738q interfaceC7738q, InterfaceC5042c interfaceC5042c) {
        return interfaceC7738q.mo483j(new OnGloballyPositionedElement(interfaceC5042c));
    }
}
