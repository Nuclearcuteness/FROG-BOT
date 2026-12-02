package p166T3;

import java.util.Arrays;
import java.util.Map;
import p008B.AbstractC0203L;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;

/* renamed from: T3.h */
/* loaded from: classes3.dex */
public final class C4507h extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public static final C4507h f17451n = new C4507h(1);

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        AbstractC5444k.m9028h(entry, "<name for destructuring parameter 0>");
        String str = (String) entry.getKey();
        Object value = entry.getValue();
        StringBuilder m518s = AbstractC0203L.m518s(str, " : ");
        if (value instanceof Object[]) {
            value = Arrays.toString((Object[]) value);
            AbstractC5444k.m9027g(value, "toString(this)");
        }
        m518s.append(value);
        return m518s.toString();
    }
}
