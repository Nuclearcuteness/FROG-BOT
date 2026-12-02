package p091K4;

import java.util.function.BiConsumer;
import p195W6.C5434a;
import p304j$.util.function.BiConsumer$CC;
import p320k5.C9115N3;

/* renamed from: K4.x */
/* loaded from: classes.dex */
public final /* synthetic */ class C2671x implements BiConsumer {

    /* renamed from: a */
    public final /* synthetic */ int f9561a;

    /* renamed from: b */
    public final /* synthetic */ C5434a f9562b;

    public /* synthetic */ C2671x(C5434a c5434a, int i8) {
        this.f9561a = i8;
        this.f9562b = c5434a;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        switch (this.f9561a) {
            case 0:
                ((C2007B) this.f9562b).mo3i(obj, obj2);
                break;
            case 1:
                ((C2007B) this.f9562b).mo3i(obj, obj2);
                break;
            default:
                C9115N3.m15232a((C2007B) this.f9562b, obj, obj2);
                break;
        }
    }

    public final /* synthetic */ BiConsumer andThen(BiConsumer biConsumer) {
        int i8 = this.f9561a;
        return BiConsumer$CC.$default$andThen(this, biConsumer);
    }
}
