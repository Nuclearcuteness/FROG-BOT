package androidx.compose.p231ui.focus;

import p186V6.InterfaceC5042c;
import p295i0.InterfaceC7738q;
import p342n0.C10253l;
import p342n0.C10257p;

/* renamed from: androidx.compose.ui.focus.a */
/* loaded from: classes.dex */
public abstract class AbstractC6093a {
    /* renamed from: a */
    public static final InterfaceC7738q m10256a(InterfaceC7738q interfaceC7738q, InterfaceC5042c interfaceC5042c) {
        return interfaceC7738q.mo483j(new FocusPropertiesElement(new C10253l(interfaceC5042c)));
    }

    /* renamed from: b */
    public static final InterfaceC7738q m10257b(InterfaceC7738q interfaceC7738q, C10257p c10257p) {
        return interfaceC7738q.mo483j(new FocusRequesterElement(c10257p));
    }

    /* renamed from: c */
    public static final InterfaceC7738q m10258c(InterfaceC7738q interfaceC7738q, InterfaceC5042c interfaceC5042c) {
        return interfaceC7738q.mo483j(new FocusChangedElement(interfaceC5042c));
    }
}
