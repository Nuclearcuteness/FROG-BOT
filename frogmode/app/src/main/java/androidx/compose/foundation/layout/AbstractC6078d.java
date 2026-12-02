package androidx.compose.foundation.layout;

import p186V6.InterfaceC5042c;
import p295i0.InterfaceC7738q;

/* renamed from: androidx.compose.foundation.layout.d */
/* loaded from: classes3.dex */
public abstract class AbstractC6078d {
    /* renamed from: a */
    public static final InterfaceC7738q m10205a(InterfaceC5042c interfaceC5042c) {
        return new OffsetPxElement(interfaceC5042c, false);
    }

    /* renamed from: b */
    public static final InterfaceC7738q m10206b(InterfaceC7738q interfaceC7738q) {
        return interfaceC7738q.mo483j(new IntrinsicHeightElement());
    }

    /* renamed from: c */
    public static final InterfaceC7738q m10207c(InterfaceC7738q interfaceC7738q, InterfaceC5042c interfaceC5042c) {
        return interfaceC7738q.mo483j(new OffsetPxElement(interfaceC5042c, true));
    }

    /* renamed from: d */
    public static final InterfaceC7738q m10208d(InterfaceC7738q interfaceC7738q, float f8, float f9) {
        return interfaceC7738q.mo483j(new OffsetElement(f8, f9));
    }

    /* renamed from: e */
    public static final InterfaceC7738q m10209e(InterfaceC7738q interfaceC7738q) {
        return interfaceC7738q.mo483j(new IntrinsicWidthElement());
    }
}
