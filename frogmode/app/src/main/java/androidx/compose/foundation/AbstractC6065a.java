package androidx.compose.foundation;

import p000A.C0013n;
import p121O0.C3220h;
import p186V6.InterfaceC5040a;
import p295i0.AbstractC7739r;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p359p0.AbstractC10513V;
import p359p0.AbstractC10543s;
import p359p0.InterfaceC10521b0;
import p415w.InterfaceC11657a0;
import p415w.InterfaceC11667f0;

/* renamed from: androidx.compose.foundation.a */
/* loaded from: classes.dex */
public abstract class AbstractC6065a {
    /* renamed from: a */
    public static InterfaceC7738q m10175a(InterfaceC7738q interfaceC7738q, AbstractC10543s abstractC10543s) {
        return interfaceC7738q.mo483j(new BackgroundElement(0L, abstractC10543s, AbstractC10513V.f44630a, 1));
    }

    /* renamed from: b */
    public static final InterfaceC7738q m10176b(InterfaceC7738q interfaceC7738q, long j8, InterfaceC10521b0 interfaceC10521b0) {
        return interfaceC7738q.mo483j(new BackgroundElement(j8, null, interfaceC10521b0, 2));
    }

    /* renamed from: c */
    public static /* synthetic */ InterfaceC7738q m10177c(InterfaceC7738q interfaceC7738q, long j8) {
        return m10176b(interfaceC7738q, j8, AbstractC10513V.f44630a);
    }

    /* renamed from: d */
    public static InterfaceC7738q m10178d(InterfaceC7738q interfaceC7738q, C0013n c0013n, InterfaceC11657a0 interfaceC11657a0, boolean z8, String str, C3220h c3220h, InterfaceC5040a interfaceC5040a, int i8) {
        InterfaceC7738q mo483j;
        boolean z9 = (i8 & 4) != 0 ? true : z8;
        String str2 = (i8 & 8) != 0 ? null : str;
        C3220h c3220h2 = (i8 & 16) != 0 ? null : c3220h;
        if (interfaceC11657a0 instanceof InterfaceC11667f0) {
            mo483j = new ClickableElement(c0013n, (InterfaceC11667f0) interfaceC11657a0, z9, str2, c3220h2, interfaceC5040a);
        } else if (interfaceC11657a0 == null) {
            mo483j = new ClickableElement(c0013n, null, z9, str2, c3220h2, interfaceC5040a);
        } else {
            C7735n c7735n = C7735n.f31624m;
            mo483j = c0013n != null ? AbstractC6073h.m10189a(c7735n, c0013n, interfaceC11657a0).mo483j(new ClickableElement(c0013n, null, z9, str2, c3220h2, interfaceC5040a)) : AbstractC7739r.m13358a(c7735n, new C6067c(interfaceC11657a0, z9, str2, c3220h2, interfaceC5040a));
        }
        return interfaceC7738q.mo483j(mo483j);
    }

    /* renamed from: e */
    public static InterfaceC7738q m10179e(InterfaceC7738q interfaceC7738q, boolean z8, String str, C3220h c3220h, InterfaceC5040a interfaceC5040a, int i8) {
        if ((i8 & 1) != 0) {
            z8 = true;
        }
        if ((i8 & 2) != 0) {
            str = null;
        }
        if ((i8 & 4) != 0) {
            c3220h = null;
        }
        return AbstractC7739r.m13358a(interfaceC7738q, new C6066b(z8, str, c3220h, interfaceC5040a));
    }

    /* renamed from: f */
    public static InterfaceC7738q m10180f(InterfaceC7738q interfaceC7738q, C0013n c0013n, String str, String str2, InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2, int i8) {
        return interfaceC7738q.mo483j(new CombinedClickableElement(c0013n, null, (i8 & 8) != 0 ? null : str, null, interfaceC5040a2, (i8 & 32) != 0 ? null : str2, (i8 & 64) != 0 ? null : interfaceC5040a));
    }

    /* renamed from: g */
    public static InterfaceC7738q m10181g(InterfaceC7738q interfaceC7738q, String str, C3220h c3220h, String str2, InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2, int i8) {
        if ((i8 & 2) != 0) {
            str = null;
        }
        if ((i8 & 4) != 0) {
            c3220h = null;
        }
        if ((i8 & 8) != 0) {
            str2 = null;
        }
        return AbstractC7739r.m13358a(interfaceC7738q, new C6068d(str, c3220h, str2, interfaceC5040a, interfaceC5040a2));
    }
}
