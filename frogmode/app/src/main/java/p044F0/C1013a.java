package p044F0;

import p186V6.InterfaceC5044e;
import p195W6.AbstractC5442i;
import p213Y6.AbstractC5779a;

/* renamed from: F0.a */
/* loaded from: classes.dex */
public final /* synthetic */ class C1013a extends AbstractC5442i implements InterfaceC5044e {

    /* renamed from: u */
    public static final C1013a f3649u = new C1013a(2, AbstractC5779a.class, "min", "min(II)I", 1);

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return Integer.valueOf(Math.min(((Number) obj).intValue(), ((Number) obj2).intValue()));
    }
}
