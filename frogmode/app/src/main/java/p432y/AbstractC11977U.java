package p432y;

import androidx.compose.foundation.gestures.DraggableElement;
import p000A.C0013n;
import p186V6.InterfaceC5045f;
import p295i0.InterfaceC7738q;
import p300i5.C8214r3;

/* renamed from: y.U */
/* loaded from: classes3.dex */
public abstract class AbstractC11977U {

    /* renamed from: a */
    public static final C8214r3 f50606a = new C8214r3(3, null, 1);

    /* renamed from: b */
    public static final C8214r3 f50607b = new C8214r3(3, null, 2);

    /* renamed from: a */
    public static InterfaceC7738q m19202a(InterfaceC7738q interfaceC7738q, InterfaceC11987Z interfaceC11987Z, EnumC11999d0 enumC11999d0, boolean z8, C0013n c0013n, boolean z9, InterfaceC5045f interfaceC5045f, boolean z10, int i8) {
        boolean z11 = (i8 & 4) != 0 ? true : z8;
        if ((i8 & 8) != 0) {
            c0013n = null;
        }
        return interfaceC7738q.mo483j(new DraggableElement(interfaceC11987Z, enumC11999d0, z11, c0013n, (i8 & 16) != 0 ? false : z9, f50606a, interfaceC5045f, (i8 & 128) != 0 ? false : z10));
    }
}
