package p008B;

import p186V6.InterfaceC5044e;
import p195W6.AbstractC5445l;
import p244c1.EnumC6458m;

/* renamed from: B.i */
/* loaded from: classes.dex */
public final class C0234i extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public static final C0234i f799n = new C0234i(2);

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return Integer.valueOf(Math.round((1 + (((EnumC6458m) obj2) != EnumC6458m.f25999m ? (-1.0f) * (-1) : -1.0f)) * (((Number) obj).intValue() / 2.0f)));
    }
}
