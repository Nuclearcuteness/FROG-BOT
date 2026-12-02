package p043F;

import java.util.List;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;

/* renamed from: F.d */
/* loaded from: classes.dex */
public final class C0965d extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public static final C0965d f3490n = new C0965d(1);

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        List list = (List) obj;
        Object obj2 = list.get(0);
        AbstractC5444k.m9026f(obj2, "null cannot be cast to non-null type kotlin.Int");
        int intValue = ((Integer) obj2).intValue();
        Object obj3 = list.get(1);
        AbstractC5444k.m9026f(obj3, "null cannot be cast to non-null type kotlin.Float");
        return new C0966e(intValue, ((Float) obj3).floatValue(), new C0964c(0, list));
    }
}
