package androidx.compose.p231ui.draw;

import p044F0.InterfaceC1031j;
import p186V6.InterfaceC5042c;
import p295i0.C7723b;
import p295i0.InterfaceC7725d;
import p295i0.InterfaceC7738q;
import p359p0.AbstractC10549y;
import p400u0.AbstractC11205b;

/* renamed from: androidx.compose.ui.draw.a */
/* loaded from: classes.dex */
public abstract class AbstractC6092a {
    /* renamed from: a */
    public static final InterfaceC7738q m10252a(InterfaceC7738q interfaceC7738q, InterfaceC5042c interfaceC5042c) {
        return interfaceC7738q.mo483j(new DrawBehindElement(interfaceC5042c));
    }

    /* renamed from: b */
    public static final InterfaceC7738q m10253b(InterfaceC7738q interfaceC7738q, InterfaceC5042c interfaceC5042c) {
        return interfaceC7738q.mo483j(new DrawWithCacheElement(interfaceC5042c));
    }

    /* renamed from: c */
    public static final InterfaceC7738q m10254c(InterfaceC7738q interfaceC7738q, InterfaceC5042c interfaceC5042c) {
        return interfaceC7738q.mo483j(new DrawWithContentElement(interfaceC5042c));
    }

    /* renamed from: d */
    public static InterfaceC7738q m10255d(InterfaceC7738q interfaceC7738q, AbstractC11205b abstractC11205b, InterfaceC7725d interfaceC7725d, InterfaceC1031j interfaceC1031j, float f8, AbstractC10549y abstractC10549y, int i8) {
        if ((i8 & 4) != 0) {
            interfaceC7725d = C7723b.f31603q;
        }
        return interfaceC7738q.mo483j(new PainterElement(abstractC11205b, interfaceC7725d, interfaceC1031j, (i8 & 16) != 0 ? 1.0f : f8, abstractC10549y));
    }
}
