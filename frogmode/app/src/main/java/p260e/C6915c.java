package p260e;

import java.util.UUID;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5445l;

/* renamed from: e.c */
/* loaded from: classes.dex */
public final class C6915c extends AbstractC5445l implements InterfaceC5040a {

    /* renamed from: o */
    public static final C6915c f27733o = new C6915c(0, 0);

    /* renamed from: p */
    public static final C6915c f27734p = new C6915c(0, 1);

    /* renamed from: q */
    public static final C6915c f27735q = new C6915c(0, 2);

    /* renamed from: n */
    public final /* synthetic */ int f27736n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6915c(int i8, int i9) {
        super(i8);
        this.f27736n = i9;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f27736n) {
            case 0:
                return UUID.randomUUID().toString();
            case 1:
                return null;
            default:
                return null;
        }
    }
}
