package androidx.compose.foundation.selection;

import androidx.compose.foundation.AbstractC6073h;
import p000A.C0013n;
import p121O0.C3220h;
import p186V6.InterfaceC5040a;
import p295i0.AbstractC7739r;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p415w.InterfaceC11657a0;
import p415w.InterfaceC11667f0;

/* renamed from: androidx.compose.foundation.selection.c */
/* loaded from: classes.dex */
public abstract class AbstractC6086c {
    /* renamed from: a */
    public static final InterfaceC7738q m10241a(InterfaceC7738q interfaceC7738q, boolean z8, C0013n c0013n, InterfaceC11657a0 interfaceC11657a0, boolean z9, C3220h c3220h, InterfaceC5040a interfaceC5040a) {
        InterfaceC7738q mo483j;
        if (interfaceC11657a0 instanceof InterfaceC11667f0) {
            mo483j = new SelectableElement(z8, c0013n, (InterfaceC11667f0) interfaceC11657a0, z9, c3220h, interfaceC5040a);
        } else if (interfaceC11657a0 == null) {
            mo483j = new SelectableElement(z8, c0013n, null, z9, c3220h, interfaceC5040a);
        } else {
            C7735n c7735n = C7735n.f31624m;
            mo483j = c0013n != null ? AbstractC6073h.m10189a(c7735n, c0013n, interfaceC11657a0).mo483j(new SelectableElement(z8, c0013n, null, z9, c3220h, interfaceC5040a)) : AbstractC7739r.m13358a(c7735n, new C6085b(interfaceC11657a0, z8, z9, c3220h, interfaceC5040a));
        }
        return interfaceC7738q.mo483j(mo483j);
    }

    /* renamed from: b */
    public static /* synthetic */ InterfaceC7738q m10242b(InterfaceC7738q interfaceC7738q, boolean z8, C0013n c0013n, InterfaceC11657a0 interfaceC11657a0, boolean z9, C3220h c3220h, InterfaceC5040a interfaceC5040a, int i8) {
        boolean z10 = (i8 & 8) != 0 ? true : z9;
        if ((i8 & 16) != 0) {
            c3220h = null;
        }
        return m10241a(interfaceC7738q, z8, c0013n, interfaceC11657a0, z10, c3220h, interfaceC5040a);
    }

    /* renamed from: c */
    public static InterfaceC7738q m10243c(InterfaceC7738q interfaceC7738q, boolean z8, C3220h c3220h, InterfaceC5040a interfaceC5040a) {
        return AbstractC7739r.m13358a(interfaceC7738q, new C6084a(z8, c3220h, interfaceC5040a));
    }
}
