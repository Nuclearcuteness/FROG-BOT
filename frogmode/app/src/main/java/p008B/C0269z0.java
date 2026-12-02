package p008B;

import androidx.compose.foundation.layout.LayoutWeightElement;
import p295i0.InterfaceC7738q;
import p349o.AbstractC10303E;

/* renamed from: B.z0 */
/* loaded from: classes.dex */
public final class C0269z0 implements InterfaceC0267y0 {

    /* renamed from: a */
    public static final C0269z0 f889a = new C0269z0();

    @Override // p008B.InterfaceC0267y0
    /* renamed from: a */
    public final InterfaceC7738q mo536a(InterfaceC7738q interfaceC7738q, float f8, boolean z8) {
        if (f8 <= 0.0d) {
            throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", f8, "; must be greater than zero").toString());
        }
        if (f8 > Float.MAX_VALUE) {
            f8 = Float.MAX_VALUE;
        }
        return interfaceC7738q.mo483j(new LayoutWeightElement(f8, z8));
    }
}
