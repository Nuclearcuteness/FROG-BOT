package p004A3;

import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p333m0.AbstractC10102f;
import p399u.C11191n;
import p445z3.AbstractC12403y;
import p445z3.C12391m;

/* renamed from: A3.L */
/* loaded from: classes.dex */
public final class C0120L extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: o */
    public static final C0120L f466o = new C0120L(1, 0);

    /* renamed from: n */
    public final /* synthetic */ int f467n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0120L(int i8, int i9) {
        super(i8);
        this.f467n = i9;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f467n) {
            case 0:
                return ((C12391m) obj).f52294r;
            default:
                AbstractC12403y abstractC12403y = ((C12391m) ((C11191n) obj).mo18414c()).f52290n;
                AbstractC5444k.m9026f(abstractC12403y, "null cannot be cast to non-null type androidx.navigation.compose.ComposeNavigator.Destination");
                int i8 = AbstractC12403y.f52354u;
                for (AbstractC12403y abstractC12403y2 : AbstractC10102f.m16057e0((C0134h) abstractC12403y)) {
                    if (abstractC12403y2 instanceof C0134h) {
                        ((C0134h) abstractC12403y2).getClass();
                    } else if (abstractC12403y2 instanceof C0132f) {
                        ((C0132f) abstractC12403y2).getClass();
                    }
                }
                return null;
        }
    }
}
