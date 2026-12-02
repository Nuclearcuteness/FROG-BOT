package p019C1;

import java.util.Map;
import p008B.AbstractC0203L;
import p050F6.AbstractC1145n;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;

/* renamed from: C1.b */
/* loaded from: classes3.dex */
public final class C0432b extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public static final C0432b f1534n = new C0432b(1);

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        AbstractC5444k.m9028h(entry, "entry");
        Object value = entry.getValue();
        return AbstractC0203L.m515p(new StringBuilder("  "), ((C0436f) entry.getKey()).f1541a, " = ", value instanceof byte[] ? AbstractC1145n.m2280n0((byte[]) value, ", ", null, 56) : String.valueOf(entry.getValue()));
    }
}
