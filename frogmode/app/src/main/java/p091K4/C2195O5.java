package p091K4;

import p186V6.InterfaceC5042c;
import p195W6.AbstractC5442i;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;

/* renamed from: K4.O5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C2195O5 extends AbstractC5442i implements InterfaceC5042c {

    /* renamed from: u */
    public static final C2195O5 f7998u = new C2195O5(1, AbstractC7049p.class, "isNotEmpty", "isNotEmpty(Ljava/lang/CharSequence;)Z", 1);

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        String str = (String) obj;
        AbstractC5444k.m9028h(str, "p0");
        return Boolean.valueOf(str.length() > 0);
    }
}
