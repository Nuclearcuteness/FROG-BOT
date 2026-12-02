package p300i5;

import com.anilili.data.model.StreamItem;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: i5.V7 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C8003V7 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f33567m;

    /* renamed from: n */
    public final /* synthetic */ C7893J8 f33568n;

    public /* synthetic */ C8003V7(C7893J8 c7893j8, int i8) {
        this.f33567m = i8;
        this.f33568n = c7893j8;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f33567m) {
            case 0:
                StreamItem streamItem = (StreamItem) obj;
                AbstractC5444k.m9028h(streamItem, "it");
                this.f33568n.getClass();
                return AbstractC5147m.m8442m(C7893J8.m13485L(streamItem), streamItem.isActive() ? "*" : "");
            default:
                C7997V1 c7997v1 = (C7997V1) obj;
                AbstractC5444k.m9028h(c7997v1, "it");
                C7893J8 c7893j8 = this.f33568n;
                return Boolean.valueOf(c7997v1.f33534a == c7893j8.f32561D && c7997v1.f33536c.getCategory() == c7893j8.f32597h);
        }
    }
}
