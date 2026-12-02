package p445z3;

import android.content.Context;
import android.content.ContextWrapper;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;

/* renamed from: z3.b */
/* loaded from: classes.dex */
public final class C12380b extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: o */
    public static final C12380b f52267o = new C12380b(1, 0);

    /* renamed from: p */
    public static final C12380b f52268p = new C12380b(1, 1);

    /* renamed from: q */
    public static final C12380b f52269q = new C12380b(1, 2);

    /* renamed from: n */
    public final /* synthetic */ int f52270n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C12380b(int i8, int i9) {
        super(i8);
        this.f52270n = i9;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f52270n) {
            case 0:
                Context context = (Context) obj;
                AbstractC5444k.m9028h(context, "it");
                if (context instanceof ContextWrapper) {
                    return ((ContextWrapper) context).getBaseContext();
                }
                return null;
            case 1:
                Context context2 = (Context) obj;
                AbstractC5444k.m9028h(context2, "it");
                if (context2 instanceof ContextWrapper) {
                    return ((ContextWrapper) context2).getBaseContext();
                }
                return null;
            default:
                AbstractC12403y abstractC12403y = (AbstractC12403y) obj;
                AbstractC5444k.m9028h(abstractC12403y, "it");
                return abstractC12403y.f52356n;
        }
    }
}
