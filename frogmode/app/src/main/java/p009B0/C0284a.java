package p009B0;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: B0.a */
/* loaded from: classes.dex */
public final class C0284a implements InterfaceC0301r {

    /* renamed from: b */
    public final int f929b;

    public C0284a(int i8) {
        this.f929b = i8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C0284a.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        AbstractC5444k.m9026f(obj, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.AndroidPointerIconType");
        return this.f929b == ((C0284a) obj).f929b;
    }

    public final int hashCode() {
        return this.f929b;
    }

    public final String toString() {
        return AbstractC5147m.m8446q(new StringBuilder("AndroidPointerIcon(type="), this.f929b, ')');
    }
}
