package p273f5;

import java.util.List;
import p008B.AbstractC0203L;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5442i;

/* renamed from: f5.k0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7273k0 extends AbstractC5442i implements InterfaceC5042c {

    /* renamed from: u */
    public static final C7273k0 f29561u = new C7273k0(1, AbstractC7277l1.class, "overscanLabel", "overscanLabel(I)Ljava/lang/String;", 1);

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        int intValue = ((Number) obj).intValue();
        List list = AbstractC7277l1.f29576a;
        return intValue == 0 ? "Off" : AbstractC0203L.m511l(intValue, "% each side");
    }
}
