package androidx.compose.p231ui.graphics;

import p186V6.InterfaceC5042c;
import p295i0.InterfaceC7738q;
import p359p0.AbstractC10503K;
import p359p0.AbstractC10513V;
import p359p0.C10529f0;
import p359p0.InterfaceC10521b0;

/* renamed from: androidx.compose.ui.graphics.a */
/* loaded from: classes.dex */
public abstract class AbstractC6096a {
    /* renamed from: a */
    public static final InterfaceC7738q m10266a(InterfaceC7738q interfaceC7738q, InterfaceC5042c interfaceC5042c) {
        return interfaceC7738q.mo483j(new BlockGraphicsLayerElement(interfaceC5042c));
    }

    /* renamed from: b */
    public static InterfaceC7738q m10267b(InterfaceC7738q interfaceC7738q, float f8, float f9, float f10, float f11, float f12, InterfaceC10521b0 interfaceC10521b0, boolean z8, int i8) {
        float f13 = (i8 & 1) != 0 ? 1.0f : f8;
        float f14 = (i8 & 2) != 0 ? 1.0f : f9;
        float f15 = (i8 & 4) != 0 ? 1.0f : f10;
        float f16 = (i8 & 32) != 0 ? 0.0f : f11;
        float f17 = (i8 & 256) != 0 ? 0.0f : f12;
        long j8 = C10529f0.f44683b;
        InterfaceC10521b0 interfaceC10521b02 = (i8 & 2048) != 0 ? AbstractC10513V.f44630a : interfaceC10521b0;
        boolean z9 = (i8 & 4096) != 0 ? false : z8;
        long j9 = AbstractC10503K.f44614a;
        return interfaceC7738q.mo483j(new GraphicsLayerElement(f13, f14, f15, f16, f17, j8, interfaceC10521b02, z9, j9, j9));
    }
}
